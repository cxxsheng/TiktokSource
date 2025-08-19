package X;

import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.126n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197438126n extends C123Y {
    public final String b = "CGOrientationProvider";

    public final void LJJJJZI(Function1 updateOrientationCallBack, boolean z) {
        CGRuntimeProvider cGRuntimeProvider;
        C197402125d c197402125d;
        Intrinsics.checkNotNullParameter(updateOrientationCallBack, "updateOrientationCallBack");
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (c197402125d = (C197402125d) cGRuntimeProvider.LJIJ(C197402125d.class)) != null) {
            c197402125d.LIZLLL(Boolean.valueOf(z), updateOrientationCallBack);
        }
    }
}
