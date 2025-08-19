package X;

import Y.ACListenerS54S0200000_42;
import Y.ACListenerS79S0100000_42;
import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveRoomCouponListFragment;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.ui.ec.widget.guide.ECButtonCoverLayer;
import com.bytedance.android.ui.ec.widget.guide.ECFunctionGuideView;
import com.bytedance.android.ui.ec.widget.guide.ECGuideBubbleView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.15ZH, reason: invalid class name */
/* loaded from: classes38.dex */
public class C15ZH implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ LiveRoomCouponListFragment b;

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.b.getContext();
        if (context != null) {
            LiveRoomCouponListFragment liveRoomCouponListFragment = this.b;
            Rect rectComputeDistanceToRootView = liveRoomCouponListFragment.computeDistanceToRootView(liveRoomCouponListFragment.mCouponDescImageView);
            int i = (rectComputeDistanceToRootView.left + rectComputeDistanceToRootView.right) / 2;
            int i2 = rectComputeDistanceToRootView.bottom;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.b.mECFunctionGuideView);
            this.b.mECFunctionGuideView.setVisibility(0);
            ECGuideBubbleView eCGuideBubbleView = new ECGuideBubbleView(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(eCGuideBubbleView, new ACListenerS54S0200000_42(context, this, 0));
            eCGuideBubbleView.setSingleData(i, i2, this.a, "coupon_detail");
            ECButtonCoverLayer eCButtonCoverLayer = new ECButtonCoverLayer(context);
            eCButtonCoverLayer.setData(rectComputeDistanceToRootView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(eCButtonCoverLayer, new ACListenerS79S0100000_42(this, 5));
            ECFunctionGuideView eCFunctionGuideView = this.b.mECFunctionGuideView;
            eCFunctionGuideView.addFunctionLayer(eCGuideBubbleView);
            eCFunctionGuideView.addFunctionLayer(eCButtonCoverLayer);
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            C0ISU c0isu = new C0ISU(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this.b.getViewModel());
            QmiHandler.setName2(c0isu, "LiveRoomCouponListFragment$17_run");
            c0isu.sendMessageDelayed(messageObtain, 5000L);
            LiveRoomCouponListFragment liveRoomCouponListFragment2 = this.b;
            final String str = liveRoomCouponListFragment2.mRoomId;
            final String str2 = liveRoomCouponListFragment2.mAnchorId;
            new ECEventV3(str, str2) { // from class: X.15ZG
                {
                    super("livesdk_show_guide_bubble");
                    LIZLLL("room_id", str);
                    LIZLLL("anchor_id", str2);
                    LIZLLL("page_name", "within_live");
                    LIZLLL("bubble_type", "coupon_detail");
                }
            }.LJII();
        }
    }

    public C15ZH(LiveRoomCouponListFragment liveRoomCouponListFragment, String str) {
        this.b = liveRoomCouponListFragment;
        this.a = str;
    }
}
