package X;

import com.vivo.media.common.motionphoto.MotionPhotoMetadata;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Objects;

/* renamed from: X.1A2t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177241A2t {
    public static final String[] LIZ = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] LIZIZ = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] LIZJ = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};
    public static final String[] LIZLLL = {"VCamera:VMotionPhotoVersion"};
    public static final String[] LJ = {"VCamera:VMotionPhotoSource"};
    public static final String[] LJFF = {"VCamera:VMediaKitVersion"};

    public static MotionPhotoMetadata LIZ(String str) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        if (str != null && new File(str).exists()) {
            long length = new File(str).length();
            boolean z = C21742519wK.LIZ;
            byte[] bArr = C21742419wJ.LIZ;
            try {
                fileInputStream = new FileInputStream(str);
                try {
                    try {
                        C2375811Hse c2375811HseLIZ = C21742419wJ.LIZ(fileInputStream);
                        C21742619wL.LIZ(fileInputStream);
                        if (c2375811HseLIZ != null && length > 0) {
                            try {
                                String strLIZJ = C21742419wJ.LIZJ(c2375811HseLIZ);
                                boolean z2 = C21742519wK.LIZIZ;
                                if (strLIZJ != null) {
                                    try {
                                        C2177231A2s c2177231A2sLIZJ = LIZJ(strLIZJ);
                                        if (c2177231A2sLIZJ != null) {
                                            MotionPhotoMetadata motionPhotoMetadataLIZ = c2177231A2sLIZJ.LIZ(length);
                                            Objects.toString(motionPhotoMetadataLIZ);
                                            boolean z3 = C21742519wK.LIZ;
                                            if (motionPhotoMetadataLIZ != null && motionPhotoMetadataLIZ.f) {
                                                return motionPhotoMetadataLIZ;
                                            }
                                        }
                                    } catch (Exception e) {
                                        e.toString();
                                        boolean z4 = C21742519wK.LIZ;
                                    }
                                    boolean z5 = C21742519wK.LIZ;
                                    return null;
                                }
                            } catch (Exception e2) {
                                e2.toString();
                                boolean z6 = C21742519wK.LIZ;
                                return null;
                            }
                        }
                    } catch (FileNotFoundException unused) {
                        boolean z7 = C21742519wK.LIZ;
                        C21742619wL.LIZ(fileInputStream);
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    C21742619wL.LIZ(fileInputStream2);
                    throw th;
                }
            } catch (FileNotFoundException unused2) {
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                C21742619wL.LIZ(fileInputStream2);
                throw th;
            }
        } else {
            boolean z8 = C21742519wK.LIZ;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2177231A2s LIZJ(java.lang.String r27) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2177241A2t.LIZJ(java.lang.String):X.1A2s");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0072, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList LIZIZ(java.lang.String r11, java.lang.String r12, org.xmlpull.v1.XmlPullParser r13) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException, java.lang.NumberFormatException {
        /*
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.String r0 = ":Item"
            java.lang.String r2 = r11.concat(r0)
            java.lang.String r0 = ":Directory"
            java.lang.String r4 = r11.concat(r0)
        L11:
            r13.next()
            boolean r0 = X.C2177271A2w.LIZIZ(r13, r2)
            if (r0 == 0) goto L5a
            java.lang.String r0 = ":Mime"
            java.lang.String r6 = r12.concat(r0)
            java.lang.String r0 = ":Semantic"
            java.lang.String r5 = r12.concat(r0)
            java.lang.String r0 = ":Length"
            java.lang.String r1 = r12.concat(r0)
            java.lang.String r0 = ":Padding"
            java.lang.String r0 = r12.concat(r0)
            java.lang.String r6 = X.C2177271A2w.LIZ(r13, r6)
            java.lang.String r7 = X.C2177271A2w.LIZ(r13, r5)
            java.lang.String r1 = X.C2177271A2w.LIZ(r13, r1)
            java.lang.String r0 = X.C2177271A2w.LIZ(r13, r0)
            if (r6 == 0) goto L72
            if (r7 == 0) goto L72
            X.1A2v r5 = new X.1A2v
            if (r1 == 0) goto L6f
            long r8 = java.lang.Long.parseLong(r1)
        L4e:
            if (r0 == 0) goto L6c
            long r10 = java.lang.Long.parseLong(r0)
        L54:
            r5.<init>(r6, r7, r8, r10)
            r3.add(r5)
        L5a:
            int r1 = r13.getEventType()
            r0 = 3
            if (r1 != r0) goto L11
            java.lang.String r0 = r13.getName()
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L11
            return r3
        L6c:
            r10 = 0
            goto L54
        L6f:
            r8 = 0
            goto L4e
        L72:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2177241A2t.LIZIZ(java.lang.String, java.lang.String, org.xmlpull.v1.XmlPullParser):java.util.ArrayList");
    }
}
