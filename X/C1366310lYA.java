package X;

import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.menu.PopoverMenuLinearLayout;
import com.bytedance.dux.radio.DuxRadio;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0lYA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366310lYA {
    public final Context LIZ;
    public final ArrayList<C1366320lYB> LIZIZ;
    public Boolean LIZJ;

    public final C1366290lY8 LIZIZ() {
        C1366290lY8 c1366290lY8 = new C1366290lY8(this.LIZ);
        c1366290lY8.j = this.LIZIZ;
        c1366290lY8.setPressedWithArrow(false);
        c1366290lY8.setAdaptLargeFont(this.LIZJ);
        c1366290lY8.setLimitLargeFontScale(false);
        c1366290lY8.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1366290lY8, new LinearLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        Iterator<C1366320lYB> it = c1366290lY8.j.iterator();
        final int i = 0;
        while (it.hasNext()) {
            C1366320lYB next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final C1366320lYB c1366320lYB = next;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1366290lY8.getContext()), R.layout.__res_0x7f0d0c0c, c1366290lY8, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.dux.popover.menu.PopoverMenuLinearLayout");
            PopoverMenuLinearLayout popoverMenuLinearLayout = (PopoverMenuLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.jqf);
            DuxRadio duxRadio = (DuxRadio) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.ubq);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id._2y8_res_0x7f0abc03);
            List<ViewGroup> list = c1366290lY8.l;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            ((ArrayList) list).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(popoverMenuLinearLayout, new ACListenerS7S0101000_2(i, c1366290lY8, 10));
            if (i == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.vag).setVisibility(4);
            }
            if (c1366290lY8.j.size() == 1) {
                popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.ONLY_ONE);
            } else if (i == 0) {
                popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.FIRST);
            } else if (i == c1366290lY8.j.size() - 1) {
                popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.LAST);
            }
            c1366290lY8.LIZJ(popoverMenuLinearLayout);
            CharSequence charSequence = c1366320lYB.LIZ;
            if (charSequence != null) {
                textView.setText(charSequence);
            }
            Typeface typeface = c1366320lYB.LIZLLL;
            if (typeface != null) {
                textView.setTypeface(typeface);
            }
            duxRadio.setChecked(c1366320lYB.LIZIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(duxRadio, new CompoundButton.OnCheckedChangeListener() { // from class: X.0lYC
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    Function1<? super Integer, Unit> function1;
                    if (z && (function1 = c1366320lYB.LIZJ) != null) {
                        function1.invoke(Integer.valueOf(i));
                    }
                }
            });
            C1381690lwy.LIZJ(duxRadio, ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1366290lY8.getContext(), R.color.__res_0x7f06028b)));
            c1366290lY8.k.put(Integer.valueOf(i), duxRadio);
            Intrinsics.checkNotNull(duxRadio);
            if (c1366290lY8.getAdaptLargeFont()) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if (layoutParams != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    float f = 14;
                    marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
                    duxRadio.setAdaptLargeFont(Boolean.TRUE);
                    ViewGroup.LayoutParams layoutParams2 = duxRadio.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.width = -2;
                        layoutParams2.height = -2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxRadio, layoutParams2);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
            }
            if (c1366290lY8.getLimitLargeFontScale()) {
                Intrinsics.checkNotNull(textView);
                C1111104Gc.LIZJ(textView, 15.0f);
                duxRadio.setLimitLargeFontScale(true);
            }
            c1366290lY8.addView(popoverMenuLinearLayout);
            i = i2;
        }
        return c1366290lY8;
    }

    public C1366310lYA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new ArrayList<>();
    }

    public static void LIZ(C1366310lYA c1366310lYA, CharSequence charSequence, Function1 function1, boolean z, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        c1366310lYA.LIZIZ.add(new C1366320lYB(null, charSequence, function1, z));
    }
}
