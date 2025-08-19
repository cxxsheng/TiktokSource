package com.bytedance.android.live.revlink.impl.multianchor.scope;

import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC20941316qO;
import X.InterfaceC21081417Uz;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface MultiLinkAnchorControlScope extends InterfaceC1530005s7 {

    public static final class __ScopeImpl implements MultiLinkAnchorControlScope, InterfaceC21081417Uz<InterfaceC1530005s7> {
        public Object context;
        public Object lifeCycle;
        public Object linkUserCenter;
        public final InterfaceC1530005s7 parentScope;

        public __ScopeImpl(InterfaceC1530005s7 parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            Object obj = C21101717bA.LIZ;
            this.context = obj;
            this.lifeCycle = obj;
            this.linkUserCenter = obj;
            this.parentScope = parentScope;
        }

        public final MultiLinkAnchorControlScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.context == obj) {
                str = "context";
            } else if (this.lifeCycle == obj) {
                str = "lifeCycle";
            } else {
                if (this.linkUserCenter != obj) {
                    return this;
                }
                str = "linkUserCenter";
            }
            throw new UninitializedPropertyAccessException(str);
        }

        @Override // com.bytedance.android.live.revlink.impl.multianchor.scope.MultiLinkAnchorControlScope
        public final Context getContext() {
            return (Context) this.context;
        }

        @Override // com.bytedance.android.live.revlink.impl.multianchor.scope.MultiLinkAnchorControlScope
        public final LifecycleOwner getLifeCycle() {
            return (LifecycleOwner) this.lifeCycle;
        }

        @Override // com.bytedance.android.live.revlink.impl.multianchor.scope.MultiLinkAnchorControlScope
        public final InterfaceC20941316qO getLinkUserCenter() {
            return (InterfaceC20941316qO) this.linkUserCenter;
        }

        @Override // X.InterfaceC21081417Uz
        public final InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }

        public final void setContext(Context context) {
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            this.context = context;
        }

        public final void setLifeCycle(LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "<set-?>");
            this.lifeCycle = lifecycleOwner;
        }

        public final void setLinkUserCenter(InterfaceC20941316qO interfaceC20941316qO) {
            Intrinsics.checkNotNullParameter(interfaceC20941316qO, "<set-?>");
            this.linkUserCenter = interfaceC20941316qO;
        }
    }

    Context getContext();

    LifecycleOwner getLifeCycle();

    InterfaceC20941316qO getLinkUserCenter();
}
