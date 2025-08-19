package X;

import com.ss.ugc.live.sdk.message.data.IMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Lv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21057617Lv implements InterfaceC908010Zcy {
    public final InterfaceC21057717Lw LIZ;

    @Override // X.InterfaceC908010Zcy
    public final String getMessageMethod() {
        return this.LIZ.getMessageMethod();
    }

    @Override // X.InterfaceC908010Zcy
    public final String getTag() {
        return this.LIZ.getTag();
    }

    public C21057617Lv(InterfaceC21057717Lw real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.LIZ = real;
    }

    @Override // X.InterfaceC908010Zcy
    public final void LIZ(IMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ.LIZ((InterfaceC1638720sdX) message);
    }
}
