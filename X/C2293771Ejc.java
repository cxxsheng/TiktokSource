package X;

/* renamed from: X.1Ejc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2293771Ejc {
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r5, android.graphics.Bitmap r6, int r7) throws java.lang.Throwable {
        /*
            r4 = 0
            android.renderscript.RenderScript r3 = android.renderscript.RenderScript.create(r5)     // Catch: java.lang.Throwable -> L5b
            android.renderscript.RenderScript$RSMessageHandler r0 = new android.renderscript.RenderScript$RSMessageHandler     // Catch: java.lang.Throwable -> L3e
            r0.<init>()     // Catch: java.lang.Throwable -> L3e
            r3.setMessageHandler(r0)     // Catch: java.lang.Throwable -> L3e
            android.renderscript.Allocation$MipmapControl r1 = android.renderscript.Allocation.MipmapControl.MIPMAP_NONE     // Catch: java.lang.Throwable -> L3e
            r0 = 1
            android.renderscript.Allocation r2 = android.renderscript.Allocation.createFromBitmap(r3, r6, r1, r0)     // Catch: java.lang.Throwable -> L3e
            android.renderscript.Type r0 = r2.getType()     // Catch: java.lang.Throwable -> L41
            android.renderscript.Allocation r1 = android.renderscript.Allocation.createTyped(r3, r0)     // Catch: java.lang.Throwable -> L41
            android.renderscript.Element r0 = android.renderscript.Element.U8_4(r3)     // Catch: java.lang.Throwable -> L47
            android.renderscript.ScriptIntrinsicBlur r4 = android.renderscript.ScriptIntrinsicBlur.create(r3, r0)     // Catch: java.lang.Throwable -> L47
            r4.setInput(r2)     // Catch: java.lang.Throwable -> L47
            float r0 = (float) r7     // Catch: java.lang.Throwable -> L47
            r4.setRadius(r0)     // Catch: java.lang.Throwable -> L47
            r4.forEach(r1)     // Catch: java.lang.Throwable -> L47
            r1.copyTo(r6)     // Catch: java.lang.Throwable -> L47
            r3.destroy()
            r2.destroy()
            r1.destroy()
            r4.destroy()
            return
        L3e:
            r0 = move-exception
            r2 = r4
            goto L42
        L41:
            r0 = move-exception
        L42:
            r1 = r4
            r4 = r1
            if (r3 == 0) goto L4b
            goto L48
        L47:
            r0 = move-exception
        L48:
            r3.destroy()
        L4b:
            if (r2 == 0) goto L50
            r2.destroy()
        L50:
            if (r1 == 0) goto L55
            r1.destroy()
        L55:
            if (r4 == 0) goto L5a
            r4.destroy()
        L5a:
            throw r0
        L5b:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2293771Ejc.LIZ(android.content.Context, android.graphics.Bitmap, int):void");
    }
}
