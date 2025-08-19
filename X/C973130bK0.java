package X;

import Y.ACallableS410S0100000_23;
import bolts.Task;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bK0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973130bK0 implements InterfaceC973150bK2 {
    @Override // X.InterfaceC973150bK2
    public final void LIZ(C973240bKB firstTabInfo, C973240bKB secondTabInfo) {
        Intrinsics.checkNotNullParameter(firstTabInfo, "firstTabInfo");
        Intrinsics.checkNotNullParameter(secondTabInfo, "secondTabInfo");
        Task.callInBackground(new ACallableS410S0100000_23(firstTabInfo, 33));
    }
}
