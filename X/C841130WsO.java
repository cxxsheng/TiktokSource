package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.SimpleColorFilter;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0WsO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C841130WsO extends AbstractC841160WsR {
    public final AppCompatImageView LJII;
    public final TextView LJIIIIZZ;
    public final View LJIIIZ;
    public final AppCompatImageView LJIIJ;
    public DuxPopover LJIIJJI;
    public String LJIIL;
    public final View LJIILIIL;

    @Override // com.bytedance.dux.panel.header.BasicPanelHeader
    public final View LIZLLL() {
        return this.LJIILIIL;
    }

    public final void LJI() {
        int i;
        C10708040p c10708040p = new C10708040p(this.LIZ);
        c10708040p.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.ConstTextInverse));
        c10708040p.setTextSize(1, 13.0f);
        c10708040p.setTextAlignment(5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c10708040p, new ViewGroup.LayoutParams(-2, -2));
        float f = 12;
        c10708040p.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c10708040p.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 286, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c10708040p.setMaxLines(2);
        c10708040p.setEllipsize(TextUtils.TruncateAt.END);
        if (Intrinsics.areEqual(this.LJIIL, "wenda_page_others")) {
            i = R.string.__res_0x7f113248;
        } else {
            i = R.string.__res_0x7f113247;
        }
        c10708040p.setText(i);
        Activity activityByContext = ActivityUtil.INSTANCE.getActivityByContext(this.LIZ);
        if (activityByContext != null) {
            DuxPopover.Builder builder = new DuxPopover.Builder(activityByContext);
            builder.setUseDefaultView(false);
            builder.setView(c10708040p);
            builder.setNeedArrow(true);
            builder.setXOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            builder.setArrowOffset(0.0f);
            DuxPopover duxPopoverBuild = builder.build();
            this.LJIIJJI = duxPopoverBuild;
            duxPopoverBuild.show(this.LJIIJ, 48, false);
        }
    }

    public final void setOnCloseClickListener(View.OnClickListener onClickListener) {
        ViewExtensionsKt.expandTouchArea(this.LJII, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJII, onClickListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C841130WsO(Context context) {
        super(context, false, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        final View viewInflate = View.inflate(BasicPanelHeader.LIZ(this, context), R.layout.__res_0x7f0d11ff, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LJIILIIL = viewInflate;
        viewInflate.setBackgroundColor(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJII = appCompatImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIIIIZZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.npy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJIIJ = appCompatImageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qfn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (!TextUtils.isEmpty(null)) {
            Intrinsics.checkNotNull(null);
            LJFF(this, null);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView2, new ACListenerS40S0100000_2(this, 2220));
        if (ViewCompat.isAttachedToWindow(viewInflate)) {
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            ViewExtensionsKt.increaseHitAreaForViews(viewInflate, iRoundToInt, iRoundToInt, appCompatImageView2, appCompatImageView);
        } else {
            viewInflate.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0WsP
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view) {
                    viewInflate.removeOnAttachStateChangeListener(this);
                    int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    C841130WsO c841130WsO = this;
                    ViewExtensionsKt.increaseHitAreaForViews(c841130WsO.LJIILIIL, iRoundToInt2, iRoundToInt2, c841130WsO.LJIIJ, c841130WsO.LJII);
                }
            });
        }
        ViewTreeObserver viewTreeObserver = viewInflate.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0WsQ
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    DuxPopover duxPopover = this.a.LJIIJJI;
                    if (duxPopover != null) {
                        duxPopover.LJFF();
                    }
                }
            });
        }
        SimpleColorFilter simpleColorFilter = new SimpleColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZIZ(), R.color.TextReverse));
        Drawable drawable = ContextCompat.getDrawable(LIZIZ(), R.drawable.__res_0x7f0817f8);
        appCompatImageView.setColorFilter(simpleColorFilter);
        appCompatImageView.setBackground(drawable);
    }

    public static void LJFF(C841130WsO c841130WsO, CharSequence charSequence) {
        Boolean bool = Boolean.FALSE;
        c841130WsO.getClass();
        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        c841130WsO.LJIIIIZZ.setText(charSequence);
        c841130WsO.LJIIIIZZ.setCompoundDrawables(null, null, null, null);
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            c841130WsO.LJIIIIZZ.setTypeface(Typeface.defaultFromStyle(1));
        }
    }
}
