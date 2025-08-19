package X;

import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.06UH, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06UH extends FrameLayout {
    public final TextView a;
    public final ImageView b;
    public C06UG c;
    public final View d;

    public final View getIndicatorBar() {
        return this.d;
    }

    public final void setSearchBackListener(C06UG c06ug) {
        this.c = c06ug;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C06UH(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout.inflate(context, R.layout.__res_0x7f0d27d9, this);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ta3);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ta2);
        this.b = imageView;
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tam);
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS41S0100000_3(this, 406));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.pa.w.PhotoSearchTitleView", "com_ss_android_ugc_aweme_search_vision_result_panel_widget_PhotoSearchTitleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(PhotoEnterModel photoEnterModel) {
        String strOptString;
        String clientParams;
        String clientParams2;
        if (photoEnterModel != null && (clientParams2 = photoEnterModel.getClientParams()) != null) {
            try {
                int iOptInt = new JSONObject(clientParams2).optInt("product_detail_auto_show_style");
                if (iOptInt == 1) {
                    ImageView imageView = this.b;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    View view = this.d;
                    if (view != null) {
                        view.setVisibility(4);
                    }
                } else if (iOptInt == 2) {
                    View view2 = this.d;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    ImageView imageView2 = this.b;
                    if (imageView2 != null) {
                        imageView2.setVisibility(4);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.uti.Utils", "getProductCannotBuyAutoTitleStyle", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        TextView textView = this.a;
        if (textView != null) {
            if (photoEnterModel != null && (clientParams = photoEnterModel.getClientParams()) != null) {
                try {
                    strOptString = new JSONObject(clientParams).optString("product_detail_auto_show_title");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.vis.uti.Utils", "getProductCannotBuyAutoTitle", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                strOptString = "";
            }
            textView.setText(strOptString);
        }
    }
}
