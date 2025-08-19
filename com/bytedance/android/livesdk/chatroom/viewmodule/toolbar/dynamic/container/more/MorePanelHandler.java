package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.more;

import X.AbstractC1941107cE;
import X.AbstractC1953007e9;
import X.C06PF;
import X.C078V;
import X.C078W;
import X.C1888507Lc;
import X.C1953107eA;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ContainerContextEnv;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MorePanelHandler extends AbstractC1953007e9 {
    public final boolean e;
    public final Lazy f;

    @Override // X.AbstractC1953007e9
    public final boolean LJIILIIL() {
        return true;
    }

    @Override // X.AbstractC1953007e9
    public final void LJIJ(C1888507Lc data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC1953407eD
    public final C078W LJIIIZ(int i) {
        return this.b.get(Integer.valueOf(i));
    }

    @Override // X.AbstractC1953007e9
    public final void LJIIZILJ(C1888507Lc data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C078W c078wRemove = this.b.remove(Integer.valueOf(data.LIZ));
        if (c078wRemove != null) {
            ((C078V) this.f.getValue()).LJJIIZ(data, c078wRemove);
        }
        LJIILLIIL(data, false);
    }

    @Override // X.AbstractC1953007e9
    public final boolean LJIILJJIL(C1888507Lc data) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        int i = data.LIZ;
        if (this.e && !C1953107eA.LIZ.contains(Integer.valueOf(i))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not move ");
            sb.append(data);
            sb.append(" to more panel");
            LJIILL(StringBuilderCache.release(sb));
            return false;
        }
        AbstractC1941107cE abstractC1941107cED3 = this.a.D3(i);
        if (abstractC1941107cED3 == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(data);
            sb2.append(" can't find config");
            LJIILL(StringBuilderCache.release(sb2));
            return false;
        }
        ToolbarButton toolbarButtonLJIIJJI = abstractC1941107cED3.LJIIJJI(this.c, true);
        if (toolbarButtonLJIIJJI == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(toolbarButtonLJIIJJI);
            sb3.append(" can't find ToolbarButton");
            LJIILL(StringBuilderCache.release(sb3));
            return false;
        }
        C078W c078wLJIIL = LJIIL(data);
        if (c078wLJIIL != null && !(c078wLJIIL instanceof C06PF)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("load ");
            sb4.append(data);
            sb4.append(" behavior ");
            if (this.e) {
                str = "for move";
            } else {
                str = "";
            }
            sb4.append(str);
            LJIILL(StringBuilderCache.release(sb4));
            this.b.put(Integer.valueOf(i), c078wLJIIL);
            ((C078V) this.f.getValue()).LJJ(data, c078wLJIIL);
            LJIILLIIL(data, true);
            return true;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(data);
        sb5.append(" behavior is null.");
        LJIILL(StringBuilderCache.release(sb5));
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MorePanelHandler(boolean z, ContainerContextEnv env) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        this.e = z;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(215));
    }
}
