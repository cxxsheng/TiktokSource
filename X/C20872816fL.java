package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.control.dialog.RevLinkDialog;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkPrecisionMatchDataContext;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.16fL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20872816fL {
    public final DataCenter LIZ;
    public final LifecycleOwner LIZIZ;
    public IBaseUser LIZJ;
    public IRoom LIZLLL;
    public String LJ;
    public ILinkerMessage LJFF;
    public int LJI;
    public boolean LJII;
    public PkPrecisionMatchDataContext LJIIIIZZ;

    public final RevLinkDialog LIZ() {
        RevLinkDialog revLinkDialog = new RevLinkDialog();
        revLinkDialog.params = this;
        revLinkDialog.lifecycleOwner = this.LIZIZ;
        revLinkDialog.dataCenter = this.LIZ;
        return revLinkDialog;
    }

    public final RevLinkDialog LIZIZ(int i) {
        RevLinkDialog revLinkDialog = new RevLinkDialog();
        revLinkDialog.params = this;
        revLinkDialog.lifecycleOwner = this.LIZIZ;
        revLinkDialog.dataCenter = this.LIZ;
        revLinkDialog.initialType = i;
        return revLinkDialog;
    }

    public C20872816fL(DataCenter dataCenter, LifecycleOwner lifecycleOwner) {
        this.LIZ = dataCenter;
        this.LIZIZ = lifecycleOwner;
    }
}
