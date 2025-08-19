package Y;

import X.C0OP7;
import X.C1585380rFV;
import X.C16MN;
import X.C16T5;
import X.C20594315bW;
import X.C20596715bu;
import X.C20597215bz;
import X.C20597315c0;
import X.C20728915xE;
import X.C20729015xF;
import X.InterfaceC1902420zUr;
import X.InterfaceC1913620zmv;
import X.InterfaceC20595015bd;
import X.InterfaceC20610315e6;
import X.InterfaceC20730115xQ;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.livesdk.livecommerce.broadcast.bindcoupon.ui.ECBindCouponFragment;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.locallife.live.controller.LiveLocalLifeRefluxController;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPanelContext;
import com.ss.android.ugc.aweme.feed.share.video.SharePrivacyVideoApi;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.search.vision.share.SharePanelFragmentImpl;
import com.ss.android.ugc.aweme.share.IScreenshotCommonModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public class AConsumerS287S0200000_42 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void accept$9(AConsumerS287S0200000_42 aConsumerS287S0200000_42, Object obj) {
        ((ECBindCouponFragment) aConsumerS287S0200000_42.l0).lambda$queryCouponInfo$0((InterfaceC20595015bd) aConsumerS287S0200000_42.l1, (C20594315bW) obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
        }
    }

    public static final void accept$3(AConsumerS287S0200000_42 aConsumerS287S0200000_42, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "领券接口错误";
        }
        ((LiveLocalLifeRefluxController) aConsumerS287S0200000_42.l0).LJIJ(message, (HashMap) aConsumerS287S0200000_42.l1);
    }

    public static final void accept$4(AConsumerS287S0200000_42 aConsumerS287S0200000_42, Object obj) {
        C16MN.LIZ.remove((InterfaceC1913620zmv) aConsumerS287S0200000_42.l0);
        Function1 function1 = (Function1) aConsumerS287S0200000_42.l1;
        if (function1 != null) {
            function1.invoke(obj);
        }
    }

    public static final void accept$0(AConsumerS287S0200000_42 aConsumerS287S0200000_42, Object obj) {
        InterfaceC1902420zUr<C20597215bz> interfaceC1902420zUr;
        C20596715bu c20596715bu = (C20596715bu) aConsumerS287S0200000_42.l0;
        Context context = (Context) aConsumerS287S0200000_42.l1;
        Throwable th = (Throwable) obj;
        WeakReference<InterfaceC1902420zUr<C20597215bz>> weakReference = c20596715bu.LIZIZ;
        if (weakReference != null) {
            interfaceC1902420zUr = weakReference.get();
        } else {
            interfaceC1902420zUr = null;
        }
        c20596715bu.LIZ = 1;
        if (interfaceC1902420zUr != null) {
            interfaceC1902420zUr.onError(th);
        }
        if (context != null) {
            C0OP7.LJIILLIIL(context, PluginResourcesKt.string(context, R.string.__res_0x7f11287e));
        }
    }

    public static final void accept$1(AConsumerS287S0200000_42 aConsumerS287S0200000_42, Object obj) {
        InterfaceC1902420zUr<C20597315c0> interfaceC1902420zUr;
        C20596715bu c20596715bu = (C20596715bu) aConsumerS287S0200000_42.l0;
        Context context = (Context) aConsumerS287S0200000_42.l1;
        C20597315c0 c20597315c0 = (C20597315c0) obj;
        if (c20596715bu.LIZJ.get() != null) {
            interfaceC1902420zUr = c20596715bu.LIZJ.get();
        } else {
            interfaceC1902420zUr = null;
        }
        c20596715bu.LIZ = 1;
        if (c20597315c0.statusCode == 0) {
            c20596715bu.LJ = c20597315c0.c;
            if (interfaceC1902420zUr != null) {
                interfaceC1902420zUr.onSuccess(c20597315c0);
                return;
            }
            return;
        }
        if (interfaceC1902420zUr != null) {
            interfaceC1902420zUr.onError(null);
        }
        C0OP7.LJIILLIIL(context, c20597315c0.statusMessage);
    }

    public static final void accept$2(AConsumerS287S0200000_42 aConsumerS287S0200000_42, Object obj) {
        InterfaceC1902420zUr<C20597315c0> interfaceC1902420zUr;
        C20596715bu c20596715bu = (C20596715bu) aConsumerS287S0200000_42.l0;
        Context context = (Context) aConsumerS287S0200000_42.l1;
        Throwable th = (Throwable) obj;
        if (c20596715bu.LIZJ.get() != null) {
            interfaceC1902420zUr = c20596715bu.LIZJ.get();
        } else {
            interfaceC1902420zUr = null;
        }
        c20596715bu.LIZ = 1;
        if (interfaceC1902420zUr != null) {
            interfaceC1902420zUr.onError(th);
        }
        if (context != null) {
            C0OP7.LJIILLIIL(context, PluginResourcesKt.string(context, R.string.__res_0x7f11287e));
        }
    }

    public static final void accept$6(AConsumerS287S0200000_42 aConsumerS287S0200000_42, Object obj) {
        List list = (List) aConsumerS287S0200000_42.l0;
        InterfaceC20610315e6 interfaceC20610315e6 = (InterfaceC20610315e6) aConsumerS287S0200000_42.l1;
        List<C1585380rFV> list2 = (List) obj;
        if (list.size() == list2.size()) {
            for (int i = 0; i < list2.size(); i++) {
                C1585380rFV c1585380rFV = list2.get(i);
                ((Boolean) list.get(i)).booleanValue();
                c1585380rFV.getClass();
            }
        }
        interfaceC20610315e6.onLoadSuccess(list2);
    }

    public static final void accept$7(AConsumerS287S0200000_42 aConsumerS287S0200000_42, Object obj) {
        SharePackage sharePackage;
        Bundle extras;
        Pair pair = (Pair) obj;
        Bitmap bitmap = (Bitmap) pair.getFirst();
        Bitmap bitmap2 = (Bitmap) pair.getSecond();
        IScreenshotCommonModel outsideQrCodeModel = ((ScreenshotPanelContext) aConsumerS287S0200000_42.l0).getOutsideQrCodeModel();
        if (outsideQrCodeModel != null && (sharePackage = outsideQrCodeModel.getSharePackage()) != null && (extras = sharePackage.getExtras()) != null) {
            SharePanelFragmentImpl sharePanelFragmentImpl = (SharePanelFragmentImpl) aConsumerS287S0200000_42.l1;
            extras.putParcelable("origin_pic", bitmap);
            extras.putParcelable("dest_pic", bitmap2);
            extras.putBoolean("screenshot_share_outside", true);
            extras.putString("file_path", sharePanelFragmentImpl.filePath);
        }
    }

    public static final void accept$5(AConsumerS287S0200000_42 aConsumerS287S0200000_42, Object obj) {
        C16T5 c16t5 = (C16T5) aConsumerS287S0200000_42.l0;
        View view = (View) aConsumerS287S0200000_42.l1;
        if (c16t5.LIZIZ.LJIJJLI()) {
            int width = view.getWidth();
            int height = view.getHeight();
            int i = c16t5.LJI;
            int i2 = c16t5.LJII;
            Rect rect = new Rect(i, i2, width + i, height + i2);
            if (rect.isEmpty()) {
                c16t5.LIZJ.LJIJI(2, rect);
                return;
            }
            Rect rect2 = c16t5.LJ;
            if (rect.left >= rect2.left && rect.top >= rect2.top && rect.right <= rect2.right && rect.bottom <= rect2.bottom) {
                return;
            }
            c16t5.LIZJ.LJIJI(1, rect);
            return;
        }
        c16t5.LIZJ.LJIJI(0, null);
    }

    public static final void accept$8(AConsumerS287S0200000_42 aConsumerS287S0200000_42, Object obj) {
        String msg;
        C20728915xE c20728915xE = (C20728915xE) aConsumerS287S0200000_42.l0;
        InterfaceC20730115xQ interfaceC20730115xQ = (InterfaceC20730115xQ) aConsumerS287S0200000_42.l1;
        SharePrivacyVideoApi.PrivacyVideoResponse privacyVideoResponse = (SharePrivacyVideoApi.PrivacyVideoResponse) obj;
        c20728915xE.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resp");
        sb.append(privacyVideoResponse);
        sb.append("resp status");
        sb.append(privacyVideoResponse.getStatus());
        CrashlyticsWrapper.log("download_test", StringBuilderCache.release(sb));
        if (privacyVideoResponse.getStatus() != 0) {
            ((C20729015xF) interfaceC20730115xQ).LIZ(false);
            if (!TextUtils.isEmpty(privacyVideoResponse.getMsg())) {
                msg = privacyVideoResponse.getMsg();
            } else {
                msg = "该视频已删除";
            }
            DuxToast.showFailToast(C20728915xE.LJIIIZ(), msg);
            return;
        }
        ((C20729015xF) interfaceC20730115xQ).LIZ(true);
    }

    public AConsumerS287S0200000_42(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
