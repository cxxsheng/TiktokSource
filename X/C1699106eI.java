package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayABSToolBarPresenter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06eI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1699106eI extends ReplayABSToolBarPresenter {
    @Override // com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayABSToolBarPresenter
    public final boolean LJFF() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1699106eI(DataCenter dataCenter, LifecycleOwner owner) {
        super(dataCenter, owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }
}
