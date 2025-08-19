package X;

import Y.ACallableS0S4201000_22;
import bolts.Task;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0akC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950930akC {
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static void LIZ(int i, String str, String str2, String str3, String isLong, String str4) {
        Intrinsics.checkNotNullParameter(isLong, "isLong");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = str3;
        if (Intrinsics.areEqual("download", str3)) {
            objectRef.element = "download";
            objectRef2.element = null;
        } else {
            objectRef.element = "share";
        }
        Task.callInBackground(new ACallableS0S4201000_22(str, str2, objectRef, isLong, str4, objectRef2, i, 1));
    }
}
