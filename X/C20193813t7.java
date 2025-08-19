package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13t7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20193813t7 {
    public static final List<InterfaceC20194413tD> LIZ = new ArrayList();
    public static final WeakHashMap<FragmentActivity, List<InterfaceC20194413tD>> LIZIZ = new WeakHashMap<>();

    public static void LIZ(InterfaceC20194413tD callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList arrayList = (ArrayList) LIZ;
        if (arrayList.contains(callback)) {
            return;
        }
        arrayList.add(callback);
    }

    public static void LIZIZ(FragmentActivity fragmentActivity, Aweme aweme, EntranceParam entranceParam, C1678810tgC status) {
        Intrinsics.checkNotNullParameter(entranceParam, "entranceParam");
        Intrinsics.checkNotNullParameter(status, "status");
        List<InterfaceC20194413tD> listRemove = LIZIZ.remove(fragmentActivity);
        if (listRemove != null) {
            Iterator<T> it = listRemove.iterator();
            while (it.hasNext()) {
                ((InterfaceC20194413tD) it.next()).LIZ(aweme, entranceParam, status);
            }
        }
        C20193413t3.LIZIZ = false;
        ((ArrayList) LIZ).clear();
    }
}
