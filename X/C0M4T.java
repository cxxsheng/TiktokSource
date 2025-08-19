package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M4T, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M4T {
    public static List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();

    public static void LIZ(final View view) {
        if (view != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final int iDip2Px = (int) UIUtils.dip2Px(context, 48.0f);
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            final int iDip2Px2 = (int) UIUtils.dip2Px(context2, 48.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0M4V
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v0, types: [android.view.View] */
                /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View] */
                /* JADX WARN: Type inference failed for: r7v3, types: [android.view.View, android.view.ViewGroup] */
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), this);
                    ?? r7 = view;
                    int i = iDip2Px;
                    int i2 = iDip2Px2;
                    while (true) {
                        ViewParent parent = r7.getParent();
                        if (parent instanceof ViewGroup) {
                            r7 = (ViewGroup) parent;
                            if (r7.getWidth() >= i && r7.getHeight() >= i2) {
                                if (r7 != 0) {
                                    View view2 = view;
                                    int i3 = iDip2Px;
                                    int i4 = iDip2Px2;
                                    TouchDelegate touchDelegate = r7.getTouchDelegate();
                                    if (touchDelegate instanceof C0M4W) {
                                        C0M4W c0m4w = (C0M4W) touchDelegate;
                                        C1900040zR1 c1900040zR1 = new C1900040zR1(i3, i4, null, view2, r7);
                                        c0m4w.getClass();
                                        ((ArrayList) c0m4w.LIZ).add(c1900040zR1);
                                        return;
                                    }
                                    C0M4W c0m4w2 = new C0M4W(view2);
                                    r7.setTouchDelegate(c0m4w2);
                                    ((ArrayList) c0m4w2.LIZ).add(new C1900040zR1(i3, i4, null, view2, r7));
                                    return;
                                }
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
            });
        }
    }

    public static final String LIZLLL(Long l) {
        String strValueOf;
        String strValueOf2;
        if (l == null) {
            return "";
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(new Date(l.longValue()));
        StringBuilder sb = StringBuilderCache.get();
        int i = gregorianCalendar.get(11);
        if (i <= 9) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('0');
            sb2.append(i);
            strValueOf = StringBuilderCache.release(sb2);
        } else {
            strValueOf = String.valueOf(i);
        }
        sb.append(strValueOf);
        sb.append(':');
        int i2 = gregorianCalendar.get(12);
        if (i2 <= 9) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('0');
            sb3.append(i2);
            strValueOf2 = StringBuilderCache.release(sb3);
        } else {
            strValueOf2 = String.valueOf(i2);
        }
        sb.append(strValueOf2);
        return StringBuilderCache.release(sb);
    }

    public static final long LJ(long j, long j2) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(j);
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        gregorianCalendar2.setTimeInMillis(j2);
        GregorianCalendar gregorianCalendar3 = new GregorianCalendar();
        gregorianCalendar3.set(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5));
        GregorianCalendar gregorianCalendar4 = new GregorianCalendar();
        gregorianCalendar4.set(gregorianCalendar2.get(1), gregorianCalendar2.get(2), gregorianCalendar2.get(5));
        return (gregorianCalendar4.getTimeInMillis() - gregorianCalendar3.getTimeInMillis()) / 86400000;
    }

    public static final String LIZIZ(long j, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZ.isEmpty()) {
            LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{context.getResources().getString(R.string.__res_0x7f111f70), context.getResources().getString(R.string.__res_0x7f111f6d), context.getResources().getString(R.string.__res_0x7f111f72), context.getResources().getString(R.string.__res_0x7f111f73), context.getResources().getString(R.string.__res_0x7f111f71), context.getResources().getString(R.string.__res_0x7f111f6c), context.getResources().getString(R.string.__res_0x7f111f6f)});
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(j);
        return LIZ.get(gregorianCalendar.get(7) - 1);
    }

    public static String LIZJ(Long l, Context context) throws Resources.NotFoundException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(context, "context");
        if (l == null) {
            return "";
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(l.longValue());
        new GregorianCalendar().setTimeInMillis(jCurrentTimeMillis);
        long jLJ = LJ(jCurrentTimeMillis, l.longValue());
        String strLIZIZ = LIZIZ(l.longValue(), context);
        if (jLJ == 0) {
            strLIZIZ = context.getResources().getString(R.string.__res_0x7f111f5f);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
        } else if (jLJ == 1) {
            strLIZIZ = context.getResources().getString(R.string.__res_0x7f111f60);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
        } else if (jLJ == 2) {
            strLIZIZ = context.getResources().getString(R.string.__res_0x7f111f5e);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(gregorianCalendar.get(2) + 1);
        sb.append('/');
        sb.append(gregorianCalendar.get(5));
        String strRelease = StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(strLIZIZ, "")) {
            return strRelease;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLIZIZ);
        sb2.append(' ');
        sb2.append(strRelease);
        return StringBuilderCache.release(sb2);
    }

    public static final String LJFF(Long l, Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (l == null) {
            return "";
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(l.longValue());
        new GregorianCalendar().setTimeInMillis(j);
        long jLJ = LJ(j, l.longValue());
        String strLIZIZ = LIZIZ(l.longValue(), context);
        if (jLJ == 0) {
            strLIZIZ = context.getResources().getString(R.string.__res_0x7f111f5f);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
        } else if (jLJ == 1) {
            strLIZIZ = context.getResources().getString(R.string.__res_0x7f111f60);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
        } else if (jLJ == 2) {
            strLIZIZ = context.getResources().getString(R.string.__res_0x7f111f5e);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(gregorianCalendar.get(2) + 1);
        sb.append((char) 26376);
        sb.append(gregorianCalendar.get(5));
        sb.append((char) 26085);
        String strRelease = StringBuilderCache.release(sb);
        if (!Intrinsics.areEqual(strLIZIZ, "")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(strLIZIZ);
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }
}
