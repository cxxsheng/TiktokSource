package X;

/* renamed from: X.0vXW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750310vXW {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZIZ(com.bytedance.im.core.model.Message r8, java.lang.Class r9) {
        /*
            byte[] r4 = r8.getContentByte()
            r8 = 0
            if (r4 != 0) goto L8
            return r8
        L8:
            int r0 = r4.length
            r3 = 2
            if (r0 >= r3) goto Ld
            return r8
        Ld:
            r2 = 0
            r7 = r4[r2]
            r5 = 1
            r6 = r4[r5]
            android.os.Parcel r1 = android.os.Parcel.obtain()     // Catch: java.lang.Throwable -> L52
            java.lang.String r0 = "obtain(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L52
            int r0 = r4.length     // Catch: java.lang.Throwable -> L4d
            r1.unmarshall(r4, r3, r0)     // Catch: java.lang.Throwable -> L4d
            r1.setDataPosition(r2)     // Catch: java.lang.Throwable -> L4d
            java.lang.ClassLoader r0 = r9.getClassLoader()     // Catch: java.lang.Throwable -> L4d
            android.os.Parcelable r4 = r1.readParcelable(r0)     // Catch: java.lang.Throwable -> L4d
            boolean r0 = r9.isInstance(r4)     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L36
            boolean r0 = r4 instanceof java.lang.Object     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L36
            goto L37
        L36:
            r4 = r8
        L37:
            r1.recycle()     // Catch: java.lang.Throwable -> L52
            kotlin.Pair r3 = new kotlin.Pair     // Catch: java.lang.Throwable -> L52
            kotlin.Pair r2 = new kotlin.Pair     // Catch: java.lang.Throwable -> L52
            java.lang.Byte r1 = java.lang.Byte.valueOf(r7)     // Catch: java.lang.Throwable -> L52
            java.lang.Byte r0 = java.lang.Byte.valueOf(r6)     // Catch: java.lang.Throwable -> L52
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L52
            r3.<init>(r2, r4)     // Catch: java.lang.Throwable -> L52
            return r3
        L4d:
            r0 = move-exception
            r1.recycle()     // Catch: java.lang.Throwable -> L52
            throw r0     // Catch: java.lang.Throwable -> L52
        L52:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.ut.con43"
            java.lang.String r2 = "reacon2bpar3inn"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.C559630LqQ.LIZLLL(r4, r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1750310vXW.LIZIZ(com.bytedance.im.core.model.Message, java.lang.Class):kotlin.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ad A[Catch: Exception -> 0x00b6, TRY_ENTER, TryCatch #1 {Exception -> 0x00b6, blocks: (B:9:0x0015, B:11:0x001b, B:28:0x00ad), top: B:35:0x0015 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZ(com.bytedance.im.core.model.Message r6, java.lang.Class r7) {
        /*
            java.lang.String r0 = "cls"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5 = 0
            if (r6 != 0) goto L9
            return r5
        L9:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImContentParseExp.LIZ()
            if (r0 == 0) goto Lc8
            com.bytedance.im.core.model.EditInfo r0 = r6.getEditInfo()
            if (r0 != 0) goto Lc8
            kotlin.Pair r3 = LIZIZ(r6, r7)     // Catch: java.lang.Exception -> Lb6
            if (r3 == 0) goto L20
            java.lang.Object r2 = r3.getSecond()     // Catch: java.lang.Exception -> Lb6
            goto L21
        L20:
            r2 = r5
        L21:
            if (r3 == 0) goto Laa
            if (r2 == 0) goto Laa
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent     // Catch: java.lang.Exception -> La7
            if (r0 == 0) goto Lab
            r0 = r2
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) r0     // Catch: java.lang.Exception -> La7
            byte r1 = r0.getParcelVersion()     // Catch: java.lang.Exception -> La7
            java.lang.Object r0 = r3.getFirst()     // Catch: java.lang.Exception -> La7
            kotlin.Pair r0 = (kotlin.Pair) r0     // Catch: java.lang.Exception -> La7
            java.lang.Object r0 = r0.getSecond()     // Catch: java.lang.Exception -> La7
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Exception -> La7
            byte r0 = r0.byteValue()     // Catch: java.lang.Exception -> La7
            if (r1 != r0) goto L6a
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImContentParseExp.LIZ     // Catch: java.lang.Exception -> La7
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> La7
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Exception -> La7
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> La7
            byte r1 = (byte) r0     // Catch: java.lang.Exception -> La7
            java.lang.Object r0 = r3.getFirst()     // Catch: java.lang.Exception -> La7
            kotlin.Pair r0 = (kotlin.Pair) r0     // Catch: java.lang.Exception -> La7
            java.lang.Object r0 = r0.getFirst()     // Catch: java.lang.Exception -> La7
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Exception -> La7
            byte r0 = r0.byteValue()     // Catch: java.lang.Exception -> La7
            if (r1 != r0) goto L6a
            r0 = r2
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) r0     // Catch: java.lang.Exception -> La7
            byte r0 = r0.getParcelVersion()     // Catch: java.lang.Exception -> La7
            if (r0 != 0) goto Laa
        L6a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> La7
            java.lang.String r0 = "parcelContent error version, uuid = "
            r1.append(r0)     // Catch: java.lang.Exception -> La7
            java.lang.String r0 = r6.getUuid()     // Catch: java.lang.Exception -> La7
            r1.append(r0)     // Catch: java.lang.Exception -> La7
            java.lang.String r0 = ", new = "
            r1.append(r0)     // Catch: java.lang.Exception -> La7
            r0 = r2
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) r0     // Catch: java.lang.Exception -> La7
            byte r0 = r0.getParcelVersion()     // Catch: java.lang.Exception -> La7
            r1.append(r0)     // Catch: java.lang.Exception -> La7
            java.lang.String r0 = ", old = "
            r1.append(r0)     // Catch: java.lang.Exception -> La7
            java.lang.Object r0 = r3.getFirst()     // Catch: java.lang.Exception -> La7
            kotlin.Pair r0 = (kotlin.Pair) r0     // Catch: java.lang.Exception -> La7
            r1.append(r0)     // Catch: java.lang.Exception -> La7
            java.lang.String r0 = ", obj = "
            r1.append(r0)     // Catch: java.lang.Exception -> La7
            r1.append(r2)     // Catch: java.lang.Exception -> La7
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> La7
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)     // Catch: java.lang.Exception -> La7
            goto Lab
        La7:
            r4 = move-exception
            r5 = r2
            goto Lb7
        Laa:
            r5 = r2
        Lab:
            if (r5 != 0) goto Lc8
            java.lang.String r0 = r6.getContent()     // Catch: java.lang.Exception -> Lb6
            java.lang.Object r5 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJ(r7, r0)     // Catch: java.lang.Exception -> Lb6
            return r5
        Lb6:
            r4 = move-exception
        Lb7:
            java.lang.String r3 = "c.s.a.u.aw.i.sd.ut.con43"
            java.lang.String r2 = "reacon2bpar3"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r1 = 12
            r0 = 0
            X.C559630LqQ.LJI(r4, r0, r0, r1)
        Lc8:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1750310vXW.LIZ(com.bytedance.im.core.model.Message, java.lang.Class):java.lang.Object");
    }
}
