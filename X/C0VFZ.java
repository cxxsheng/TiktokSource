package X;

import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;

/* renamed from: X.0VFZ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VFZ extends AbsApiCall<BaseApiResponse> {
    public final /* synthetic */ AbsApiCall c;

    public C0VFZ(C0VSW c0vsw) {
        this.c = c0vsw;
    }

    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
    public final void onResponse(final BaseApiResponse baseApiResponse) {
        if (!baseApiResponse.success) {
            AbsApiCall absApiCall = this.c;
            if (absApiCall != null) {
                absApiCall.onResponse(baseApiResponse);
                return;
            }
            return;
        }
        C0VP0.LIZ().LJIILL(LiveAudienceAvatarConfig.DEFAULT, new C0VGQ() { // from class: X.0VFd
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse2) {
                AbsApiCall absApiCall2 = this.d.c;
                if (absApiCall2 != null) {
                    absApiCall2.onResponse(baseApiResponse2);
                }
            }

            @Override // X.AbstractC795540V2n
            public final void LIZLLL(BaseApiResponse baseApiResponse2, int i) {
                AbsApiCall absApiCall2 = this.d.c;
                if (absApiCall2 != null) {
                    absApiCall2.onResponse(baseApiResponse);
                }
            }
        });
    }
}
