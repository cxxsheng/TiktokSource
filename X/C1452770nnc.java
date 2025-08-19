package X;

import Y.ACListenerS43S0100000_6;
import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.widget.PreviewSelectTitleWidget;
import com.bytedance.android.livesdk.widget.TextCorrectionEditText;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0nnc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452770nnc extends PreviewSelectTitleWidget {
    public TextCorrectionEditText v;
    public float w;
    public final String x = "添加标题...";

    @Override // com.bytedance.android.live.broadcast.widget.PreviewSelectTitleWidget
    public final void Bh(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
    }

    @Override // com.bytedance.android.live.broadcast.widget.PreviewSelectTitleWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38ab;
    }

    @Override // com.bytedance.android.live.broadcast.widget.PreviewSelectTitleWidget, com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.widget.PreviewSelectTitleWidget
    public final String wh() {
        return "添加标题...";
    }

    @Override // com.bytedance.android.live.broadcast.widget.PreviewSelectTitleWidget
    public final void zh(LiveMode liveMode) {
    }

    @Override // com.bytedance.android.live.broadcast.widget.PreviewSelectTitleWidget
    public final void xh(RoomCreateInfo roomCreateInfo) {
        C261070A4w c261070A4w;
        View view = this.contentView;
        if (view != null) {
            if (roomCreateInfo == null || ((c261070A4w = roomCreateInfo.V) != null && c261070A4w.a)) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1b9_res_0x7f0ab219)).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d0a));
            } else {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1b9_res_0x7f0ab219)).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d0b));
            }
        }
    }

    @Override // com.bytedance.android.live.broadcast.widget.PreviewSelectTitleWidget, com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        float translationY;
        WindowManager windowManager;
        super.onLoad(objArr);
        this.v = (TextCorrectionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1b9_res_0x7f0ab219);
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            translationY = viewGroup.getTranslationY();
        } else {
            translationY = 0.0f;
        }
        this.w = translationY;
        TextCorrectionEditText textCorrectionEditText = this.v;
        if (textCorrectionEditText != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textCorrectionEditText, new ACListenerS43S0100000_6(this, 86));
        }
        Activity activityLIZ = C1295704vQ.LIZ(this.context);
        if (activityLIZ != null && (activityLIZ instanceof FragmentActivity)) {
            final ViewTreeObserverOnGlobalLayoutListenerC568900MCv viewTreeObserverOnGlobalLayoutListenerC568900MCv = new ViewTreeObserverOnGlobalLayoutListenerC568900MCv((FragmentActivity) activityLIZ);
            FragmentActivity context = viewTreeObserverOnGlobalLayoutListenerC568900MCv.a;
            Intrinsics.checkNotNullParameter(context, "context");
            if (context instanceof Activity) {
                windowManager = context.getWindowManager();
            } else {
                Object systemService = context.getSystemService("window");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                windowManager = (WindowManager) systemService;
            }
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            int i = 0;
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.Display");
                Intrinsics.checkNotNullExpressionValue(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "forName(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getRealMetrics", DisplayMetrics.class), defaultDisplay, new Object[]{displayMetrics});
                i = displayMetrics.heightPixels;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.uti.ScreenUtils$Companion", "gfuscrhe", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            viewTreeObserverOnGlobalLayoutListenerC568900MCv.d = i;
            viewTreeObserverOnGlobalLayoutListenerC568900MCv.e = true;
            if (!viewTreeObserverOnGlobalLayoutListenerC568900MCv.isShowing()) {
                final View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(viewTreeObserverOnGlobalLayoutListenerC568900MCv.a.getWindow());
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.0MCw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!viewTreeObserverOnGlobalLayoutListenerC568900MCv.a.isFinishing()) {
                            ViewTreeObserverOnGlobalLayoutListenerC568900MCv viewTreeObserverOnGlobalLayoutListenerC568900MCv2 = viewTreeObserverOnGlobalLayoutListenerC568900MCv;
                            viewTreeObserverOnGlobalLayoutListenerC568900MCv2.e = true;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(viewTreeObserverOnGlobalLayoutListenerC568900MCv2, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 0, 0, 0);
                        }
                    }
                });
            }
            viewTreeObserverOnGlobalLayoutListenerC568900MCv.c = new InterfaceC568920MCx() { // from class: X.0nnd
                @Override // X.InterfaceC568920MCx
                public final void onSoftInputHeightChanged(int i2) {
                    if (i2 == 0) {
                        C1452770nnc c1452770nnc = this.LIZ;
                        TextCorrectionEditText textCorrectionEditText2 = c1452770nnc.v;
                        if (textCorrectionEditText2 != null) {
                            textCorrectionEditText2.setHint(c1452770nnc.x);
                        }
                        TextCorrectionEditText textCorrectionEditText3 = this.LIZ.v;
                        if (textCorrectionEditText3 != null) {
                            textCorrectionEditText3.clearFocus();
                        }
                        C1452770nnc c1452770nnc2 = this.LIZ;
                        ViewGroup viewGroup2 = c1452770nnc2.containerView;
                        if (viewGroup2 != null) {
                            viewGroup2.setTranslationY(c1452770nnc2.w);
                            return;
                        }
                        return;
                    }
                    C1452770nnc c1452770nnc3 = this.LIZ;
                    ViewGroup viewGroup3 = c1452770nnc3.containerView;
                    if (viewGroup3 == null) {
                        return;
                    }
                    viewGroup3.setTranslationY(c1452770nnc3.w - C1539540q3Z.LIZ(50.0f));
                }
            };
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1b9_res_0x7f0ab219)).setTextSize(24.0f);
    }
}
