package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("trip_goods_detail_precache")
/* renamed from: X.0b9K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966510b9K {

    @Group(isDefault = true, value = "对照组")
    public static final C966630b9W LIZ;
    public static final C966630b9W LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0039 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0019, B:5:0x002d, B:7:0x0033, B:16:0x005b, B:9:0x0039, B:11:0x003f, B:13:0x0045, B:15:0x0057), top: B:28:0x0019 }] */
    static {
        /*
            X.0b9K r0 = new X.0b9K
            r0.<init>()
            X.0b9W r1 = new X.0b9W
            r0 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r3 = 0
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            r4 = r3
            r6 = r3
            r1.<init>(r2, r3, r4, r5, r6)
            X.C966510b9K.LIZ = r1
            r5 = 0
            com.bytedance.ies.abmock.ABManager r6 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Throwable -> L61
            r7 = 1
            java.lang.String r8 = "trip_goods_detail_precache"
            r9 = 31744(0x7c00, float:4.4483E-41)
            java.lang.Class<X.0b9W> r10 = X.C966630b9W.class
            r11 = r1
            java.lang.Object r1 = r6.getValueSafely(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L61
            X.0b9W r1 = (X.C966630b9W) r1     // Catch: java.lang.Throwable -> L61
            if (r1 == 0) goto L5f
            java.lang.Integer r0 = r1.LIZLLL()     // Catch: java.lang.Throwable -> L61
            if (r0 == 0) goto L39
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L61
            if (r0 >= r7) goto L5b
        L39:
            java.util.List r0 = r1.LIZ()     // Catch: java.lang.Throwable -> L61
            if (r0 == 0) goto L5b
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L61
            if (r0 != r7) goto L5b
            java.util.List<java.lang.String> r0 = X.C966520b9L.LIZ     // Catch: java.lang.Throwable -> L61
            com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Throwable -> L61
            java.lang.Class<X.0b9T> r1 = X.C966600b9T.class
            java.lang.String r0 = "poi_trip_trade_settings"
            java.lang.Object r0 = r2.getValueSafely(r0, r1, r5)     // Catch: java.lang.Throwable -> L61
            X.0b9T r0 = (X.C966600b9T) r0     // Catch: java.lang.Throwable -> L61
            if (r0 == 0) goto L5f
            X.0b9W r1 = r0.LIZ()     // Catch: java.lang.Throwable -> L61
        L5b:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L61
            goto L74
        L5f:
            r1 = r5
            goto L5b
        L61:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.tra16.goo.biz.trip.libra.TripGoodsDetailPreCache"
            java.lang.String r0 = "<clinit>"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L74:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L7b
            r5 = r1
        L7b:
            X.0b9W r5 = (X.C966630b9W) r5
            if (r5 != 0) goto L81
            X.0b9W r5 = X.C966510b9K.LIZ
        L81:
            X.C966510b9K.LIZIZ = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C966510b9K.<clinit>():void");
    }
}
