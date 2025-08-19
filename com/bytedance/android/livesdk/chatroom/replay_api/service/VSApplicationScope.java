package com.bytedance.android.livesdk.chatroom.replay_api.service;

import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public interface VSApplicationScope extends InterfaceC1530005s7 {

    public static final class __ScopeImpl implements VSApplicationScope, InterfaceC21081417Uz<InterfaceC1530005s7> {
        public final InterfaceC1530005s7 parentScope;

        public __ScopeImpl(InterfaceC1530005s7 parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.parentScope = parentScope;
        }

        public final VSApplicationScope __buildScope() {
            return this;
        }

        @Override // X.InterfaceC21081417Uz
        public final InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }
    }
}
