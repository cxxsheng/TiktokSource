package com.bytedance.android.livesdk.gift.platform.core.scope;

import X.C17G4;
import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public interface GiftPanelScope extends GiftScope {
    Bundle getGiftLogExtra();

    LocateGiftInfo getLocateGiftInfo();

    /* loaded from: classes39.dex */
    public static final class __ScopeImpl implements GiftPanelScope, InterfaceC21081417Uz<GiftScope> {
        public Object context;
        public Object dataCenter;
        public Object giftLogExtra;
        public Object locateGiftInfo;
        public final GiftScope parentScope;
        public Object roomContext;

        public __ScopeImpl(GiftScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            Object obj = C21101717bA.LIZ;
            this.locateGiftInfo = obj;
            this.giftLogExtra = obj;
            this.context = parentScope.getContext();
            this.dataCenter = parentScope.getDataCenter();
            this.roomContext = parentScope.getRoomContext();
            this.parentScope = parentScope;
        }

        public final GiftPanelScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.locateGiftInfo == obj) {
                str = "locateGiftInfo";
            } else if (this.giftLogExtra == obj) {
                str = "giftLogExtra";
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

        @Override // com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope
        public final Bundle getGiftLogExtra() {
            return (Bundle) this.giftLogExtra;
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope
        public final LocateGiftInfo getLocateGiftInfo() {
            return (LocateGiftInfo) this.locateGiftInfo;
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

        public final void setGiftLogExtra(Bundle bundle) {
            this.giftLogExtra = bundle;
        }

        public final void setLocateGiftInfo(LocateGiftInfo locateGiftInfo) {
            Intrinsics.checkNotNullParameter(locateGiftInfo, "<set-?>");
            this.locateGiftInfo = locateGiftInfo;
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
