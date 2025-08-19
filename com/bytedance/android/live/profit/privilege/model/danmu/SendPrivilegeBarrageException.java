package com.bytedance.android.live.profit.privilege.model.danmu;

import X.C1603710rj4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SendPrivilegeBarrageException extends Exception {
    public static final C1603710rj4 Companion = new Object() { // from class: X.0rj4
    };
    public final int reason;

    public final int getReason() {
        return this.reason;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendPrivilegeBarrageException(int i, String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
        this.reason = i;
    }
}
