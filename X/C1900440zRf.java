package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zRf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900440zRf {
    public static final AtomicInteger LIZ = new AtomicInteger(1);

    public static final String LJFF(int i) {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final void LJII(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        LJIIIIZZ(view, true);
    }

    public static final int LIZLLL(int i) {
        try {
            return AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.uti.ResourceExtKt", "getDimenPixelSize", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            return 0;
        }
    }

    public static final Drawable LJ(int i) {
        try {
            return AppContextManager.INSTANCE.getApplicationContext().getDrawable(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.uti.ResourceExtKt", "gdra1", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "context_getDrawable_failed");
            return null;
        }
    }

    public static final String LJIIJ(long j) {
        long j2 = 0;
        if (j >= 0) {
            j2 = j / 1000;
        }
        long j3 = 60;
        String str = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2 % j3)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2 / j3)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(':');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void LJIIIIZZ(View view, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public static final int LIZ(int i, Context context) {
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), i);
    }

    public static final int LIZIZ(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.uti.ResourceExtKt", "gcol", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "String.getColor() error, color: ".concat(str));
            return i;
        }
    }

    public static final String LJI(int i, Object... formatArgs) {
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        try {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(i, Arrays.copyOf(formatArgs, formatArgs.length));
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.uti.ResourceExtKt", "gstr", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "context_getString_failed");
            return "";
        }
    }

    public static final List LJIIIZ(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < size) {
            int iMin = Math.min(size - i2, i) + i2;
            arrayList.add(list.subList(i2, iMin));
            i2 = iMin;
        }
        return arrayList;
    }
}
