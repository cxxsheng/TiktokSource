package com.bytedance.android.livesdk.gift.platform.core.scope;

import X.C17G4;
import X.C1919790zws;
import X.C21101717bA;
import X.C346201Fx;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import android.content.Context;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface VSGiftPanelScope extends GiftScope {
    C1919790zws getLocationInfo();

    C346201Fx getOpenParams();

    public static final class __ScopeImpl implements VSGiftPanelScope, InterfaceC21081417Uz<GiftScope> {
        public Object context;
        public Object dataCenter;
        public Object locationInfo;
        public Object openParams;
        public final GiftScope parentScope;
        public Object roomContext;

        public __ScopeImpl(GiftScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            Object obj = C21101717bA.LIZ;
            this.openParams = obj;
            this.locationInfo = obj;
            this.context = parentScope.getContext();
            this.dataCenter = parentScope.getDataCenter();
            this.roomContext = parentScope.getRoomContext();
            this.parentScope = parentScope;
        }

        public final VSGiftPanelScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.openParams == obj) {
                str = "openParams";
            } else if (this.locationInfo == obj) {
                str = "locationInfo";
            } else if (this.context == obj) {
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

        @Override // com.bytedance.android.livesdk.gift.platform.core.scope.VSGiftPanelScope
        public final C1919790zws getLocationInfo() {
            return (C1919790zws) this.locationInfo;
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.scope.VSGiftPanelScope
        public final C346201Fx getOpenParams() {
            return (C346201Fx) this.openParams;
        }

        @Override // X.InterfaceC21081417Uz
        public final GiftScope getParentScope() {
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

        public final void setLocationInfo(C1919790zws c1919790zws) {
            Intrinsics.checkNotNullParameter(c1919790zws, "<set-?>");
            this.locationInfo = c1919790zws;
        }

        public final void setOpenParams(C346201Fx c346201Fx) {
            Intrinsics.checkNotNullParameter(c346201Fx, "<set-?>");
            this.openParams = c346201Fx;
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
