package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.AtomicTaskProvider;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.GrouponLynxEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bRy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978070bRy extends AbstractC978980bTR<Object> {
    public final GrouponLynxEvent LIZLLL;

    @Override // X.InterfaceC979120bTf
    public final String getId() {
        return AtomicTaskProvider.grouponLynxEventTask.getTaskId();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C978070bRy(C978100bS1 builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZLLL = builder.LJIIJJI;
    }

    @Override // X.AbstractC978980bTR, X.InterfaceC979120bTf
    public final void LJIIJ(C979040bTX context) {
        Fragment fragment;
        C977960bRn c977960bRnLIZ;
        MutableLiveData<GrouponLynxEvent> mutableLiveData;
        Intrinsics.checkNotNullParameter(context, "context");
        GrouponLynxEvent grouponLynxEvent = this.LIZLLL;
        if (grouponLynxEvent != null && (fragment = context.LIZIZ) != null && fragment.getActivity() != null && (c977960bRnLIZ = C976230bP0.LIZ(context.LIZIZ)) != null && (mutableLiveData = c977960bRnLIZ.g) != null) {
            mutableLiveData.setValue(grouponLynxEvent);
        }
    }
}
