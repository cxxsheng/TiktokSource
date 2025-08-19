package X;

import com.bytedance.android.live.liveinteract.playmode.IncompatibleTag;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Buh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307480Buh {
    public static final /* synthetic */ int LIZ = 0;

    public static C307440Bud LIZ(IncompatibleTag tag, C307420Bub info, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(info, "info");
        if (arrayList == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C307490Bui c307490Bui = (C307490Bui) next;
            if (c307490Bui.LIZ == tag) {
                map.put(Integer.valueOf(c307490Bui.LIZIZ), c307490Bui.LIZJ);
            }
        }
        if (map.size() == 0) {
            return null;
        }
        return new C307440Bud(tag, info, map);
    }
}
