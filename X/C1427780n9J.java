package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostOCRApiProxy;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import java.io.File;
import org.json.JSONObject;

/* renamed from: X.0n9J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1427780n9J extends BaseStatefulMethod<C1427790n9K, JSONObject> {
    public Fragment a;
    public IHostOCRApiProxy b;
    public C1427790n9K c;
    public TokenCert d = TokenCert.with("bpea-live_ocrTakePhoto_jsb_ocr_take_photo_method");
    public final C1416770mrY e = new IHostOCRApiProxy.PermissionCallbackProxy() { // from class: X.0mrY
        @Override // com.bytedance.android.livehostapi.business.IHostOCRApiProxy.PermissionCallbackProxy
        public final void onRequest(boolean z) {
            C1427780n9J c1427780n9J = this.LIZ;
            c1427780n9J.getClass();
            if (!z) {
                c1427780n9J.finishWithResult(C21000084l.LIZ(-1000, "fail to grant"));
            }
        }
    };

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        this.b = null;
        this.c = null;
        this.a = null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0mrY] */
    public C1427780n9J(Fragment fragment) {
        this.a = fragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1427790n9K c1427790n9K, CallContext callContext) {
        String str;
        C1427790n9K c1427790n9K2 = c1427790n9K;
        IHostOCRApiProxy iHostOCRApiProxy = (IHostOCRApiProxy) ServiceManager.getService(IHostOCRApiProxy.class);
        this.b = iHostOCRApiProxy;
        if (iHostOCRApiProxy == null) {
            finishWithResult(C21000084l.LIZ(-1000, "ocr service proxy is unavaliable"));
            return;
        }
        this.c = c1427790n9K2;
        FragmentActivity activity = this.a.getActivity();
        C633560OmN c633560OmN = new SSettingKey<Boolean>() { // from class: X.0OmN
            {
                Boolean bool = Boolean.FALSE;
            }
        };
        if (c633560OmN.getValue().booleanValue() && (activity instanceof InterfaceC307850BvI)) {
            ((InterfaceC307850BvI) activity).setOnLiveActivityResultListener(new InterfaceC1302640jtT() { // from class: X.0mzA
                @Override // X.InterfaceC1302640jtT
                public final void onActivityResult(int i, int i2, Intent intent) throws Throwable {
                    this.a.onActivityResult(i, i2, intent);
                }
            });
        }
        int i = c1427790n9K2.LIZ;
        if (i != 0) {
            if (i != 1) {
                finishWithResult(C21000084l.LIZ(-1000, "input param error"));
                return;
            }
            String str2 = this.c.LJ;
            if (str2 != null && !str2.isEmpty()) {
                this.d = TokenCert.with(this.c.LJ);
            }
            if (c633560OmN.getValue().booleanValue()) {
                Fragment fragment = this.a;
                TokenCert tokenCert = this.d;
                TokenCert tokenCert2 = C1480860oWv.LIZ;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 34 && activity.getApplicationInfo().targetSdkVersion >= 34) {
                    str = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED";
                } else if (i2 >= 33 && activity.getApplicationInfo().targetSdkVersion >= 33) {
                    str = "android.permission.READ_MEDIA_IMAGES";
                } else {
                    str = "android.permission.READ_EXTERNAL_STORAGE";
                }
                C1480860oWv.LJIIL(activity, fragment, 512, tokenCert, new String[]{str});
                return;
            }
            C1480860oWv.LJIIJJI(activity, this.a, 512, this.d, null);
            return;
        }
        if (c633560OmN.getValue().booleanValue()) {
            if (this.b.startTakeOCRPhoto(activity, c1427790n9K2.LIZIZ, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME, this.e)) {
                return;
            }
            finishWithResult(C21000084l.LIZ(-1000, "ocr plugin not ready"));
        } else {
            Intent takeOCRPhotoIntent = this.b.getTakeOCRPhotoIntent(activity, c1427790n9K2.LIZIZ);
            if (takeOCRPhotoIntent == null) {
                finishWithResult(C21000084l.LIZ(-1000, "ocr plugin not ready"));
            }
            this.a.startActivityForResult(takeOCRPhotoIntent, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
        }
    }

    public final void onActivityResult(int i, int i2, Intent intent) throws Throwable {
        IHostOCRApiProxy iHostOCRApiProxy = this.b;
        if (iHostOCRApiProxy != null && this.c != null) {
            if (i == 511) {
                if (i2 == -1) {
                    Context context = this.a.getContext();
                    C1427790n9K c1427790n9K = this.c;
                    finishWithResult(iHostOCRApiProxy.convertOCRData(context, 0, c1427790n9K.LIZIZ, c1427790n9K.LIZJ, c1427790n9K.LIZLLL));
                    return;
                }
                finishWithResult(C21000084l.LIZ(1, ""));
                return;
            }
            if (i != 512) {
                return;
            }
            if (i2 == -1 && intent != null && intent.getData() != null) {
                FragmentActivity activity = this.a.getActivity();
                if (activity == null) {
                    finishWithResult(C21000084l.LIZ(-1000, "ocr service proxy is unavaliable"));
                    return;
                }
                Uri data = intent.getData();
                String strLIZLLL = C1480860oWv.LIZLLL(activity, data);
                if (StringUtils.isEmpty(strLIZLLL)) {
                    UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08667c, R.string.__res_0x7f11aa33);
                    finishWithResult(C21000084l.LIZ(-1000, "ocr service proxy is unavaliable"));
                    return;
                }
                if (!new File(strLIZLLL).exists()) {
                    UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f08667c, R.string.__res_0x7f11aa33);
                    finishWithResult(C21000084l.LIZ(-1000, "ocr service proxy is unavaliable"));
                    return;
                }
                if ("file".equals(data.getScheme())) {
                    data = C1480860oWv.LIZJ(activity, strLIZLLL);
                }
                this.b.keepUriPhoto(this.a.getContext(), this.c.LIZIZ, data);
                IHostOCRApiProxy iHostOCRApiProxy2 = this.b;
                Context context2 = this.a.getContext();
                C1427790n9K c1427790n9K2 = this.c;
                finishWithResult(iHostOCRApiProxy2.convertOCRData(context2, 0, c1427790n9K2.LIZIZ, c1427790n9K2.LIZJ, c1427790n9K2.LIZLLL));
                return;
            }
            finishWithResult(C21000084l.LIZ(1, "action canceled"));
            return;
        }
        finishWithResult(C21000084l.LIZ(-1000, "ocr service proxy is unavaliable"));
    }
}
