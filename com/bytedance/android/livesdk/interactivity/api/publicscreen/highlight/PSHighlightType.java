package com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight;

import X.InterfaceC1594660rUT;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class PSHighlightType implements InterfaceC1594660rUT {
    public final String LIZ = "";

    @Override // X.InterfaceC1594660rUT
    public long getType() {
        return 0L;
    }

    public static final class CommonHighlightComp extends PSHighlightType {
        public static final Lazy<CommonHighlightComp> LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(281));
        public final long LIZIZ;
        public final String LIZJ;
        public final long LIZLLL;
        public final long LJ;

        public CommonHighlightComp() {
            this(0);
        }

        @Override // X.InterfaceC1594660rUT
        public final long LIZIZ() {
            return this.LIZLLL;
        }

        @Override // X.InterfaceC1594660rUT
        public final long LIZJ() {
            return this.LJ;
        }

        @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.PSHighlightType, X.InterfaceC1594660rUT
        public final String getBizScene() {
            return this.LIZJ;
        }

        @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.PSHighlightType, X.InterfaceC1594660rUT
        public final long getType() {
            return this.LIZIZ;
        }

        public /* synthetic */ CommonHighlightComp(int i) {
            this(-1L, "", 300L, 150L);
        }

        @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.PSHighlightType, X.InterfaceC1594660rUT
        public final boolean LIZ(InterfaceC1594660rUT other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (super.LIZ(other) && this.LIZIZ == other.getType()) {
                return true;
            }
            return false;
        }

        public CommonHighlightComp(long j, String bizScene, long j2, long j3) {
            Intrinsics.checkNotNullParameter(bizScene, "bizScene");
            this.LIZIZ = j;
            this.LIZJ = bizScene;
            this.LIZLLL = j2;
            this.LJ = j3;
        }
    }

    @Override // X.InterfaceC1594660rUT
    public String getBizScene() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1594660rUT
    public boolean LIZ(InterfaceC1594660rUT other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.areEqual(getClass(), other.getClass());
    }
}
