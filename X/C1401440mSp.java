package X;

import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.blur.GaussianBlurView;

/* renamed from: X.0mSp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401440mSp extends DummyImageDisplayListener {
    public long LIZIZ;
    public boolean LIZJ;
    public String LIZLLL = "";
    public final /* synthetic */ C1401360mSh LJ;
    public final /* synthetic */ GaussianBlurView LJFF;

    public C1401440mSp(C1401360mSh c1401360mSh, GaussianBlurView gaussianBlurView) {
        this.LJ = c1401360mSh;
        this.LJFF = gaussianBlurView;
    }

    @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onStart(Uri uri, View view) {
        InterfaceC1214770hbk interfaceC1214770hbkLIZ;
        this.LIZIZ = System.nanoTime();
        this.LIZLLL = C2319041FjH.LIZIZ.LJI(this.LJ.LIZLLL);
        boolean zLJIIIIZZ = false;
        if (uri != null && (interfaceC1214770hbkLIZ = Lighten.LIZ()) != null) {
            zLJIIIIZZ = interfaceC1214770hbkLIZ.LJIIIIZZ(uri);
        }
        this.LIZJ = zLJIIIIZZ;
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onFailed(Uri uri, View view, Throwable th) throws Resources.NotFoundException {
        Resources resources;
        if (view != null && (resources = view.getResources()) != null) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060ceb);
            SmartImageView maskBgView = this.LJFF.getMaskBgView();
            if (maskBgView != null) {
                maskBgView.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            }
        }
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
        C0O64.LIZIZ(this.LJ.LIZ, this.LIZIZ, uri, this.LIZJ, this.LIZLLL);
    }
}
