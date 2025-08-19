package X;

import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.transformer.OneKeyForceBindTransformer;
import io.reactivex.MaybeEmitter;
import java.util.HashMap;

/* renamed from: X.0Uzl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794740Uzl extends AbstractC794750Uzm {
    public final /* synthetic */ OneKeyForceBindTransformer LJI;
    public final /* synthetic */ MaybeEmitter<C0V19<C794220Uyv>> LJII;

    public final void LIZLLL(C0V19<C794220Uyv> c0v19) {
        if (c0v19 != null) {
            OneKeyForceBindTransformer oneKeyForceBindTransformer = this.LJI;
            HashMap<String, String> map = new HashMap<>();
            map.put("status", "success");
            oneKeyForceBindTransformer.LIZIZ(map);
            this.LJII.onSuccess(c0v19);
        } else {
            this.LJII.onError(new NetworkException(-1, "no data", Scene.LOGIN, Step.ONE_KEY_FORCE_BIND, null, c0v19));
        }
        this.LJII.onComplete();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:3|(12:14|(1:16)|13|39|17|(1:19)|20|24|(3:26|(1:28)|29)(1:38)|30|(1:34)|35)(1:9)|10|(1:12)|13|39|17|(0)|20|24|(0)(0)|30|(2:32|34)|35) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.ac.bu.n.tra19.OneKeyForceBindTransformer$subscribe$adapter$1", "onBindError", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4, "aweme-account-throwable");
        r5 = -1;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C0V1C r12) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C794740Uzl.LIZJ(X.0V1C):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C794740Uzl(OneKeyForceBindTransformer oneKeyForceBindTransformer, MaybeEmitter maybeEmitter, String str) {
        super(str);
        this.LJI = oneKeyForceBindTransformer;
        this.LJII = maybeEmitter;
    }
}
