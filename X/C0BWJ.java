package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.livepkaudience.dialog.RevLinkDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0BWJ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BWJ {
    public final DataCenter LIZ;
    public final LifecycleOwner LIZIZ;
    public Room LIZJ;
    public int LIZLLL;
    public int LJ;
    public boolean LJFF;
    public String LJI;

    public C0BWJ(DataCenter dataCenter, LifecycleOwner lifecycleOwner) {
        this.LIZ = dataCenter;
        this.LIZIZ = lifecycleOwner;
    }

    public final RevLinkDialog LIZ(int i, int i2, Room room, String str, boolean z) {
        this.LIZLLL = i;
        this.LJI = str;
        this.LJ = i2;
        this.LIZJ = room;
        this.LJFF = z;
        RevLinkDialog revLinkDialog = new RevLinkDialog();
        revLinkDialog.params = this;
        revLinkDialog.lifecycleOwner = this.LIZIZ;
        revLinkDialog.dataCenter = this.LIZ;
        revLinkDialog.initialType = 16;
        return revLinkDialog;
    }
}
