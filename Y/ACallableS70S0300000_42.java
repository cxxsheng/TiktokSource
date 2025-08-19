package Y;

import X.C19N0;
import X.C20548415Lz;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.graphics.Bitmap;
import com.bytedance.dux.toast.PopupToast;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.MiniAppQrShareDialog;
import com.ss.android.ugc.aweme.sandbox.data.DevelopApp;
import com.ss.android.ugc.aweme.share.ProfileQrShareDialog;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.share.dialog.CommonQrShareDialog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes38.dex */
public class ACallableS70S0300000_42 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final Object call$1(ACallableS70S0300000_42 aCallableS70S0300000_42) {
        return ((MiniAppQrShareDialog) aCallableS70S0300000_42.l0).lambda$saveShareImg$1((InterfaceC1094210eTI) aCallableS70S0300000_42.l1, (Bitmap) aCallableS70S0300000_42.l2);
    }

    public static final Object call$3(ACallableS70S0300000_42 aCallableS70S0300000_42) {
        return ((CommonQrShareDialog) aCallableS70S0300000_42.l0).lambda$saveShareImg$1((InterfaceC1094210eTI) aCallableS70S0300000_42.l1, (Bitmap) aCallableS70S0300000_42.l2);
    }

    public static final Object call$4(ACallableS70S0300000_42 aCallableS70S0300000_42) {
        return ((ProfileQrShareDialog) aCallableS70S0300000_42.l0).lambda$saveShareImg$1((InterfaceC1094210eTI) aCallableS70S0300000_42.l1, (Bitmap) aCallableS70S0300000_42.l2);
    }

    public static final Object call$5(ACallableS70S0300000_42 aCallableS70S0300000_42) {
        return ((com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.share.MiniAppQrShareDialog) aCallableS70S0300000_42.l0).lambda$saveShareImg$1((InterfaceC1094210eTI) aCallableS70S0300000_42.l1, (Bitmap) aCallableS70S0300000_42.l2);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS70S0300000_42 aCallableS70S0300000_42) {
        Object obj = aCallableS70S0300000_42.l0;
        Activity activity = (Activity) aCallableS70S0300000_42.l1;
        OnMicroShareEventListener onMicroShareEventListener = (OnMicroShareEventListener) aCallableS70S0300000_42.l2;
        if (obj instanceof SharePackage) {
            ShareServiceImpl.LIZIZ().miniAppQrCodeShareDoShare(activity, (SharePackage) obj, onMicroShareEventListener);
            return null;
        }
        return null;
    }

    public static final Object call$2(ACallableS70S0300000_42 aCallableS70S0300000_42) {
        C20548415Lz c20548415Lz = (C20548415Lz) aCallableS70S0300000_42.l0;
        List<DevelopApp> list = (List) aCallableS70S0300000_42.l1;
        PopupToast popupToast = (PopupToast) aCallableS70S0300000_42.l2;
        C19N0 c19n0 = c20548415Lz.LIZIZ.d;
        if (list != null) {
            c19n0.b = list;
            c19n0.notifyDataSetChanged();
        } else {
            c19n0.getClass();
        }
        popupToast.hidePopupToast();
        return null;
    }

    public ACallableS70S0300000_42(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
        this.l2 = obj3;
    }
}
