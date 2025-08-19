package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope;

import X.C21101717bA;
import X.InterfaceC1428300nA9;
import X.InterfaceC1469000oDn;
import X.InterfaceC1469380oEP;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import android.content.Context;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public interface MiniAppChooseScope extends InterfaceC1530005s7 {

    public static final class __ScopeImpl implements MiniAppChooseScope, InterfaceC21081417Uz<InterfaceC1530005s7> {
        public Object container;
        public Object context;
        public Object miniAppAnchorService;
        public final InterfaceC1530005s7 parentScope;
        public Object root;

        public __ScopeImpl(InterfaceC1530005s7 parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            Object obj = C21101717bA.LIZ;
            this.miniAppAnchorService = obj;
            this.context = obj;
            this.root = obj;
            this.container = obj;
            this.parentScope = parentScope;
        }

        public final MiniAppChooseScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.miniAppAnchorService == obj) {
                str = "miniAppAnchorService";
            } else if (this.context == obj) {
                str = "context";
            } else if (this.root == obj) {
                str = "root";
            } else {
                if (this.container != obj) {
                    return this;
                }
                str = "container";
            }
            throw new UninitializedPropertyAccessException(str);
        }

        @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope
        public final InterfaceC1428300nA9 getContainer() {
            return (InterfaceC1428300nA9) this.container;
        }

        @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope
        public final Context getContext() {
            return (Context) this.context;
        }

        @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope
        public final InterfaceC1469380oEP getMiniAppAnchorService() {
            return (InterfaceC1469380oEP) this.miniAppAnchorService;
        }

        @Override // X.InterfaceC21081417Uz
        public final InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }

        @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope
        public final InterfaceC1469000oDn getRoot() {
            return (InterfaceC1469000oDn) this.root;
        }

        public final void setContainer(InterfaceC1428300nA9 interfaceC1428300nA9) {
            Intrinsics.checkNotNullParameter(interfaceC1428300nA9, "<set-?>");
            this.container = interfaceC1428300nA9;
        }

        public final void setContext(Context context) {
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            this.context = context;
        }

        public final void setMiniAppAnchorService(InterfaceC1469380oEP interfaceC1469380oEP) {
            Intrinsics.checkNotNullParameter(interfaceC1469380oEP, "<set-?>");
            this.miniAppAnchorService = interfaceC1469380oEP;
        }

        public final void setRoot(InterfaceC1469000oDn interfaceC1469000oDn) {
            this.root = interfaceC1469000oDn;
        }
    }

    InterfaceC1428300nA9 getContainer();

    Context getContext();

    InterfaceC1469380oEP getMiniAppAnchorService();

    InterfaceC1469000oDn getRoot();
}
