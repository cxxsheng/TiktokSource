package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.AtomicTaskProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.common.innerpush.model.GrouponInnerPushStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bSJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978280bSJ extends AbstractC977890bRg {
    public final C978310bSM LIZLLL;

    @Override // X.InterfaceC979120bTf
    public final String getId() {
        return AtomicTaskProvider.grouponInnerPushTask.getTaskId();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C978280bSJ(C978200bSB builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZLLL = builder.LJIIJJI;
    }

    @Override // X.AbstractC978980bTR, X.InterfaceC979120bTf
    public final void LJIIJ(C979040bTX context) {
        C977960bRn c977960bRnLIZ;
        MutableLiveData<C978310bSM> mutableLiveData;
        Intrinsics.checkNotNullParameter(context, "context");
        Fragment fragment = context.LIZIZ;
        if (fragment != null && C978920bTL.LIZJ(fragment) && (c977960bRnLIZ = C976230bP0.LIZ(fragment)) != null && (mutableLiveData = c977960bRnLIZ.k) != null) {
            C635702Tg.LIZ(mutableLiveData, this.LIZLLL);
        }
    }

    @Override // X.AbstractC978980bTR, X.InterfaceC979120bTf
    public final void LJFF(C979040bTX context, C979010bTU checkResult) {
        long j;
        String moduleType;
        GrouponInnerPushStruct grouponInnerPushStructLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkResult, "checkResult");
        super.LJFF(context, checkResult);
        NearbyPageType nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
        C978310bSM c978310bSM = this.LIZLLL;
        if (c978310bSM != null) {
            j = c978310bSM.LIZIZ;
        } else {
            j = 0;
        }
        if (c978310bSM != null && (grouponInnerPushStructLIZ = c978310bSM.LIZ()) != null) {
            moduleType = grouponInnerPushStructLIZ.getModuleType();
        } else {
            moduleType = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("atomic_task_failed_");
        sb.append(checkResult.LIZJ);
        C978320bSN.LIZ(nearbyPageType, j, "trigger", moduleType, StringBuilderCache.release(sb));
    }
}
