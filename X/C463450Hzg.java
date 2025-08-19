package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hzg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463450Hzg {
    public static String LIZ() {
        InterfaceC449270Hco interfaceC449270Hco = (InterfaceC449270Hco) C0HKM.LIZ(InterfaceC449270Hco.class);
        if (interfaceC449270Hco == null) {
            C463080Hz5.LJ("AccountHelper", "[getSecUid]return null because IAccountService impl is null");
            return "";
        }
        C463080Hz5.LJ("AccountHelper", Intrinsics.stringPlus("[getSecUid]cur secUid:", interfaceC449270Hco.getSecUid()));
        return interfaceC449270Hco.getSecUid();
    }
}
