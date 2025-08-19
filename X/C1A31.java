package X;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1A31, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A31 implements InterfaceC682990Qju {
    public Context LIZ;

    @Override // X.InterfaceC682990Qju
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC682990Qju
    public final void setContext(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        Context applicationContext = c.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "c.applicationContext");
        this.LIZ = applicationContext;
    }

    @Override // X.InterfaceC682990Qju
    public final boolean LIZLLL(String path) {
        boolean z;
        Intrinsics.checkNotNullParameter(path, "path");
        C1A30.LIZ.getClass();
        if (path.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1765120vvP.LJIIIIZZ("MotionPhotoUtils", Intrinsics.stringPlus("isMotionPhoto: invalid params filePath: ", path));
            return false;
        }
        File file = new File(path);
        if (file.exists() && file.isFile()) {
            String mimeType = VEUtils.getMimeType(path);
            if (mimeType == null) {
                mimeType = "";
            }
            if (!C1A30.LIZIZ.contains(mimeType)) {
                C1765120vvP.LIZJ("MotionPhotoUtils", Intrinsics.stringPlus("isMotionPhoto: unsupported image format ", mimeType));
                return false;
            }
            C2375811Hse c2375811HseLIZLLL = C1A30.LIZLLL(file);
            if (c2375811HseLIZLLL == null) {
                C1765120vvP.LJIIIIZZ("MotionPhotoUtils", "isMotionPhoto: getXmpMeta failed");
                return false;
            }
            return C1A30.LJII(c2375811HseLIZLLL);
        }
        C1765120vvP.LJIIIIZZ("MotionPhotoUtils", Intrinsics.stringPlus("isMotionPhoto: file not exists or is not file: ", path));
        return false;
    }

    @Override // X.InterfaceC682990Qju
    public final boolean LJ(Uri uri) throws FileNotFoundException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1A30 c1a30 = C1A30.LIZ;
        Context context = this.LIZ;
        FileDescriptor fileDescriptor = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        c1a30.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            parcelFileDescriptorOpenFileDescriptor = null;
        } else {
            parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
        }
        if (parcelFileDescriptorOpenFileDescriptor != null) {
            fileDescriptor = parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
        }
        C2375811Hse c2375811HseLJ = C1A30.LJ(new FileInputStream(fileDescriptor));
        if (c2375811HseLJ == null) {
            C1765120vvP.LJIIIIZZ("MotionPhotoUtils", "isMotionPhoto: getXmpMeta failed");
            return false;
        }
        return C1A30.LJII(c2375811HseLJ);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0252 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.InterfaceC682990Qju
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZ(X.C683000Qjv r22, java.lang.String r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 777
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1A31.LIZ(X.0Qjv, java.lang.String):int");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01fe A[EDGE_INSN: B:175:0x01fe->B:79:0x01fe BREAK  A[LOOP:2: B:73:0x01e4->B:78:0x01f9], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e9 A[Catch: all -> 0x0274, TRY_LEAVE, TryCatch #10 {all -> 0x0274, blocks: (B:53:0x0140, B:54:0x015c, B:56:0x0162, B:62:0x017b, B:72:0x01d7, B:73:0x01e4, B:75:0x01e9), top: B:154:0x0140 }] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Throwable] */
    @Override // X.InterfaceC682990Qju
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C683000Qjv LIZJ(android.net.Uri r29, android.net.Uri r30, android.net.Uri r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1A31.LIZJ(android.net.Uri, android.net.Uri, android.net.Uri):X.0Qjv");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01c9 A[EDGE_INSN: B:172:0x01c9->B:72:0x01c9 BREAK  A[LOOP:2: B:66:0x01af->B:71:0x01c4], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b4 A[Catch: all -> 0x025b, TRY_LEAVE, TryCatch #15 {all -> 0x025b, blocks: (B:55:0x0147, B:65:0x01a1, B:66:0x01af, B:68:0x01b4), top: B:160:0x0147 }] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Throwable] */
    @Override // X.InterfaceC682990Qju
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C683000Qjv decode(java.lang.String r26, java.lang.String r27, java.lang.String r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1A31.decode(java.lang.String, java.lang.String, java.lang.String):X.0Qjv");
    }
}
