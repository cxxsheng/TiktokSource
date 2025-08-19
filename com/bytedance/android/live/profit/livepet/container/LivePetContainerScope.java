package com.bytedance.android.live.profit.livepet.container;

import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface LivePetContainerScope extends InterfaceC1530005s7 {

    public static final class __ScopeImpl implements LivePetContainerScope, InterfaceC21081417Uz<InterfaceC1530005s7> {
        public Object dataCenter;
        public final InterfaceC1530005s7 parentScope;
        public Object widget;

        public __ScopeImpl(InterfaceC1530005s7 parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            Object obj = C21101717bA.LIZ;
            this.dataCenter = obj;
            this.widget = obj;
            this.parentScope = parentScope;
        }

        public final LivePetContainerScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.dataCenter == obj) {
                str = "dataCenter";
            } else {
                if (this.widget != obj) {
                    return this;
                }
                str = "widget";
            }
            throw new UninitializedPropertyAccessException(str);
        }

        @Override // com.bytedance.android.live.profit.livepet.container.LivePetContainerScope
        public final DataCenter getDataCenter() {
            return (DataCenter) this.dataCenter;
        }

        @Override // X.InterfaceC21081417Uz
        public final InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }

        @Override // com.bytedance.android.live.profit.livepet.container.LivePetContainerScope
        public final LivePetContainerWidget getWidget() {
            return (LivePetContainerWidget) this.widget;
        }

        public final void setDataCenter(DataCenter dataCenter) {
            Intrinsics.checkNotNullParameter(dataCenter, "<set-?>");
            this.dataCenter = dataCenter;
        }

        public final void setWidget(LivePetContainerWidget livePetContainerWidget) {
            Intrinsics.checkNotNullParameter(livePetContainerWidget, "<set-?>");
            this.widget = livePetContainerWidget;
        }
    }

    DataCenter getDataCenter();

    LivePetContainerWidget getWidget();
}
