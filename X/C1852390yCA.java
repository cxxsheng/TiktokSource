package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.ImSkylightPreloader;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.vh.HViewHolder;
import com.ss.android.ugc.aweme.vh.SkylightComponentRegistryKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yCA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1852390yCA extends HViewHolder {
    public static final /* synthetic */ int f = 0;

    public C1852390yCA() {
        throw null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1852390yCA(ViewGroup parent, View itemView, InterfaceC1852320yC3 outerProvider, Iterable componentList) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(outerProvider, "outerProvider");
        Intrinsics.checkNotNullParameter(componentList, "componentList");
        Iterable<AbstractC1852350yC6<? extends InterfaceC1852290yC0>> iterableLIZ = (Iterable) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(ImSkylightPreloader.LIZIZ);
        if (iterableLIZ != null) {
            IMLog2.LJIIJ(IMModuleTag.TOP_ONLINE, "ImSkylightPreloader getComponents success", null);
        } else {
            IMLog2.LJIIJ(IMModuleTag.TOP_ONLINE, "ImSkylightPreloader getComponents fail", null);
            iterableLIZ = SkylightComponentRegistryKt.LIZ();
        }
        super(parent, itemView, outerProvider, CollectionsKt___CollectionsKt.plus(componentList, (Iterable) iterableLIZ));
    }
}
