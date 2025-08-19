package X;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08zN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2339408zN {
    public final Context LIZ;
    public final ArrayList<C2339508zO> LIZIZ;

    public final C08KB LIZ() {
        C08KB c08kb = new C08KB(this.LIZ);
        c08kb.a = this.LIZIZ;
        c08kb.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c08kb, new LinearLayout.LayoutParams(-2, -2));
        Iterator<C2339508zO> it = c08kb.a.iterator();
        int i = 0;
        while (it.hasNext()) {
            C2339508zO next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final C2339508zO c2339508zO = next;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c08kb.getContext()), R.layout.__res_0x7f0d2b51, c08kb, false);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zpm);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i4x);
            final DuxSwitch duxSwitch = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ubr);
            final DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2y8_res_0x7f0abc03);
            final DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1st_res_0x7f0ab4b6);
            if (i == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vag).setVisibility(4);
            }
            CharSequence charSequence = c2339508zO.LIZ;
            if (charSequence != null) {
                duxTextView.setText(charSequence);
            }
            Typeface typeface = c2339508zO.LIZIZ;
            if (typeface != null) {
                duxTextView.setTypeface(typeface);
            }
            CharSequence charSequence2 = c2339508zO.LJ;
            if (charSequence2 != null) {
                duxTextView2.setText(charSequence2);
            } else {
                Intrinsics.checkNotNull(duxTextView2);
                ViewExtensionsKt.makeGone(duxTextView2);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                LayoutParamExtensionsKt.setLayoutMarginBottom(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            Typeface typeface2 = c2339508zO.LJFF;
            if (typeface2 != null) {
                duxTextView2.setTypeface(typeface2);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ALambdaS888S0100000_4(duxSwitch, 655));
            duxSwitch.setChecked(c2339508zO.LIZJ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(duxSwitch, new CompoundButton.OnCheckedChangeListener() { // from class: X.08zP
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    Function1<? super Boolean, Unit> function1 = c2339508zO.LIZLLL;
                    if (function1 != null) {
                        function1.invoke(Boolean.valueOf(z));
                    }
                }
            });
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            Intrinsics.checkNotNull(duxTextView);
            Intrinsics.checkNotNull(duxSwitch);
            Intrinsics.checkNotNull(duxTextView2);
            ViewCompat.setAccessibilityDelegate(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new AccessibilityDelegateCompat() { // from class: X.05A8
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    String str;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((Object) duxTextView.getText());
                    sb.append(",切换按钮,");
                    if (duxSwitch.isChecked()) {
                        str = "打开";
                    } else {
                        str = "关闭";
                    }
                    sb.append(str);
                    sb.append(",轻点两下来切换设置");
                    info.setContentDescription(StringBuilderCache.release(sb));
                }

                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final boolean performAccessibilityAction(View host, int i3, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    if (i3 == 16) {
                        duxSwitch.performClick();
                        return true;
                    }
                    return super.performAccessibilityAction(host, i3, bundle);
                }
            });
            ViewCompat.setAccessibilityDelegate(duxTextView2, new AccessibilityDelegateCompat() { // from class: X.05AR
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    CharSequence text = duxTextView2.getText();
                    if (text == null) {
                        text = "";
                    }
                    info.setContentDescription(text);
                }
            });
            c08kb.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            i = i2;
        }
        return c08kb;
    }

    public C2339408zN(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new ArrayList<>();
    }
}
