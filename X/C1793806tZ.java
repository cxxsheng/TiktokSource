package X;

import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsDialogListener;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.06tZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1793806tZ implements ILiveRecommendToFriendsDialogListener {
    public final /* synthetic */ C1794806tj LIZ;

    @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsDialogListener
    public final void onDismiss() {
        C07F3.LIZLLL().LJFF();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsDialogListener
    public final void onShow() {
        C07F3.LIZLLL().LIZ();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsDialogListener
    public final void onConfirm() {
        final C1794806tj c1794806tj = this.LIZ;
        C1794006tb.LJFF(c1794806tj.LIZIZ, new ILiveRecommendToFriendsCallback() { // from class: X.06ta
            @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback
            public final void onFailed() {
                ToastUtil.centerToast(R.string.__res_0x7f11b170);
            }

            @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback
            public final void onSuccess(long j) {
                long j2 = c1794806tj.LIZIZ;
                ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ = C1794006tb.LIZIZ();
                if (iLiveRecommendToFriendsServiceLIZIZ != null) {
                    iLiveRecommendToFriendsServiceLIZIZ.setRoomRecommended(j2);
                }
                ToastUtil.centerToast(R.string.__res_0x7f11b171);
                long j3 = c1794806tj.LIZIZ;
                ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ2 = C1794006tb.LIZIZ();
                if (iLiveRecommendToFriendsServiceLIZIZ2 != null) {
                    iLiveRecommendToFriendsServiceLIZIZ2.postRecommendEvent(j3, true);
                }
            }
        });
    }

    public C1793806tZ(C1794806tj c1794806tj) {
        this.LIZ = c1794806tj;
    }
}
