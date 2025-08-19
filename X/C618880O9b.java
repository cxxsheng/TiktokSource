package X;

import bolts.Task;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O9b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C618880O9b {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "str");
        Task.callInBackground(new CallableC618870O9a(z, "DynamicPopView", str));
    }
}
