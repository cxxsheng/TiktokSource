package com.bytedance.android.live.broadcastgame.xplay;

import X.C1461840o2F;
import X.C1464610o6i;
import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import X.InterfaceC651700PaX;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public interface XplayScope extends InterfaceC1530005s7 {

    public static final class __ScopeImpl implements XplayScope, InterfaceC21081417Uz<InterfaceC1530005s7> {
        public Object instance;
        public Object newEnv;
        public final InterfaceC1530005s7 parentScope;
        public Object xplayInternalContext;

        public __ScopeImpl(InterfaceC1530005s7 parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            Object obj = C21101717bA.LIZ;
            this.newEnv = obj;
            this.instance = obj;
            this.xplayInternalContext = obj;
            this.parentScope = parentScope;
        }

        public final XplayScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.newEnv == obj) {
                str = "newEnv";
            } else if (this.instance == obj) {
                str = "instance";
            } else {
                if (this.xplayInternalContext != obj) {
                    return this;
                }
                str = "xplayInternalContext";
            }
            throw new UninitializedPropertyAccessException(str);
        }

        @Override // com.bytedance.android.live.broadcastgame.xplay.XplayScope
        public final InterfaceC651700PaX getInstance() {
            return (InterfaceC651700PaX) this.instance;
        }

        @Override // com.bytedance.android.live.broadcastgame.xplay.XplayScope
        public final C1464610o6i getNewEnv() {
            return (C1464610o6i) this.newEnv;
        }

        @Override // X.InterfaceC21081417Uz
        public final InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }

        @Override // com.bytedance.android.live.broadcastgame.xplay.XplayScope
        public final C1461840o2F getXplayInternalContext() {
            return (C1461840o2F) this.xplayInternalContext;
        }

        public final void setInstance(InterfaceC651700PaX interfaceC651700PaX) {
            Intrinsics.checkNotNullParameter(interfaceC651700PaX, "<set-?>");
            this.instance = interfaceC651700PaX;
        }

        public final void setNewEnv(C1464610o6i c1464610o6i) {
            Intrinsics.checkNotNullParameter(c1464610o6i, "<set-?>");
            this.newEnv = c1464610o6i;
        }

        public final void setXplayInternalContext(C1461840o2F c1461840o2F) {
            Intrinsics.checkNotNullParameter(c1461840o2F, "<set-?>");
            this.xplayInternalContext = c1461840o2F;
        }
    }

    InterfaceC651700PaX getInstance();

    C1464610o6i getNewEnv();

    C1461840o2F getXplayInternalContext();
}
