package com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel;

import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface UgcPoolPanelScope extends InterfaceC1530005s7 {

    public static final class __ScopeImpl implements UgcPoolPanelScope, InterfaceC21081417Uz<InterfaceC1530005s7> {
        public Object clickFrom;
        public final InterfaceC1530005s7 parentScope;
        public Object sourceFrom;

        public __ScopeImpl(InterfaceC1530005s7 parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            Object obj = C21101717bA.LIZ;
            this.sourceFrom = obj;
            this.clickFrom = obj;
            this.parentScope = parentScope;
        }

        public final UgcPoolPanelScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.sourceFrom == obj) {
                str = "sourceFrom";
            } else {
                if (this.clickFrom != obj) {
                    return this;
                }
                str = "clickFrom";
            }
            throw new UninitializedPropertyAccessException(str);
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.UgcPoolPanelScope
        public final String getClickFrom() {
            return (String) this.clickFrom;
        }

        @Override // X.InterfaceC21081417Uz
        public final InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.UgcPoolPanelScope
        public final int getSourceFrom() {
            return ((Number) this.sourceFrom).intValue();
        }

        public final void setClickFrom(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.clickFrom = str;
        }

        public final void setSourceFrom(int i) {
            this.sourceFrom = Integer.valueOf(i);
        }
    }

    String getClickFrom();

    int getSourceFrom();
}
