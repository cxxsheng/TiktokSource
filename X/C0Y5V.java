package X;

import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y5V, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0Y5V extends C0YI6<C0Y0H> {
    public final C0Y5S<C0Y0H, C0Y5T<C0Y0H>, InterfaceC872790Y5q> g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Y5V(CachalotContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Object objLJFF = context.LJFF("CACHALOT_DIGG_MODULE");
        Intrinsics.checkNotNull(objLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.IDiggModule<com.ss.android.ugc.aweme.discover.ui.feedcontainer.image.model.SearchImageStruct, com.ss.android.ugc.aweme.discover.ui.feedcontainer.image.OnDiggUpdateListener<com.ss.android.ugc.aweme.discover.ui.feedcontainer.image.model.SearchImageStruct>, com.ss.android.ugc.aweme.flowfeed.callback.DiggAwemeListener>");
        this.g = (C0Y5S) objLJFF;
    }
}
