package X;

import android.os.Message;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.gift.platform.core.utils.recorder.ErrorNo;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0sfl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640100sfl extends AbstractC1640110sfm<EffectMessage> {
    public final IAssetsManager i;
    public final int j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final C1641720siN f3528m;

    @Override // X.AbstractC1640110sfm
    public final InterfaceC1640190sfu<EffectMessage> LJFF() {
        return new C1640180sft();
    }

    @Override // X.AbstractC1640110sfm, X.InterfaceC1639660sf3
    /* renamed from: LJIILL, reason: merged with bridge method [inline-methods] */
    public final EffectMessage LIZJ() {
        EffectMessage effectMessage = (EffectMessage) super.LIZJ();
        if (effectMessage != null) {
            effectMessage.LJ(9, C946800adX.LIZIZ());
            return effectMessage;
        }
        return null;
    }

    public C1640100sfl(AssetsService mAssetsManager) {
        Object objLJFF;
        Intrinsics.checkNotNullParameter(mAssetsManager, "mAssetsManager");
        this.i = mAssetsManager;
        this.j = CameraPositionSearchWaitTime.DEFAULT;
        this.k = LivePhotoEditExperiments.DEFAULT;
        this.l = 400;
        this.a = "EffectMsgManager";
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1641720siN.class);
        } else {
            objLJFF = null;
        }
        this.f3528m = (C1641720siN) objLJFF;
    }

    @Override // X.AbstractC1640110sfm
    public final void LJII(Message message) {
        Integer numValueOf;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WARNING: consume timeout ");
        if (message != null) {
            numValueOf = Integer.valueOf(message.arg1);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", force trigger consume next EffectMessage!");
        C1638910sdq.LIZJ(str, StringBuilderCache.release(sb));
        super.LJII(message);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x01d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIILIIL(final com.bytedance.android.livesdk.gift.effect.model.EffectMessage r21) {
        /*
            Method dump skipped, instructions count: 754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1640100sfl.LJIILIIL(com.bytedance.android.livesdk.gift.effect.model.EffectMessage):int");
    }

    public static void LJIIL(EffectMessage effectMessage, String str) {
        HashMap map = new HashMap();
        map.put("gift_id", Long.valueOf(effectMessage.l));
        map.put("msg_id", Long.valueOf(effectMessage.a));
        map.put("asset_id", Long.valueOf(effectMessage.b));
        map.put("log_id", effectMessage.n);
        if (str.length() > 0) {
            map.put("desc", str);
        }
        C21223317um.LIZJ(4, "ttlive_gift", map.toString(), null);
    }

    public final void LJIILJJIL(EffectMessage effectMessage, int i) throws JSONException {
        InterfaceC1639040se3 interfaceC1639040se3 = C1639090se8.LJ.LIZJ;
        Long lValueOf = Long.valueOf(effectMessage.a);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMsgLoadEffectOnce isSuccess:");
        sb.append(i);
        interfaceC1639040se3.LJFF(lValueOf, StringBuilderCache.release(sb));
        C1642800sk7.LIZ.onMsgLoadEffectOnceEvent(effectMessage, this.f.size(), i);
        effectMessage.LJ(8, C946800adX.LIZIZ());
        effectMessage.LJ(14, this.f.size());
        if (effectMessage.g && i == this.j) {
            this.f.putFirst(effectMessage);
            return;
        }
        this.f.put(effectMessage);
        if (i == this.j) {
            return;
        }
        String str = this.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onMsgLoadEffectOnce not success, eId:");
        sb2.append(effectMessage.b);
        sb2.append(" resCode:");
        sb2.append(i);
        C1638910sdq.LIZJ(str, StringBuilderCache.release(sb2));
        Long lValueOf2 = Long.valueOf(effectMessage.a);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("effectLoad failed eid:");
        sb3.append(effectMessage.b);
        sb3.append(" path:");
        sb3.append(effectMessage.d);
        C1640380sgD.LIZ(lValueOf2, StringBuilderCache.release(sb3), "", new C1640400sgF(ErrorNo.RESOURCE_ERROR, "effectLoad failed"));
    }
}
