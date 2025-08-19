package com.bytedance.android.livesdk.chatroom.vs_base.base;

import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC1754406nD;
import X.InterfaceC1774706qU;
import X.InterfaceC21081417Uz;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public interface ReplayInteractionFragmentScope extends ReplayFragmentScope {
    Episode getEpisode();

    InterfaceC1774706qU getInteractionFragment();

    int getInteractionFragmentHashCode();

    public static final class __ScopeImpl implements ReplayInteractionFragmentScope, InterfaceC21081417Uz<ReplayFragmentScope> {
        public Object activityContext;
        public Object arguments;
        public Object dataCenter;
        public Object episode;
        public Object fragmentHashCode;
        public Object interactionFragment;
        public Object interactionFragmentHashCode;
        public final ReplayFragmentScope parentScope;
        public Object playFragment;

        public __ScopeImpl(ReplayFragmentScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            Object obj = C21101717bA.LIZ;
            this.interactionFragment = obj;
            this.interactionFragmentHashCode = obj;
            this.episode = obj;
            this.playFragment = parentScope.getPlayFragment();
            this.dataCenter = parentScope.getDataCenter();
            this.fragmentHashCode = Integer.valueOf(parentScope.getFragmentHashCode());
            this.activityContext = parentScope.getActivityContext();
            this.arguments = parentScope.getArguments();
            this.parentScope = parentScope;
        }

        public final ReplayInteractionFragmentScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.interactionFragment == obj) {
                str = "interactionFragment";
            } else if (this.interactionFragmentHashCode == obj) {
                str = "interactionFragmentHashCode";
            } else if (this.episode == obj) {
                str = "episode";
            } else if (this.playFragment == obj) {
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

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayInteractionFragmentScope
        public final Episode getEpisode() {
            return (Episode) this.episode;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope
        public final int getFragmentHashCode() {
            return ((Number) this.fragmentHashCode).intValue();
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayInteractionFragmentScope
        public final InterfaceC1774706qU getInteractionFragment() {
            return (InterfaceC1774706qU) this.interactionFragment;
        }

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayInteractionFragmentScope
        public final int getInteractionFragmentHashCode() {
            return ((Number) this.interactionFragmentHashCode).intValue();
        }

        @Override // X.InterfaceC21081417Uz
        public final ReplayFragmentScope getParentScope() {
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

        public final void setEpisode(Episode episode) {
            Intrinsics.checkNotNullParameter(episode, "<set-?>");
            this.episode = episode;
        }

        public final void setFragmentHashCode(int i) {
            this.fragmentHashCode = Integer.valueOf(i);
        }

        public final void setInteractionFragment(InterfaceC1774706qU interfaceC1774706qU) {
            Intrinsics.checkNotNullParameter(interfaceC1774706qU, "<set-?>");
            this.interactionFragment = interfaceC1774706qU;
        }

        public final void setInteractionFragmentHashCode(int i) {
            this.interactionFragmentHashCode = Integer.valueOf(i);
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
