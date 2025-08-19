package X;

import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GrO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432830GrO {
    public static SoftReference<AbstractC423170Gbo> LIZ;
    public static WeakReference<ArrayList<NewMvItem>> LIZIZ;
    public static int LIZJ = -1;
    public static WeakReference<NewMvItem> LIZLLL;
    public static WeakReference<ShortVideoContext> LJ;
    public static boolean LJFF;

    public static NewMvItem LIZ() {
        WeakReference<NewMvItem> weakReference = LIZLLL;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static AbstractC423170Gbo LIZIZ() {
        SoftReference<AbstractC423170Gbo> softReference = LIZ;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public static void LIZJ(ArrayList list) {
        Intrinsics.checkNotNullParameter(list, "list");
        LIZIZ = new WeakReference<>(list);
    }
}
