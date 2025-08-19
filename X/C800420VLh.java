package X;

import Y.ACallableS219S0000000_19;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import org.json.JSONObject;

/* renamed from: X.0VLh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800420VLh {
    public static Task<String> LIZIZ() {
        if (C212300l4.LIZ) {
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            BDAccountDelegate.createBDAccountApi(AppContextManager.INSTANCE.getApplicationContext()).LJIILL(LiveAudienceAvatarConfig.DEFAULT, new C0VGQ() { // from class: X.0VLi
                @Override // X.AbstractC795540V2n
                public final void LJFF(BaseApiResponse baseApiResponse) {
                    JSONObject jSONObject;
                    if (baseApiResponse != null && (jSONObject = baseApiResponse.result) != null) {
                        taskCompletionSource.trySetResult(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    } else {
                        taskCompletionSource.trySetResult("");
                    }
                }

                @Override // X.AbstractC795540V2n
                public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
                    JSONObject jSONObject;
                    if (baseApiResponse != null && (jSONObject = baseApiResponse.result) != null) {
                        taskCompletionSource.trySetResult(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    } else {
                        taskCompletionSource.trySetResult("");
                    }
                }
            });
            return taskCompletionSource.getTask();
        }
        return Task.callInBackground(new ACallableS219S0000000_19(0));
    }

    public static String LIZ(User user) {
        if (user != null && user.getAvatarThumb() != null && !C619602Nb.LIZ(user.getAvatarThumb().getUrlList())) {
            return user.getAvatarThumb().getUrlList().get(0);
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x012a A[PHI: r6 r7 r8
      0x012a: PHI (r6v5 int) = (r6v2 int), (r6v2 int), (r6v6 int) binds: [B:19:0x00b7, B:26:0x00e6, B:31:0x0128] A[DONT_GENERATE, DONT_INLINE]
      0x012a: PHI (r7v7 java.lang.String) = (r7v4 java.lang.String), (r7v4 java.lang.String), (r7v8 java.lang.String) binds: [B:19:0x00b7, B:26:0x00e6, B:31:0x0128] A[DONT_GENERATE, DONT_INLINE]
      0x012a: PHI (r8v4 com.ss.android.ugc.aweme.profile.model.User) = 
      (r8v3 com.ss.android.ugc.aweme.profile.model.User)
      (r8v3 com.ss.android.ugc.aweme.profile.model.User)
      (r8v5 com.ss.android.ugc.aweme.profile.model.User)
     binds: [B:19:0x00b7, B:26:0x00e6, B:31:0x0128] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.profile.model.User LIZJ(X.C810080VjP r14, android.os.Bundle r15) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C800420VLh.LIZJ(X.0VjP, android.os.Bundle):com.ss.android.ugc.aweme.profile.model.User");
    }
}
