package X;

import com.bytedance.android.live.core.widget.HSImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zJ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895140zJ7 {
    public static final List<HSImageView> LIZ = new ArrayList();

    public static boolean LIZIZ() {
        if (((ArrayList) LIZ).size() > 0) {
            return true;
        }
        return false;
    }

    public static HSImageView LIZ() {
        ArrayList arrayList = (ArrayList) LIZ;
        if (arrayList.size() == 0) {
            return null;
        }
        return (HSImageView) arrayList.remove(0);
    }

    public static void LIZJ(HSImageView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayList arrayList = (ArrayList) LIZ;
        if (arrayList.size() < 8) {
            arrayList.add(view);
        }
    }
}
