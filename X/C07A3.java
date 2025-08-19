package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07A3, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07A3<T> implements Comparator {
    public static final C07A3<T> a = new C07A3<>();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        ExtendedToolbarButton icon1 = (ExtendedToolbarButton) obj;
        ExtendedToolbarButton icon2 = (ExtendedToolbarButton) obj2;
        Intrinsics.checkNotNullParameter(icon1, "icon1");
        Intrinsics.checkNotNullParameter(icon2, "icon2");
        long j = icon1.c;
        long j2 = icon2.c;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        return 0;
    }
}
