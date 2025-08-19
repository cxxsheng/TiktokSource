package X;

import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0hzw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229770hzw {
    public static void LIZ(DuxTabLayout duxTabLayout, final boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(duxTabLayout, "<this>");
        if (!z2) {
            duxTabLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxTabLayout.getContext().getResources(), R.color.BGPrimary));
        }
        if (duxTabLayout.getParent() != null) {
            ViewParent parent = duxTabLayout.getParent();
            if (parent instanceof LinearLayout) {
                new LinearLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else if (parent instanceof RelativeLayout) {
                new RelativeLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else if (parent instanceof ConstraintLayout) {
                new ConstraintLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else {
                new ViewGroup.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTabLayout, new ViewGroup.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        }
        duxTabLayout.setCustomTabViewResId(R.layout.__res_0x7f0d09ae);
        duxTabLayout.setTabMode(0);
        duxTabLayout.setTabPaddingStart(0);
        duxTabLayout.setTabPaddingEnd(0);
        duxTabLayout.setTabMargin(4);
        duxTabLayout.setScrollableTabMinWidth(0);
        duxTabLayout.LIZIZ(new C1CUO() { // from class: X.0hzx
            public final boolean LIZ = TiktokSkinHelper.isNightMode();

            @Override // X.C1CUO
            public final void LIZIZ(DuxTabLayout.Tab tab) {
            }

            @Override // X.C1CUO
            public final void LIZ(DuxTabLayout.Tab tab) {
                View customView;
                TextView textView;
                C1CUJ view = tab.getView();
                if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, android.R.id.text1)) != null) {
                    textView.setTypeface(Typeface.defaultFromStyle(0));
                }
                if (!z && (customView = tab.getCustomView()) != null) {
                    if (this.LIZ) {
                        customView.setBackgroundResource(R.drawable.__res_0x7f080ce3);
                    } else {
                        customView.setBackgroundResource(R.drawable.__res_0x7f080ce4);
                    }
                }
            }

            @Override // X.C1CUO
            public final void LIZJ(final DuxTabLayout.Tab tab) {
                View customView;
                C1CUJ view;
                TextView textView;
                if (tab != null && (view = tab.getView()) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, android.R.id.text1)) != null) {
                    textView.setTypeface(Typeface.defaultFromStyle(1));
                }
                if (z) {
                    if (tab != null) {
                        View customView2 = tab.getCustomView();
                        if (customView2 != null) {
                            customView2.setBackground(null);
                        }
                        C1CUJ view2 = tab.getView();
                        if (view2 != null) {
                            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0hzy
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1CUJ view3 = tab.getView();
                                    if (view3 != null) {
                                        ViewExtensionFunctionsKt.setMargin(view3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (tab != null && (customView = tab.getCustomView()) != null) {
                    if (this.LIZ) {
                        customView.setBackgroundResource(R.drawable.__res_0x7f080ce3);
                    } else {
                        customView.setBackgroundResource(R.drawable.__res_0x7f080ce4);
                    }
                }
            }
        });
    }
}
