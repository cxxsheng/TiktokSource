package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextFontBean;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.tools.CukaieManifest;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T1g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744250T1g {
    public static final List<EffectTextFontBean> LIZ(EffectChannelResponse effectChannelResponse) {
        EffectTextFontBean effectTextFontBean;
        if (effectChannelResponse == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (Effect effect : effectChannelResponse.getAllCategoryEffects()) {
            try {
                C744260T1h c744260T1h = (C744260T1h) CukaieManifest.LJ().fromJson(effect.getExtra(), C744260T1h.class);
                new StringBuilder();
                String strC = O.C(effect.getUnzipPath(), File.separator, c744260T1h.LIZ());
                Intrinsics.checkNotNullParameter(strC, "<set-?>");
                c744260T1h.LIZIZ = strC;
                Intrinsics.checkNotNull(c744260T1h);
                effectTextFontBean = new EffectTextFontBean(effect, c744260T1h);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.be.eff4", "con14eftefon", "java/lang/Exception", ProfileManager.VERSION);
                effectTextFontBean = null;
            }
            if (effectTextFontBean != null) {
                arrayList.add(effectTextFontBean);
            }
        }
        return arrayList;
    }
}
