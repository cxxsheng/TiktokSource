package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08hW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC2228708hW extends FrameLayout implements InterfaceC2330408xv {
    public final ImageView a;
    public final DuxTextView b;
    public boolean c;

    public final ImageView getIcon() {
        return this.a;
    }

    public final boolean getItemViewNewStyle() {
        return this.c;
    }

    public final DuxTextView getText() {
        return this.b;
    }

    public final void setItemViewNewStyle(boolean z) {
        this.c = z;
    }

    public final void setText(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.b.setText(title);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2228708hW(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d231c, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.v.MPItemView", "com_ss_android_ugc_aweme_longervideo_landscape_view_MPItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(boolean z) {
        if (z) {
            AhaUtil.Companion.getClass();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iLIZ = C829940WaL.LIZ(context, R.color.__res_0x7f060156);
            Drawable drawable = this.a.getDrawable();
            DrawableCompat.setTint(drawable, iLIZ);
            this.a.setImageDrawable(drawable);
            this.b.setTextColor(iLIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("已选中，");
            sb.append((Object) this.b.getText());
            C0HHR.LIZ(this, StringBuilderCache.release(sb));
            return;
        }
        AhaUtil.Companion.getClass();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iLIZ2 = C829940WaL.LIZ(context2, R.color.ConstTextInverse);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int iLIZ3 = C829940WaL.LIZ(context3, R.color.__res_0x7f060095);
        Drawable drawable2 = this.a.getDrawable();
        DrawableCompat.setTint(drawable2, iLIZ2);
        this.a.setImageDrawable(drawable2);
        this.b.setTextColor(iLIZ3);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("未选中，");
        sb2.append((Object) this.b.getText());
        C0HHR.LIZ(this, StringBuilderCache.release(sb2));
    }

    public static void LIZIZ(AbstractC2228708hW abstractC2228708hW, int i, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (!iLargeFontModeServiceLIZ.isLargeFontMode() && !iLargeFontModeServiceLIZ.isElderModeEnable()) {
            if (abstractC2228708hW.c) {
                DuxTextView duxTextView = abstractC2228708hW.b;
                Intrinsics.checkNotNullParameter(duxTextView, "<this>");
                duxTextView.setTextSize(1, 13.0f);
            }
        } else {
            int i2 = C2211508ek.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    float f = 24;
                    LayoutParamsExtKt.LJFF(abstractC2228708hW.a, (int) (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 1.3d));
                    LayoutParamsExtKt.LIZIZ(abstractC2228708hW.a, (int) (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 1.3d));
                }
            } else {
                float f2 = 24;
                LayoutParamsExtKt.LJFF(abstractC2228708hW.a, (int) (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 1.15d));
                LayoutParamsExtKt.LIZIZ(abstractC2228708hW.a, (int) (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 1.15d));
            }
            if (abstractC2228708hW.c) {
                DuxTextView duxTextView2 = abstractC2228708hW.b;
                Intrinsics.checkNotNullParameter(duxTextView2, "<this>");
                duxTextView2.setTextSize(1, 15.0f);
            }
        }
        if (abstractC2228708hW.c) {
            DuxTextView duxTextView3 = abstractC2228708hW.b;
            ViewGroup.LayoutParams layoutParams = duxTextView3.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView3, marginLayoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
        Drawable drawable = ContextCompat.getDrawable(abstractC2228708hW.getContext(), i);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, -1);
            abstractC2228708hW.a.setImageDrawable(drawableMutate);
            abstractC2228708hW.b.setText(title);
        }
    }
}
