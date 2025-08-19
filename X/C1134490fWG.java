package X;

import android.animation.AnimatorSet;
import android.graphics.Paint;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.pendant_base.view.gift.NewGiftPendant;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0fWG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134490fWG implements InterfaceC1130010fP2 {
    public final NewGiftPendant a;
    public final String b;
    public AppCompatTextView c;
    public AppCompatTextView d;
    public View e;
    public View f;
    public ImageView g;
    public int h;
    public AnimatorSet i;
    public AnimatorSet j;

    @Override // X.InterfaceC1130010fP2
    public final void release() {
    }

    public final boolean LIZIZ() {
        View view = this.e;
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1130010fP2
    public final void hide() {
        View view = this.e;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1130010fP2
    public final void show() {
        View view = this.e;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public final void LIZJ() {
        CharSequence text;
        float fMeasureText;
        String string;
        String string2;
        float textSize;
        AppCompatTextView appCompatTextView = this.c;
        CharSequence text2 = null;
        if (appCompatTextView != null) {
            text = appCompatTextView.getText();
        } else {
            text = null;
        }
        AppCompatTextView appCompatTextView2 = this.d;
        if (appCompatTextView2 != null) {
            text2 = appCompatTextView2.getText();
        }
        float fMeasureText2 = 0.0f;
        if (text != null && (string2 = text.toString()) != null) {
            AppCompatTextView appCompatTextView3 = this.c;
            if (appCompatTextView3 != null) {
                textSize = appCompatTextView3.getTextSize();
            } else {
                textSize = 0.0f;
            }
            Paint paint = new Paint();
            paint.setTextSize(textSize);
            fMeasureText = paint.measureText(string2);
        } else {
            fMeasureText = 0.0f;
        }
        if (text2 != null && (string = text2.toString()) != null) {
            AppCompatTextView appCompatTextView4 = this.d;
            if (appCompatTextView4 != null) {
                fMeasureText2 = appCompatTextView4.getTextSize();
            }
            Paint paint2 = new Paint();
            paint2.setTextSize(fMeasureText2);
            fMeasureText2 = paint2.measureText(string);
        }
        this.h = Math.max(((int) Math.max(fMeasureText, fMeasureText2)) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 122, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public C1134490fWG(NewGiftPendant pendantView) {
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        this.a = pendantView;
        this.b = "ShoppingCoinAnimExtendBlock";
    }

    public final int LIZ(String str) throws NumberFormatException {
        int length = 0;
        try {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, '.', 0, false, 6, (Object) null);
            if (iIndexOf$default > 0) {
                float f = Float.parseFloat(str);
                String strSubstring = str.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                if (f - Float.parseFloat(strSubstring) > 0.0f) {
                    length = (str.length() - iIndexOf$default) - 1;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.gi.sho27", "gdec6pla12", "java/lang/Exception", ProfileManager.VERSION);
            String str2 = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDecimalPlaces: Exception ");
            sb.append(e);
            ALog.i(str2, StringBuilderCache.release(sb));
        }
        ALog.i(this.b, "getDecimalPlaces: numberStr " + str + ", decimalPlaces " + length);
        return length;
    }

    @Override // X.InterfaceC1130010fP2
    public final void LJJIJL(InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        this.e = this.a.a(R.id.k21);
        this.f = this.a.a(R.id.do1);
        this.g = (ImageView) this.a.a(R.id.myh);
        this.c = (AppCompatTextView) this.a.a(R.id.title);
        this.d = (AppCompatTextView) this.a.a(R.id.uwp);
    }
}
