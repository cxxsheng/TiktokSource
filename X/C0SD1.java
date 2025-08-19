package X;

import com.ss.android.vesdk.VEImage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SD1, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SD1 {
    public static final Map<String, LinkedList<C0SD9>> LIZ = new HashMap();

    public static C0SD9 LIZ(boolean z) {
        C0SD4 c0sd4 = new C0SD4();
        Boolean bool = Boolean.TRUE;
        c0sd4.LIZ = bool;
        c0sd4.LIZIZ = new C0SD5();
        VEImage.VEImageInstanceType type = VEImage.VEImageInstanceType.VEImageInstanceTypeNormalDisplay;
        Intrinsics.checkNotNullParameter(type, "type");
        c0sd4.LIZLLL = type;
        c0sd4.LIZJ = bool;
        c0sd4.LJ = Boolean.FALSE;
        c0sd4.LJI = true;
        c0sd4.LJII = z;
        return c0sd4.LIZ();
    }

    public static C0SD9 LIZJ(String session) {
        Intrinsics.checkNotNullParameter(session, "session");
        HashMap map = (HashMap) LIZ;
        if (map.get(session) == null) {
            map.put(session, new LinkedList());
        }
        Object obj = map.get(session);
        Intrinsics.checkNotNull(obj);
        C0SD9 c0sd9 = (C0SD9) ((LinkedList) obj).poll();
        if (c0sd9 == null) {
            return LIZ(false);
        }
        return c0sd9;
    }

    public static void LIZLLL(String session) {
        Intrinsics.checkNotNullParameter(session, "session");
        HashMap map = (HashMap) LIZ;
        if (map.get(session) == null) {
            map.put(session, new LinkedList());
        }
        LinkedList linkedList = (LinkedList) map.get(session);
        if (linkedList == null) {
            linkedList = new LinkedList();
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((C0SD9) it.next()).destory();
        }
        linkedList.clear();
    }

    public static void LIZIZ(C0SD9 iImageEditor, String session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(iImageEditor, "iImageEditor");
        iImageEditor.LJJJ();
        HashMap map = (HashMap) LIZ;
        if (map.get(session) == null) {
            map.put(session, new LinkedList());
        }
        Object obj = map.get(session);
        Intrinsics.checkNotNull(obj);
        ((LinkedList) obj).offer(iImageEditor);
    }
}
