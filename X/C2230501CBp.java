package X;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;

/* renamed from: X.1CBp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2230501CBp {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL = true;
    public View LJ;
    public ImageView LJFF;
    public ImageView LJI;
    public String LJII;
    public InterfaceC1219010hia LJIIIIZZ;
    public String LJIIIZ;

    public final void LIZIZ() {
        if (!this.LIZLLL && this.LIZJ && !this.LIZIZ) {
            C496360JRv.LJIJJ(this.LJI, 0);
        } else {
            C496360JRv.LJIJJ(this.LJI, 4);
        }
    }

    public final void LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            C496360JRv.LJIJJ(this.LJFF, 4);
            return;
        }
        C496360JRv.LJIJJ(this.LJFF, 0);
        if (str.equals(this.LJII)) {
            return;
        }
        this.LJII = str;
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(str));
        bdpLoadImageOptions.into(this.LJFF);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.LJ.getContext(), bdpLoadImageOptions);
    }
}
