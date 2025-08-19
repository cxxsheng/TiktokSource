package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview;

import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import android.content.Context;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface ReceiverViewScope extends InterfaceC1530005s7 {

    public static final class __ScopeImpl implements ReceiverViewScope, InterfaceC21081417Uz<InterfaceC1530005s7> {
        public Object context;
        public final InterfaceC1530005s7 parentScope;

        public __ScopeImpl(InterfaceC1530005s7 parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.context = C21101717bA.LIZ;
            this.parentScope = parentScope;
        }

        public final ReceiverViewScope __buildScope() {
            if (this.context == C21101717bA.LIZ) {
                throw new UninitializedPropertyAccessException("context");
            }
            return this;
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.ReceiverViewScope
        public final Context getContext() {
            return (Context) this.context;
        }

        @Override // X.InterfaceC21081417Uz
        public final InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }

        public final void setContext(Context context) {
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            this.context = context;
        }
    }

    Context getContext();
}
