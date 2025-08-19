package X;

import com.adobe.xmp.XMPException;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HVs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2363131HVs {
    public static final Logger LIZ = Logger.getLogger("JpegXmpParser");

    public static boolean LIZJ(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.length < 29) {
            return false;
        }
        try {
            byte[] bArr = new byte[29];
            System.arraycopy(data, 0, bArr, 0, 29);
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(\"UTF-8\")");
            return Intrinsics.areEqual(new String(bArr, charsetForName), "http://ns.adobe.com/xap/1.0/\u0000");
        } catch (UnsupportedEncodingException e) {
            LIZ.warning(Intrinsics.stringPlus("isXmpSection error, ", e));
            return false;
        }
    }

    static {
        try {
            C2375931Hsq c2375931Hsq = C21742819wN.LIZ;
            c2375931Hsq.LIZLLL("http://ns.google.com/photos/1.0/camera/", "GCamera");
            c2375931Hsq.LIZLLL("http://ns.oplus.com/photos/1.0/camera/", "OpCamera");
            c2375931Hsq.LIZLLL("http://ns.google.com/photos/1.0/container/", "Container");
            c2375931Hsq.LIZLLL("http://ns.google.com/photos/1.0/container/item/", "Item");
            c2375931Hsq.LIZLLL("http://ns.adobe.com/hdr-gain-map/1.0/", "hdrgm");
        } catch (XMPException unused) {
            LIZ.warning("JpegXmpParser, [init] failed xmp registerNamespace");
        }
    }

    public static Pair LIZIZ(C2363081HVn jpegSection) throws XMPException, NumberFormatException {
        int length;
        C2375811Hse c2375811HseLIZIZ;
        String strLIZIZ;
        int i;
        String strLIZIZ2;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Integer numValueOf;
        Long lValueOf;
        Long lValueOf2;
        long j;
        long j2;
        int i2;
        String strLIZIZ3;
        String strLIZIZ4;
        String strLIZIZ5;
        String strLIZIZ6;
        String strLIZIZ7;
        String strLIZIZ8;
        String strLIZIZ9;
        String strLIZIZ10;
        String strLIZIZ11;
        String strLIZIZ12;
        Intrinsics.checkNotNullParameter(jpegSection, "jpegSection");
        int i3 = 0;
        boolean z = true;
        String strLIZIZ13 = null;
        if (LIZJ(jpegSection.LIZ())) {
            try {
                byte[] bArrLIZ = jpegSection.LIZ();
                int length2 = bArrLIZ.length - 1;
                if (1 <= length2) {
                    while (true) {
                        int i4 = length2 - 1;
                        if (bArrLIZ[length2] != ((byte) 62) || bArrLIZ[i4] == ((byte) 63)) {
                            if (1 > i4) {
                                break;
                            }
                            length2 = i4;
                        } else {
                            length = length2 + 1;
                            break;
                        }
                    }
                    length = bArrLIZ.length;
                    int i5 = length - 29;
                    byte[] bArr = new byte[i5];
                    System.arraycopy(jpegSection.LIZ(), 29, bArr, 0, i5);
                    C2375931Hsq c2375931Hsq = C21742819wN.LIZ;
                    c2375811HseLIZIZ = C2375891Hsm.LIZIZ(bArr);
                    if (c2375811HseLIZIZ != null || c2375811HseLIZIZ.LJJIJIIJI("http://ns.google.com/photos/1.0/camera/", "GCamera:MicroVideoVersion") != null) {
                        return null;
                    }
                    if (c2375811HseLIZIZ.LJJIJIIJI("http://ns.google.com/photos/1.0/camera/", "GCamera:MotionPhoto") == null) {
                        z = false;
                    }
                    if (z) {
                        C2363121HVr c2363121HVr = new C2363121HVr();
                        c2363121HVr.LIZ = 2;
                        C1A35 c1a35LJJIJIIJI = c2375811HseLIZIZ.LJJIJIIJI("http://ns.oplus.com/photos/1.0/camera/", "OpCamera:MotionPhotoOwner");
                        if (c1a35LJJIJIIJI == null) {
                            strLIZIZ = null;
                        } else {
                            strLIZIZ = c1a35LJJIJIIJI.LIZIZ();
                        }
                        c2363121HVr.LJII = strLIZIZ;
                        C1A35 c1a35LJJIJIIJI2 = c2375811HseLIZIZ.LJJIJIIJI("http://ns.google.com/photos/1.0/camera/", "GCamera:MotionPhoto");
                        if (c1a35LJJIJIIJI2 != null && (strLIZIZ12 = c1a35LJJIJIIJI2.LIZIZ()) != null) {
                            i = Integer.parseInt(strLIZIZ12);
                        } else {
                            i = 0;
                        }
                        c2363121HVr.LIZIZ = i;
                        C1A35 c1a35LJJIJIIJI3 = c2375811HseLIZIZ.LJJIJIIJI("http://ns.google.com/photos/1.0/camera/", "GCamera:MotionPhotoVersion");
                        if (c1a35LJJIJIIJI3 == null || (strLIZIZ2 = c1a35LJJIJIIJI3.LIZIZ()) == null) {
                            strLIZIZ2 = "";
                        }
                        c2363121HVr.LIZJ = strLIZIZ2;
                        C1A35 c1a35LJJIJIIJI4 = c2375811HseLIZIZ.LJJIJIIJI("http://ns.oplus.com/photos/1.0/camera/", "OpCamera:MotionPhotoEnable");
                        if (c1a35LJJIJIIJI4 != null && (strLIZIZ11 = c1a35LJJIJIIJI4.LIZIZ()) != null) {
                            boolValueOf = Boolean.valueOf(Boolean.parseBoolean(strLIZIZ11));
                        } else {
                            boolValueOf = null;
                        }
                        c2363121HVr.LJIIJ = boolValueOf;
                        C1A35 c1a35LJJIJIIJI5 = c2375811HseLIZIZ.LJJIJIIJI("http://ns.oplus.com/photos/1.0/camera/", "OpCamera:MotionPhotoSoundEnable");
                        if (c1a35LJJIJIIJI5 != null && (strLIZIZ10 = c1a35LJJIJIIJI5.LIZIZ()) != null) {
                            boolValueOf2 = Boolean.valueOf(Boolean.parseBoolean(strLIZIZ10));
                        } else {
                            boolValueOf2 = null;
                        }
                        c2363121HVr.LJIIJJI = boolValueOf2;
                        C1A35 c1a35LJJIJIIJI6 = c2375811HseLIZIZ.LJJIJIIJI("http://ns.oplus.com/photos/1.0/camera/", "OpCamera:MotionPhotoEditorFlag");
                        if (c1a35LJJIJIIJI6 != null && (strLIZIZ9 = c1a35LJJIJIIJI6.LIZIZ()) != null) {
                            numValueOf = Integer.valueOf(Integer.parseInt(strLIZIZ9));
                        } else {
                            numValueOf = null;
                        }
                        c2363121HVr.LJIIL = numValueOf;
                        C1A35 c1a35LJJIJIIJI7 = c2375811HseLIZIZ.LJJIJIIJI("http://ns.oplus.com/photos/1.0/camera/", "OpCamera:MotionPhotoVideoStart");
                        if (c1a35LJJIJIIJI7 != null && (strLIZIZ8 = c1a35LJJIJIIJI7.LIZIZ()) != null) {
                            lValueOf = Long.valueOf(Long.parseLong(strLIZIZ8));
                        } else {
                            lValueOf = null;
                        }
                        c2363121HVr.LJIILIIL = lValueOf;
                        C1A35 c1a35LJJIJIIJI8 = c2375811HseLIZIZ.LJJIJIIJI("http://ns.oplus.com/photos/1.0/camera/", "OpCamera:MotionPhotoVideoEnd");
                        if (c1a35LJJIJIIJI8 != null && (strLIZIZ7 = c1a35LJJIJIIJI8.LIZIZ()) != null) {
                            lValueOf2 = Long.valueOf(Long.parseLong(strLIZIZ7));
                        } else {
                            lValueOf2 = null;
                        }
                        c2363121HVr.LJIILJJIL = lValueOf2;
                        C1A35 c1a35LJJIJIIJI9 = c2375811HseLIZIZ.LJJIJIIJI("http://ns.google.com/photos/1.0/camera/", "GCamera:MotionPhotoPresentationTimestampUs");
                        long j3 = 0;
                        if (c1a35LJJIJIIJI9 != null && (strLIZIZ6 = c1a35LJJIJIIJI9.LIZIZ()) != null) {
                            j = Long.parseLong(strLIZIZ6);
                        } else {
                            j = 0;
                        }
                        c2363121HVr.LJFF = j;
                        C1A35 c1a35LJJIJIIJI10 = c2375811HseLIZIZ.LJJIJIIJI("http://ns.oplus.com/photos/1.0/camera/", "OpCamera:MotionPhotoPrimaryPresentationTimestampUs");
                        if (c1a35LJJIJIIJI10 != null && (strLIZIZ5 = c1a35LJJIJIIJI10.LIZIZ()) != null) {
                            j2 = Long.parseLong(strLIZIZ5);
                        } else {
                            j2 = -1;
                        }
                        c2363121HVr.LJI = j2;
                        C1A35 c1a35LJJIJIIJI11 = c2375811HseLIZIZ.LJJIJIIJI("http://ns.adobe.com/hdr-gain-map/1.0/", "hdrgm:Version");
                        if (c1a35LJJIJIIJI11 != null) {
                            strLIZIZ13 = c1a35LJJIJIIJI11.LIZIZ();
                        }
                        c2363121HVr.LJIIIZ = strLIZIZ13;
                        C1A35 c1a35LJJIJIIJI12 = c2375811HseLIZIZ.LJJIJIIJI("http://ns.oplus.com/photos/1.0/camera/", "OpCamera:OLivePhotoVersion");
                        if (c1a35LJJIJIIJI12 != null && (strLIZIZ4 = c1a35LJJIJIIJI12.LIZIZ()) != null) {
                            i2 = Integer.parseInt(strLIZIZ4);
                        } else {
                            i2 = 0;
                        }
                        c2363121HVr.LIZLLL = i2;
                        C1A35 c1a35LJJIJIIJI13 = c2375811HseLIZIZ.LJJIJIIJI("http://ns.oplus.com/photos/1.0/camera/", "OpCamera:VideoLength");
                        if (c1a35LJJIJIIJI13 != null && (strLIZIZ3 = c1a35LJJIJIIJI13.LIZIZ()) != null) {
                            j3 = Long.parseLong(strLIZIZ3);
                        }
                        c2363121HVr.LJ = j3;
                        int iLJJIFFI = c2375811HseLIZIZ.LJJIFFI("http://ns.google.com/photos/1.0/container/", "Container:Directory");
                        if (iLJJIFFI > 0) {
                            c2363121HVr.LJIIIIZZ = new ArrayList();
                            do {
                                int i6 = i3 + 1;
                                List<C2363191HVy> list = c2363121HVr.LJIIIIZZ;
                                if (list != null) {
                                    list.add(LIZ(c2375811HseLIZIZ, i3));
                                }
                                i3 = i6;
                            } while (i3 < iLJJIFFI);
                        }
                        return new Pair(c2375811HseLIZIZ, c2363121HVr);
                    }
                    C2363121HVr c2363121HVr2 = new C2363121HVr();
                    int iLJJIFFI2 = c2375811HseLIZIZ.LJJIFFI("http://ns.google.com/photos/1.0/container/", "Container:Directory");
                    if (iLJJIFFI2 > 0) {
                        c2363121HVr2.LJIIIIZZ = new ArrayList();
                        do {
                            int i7 = i3 + 1;
                            List<C2363191HVy> list2 = c2363121HVr2.LJIIIIZZ;
                            if (list2 != null) {
                                list2.add(LIZ(c2375811HseLIZIZ, i3));
                            }
                            i3 = i7;
                        } while (i3 < iLJJIFFI2);
                    }
                    return new Pair(c2375811HseLIZIZ, c2363121HVr2);
                }
                length = bArrLIZ.length;
                int i52 = length - 29;
                byte[] bArr2 = new byte[i52];
                System.arraycopy(jpegSection.LIZ(), 29, bArr2, 0, i52);
                C2375931Hsq c2375931Hsq2 = C21742819wN.LIZ;
                c2375811HseLIZIZ = C2375891Hsm.LIZIZ(bArr2);
                if (c2375811HseLIZIZ != null) {
                    return null;
                }
            } catch (Throwable th) {
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    LIZ.warning(Intrinsics.stringPlus("JpegXmpParser, [getXmpMeta] failed:", thM1869exceptionOrNullimpl.getMessage()));
                }
            }
        }
        return null;
    }

    public static C2363191HVy LIZ(C2375811Hse c2375811Hse, int i) throws XMPException, NumberFormatException {
        String strLIZIZ;
        int i2;
        String strLIZIZ2;
        String strLIZIZ3;
        String strLIZIZ4;
        int i3 = 0;
        C2363191HVy c2363191HVy = new C2363191HVy(null, null, 0, 15);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Container:Directory[");
        int i4 = i + 1;
        sb.append(i4);
        sb.append("]/Container:Item");
        C1A35 c1a35LJIIL = c2375811Hse.LJIIL(StringBuilderCache.release(sb), "Item:Mime");
        String str = "";
        if (c1a35LJIIL == null || (strLIZIZ = c1a35LJIIL.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        c2363191HVy.LIZ = strLIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Container:Directory[");
        sb2.append(i4);
        sb2.append("]/Container:Item");
        C1A35 c1a35LJIIL2 = c2375811Hse.LJIIL(StringBuilderCache.release(sb2), "Item:Semantic");
        if (c1a35LJIIL2 != null && (strLIZIZ4 = c1a35LJIIL2.LIZIZ()) != null) {
            str = strLIZIZ4;
        }
        c2363191HVy.LIZIZ = str;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Container:Directory[");
        sb3.append(i4);
        sb3.append("]/Container:Item");
        C1A35 c1a35LJIIL3 = c2375811Hse.LJIIL(StringBuilderCache.release(sb3), "Item:Length");
        if (c1a35LJIIL3 != null && (strLIZIZ3 = c1a35LJIIL3.LIZIZ()) != null) {
            i2 = Integer.parseInt(strLIZIZ3);
        } else {
            i2 = 0;
        }
        c2363191HVy.LIZJ = i2;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Container:Directory[");
        sb4.append(i4);
        sb4.append("]/Container:Item");
        C1A35 c1a35LJIIL4 = c2375811Hse.LJIIL(StringBuilderCache.release(sb4), "Item:Padding");
        if (c1a35LJIIL4 != null && (strLIZIZ2 = c1a35LJIIL4.LIZIZ()) != null) {
            i3 = Integer.parseInt(strLIZIZ2);
        }
        c2363191HVy.LIZLLL = i3;
        return c2363191HVy;
    }
}
