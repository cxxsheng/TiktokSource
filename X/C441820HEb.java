package X;

import Y.AObjectS19S0000000_10;
import Y.AObjectS492S0100000_10;
import android.content.ContentResolver;
import android.net.Uri;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HEb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441820HEb {
    public final Function0<Unit> LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public long LJ;

    public static void LIZIZ(ContentResolver contentResolver, C0H3Y c0h3y) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(c0h3y);
            return;
        }
        Object[] objArr = {c0h3y};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(c0h3y);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(-1583709029);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(c0h3y);
    }

    public C441820HEb(AObjectS492S0100000_10 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS19S0000000_10(8));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new AObjectS492S0100000_10(this, 3));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new AObjectS492S0100000_10(this, 4));
        this.LJ = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
    
        r8.LIZ.invoke();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0084, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(long r9, java.lang.String r11) {
        /*
            r8 = this;
            kotlin.Lazy r0 = r8.LIZIZ
            java.lang.Object r4 = r0.getValue()
            X.0HEY r4 = (X.C0HEY) r4
            long r2 = r8.LJ
            r4.getClass()
            r5 = 0
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            r5 = 0
            if (r0 < 0) goto L84
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r9 = r9 * r0
            int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r0 > 0) goto L84
            long r6 = java.lang.System.currentTimeMillis()
            long r6 = r6 - r9
            r1 = 10000(0x2710, double:4.9407E-320)
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 > 0) goto L84
            if (r11 == 0) goto L84
            int r0 = r11.length()
            if (r0 == 0) goto L84
            java.util.Set<java.lang.String> r0 = r4.LIZ
            boolean r0 = r0.contains(r11)
            if (r0 != 0) goto L84
            java.util.Set<java.lang.String> r0 = r4.LIZ
            r0.add(r11)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r7 = r11.toLowerCase(r1)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            java.lang.String[] r3 = X.C0HEY.LIZIZ
            int r2 = r3.length
            r1 = 0
        L51:
            r6 = 0
            r4 = 2
            if (r1 >= r2) goto L60
            r0 = r3[r1]
            boolean r0 = kotlin.text.StringsKt.contains$default(r7, r0, r5, r4, r6)
            if (r0 != 0) goto L7f
            int r1 = r1 + 1
            goto L51
        L60:
            boolean r0 = com.bytedance.common.utility.DeviceUtils.isHuawei()
            if (r0 == 0) goto L84
            java.lang.String r0 = "/dcim/camera/"
            boolean r0 = kotlin.text.StringsKt.contains$default(r7, r0, r5, r4, r6)
            if (r0 == 0) goto L84
            java.lang.String[] r3 = X.C0HEY.LIZJ
            int r2 = r3.length
            r1 = 0
        L72:
            if (r1 >= r2) goto L84
            r0 = r3[r1]
            boolean r0 = kotlin.text.StringsKt.contains$default(r7, r0, r5, r4, r6)
            if (r0 != 0) goto L7f
            int r1 = r1 + 1
            goto L72
        L7f:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r8.LIZ
            r0.invoke()
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C441820HEb.LIZJ(long, java.lang.String):void");
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, boolean z, C0H3Y c0h3y) {
        if (c0h3y != null) {
            CallbackContextCarrier.captureAndSet(c0h3y);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.valueOf(z), c0h3y};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(2141977228);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, z, c0h3y);
    }
}
