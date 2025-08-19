package X;

import android.content.Context;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultMessageTabFlavorService;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yVC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1864190yVC {
    public static InterfaceC1864180yVB LIZ;

    @JvmStatic
    public static final void LIZ(Context context, InterfaceC1721500un3 ripsJoin, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsJoin, "ripsJoin");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.areEqual(CollectionsKt___CollectionsKt.first((List) DefaultMessageTabFlavorService.LJIJI().LJIILIIL()), C1864680yVz.LIZ);
        for (InterfaceC1864180yVB interfaceC1864180yVB : DefaultMessageTabFlavorService.LJIJI().LJIILIIL()) {
            if (interfaceC1864180yVB.LIZ(context, ripsJoin, ripsContext)) {
                LIZ = interfaceC1864180yVB;
                return;
            }
        }
        C559630LqQ.LJFF("bindPage failed", false, false, false, 14);
    }
}
