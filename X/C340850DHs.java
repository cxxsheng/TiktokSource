package X;

import Y.ACListenerS20S0200000_7;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DHs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340850DHs extends C340860DHt {
    public static final /* synthetic */ int e = 0;
    public final ECDraweeView c;
    public final TextView d;

    @Override // X.C340860DHt
    public final void LIZ(C0DE8 anchorInflowFeedItem) {
        String strLIZLLL;
        C0DKB c0dkbLJFF;
        C0DKA c0dkaLIZJ;
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        super.LIZ(anchorInflowFeedItem);
        TextView textView = this.d;
        C0DKC headerNode = getHeaderNode();
        ECUrlModel eCUrlModelLIZIZ = null;
        if (headerNode != null && (c0dkaLIZJ = headerNode.LIZJ()) != null) {
            strLIZLLL = c0dkaLIZJ.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        textView.setText(strLIZLLL);
        ECDraweeView eCDraweeView = this.c;
        C0DKC headerNode2 = getHeaderNode();
        if (headerNode2 != null && (c0dkbLJFF = headerNode2.LJFF()) != null) {
            eCUrlModelLIZIZ = c0dkbLJFF.LIZIZ();
        }
        ImageHelper.LIZIZ(eCDraweeView, eCUrlModelLIZIZ, null, null, null, null, null);
    }

    @Override // X.C340860DHt, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.f.res8.v.HeaderNodeViewStyle67", "com_bytedance_android_shopping_feed_resourcecard_view_HeaderNodeViewStyle67_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C340850DHs(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d33, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kkk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kkw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kkv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS20S0200000_7(context, this, 19));
    }
}
