package X;

import com.ss.android.ugc.aweme.property.EditorStickerPannelAccessIMSticker;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lsc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1378990lsc {
    public static String LIZJ(int i, List pages) {
        String str;
        Intrinsics.checkNotNullParameter(pages, "pages");
        C1379050lsi c1379050lsi = (C1379050lsi) CollectionsKt___CollectionsKt.getOrNull(pages, i);
        if (c1379050lsi == null || (str = c1379050lsi.LIZIZ) == null) {
            return "";
        }
        return str;
    }

    public static boolean LIZIZ(int i, List pages) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        if (!(pages instanceof Collection) || !pages.isEmpty()) {
            Iterator it = pages.iterator();
            while (it.hasNext()) {
                if (C1379000lsd.LIZ((C1379050lsi) it.next())) {
                    if (i == 2) {
                        return true;
                    }
                    return false;
                }
            }
        }
        return false;
    }

    public static String LIZ(int i, List pages) {
        boolean z;
        Intrinsics.checkNotNullParameter(pages, "pages");
        if (pages.isEmpty()) {
            return "";
        }
        if (i == 0) {
            return "我的";
        }
        if ((pages instanceof Collection) && pages.isEmpty()) {
            z = false;
        } else {
            Iterator it = pages.iterator();
            while (it.hasNext()) {
                if (C1379000lsd.LIZ((C1379050lsi) it.next())) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (EditorStickerPannelAccessIMSticker.LIZ() && z) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i < 3) {
                        return "";
                    }
                    return LIZJ(i - 1, pages);
                }
                return "表情";
            }
            return LIZJ(i - 1, pages);
        }
        if (i == 1) {
            return LIZJ(0, pages);
        }
        if (i != 2) {
            if (i < 2) {
                return "";
            }
            return LIZJ(i - 1, pages);
        }
        return "表情";
    }
}
