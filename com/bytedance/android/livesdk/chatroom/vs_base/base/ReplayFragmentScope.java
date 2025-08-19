package com.bytedance.android.livesdk.chatroom.vs_base.base;

import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC1754406nD;
import X.InterfaceC21081417Uz;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public interface ReplayFragmentScope extends VSApplicationScope {
    FragmentActivity getActivityContext();

    Bundle getArguments();

    DataCenter getDataCenter();

    int getFragmentHashCode();

    InterfaceC1754406nD getPlayFragment();

    public static final class __ScopeImpl implements ReplayFragmentScope, InterfaceC21081417Uz<VSApplicationScope> {
        public Object activityContext;
        public Object arguments;
        public Object dataCenter;
        public Object fragmentHashCode;
        public final VSApplicationScope parentScope;
        public Object playFragment;

        public __ScopeImpl(VSApplicationScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            Object obj = C21101717bA.LIZ;
            this.playFragment = obj;
            this.dataCenter = obj;
            this.fragmentHashCode = obj;
            this.activityContext = obj;
            this.arguments = obj;
            this.parentScope = parentScope;
        }

        public final ReplayFragmentScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.playFragment == obj) {
                str = "playFragment";
            } else if (this.dataCenter == obj) {
                str = "dataCenter";
            } else if (this.fragmentHashCode == obj) {
                str = "fragmentHashCode";
            } else if (this.activityContext == obj) {
                str = "activityContext";
            } else {
                if (this.arguments != obj) {
                    return this;
                }
                str = "arguments";
            }
            throw new UninitializedPropertyAccessException(str);
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope
        public final FragmentActivity getActivityContext() {
            return (FragmentActivity) this.activityContext;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope
        public final Bundle getArguments() {
            return (Bundle) this.arguments;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope
        public final DataCenter getDataCenter() {
            return (DataCenter) this.dataCenter;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope
        public final int getFragmentHashCode() {
            return ((Number) this.fragmentHashCode).intValue();
        }

        @Override // X.InterfaceC21081417Uz
        public final VSApplicationScope getParentScope() {
            return this.parentScope;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope
        public final InterfaceC1754406nD getPlayFragment() {
            return (InterfaceC1754406nD) this.playFragment;
        }

        public final void setActivityContext(FragmentActivity fragmentActivity) {
            this.activityContext = fragmentActivity;
        }

        public final void setArguments(Bundle bundle) {
            this.arguments = bundle;
        }

        public final void setDataCenter(DataCenter dataCenter) {
            Intrinsics.checkNotNullParameter(dataCenter, "<set-?>");
            this.dataCenter = dataCenter;
        }

        public final void setFragmentHashCode(int i) {
            this.fragmentHashCode = Integer.valueOf(i);
        }

        public final void setPlayFragment(InterfaceC1754406nD interfaceC1754406nD) {
            Intrinsics.checkNotNullParameter(interfaceC1754406nD, "<set-?>");
            this.playFragment = interfaceC1754406nD;
        }

        @Override // X.InterfaceC21081417Uz
        public /* bridge */ /* synthetic */ InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }
    }
}
