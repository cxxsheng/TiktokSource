package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileInputStream;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.imaging.Imaging;

/* renamed from: X.1A30, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A30 {
    public static final C1A30 LIZ = new C1A30();
    public static final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"image/jpeg", "image/heic", "image/avif"});
    public static final Set<String> LIZJ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video/mp4", "video/quicktime"});

    public static String LIZIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Container:Directory");
        sb.append('[');
        sb.append(i);
        sb.append("]/");
        sb.append("Container:Item");
        return StringBuilderCache.release(sb);
    }

    public static boolean LJII(C2375811Hse c2375811Hse) {
        if (!LJFF("Camera", c2375811Hse) && !LJFF("GCamera", c2375811Hse) && !LJI(c2375811Hse)) {
            return false;
        }
        return true;
    }

    public static C2375811Hse LIZLLL(File file) {
        String xmpXml = Imaging.getXmpXml(file);
        if (xmpXml != null && !StringsKt__StringsKt.isBlank(xmpXml)) {
            C2375931Hsq c2375931Hsq = C21742819wN.LIZ;
            return C2375891Hsm.LIZIZ(xmpXml);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getXmpMeta: xmp string is invalid `");
        sb.append((Object) xmpXml);
        sb.append('`');
        C1765120vvP.LIZJ("MotionPhotoUtils", StringBuilderCache.release(sb));
        return null;
    }

    public static C2375811Hse LJ(FileInputStream fileInputStream) {
        String xmpXml = Imaging.getXmpXml(fileInputStream, "");
        if (xmpXml != null && !StringsKt__StringsKt.isBlank(xmpXml)) {
            C2375931Hsq c2375931Hsq = C21742819wN.LIZ;
            return C2375891Hsm.LIZIZ(xmpXml);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getXmpMeta: xmp string is invalid `");
        sb.append((Object) xmpXml);
        sb.append('`');
        C1765120vvP.LIZJ("MotionPhotoUtils", StringBuilderCache.release(sb));
        return null;
    }

    public static boolean LJI(C1A32 c1a32) {
        Integer numLJJLIIIJJIZ;
        if (!c1a32.LJJJLIIL("http://ns.google.com/photos/1.0/camera/", LIZ("GCamera", "MicroVideo")) || (numLJJLIIIJJIZ = c1a32.LJJLIIIJJIZ(LIZ("GCamera", "MicroVideo"))) == null || numLJJLIIIJJIZ.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static String LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(':');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static boolean LJFF(String str, C1A32 c1a32) {
        Integer numLJJLIIIJJIZ;
        if (!c1a32.LJJJLIIL("http://ns.google.com/photos/1.0/camera/", LIZ(str, "MotionPhoto")) || (numLJJLIIIJJIZ = c1a32.LJJLIIIJJIZ(LIZ(str, "MotionPhoto"))) == null || numLJJLIIIJJIZ.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static C1A33 LIZJ(C1A32 c1a32, int i) {
        String strLIZIZ;
        String strLIZIZ2;
        String strLIZIZ3;
        String strLIZIZ4 = LIZIZ(i);
        C1A35 c1a35LJIIL = c1a32.LJIIL(strLIZIZ4, "Item:Mime");
        C1A35 c1a35LJIIL2 = c1a32.LJIIL(strLIZIZ4, "Item:Semantic");
        C1A35 c1a35LJIIL3 = c1a32.LJIIL(strLIZIZ4, "Item:Length");
        C1A35 c1a35LJIIL4 = c1a32.LJIIL(strLIZIZ4, "Item:Padding");
        String str = "";
        if (c1a35LJIIL2 == null || (strLIZIZ = c1a35LJIIL2.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        if (c1a35LJIIL != null && (strLIZIZ3 = c1a35LJIIL.LIZIZ()) != null) {
            str = strLIZIZ3;
        }
        String strLIZIZ5 = null;
        if (c1a35LJIIL3 == null) {
            strLIZIZ2 = null;
        } else {
            strLIZIZ2 = c1a35LJIIL3.LIZIZ();
        }
        if (c1a35LJIIL4 != null) {
            strLIZIZ5 = c1a35LJIIL4.LIZIZ();
        }
        return new C1A33(strLIZIZ, str, strLIZIZ2, strLIZIZ5);
    }

    public static C1A33 LJIIIIZZ(String str, C1A32 c1a32) {
        C1A30 c1a30 = LIZ;
        c1a30.getClass();
        c1a32.LJJJI("http://ns.google.com/photos/1.0/camera/", LIZ(str, "MotionPhoto"));
        c1a30.getClass();
        c1a32.LJJJI("http://ns.google.com/photos/1.0/camera/", LIZ(str, "MotionPhotoVersion"));
        c1a30.getClass();
        c1a32.LJJJI("http://ns.google.com/photos/1.0/camera/", LIZ(str, "MotionPhotoPresentationTimestampUs"));
        String strLIZ = LIZ(str, "Directory");
        if (c1a32.LJJJLIIL("http://ns.google.com/photos/1.0/camera/", strLIZ)) {
            int iLJJIFFI = c1a32.LJJIFFI("http://ns.google.com/photos/1.0/camera/", strLIZ);
            int i = 1;
            if (1 > iLJJIFFI) {
                return null;
            }
            while (true) {
                int i2 = i + 1;
                C1A33 c1a33LIZJ = LIZJ(c1a32, i);
                if (Intrinsics.areEqual(c1a33LIZJ.LIZ, "MotionPhoto")) {
                    c1a32.LJIJI(i, "http://ns.google.com/photos/1.0/camera/", strLIZ);
                    return c1a33LIZJ;
                }
                if (i != iLJJIFFI) {
                    i = i2;
                } else {
                    return null;
                }
            }
        } else {
            return null;
        }
    }
}
