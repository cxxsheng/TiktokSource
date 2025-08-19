package X;

import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YI6, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0YI6<DATA> extends AbstractCachalotCard<DATA> {
    public final C0YI7 e;
    public final InterfaceC884600YgJ<?> f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YI6(CachalotContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Object objLJFF = context.LJFF("CACHALOT_AUTOPLAY_MODULE");
        Intrinsics.checkNotNull(objLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.IAutoPlayModule");
        this.e = (C0YI7) objLJFF;
        Object objLJFF2 = context.LJFF("CACHALOT_JUMP_DETAIL");
        Intrinsics.checkNotNull(objLJFF2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.IPageJumpModule<*>");
        this.f = (InterfaceC884600YgJ) objLJFF2;
    }
}
