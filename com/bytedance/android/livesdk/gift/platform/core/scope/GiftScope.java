package com.bytedance.android.livesdk.gift.platform.core.scope;

import X.C17G4;
import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import android.content.Context;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public interface GiftScope extends RevenueGlobalScope {
    Context getContext();

    DataCenter getDataCenter();

    C17G4 getRoomContext();

    /* loaded from: classes39.dex */
    public static final class __ScopeImpl implements GiftScope, InterfaceC21081417Uz<RevenueGlobalScope> {
        public Object context;
        public Object dataCenter;
        public final RevenueGlobalScope parentScope;
        public Object roomContext;

        public __ScopeImpl(RevenueGlobalScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            Object obj = C21101717bA.LIZ;
            this.context = obj;
            this.dataCenter = obj;
            this.roomContext = obj;
            this.parentScope = parentScope;
        }

        public final GiftScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.context == obj) {
                str = "context";
            } else if (this.dataCenter == obj) {
                str = "dataCenter";
            } else {
                if (this.roomContext != obj) {
                    return this;
                }
                str = "roomContext";
            }
            throw new UninitializedPropertyAccessException(str);
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope
        public final Context getContext() {
            return (Context) this.context;
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope
        public final DataCenter getDataCenter() {
            return (DataCenter) this.dataCenter;
        }

        @Override // X.InterfaceC21081417Uz
        public final RevenueGlobalScope getParentScope() {
            return this.parentScope;
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope
        public final C17G4 getRoomContext() {
            return (C17G4) this.roomContext;
        }

        public final void setContext(Context context) {
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            this.context = context;
        }

        public final void setDataCenter(DataCenter dataCenter) {
            Intrinsics.checkNotNullParameter(dataCenter, "<set-?>");
            this.dataCenter = dataCenter;
        }

        public final void setRoomContext(C17G4 c17g4) {
            Intrinsics.checkNotNullParameter(c17g4, "<set-?>");
            this.roomContext = c17g4;
        }

        @Override // X.InterfaceC21081417Uz
        public /* bridge */ /* synthetic */ InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }
    }
}
