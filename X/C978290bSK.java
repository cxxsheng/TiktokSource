package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.AtomicTaskProvider;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bSK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978290bSK extends AbstractC977890bRg {
    public final ElementGuideBubbleStruct LIZLLL;

    @Override // X.InterfaceC979120bTf
    public final String getId() {
        return AtomicTaskProvider.grouponElementGuideBubbleTask.getTaskId();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C978290bSK(C978180bS9 builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZLLL = builder.LJIIJJI;
    }

    @Override // X.AbstractC978980bTR, X.InterfaceC979120bTf
    public final void LJIIJ(C979040bTX context) {
        C977960bRn c977960bRnLIZ;
        MutableLiveData<ElementGuideBubbleStruct> mutableLiveData;
        Intrinsics.checkNotNullParameter(context, "context");
        Fragment fragment = context.LIZIZ;
        if (fragment != null && C978920bTL.LIZJ(fragment) && (c977960bRnLIZ = C976230bP0.LIZ(fragment)) != null && (mutableLiveData = c977960bRnLIZ.i) != null) {
            C635702Tg.LIZ(mutableLiveData, this.LIZLLL);
        }
    }

    @Override // X.AbstractC978980bTR, X.InterfaceC979120bTf
    public final void LJFF(C979040bTX context, C979010bTU checkResult) {
        NearbyPageType nearbyPageType;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkResult, "checkResult");
        super.LJFF(context, checkResult);
        Fragment fragment = context.LIZIZ;
        if (fragment != null && C978920bTL.LIZJ(fragment) && (nearbyPageType = C978300bSL.LIZ(fragment).a) != null) {
            ElementGuideBubbleStruct elementGuideBubbleStruct = this.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("atomic_task_failed_");
            sb.append(checkResult.LIZJ);
            C983970bbU.LJFF(nearbyPageType, elementGuideBubbleStruct, StringBuilderCache.release(sb));
        }
    }
}
