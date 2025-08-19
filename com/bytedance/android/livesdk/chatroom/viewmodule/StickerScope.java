package com.bytedance.android.livesdk.chatroom.viewmodule;

import X.C21101717bA;
import X.InterfaceC1420350mxK;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public interface StickerScope extends InterfaceC1530005s7 {

    public static final class __ScopeImpl implements StickerScope, InterfaceC21081417Uz<InterfaceC1530005s7> {
        public Object manager;
        public final InterfaceC1530005s7 parentScope;

        public __ScopeImpl(InterfaceC1530005s7 parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.manager = C21101717bA.LIZ;
            this.parentScope = parentScope;
        }

        public final StickerScope __buildScope() {
            if (this.manager == C21101717bA.LIZ) {
                throw new UninitializedPropertyAccessException("manager");
            }
            return this;
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.StickerScope
        public final InterfaceC1420350mxK getManager() {
            return (InterfaceC1420350mxK) this.manager;
        }

        @Override // X.InterfaceC21081417Uz
        public final InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }

        public final void setManager(InterfaceC1420350mxK interfaceC1420350mxK) {
            Intrinsics.checkNotNullParameter(interfaceC1420350mxK, "<set-?>");
            this.manager = interfaceC1420350mxK;
        }
    }

    InterfaceC1420350mxK getManager();
}
