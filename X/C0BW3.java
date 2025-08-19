package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.liveinteract.linkpanel.dialog.LinkPanelManageDialog;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;

/* renamed from: X.0BW3, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BW3 {
    public final DataCenter LIZ;
    public final LifecycleOwner LIZIZ;
    public final Runnable LIZJ;
    public IRoom LIZLLL;
    public int LJ;
    public int LJFF;
    public String LJI;
    public IRoom LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public List<ILinkmicInteractItem> LJIIJJI;
    public String LJIIL;
    public int LJIILIIL;

    public final LinkPanelManageDialog LIZ(int i) {
        LinkPanelManageDialog linkPanelManageDialog = new LinkPanelManageDialog();
        linkPanelManageDialog.params = this;
        linkPanelManageDialog.lifecycleOwner = this.LIZIZ;
        linkPanelManageDialog.dataCenter = this.LIZ;
        linkPanelManageDialog.initialType = i;
        linkPanelManageDialog.destroyCallback = this.LIZJ;
        return linkPanelManageDialog;
    }

    public C0BW3(DataCenter dataCenter, LifecycleOwner lifecycleOwner, Runnable runnable) {
        this.LIZ = dataCenter;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = runnable;
    }
}
