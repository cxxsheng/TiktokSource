package X;

import bolts.Task;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zR5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900080zR5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        LIZ("TemplateTagLogger", str, false);
    }

    public static void LIZJ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(str, "str");
        Task.callInBackground(new C0FVF(false, 6, tag, str));
    }

    public static void LIZ(String tag, String str, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(str, "str");
        Task.callInBackground(new C0FVF(z, 4, tag, str));
    }
}
