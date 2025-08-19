package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06QD, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06QD {
    public static final List<ExtendedToolbarButton> LIZ(List<? extends ToolbarButton> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends ToolbarButton> it = list.iterator();
        while (it.hasNext()) {
            ExtendedToolbarButton extendedToolbarButtonExtended = it.next().extended();
            Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
            arrayList.add(extendedToolbarButtonExtended);
        }
        return arrayList;
    }
}
