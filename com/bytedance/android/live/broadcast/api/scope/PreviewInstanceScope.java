package com.bytedance.android.live.broadcast.api.scope;

import X.C21101717bA;
import X.InterfaceC1452270nmo;
import X.InterfaceC1454230npy;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public interface PreviewInstanceScope extends BroadcastInstanceScope {
    InterfaceC1454230npy getPreviewInstance();

    public static final class __ScopeImpl implements PreviewInstanceScope, InterfaceC21081417Uz<BroadcastInstanceScope> {
        public Object broadcastInstance;
        public final BroadcastInstanceScope parentScope;
        public Object previewInstance;

        public __ScopeImpl(BroadcastInstanceScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.previewInstance = C21101717bA.LIZ;
            this.broadcastInstance = parentScope.getBroadcastInstance();
            this.parentScope = parentScope;
        }

        public final PreviewInstanceScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.previewInstance == obj) {
                str = "previewInstance";
            } else {
                if (this.broadcastInstance != obj) {
                    return this;
                }
                str = "broadcastInstance";
            }
            throw new UninitializedPropertyAccessException(str);
        }

        @Override // com.bytedance.android.live.broadcast.api.scope.BroadcastInstanceScope
        public final InterfaceC1452270nmo getBroadcastInstance() {
            return (InterfaceC1452270nmo) this.broadcastInstance;
        }

        @Override // X.InterfaceC21081417Uz
        public final BroadcastInstanceScope getParentScope() {
            return this.parentScope;
        }

        @Override // com.bytedance.android.live.broadcast.api.scope.PreviewInstanceScope
        public final InterfaceC1454230npy getPreviewInstance() {
            return (InterfaceC1454230npy) this.previewInstance;
        }

        public final void setBroadcastInstance(InterfaceC1452270nmo interfaceC1452270nmo) {
            Intrinsics.checkNotNullParameter(interfaceC1452270nmo, "<set-?>");
            this.broadcastInstance = interfaceC1452270nmo;
        }

        public final void setPreviewInstance(InterfaceC1454230npy interfaceC1454230npy) {
            Intrinsics.checkNotNullParameter(interfaceC1454230npy, "<set-?>");
            this.previewInstance = interfaceC1454230npy;
        }

        @Override // X.InterfaceC21081417Uz
        public /* bridge */ /* synthetic */ InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }
    }
}
