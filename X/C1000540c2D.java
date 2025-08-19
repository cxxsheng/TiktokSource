package X;

import Y.ACListenerS262S0000000_23;
import Y.ACListenerS60S0100000_23;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.opt.NearbyFeedEmptyScene;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c2D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000540c2D extends RelativeLayout {
    public static final /* synthetic */ int d = 0;
    public RelativeLayout a;
    public TextView b;
    public TextView c;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.ui.NearbyEmptyView", "com_ss_android_ugc_aweme_bizmodule_fullfeed_ui_NearbyEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setForceDarkTheme(Boolean bool) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0614db);
        if (bool.booleanValue()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white);
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1xq_res_0x7f0ab57d)).setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            this.c.setText(getContext().getResources().getString(R.string.__res_0x7f116194, C1001400c3b.LIZIZ));
            if (!C1000550c2E.LIZ) {
                C1000550c2E.LIZ = true;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                C1000550c2E.LIZ(eventMapBuilderNewBuilder);
                C1001060c33 c1001060c33LIZIZ = new C1001050c32(null).LIZIZ();
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                c1001060c33LIZIZ.LIZ("fresh_enter_feed_show", mapBuilder);
            }
            new C991900boH(NearbyPageType.TAB_NEARBY).LIZ(NearbyFeedEmptyScene.FULL_DISPLAY);
        }
    }

    public C1000540c2D(Context context) throws Throwable {
        int iDip2Px;
        super(context);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d26cc, this, true);
        this.a = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r5__res_0x7f0a77b2);
        if (!MainPageExperimentServiceImpl.LJI().LJFF()) {
            Context context2 = getContext();
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            Context context3 = getContext();
            c14he.getClass();
            iDip2Px = (int) UIUtils.dip2Px(context2, C14HE.LJIIJ(context3) + 52);
        } else {
            iDip2Px = 0;
        }
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = iDip2Px;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1xq_res_0x7f0ab57d);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2q__res_0x7f0abac2);
        this.c = textView;
        textView.setText(getContext().getResources().getString(R.string.__res_0x7f116194, C1001400c3b.LIZIZ));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS60S0100000_23(this, 11));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS262S0000000_23(0));
    }
}
