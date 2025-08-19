package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.LinkDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0BWC, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BWC {
    public final DataCenter LIZ;
    public final LifecycleOwner LIZIZ;

    public final LinkDialog LIZ() {
        LinkDialog linkDialog = new LinkDialog();
        linkDialog.params = this;
        linkDialog.lifecycleOwner = this.LIZIZ;
        linkDialog.dataCenter = this.LIZ;
        return linkDialog;
    }

    public final LinkDialog LIZIZ(int i) {
        LinkDialog linkDialog = new LinkDialog();
        linkDialog.params = this;
        linkDialog.lifecycleOwner = this.LIZIZ;
        linkDialog.dataCenter = this.LIZ;
        linkDialog.initialType = i;
        return linkDialog;
    }

    public C0BWC(DataCenter dataCenter, LifecycleOwner lifecycleOwner) {
        this.LIZ = dataCenter;
        this.LIZIZ = lifecycleOwner;
    }
}
