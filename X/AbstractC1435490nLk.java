package X;

import android.text.TextUtils;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0nLk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1435490nLk implements InterfaceC1432340nGf {
    public final EffectManager LIZ;
    public final List<InterfaceC1435540nLp> LIZIZ = new ArrayList();
    public final List<String> LIZJ = new ArrayList();

    public AbstractC1435490nLk(LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type) {
        this.LIZ = C1435430nLe.LIZ(liveEffectContextFactoryDelegate$Type).getEffectManager();
    }

    @Override // X.InterfaceC1432340nGf
    public final boolean x4(Effect effect) {
        if (effect == null) {
            return true;
        }
        if (DownloadableModelSupport.isInitialized()) {
            return DownloadableModelSupport.getInstance().isEffectReady(this.LIZ, effect);
        }
        return this.LIZ.isEffectDownloaded(effect);
    }

    @Override // X.InterfaceC1432340nGf
    public final boolean H4(Sticker sticker) {
        if (sticker == null) {
            return true;
        }
        if (DownloadableModelSupport.isInitialized()) {
            return DownloadableModelSupport.getInstance().isEffectReady(this.LIZ, C1434660nKP.LIZ(sticker));
        }
        return this.LIZ.isEffectDownloaded(C1434660nKP.LIZ(sticker));
    }

    @Override // X.InterfaceC1432340nGf
    public final void LIZIZ(String str, String str2, IUpdateTagListener iUpdateTagListener) {
        EffectManager effectManager = this.LIZ;
        if (effectManager != null && str != null && str2 != null) {
            effectManager.updateTag(str, str2, iUpdateTagListener);
        }
    }

    @Override // X.InterfaceC1432340nGf
    public final void y4(String str, String str2, IIsTagNeedUpdatedListener iIsTagNeedUpdatedListener) {
        if (this.LIZ != null && str != null && str2 != null && !TextUtils.equals("NULL", str2.toUpperCase())) {
            this.LIZ.isTagUpdated(str, str2, iIsTagNeedUpdatedListener);
        } else {
            iIsTagNeedUpdatedListener.onTagNeedNotUpdate();
        }
    }

    @Override // X.InterfaceC1432340nGf
    public final void E4(InterfaceC1435540nLp interfaceC1435540nLp, Sticker sticker, String str) {
        if (sticker == null || sticker.getEffect() == null || sticker.getEffect().getFileUrl() == null || sticker.getEffect().getFileUrl().getUrlList() == null || sticker.getEffect().getFileUrl().getUrlList().isEmpty() || H4(sticker)) {
            return;
        }
        sticker.getUnzipPath();
        this.LIZ.fetchEffect(C1434660nKP.LIZ(sticker), new C1435500nLl(this, str, interfaceC1435540nLp));
        sticker.setDownloading(true);
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1435540nLp) it.next()).LLJJI(sticker);
        }
        if (interfaceC1435540nLp != null) {
            interfaceC1435540nLp.LLJJI(sticker);
        }
    }
}
