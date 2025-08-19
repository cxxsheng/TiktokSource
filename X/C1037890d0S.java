package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d0S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037890d0S {
    public static String LIZ(String justSaw) {
        Intrinsics.checkNotNullParameter(justSaw, "justSaw");
        if (!Intrinsics.areEqual(justSaw, "up") && !Intrinsics.areEqual(justSaw, "down")) {
            return "post_comment";
        }
        return "exit_pic_inflow";
    }
}
