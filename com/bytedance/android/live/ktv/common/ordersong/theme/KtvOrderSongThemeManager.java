package com.bytedance.android.live.ktv.common.ordersong.theme;

import android.view.View;
import android.widget.TextView;
import com.vivo.push.BuildConfig;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvOrderSongThemeManager {
    public static final int LIZ = 11;
    public static final int LIZIZ = 12;
    public static final int LIZJ = 13;
    public static final int LIZLLL = 14;
    public static final int LJ = 15;
    public static final int LJFF = 201;
    public static final int LJI = 202;
    public static final int LJII = 203;
    public static final int LJIIIIZZ = 204;
    public static final int LJIIIZ = 205;
    public static final int LJIIJ = 206;
    public static final int LJIIJJI = 207;
    public static final int LJIIL = 208;
    public static final int LJIILIIL = 301;
    public static final int LJIILJJIL = 302;
    public static final int LJIILL = 303;
    public static final int LJIILLIIL = 304;
    public static final int LJIIZILJ = 251;
    public static final int LJIJ = 252;
    public static final int LJIJI = 253;
    public static final int LJIJJ = 254;
    public static final int LJIJJLI = 255;
    public static final int LJIL = 256;
    public static final int LJJ = 257;
    public static final int LJJI = 258;
    public static final int LJJIFFI = 259;
    public static final int LJJII = 401;
    public static final int LJJIII = 402;
    public static final int LJJIIJ = 403;
    public static final int LJJIIJZLJL = 404;
    public static final int LJJIIZ = 501;
    public static final int LJJIIZI = 502;
    public static final int LJJIJ = 503;
    public static final int LJJIJIIJI = BuildConfig.VERSION_CODE;
    public static final int LJJIJIIJIL = 505;
    public static final int LJJIJIL = 506;
    public static final Lazy LJJIJL = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(62));

    public static int LIZ(int i) {
        Integer num;
        Object obj = ((HashMap) LJJIJL.getValue()).get(Integer.valueOf(i));
        if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
            return num.intValue();
        }
        return 0;
    }

    public static void LIZIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setBackgroundColor(LIZ(i));
    }

    public static void LIZJ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setBackgroundResource(LIZ(i));
    }

    public static void LIZLLL(int i, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextColor(LIZ(i));
    }
}
