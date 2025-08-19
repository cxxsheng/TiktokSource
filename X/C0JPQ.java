package X;

import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.anniex.lynxViewComponent.LynxViewComponent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapphost.util.JsonBuilder;
import com.tt.option.ext.WebEventCallback;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JPQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JPQ extends C0JPS {
    @Override // X.C0JPS, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ann1.lyn32.dig12", "com_bytedance_bdp_app_miniapp_anniex_lynxViewComponent_DiggingLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(C0JPR lynxViewModel, C490090J3s lynxView) {
        Intrinsics.checkNotNullParameter(lynxViewModel, "lynxViewModel");
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        addView(lynxView.LJII, new FrameLayout.LayoutParams(-1, -1));
        getContainer().addView(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.tt.miniapp.view.webcore.AbsoluteLayout.LayoutParams");
        AbsoluteLayout.LayoutParams layoutParams2 = (AbsoluteLayout.LayoutParams) layoutParams;
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doAddView : ");
            sb.append(lynxViewModel);
            BdpLogger.i("DiggingLynxView", StringBuilderCache.release(sb));
        }
        if (lynxViewModel.LJ) {
            ((ViewGroup.LayoutParams) layoutParams2).width = lynxViewModel.LJII;
            ((ViewGroup.LayoutParams) layoutParams2).height = lynxViewModel.LJIIIIZZ;
            int webScrollX = lynxViewModel.LJFF;
            int webScrollY = lynxViewModel.LJI;
            if (!lynxViewModel.LJIILIIL && !lynxViewModel.LJIIJJI) {
                webScrollX -= getContainer().getWebScrollX();
                webScrollY -= getContainer().getWebScrollY();
            }
            layoutParams2.x = webScrollX;
            layoutParams2.y = webScrollY;
        }
        if (lynxViewModel.LJIIJ) {
            layoutParams2.zIndex = lynxViewModel.LJIIIZ;
        }
        if (lynxViewModel.LJIIL) {
            layoutParams2.isFixed = lynxViewModel.LJIIJJI;
        }
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0JPQ(AbsoluteLayout container, LynxViewComponent component, MiniAppContext appContext) {
        super(container, component, appContext);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public static void LIZ(WebEventCallback webEventCallback, int i, int i2, String str, int i3, String str2) {
        String string;
        JSONObject jSONObjectBuildErrorMsg;
        BdpLogger.e("DiggingLynxView", BgAudioManagerClient.API_CALLBACK_ERRMSG, str, "errCode", Integer.valueOf(i), "errNo", Integer.valueOf(i2));
        if (webEventCallback == null) {
            return;
        }
        try {
            jSONObjectBuildErrorMsg = webEventCallback.buildErrorMsg("fail");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ann1.lyn32.dig12", "cal1fai1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("DiggingLynxView", e.getMessage());
        }
        if (jSONObjectBuildErrorMsg != null && jSONObjectBuildErrorMsg.has(BgAudioManagerClient.API_CALLBACK_ERRMSG)) {
            string = jSONObjectBuildErrorMsg.get(BgAudioManagerClient.API_CALLBACK_ERRMSG).toString();
        } else {
            string = "";
        }
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("errCode", Integer.valueOf(i));
        jsonBuilder.put("errNo", Integer.valueOf(i2));
        jsonBuilder.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, string + ' ' + str);
        jsonBuilder.put("errorCode", Integer.valueOf(i3));
        jsonBuilder.put("errorType", str2);
        webEventCallback.invokeHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build()));
    }
}
