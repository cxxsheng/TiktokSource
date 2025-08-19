package com.bytedance.android.live.xplay.basic;

import X.C1477710oRq;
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

        public __ScopeImpl(InterfaceC1530005s7 parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            Object obj = C21101717bA.LIZ;
            this.newEnv = obj;
            this.instance = obj;
            this.parentScope = parentScope;
        }

        public final XplayScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.newEnv == obj) {
                str = "newEnv";
            } else {
                if (this.instance != obj) {
                    return this;
                }
                str = "instance";
            }
            throw new UninitializedPropertyAccessException(str);
        }

        @Override // com.bytedance.android.live.xplay.basic.XplayScope
        public final InterfaceC651700PaX getInstance() {
            return (InterfaceC651700PaX) this.instance;
        }

        @Override // com.bytedance.android.live.xplay.basic.XplayScope
        public final C1477710oRq getNewEnv() {
            return (C1477710oRq) this.newEnv;
        }

        @Override // X.InterfaceC21081417Uz
        public final InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }

        public final void setInstance(InterfaceC651700PaX interfaceC651700PaX) {
            Intrinsics.checkNotNullParameter(interfaceC651700PaX, "<set-?>");
            this.instance = interfaceC651700PaX;
        }

        public final void setNewEnv(C1477710oRq c1477710oRq) {
            Intrinsics.checkNotNullParameter(c1477710oRq, "<set-?>");
            this.newEnv = c1477710oRq;
        }
    }

    InterfaceC651700PaX getInstance();

    C1477710oRq getNewEnv();
}
