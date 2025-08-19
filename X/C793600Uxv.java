package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.ShareLoginTransformer;
import io.reactivex.MaybeEmitter;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Uxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793600Uxv extends AbsApiCall<C795340V1t> {
    public final /* synthetic */ C795740V3h c;
    public final /* synthetic */ ShareLoginTransformer d;
    public final /* synthetic */ MaybeEmitter<C795340V1t> e;

    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void onResponse(C795340V1t c795340V1t) throws JSONException {
        C810030VjK c810030VjK;
        C793560Uxr c793560Uxr;
        JSONObject jSONObject;
        int i;
        this.c.LIZIZ();
        C797950VBu c797950VBu = C798360VDj.LIZIZ;
        c797950VBu.LJ();
        String str = null;
        if (c795340V1t != null) {
            c810030VjK = c795340V1t.LIZ;
        } else {
            c810030VjK = null;
        }
        if (c810030VjK == null) {
            ShareLoginTransformer shareLoginTransformer = this.d;
            shareLoginTransformer.getClass();
            C0V2E.LIZJ(1, shareLoginTransformer.LJFF(AbstractC794300Uz3.LIZLLL(c795340V1t)));
            try {
                jSONObject = new JSONObject();
                jSONObject.put("share_login_fail", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.n.tra19.log4.ShareLoginTransformer$subscribe$originCall$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = null;
            }
            MaybeEmitter<C795340V1t> maybeEmitter = this.e;
            ShareLoginTransformer shareLoginTransformer2 = this.d;
            Scene scene = shareLoginTransformer2.LIZLLL;
            Step stepEV = shareLoginTransformer2.LIZJ.EV();
            if (c795340V1t != null) {
                i = c795340V1t.error;
                str = c795340V1t.errorMsg;
            } else {
                i = -1;
            }
            maybeEmitter.onError(new NetworkException(i, str, scene, stepEV, jSONObject, c795340V1t));
            return;
        }
        ShareLoginTransformer shareLoginTransformer3 = this.d;
        shareLoginTransformer3.getClass();
        C0V2E.LIZJ(0, shareLoginTransformer3.LJI(AbstractC794300Uz3.LIZLLL(c795340V1t)));
        ShareLoginTransformer shareLoginTransformer4 = this.d;
        shareLoginTransformer4.getClass();
        c797950VBu.LJI("douyin_group");
        if (c797950VBu.LIZJ && (c793560Uxr = c797950VBu.LJI) != null) {
            c793560Uxr.LJ = 1;
        }
        c797950VBu.LIZ(shareLoginTransformer4.LJI(AbstractC794300Uz3.LIZLLL(c795340V1t)));
        this.e.onSuccess(c795340V1t);
        this.e.onComplete();
    }

    public C793600Uxv(C795740V3h c795740V3h, ShareLoginTransformer shareLoginTransformer, MaybeEmitter<C795340V1t> maybeEmitter) {
        this.c = c795740V3h;
        this.d = shareLoginTransformer;
        this.e = maybeEmitter;
    }
}
