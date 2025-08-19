package X;

import com.ss.android.vesdk.VEImage;
import com.ss.android.vesdk.VEImageCacheManager;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SD3, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SD3 {
    public static final C0SD3 LIZ = new C0SD3();
    public static final LinkedBlockingQueue<C0SD9> LIZIZ = new LinkedBlockingQueue<>();

    public static C0SD9 LIZ() {
        C0SD4 c0sd4 = new C0SD4();
        c0sd4.LIZ = Boolean.TRUE;
        c0sd4.LIZIZ = new C0SD5();
        c0sd4.LJI = true;
        c0sd4.LJII = true;
        c0sd4.LJIIIIZZ = false;
        return c0sd4.LIZ();
    }

    public final synchronized void LIZJ(String str) {
        Iterator<C0SD9> it = LIZIZ.iterator();
        while (it.hasNext()) {
            C0SD9 editor = it.next();
            Intrinsics.checkNotNull(editor);
            Intrinsics.checkNotNullParameter(editor, "editor");
            editor.destory();
            if (str != null) {
                C0SDU.LJ(editor, str);
            }
        }
        LIZIZ.clear();
    }

    public static C0SD9 LIZIZ(String str, boolean z) {
        VEImageCacheManager vEImageCacheManagerLJIIIIZZ;
        C0SD4 c0sd4 = new C0SD4();
        Boolean bool = Boolean.TRUE;
        c0sd4.LIZ = bool;
        c0sd4.LIZIZ = new C0SD5();
        c0sd4.LIZJ = bool;
        c0sd4.LJIIIIZZ = true;
        VEImage.VEImageInstanceType type = VEImage.VEImageInstanceType.VEImageInstanceTypeNormalPublish;
        Intrinsics.checkNotNullParameter(type, "type");
        c0sd4.LIZLLL = type;
        c0sd4.LJI = true;
        c0sd4.LJII = true;
        c0sd4.LJFF = new C0SD5();
        if (z) {
            if (str == null) {
                vEImageCacheManagerLJIIIIZZ = null;
            } else {
                vEImageCacheManagerLJIIIIZZ = C0SDU.LJIIIIZZ(str);
            }
            c0sd4.LJIIJ = vEImageCacheManagerLJIIIIZZ;
        }
        C0SD9 c0sd9LIZ = c0sd4.LIZ();
        C0SDU.LIZ(c0sd9LIZ, str);
        return c0sd9LIZ;
    }
}
