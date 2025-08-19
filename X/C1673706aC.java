package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06aC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1673706aC {
    @JvmStatic
    public static C1673606aB LIZ(ToolbarButton button) {
        C1673606aB c1673606aB;
        Intrinsics.checkNotNullParameter(button, "button");
        Map<ToolbarButton, WeakReference<C1673606aB>> map = ExtendedToolbarButton.h;
        Reference reference = (Reference) ((LinkedHashMap) map).get(button);
        if (reference != null && (c1673606aB = (C1673606aB) reference.get()) != null) {
            return c1673606aB;
        }
        C1673606aB c1673606aB2 = new C1673606aB(button);
        map.put(button, new WeakReference<>(c1673606aB2));
        return c1673606aB2;
    }
}
