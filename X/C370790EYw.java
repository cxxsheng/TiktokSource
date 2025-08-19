package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0EYw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370790EYw {
    public static final C370820EYz LIZ(InterfaceC375120EgV interfaceC375120EgV) {
        if ((interfaceC375120EgV instanceof C370810EYy) && ((C370810EYy) interfaceC375120EgV).LIZ == 1) {
            return new C370820EYz(-2, new InterfaceC379540End() { // from class: X.0FOU
                public ImageView LIZ;
                public final Drawable LIZIZ = ResourcesCompat.getDrawable(UGFileUtilsKt.getContext().getResources(), R.drawable.__res_0x7f0844ec, null);

                @Override // X.InterfaceC379540End
                public final String LIZ() {
                    return "";
                }

                @Override // X.InterfaceC379540End
                public final void LIZJ(boolean z) {
                    int i;
                    Drawable drawable = this.LIZIZ;
                    if (drawable == null) {
                        return;
                    }
                    DrawableCompat.wrap(drawable);
                    drawable.setTintMode(PorterDuff.Mode.SRC_IN);
                    Context topActivity = ActivityStack.getTopActivity();
                    if (topActivity == null) {
                        topActivity = UGFileUtilsKt.getContext();
                    }
                    Resources resources = topActivity.getResources();
                    if (z) {
                        i = R.color.TextPrimary;
                    } else {
                        i = R.color.__res_0x7f060198;
                    }
                    DrawableCompat.setTintList(drawable, ResourcesCompat.getColorStateList(resources, i, null));
                    ImageView imageView = this.LIZ;
                    if (imageView != null) {
                        imageView.setImageDrawable(drawable);
                    }
                }

                @Override // X.InterfaceC379540End
                public final View LIZIZ(Context context, ViewGroup.LayoutParams lp) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(lp, "lp");
                    if (this.LIZ == null) {
                        ImageView imageView = new ImageView(context);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, lp);
                        imageView.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        imageView.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        Drawable drawable = this.LIZIZ;
                        if (drawable != null) {
                            imageView.setImageDrawable(drawable);
                        }
                        this.LIZ = imageView;
                    }
                    ImageView imageView2 = this.LIZ;
                    Intrinsics.checkNotNull(imageView2);
                    return imageView2;
                }
            });
        }
        if (interfaceC375120EgV instanceof C370800EYx) {
            final C370800EYx c370800EYx = (C370800EYx) interfaceC375120EgV;
            Intrinsics.checkNotNullParameter(c370800EYx, "<this>");
            return new C370820EYz(c370800EYx.LIZ, new InterfaceC379540End() { // from class: X.0FOT
                public TextView LIZ;
                public final /* synthetic */ String LIZJ = "#";

                @Override // X.InterfaceC379540End
                public final String LIZ() {
                    CharSequence text;
                    String string;
                    TextView textView = this.LIZ;
                    if (textView == null || (text = textView.getText()) == null || (string = text.toString()) == null) {
                        return "";
                    }
                    return string;
                }

                @Override // X.InterfaceC379540End
                public final void LIZJ(boolean z) {
                    int i;
                    Context topActivity = ActivityStack.getTopActivity();
                    if (topActivity == null) {
                        topActivity = UGFileUtilsKt.getContext();
                    }
                    TextView textView = this.LIZ;
                    if (textView != null) {
                        Resources resources = topActivity.getResources();
                        if (z) {
                            i = R.color.TextPrimary;
                        } else {
                            i = R.color.__res_0x7f060198;
                        }
                        textView.setTextColor(ResourcesCompat.getColor(resources, i, null));
                    }
                }

                @Override // X.InterfaceC379540End
                public final View LIZIZ(Context context, ViewGroup.LayoutParams lp) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(lp, "lp");
                    if (this.LIZ == null) {
                        TextView textView = new TextView(context);
                        C370800EYx c370800EYx2 = c370800EYx;
                        String strValueOf = this.LIZJ;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, lp);
                        textView.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        textView.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        textView.setTextSize(1, 11.0f);
                        textView.setTypeface(Typeface.MONOSPACE);
                        Context topActivity = ActivityStack.getTopActivity();
                        if (topActivity == null) {
                            topActivity = UGFileUtilsKt.getContext();
                        }
                        textView.setTextColor(ResourcesCompat.getColor(topActivity.getResources(), R.color.__res_0x7f060198, null));
                        int i = c370800EYx2.LIZ;
                        if (i != -1) {
                            strValueOf = String.valueOf((char) (i + 65));
                        }
                        textView.setText(strValueOf);
                        textView.setGravity(17);
                        this.LIZ = textView;
                    }
                    TextView textView2 = this.LIZ;
                    Intrinsics.checkNotNull(textView2);
                    return textView2;
                }
            });
        }
        return C370780EYv.LIZ;
    }
}
