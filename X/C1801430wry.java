package X;

import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;

/* renamed from: X.0wry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801430wry {
    public static int LIZLLL(String str, int i) {
        try {
            i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.gam.gam63", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }

    public static void LIZIZ(TextView textView, C1801440wrz c1801440wrz) {
        int i;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(c1801440wrz.k);
        gradientDrawable.setStroke(c1801440wrz.j, LIZLLL(c1801440wrz.g, 0));
        gradientDrawable.setGradientType(0);
        gradientDrawable.setColor(LIZLLL(c1801440wrz.f, 0));
        textView.setBackground(gradientDrawable);
        int i2 = c1801440wrz.j;
        textView.setPadding(i2, i2, i2, i2);
        textView.setTextColor(LIZLLL(c1801440wrz.i, ViewCompat.MEASURED_STATE_MASK));
        textView.setTextSize(c1801440wrz.l);
        String str = c1801440wrz.h;
        if (TextUtils.equals("left", str)) {
            i = 3;
        } else if (TextUtils.equals("right", str)) {
            i = 5;
        } else {
            TextUtils.equals("center", str);
            i = 17;
        }
        textView.setGravity(i | 16);
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setLineHeight(c1801440wrz.f3755m);
            return;
        }
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (c1801440wrz.f3755m == fontMetricsInt) {
            return;
        }
        textView.setLineSpacing(r0 - fontMetricsInt, 1.0f);
    }

    public static String LIZJ(BdpAppContext bdpAppContext, boolean z, String str, StringBuilder sb) {
        if (TextUtils.isEmpty(str)) {
            if (sb != null) {
                sb.append("empty params.image");
            }
            return null;
        }
        PathService pathService = (PathService) bdpAppContext.getService(PathService.class);
        String realPath = pathService.toRealPath(str);
        if (realPath.startsWith("http")) {
            if (!z) {
                if (sb != null) {
                    sb.append("error params.image: not support web image");
                }
                return null;
            }
            return realPath;
        }
        File file = new File(realPath);
        if (!pathService.isReadable(file)) {
            if (sb != null) {
                sb.append("error params.image: file cannot read");
            }
            return null;
        }
        if (file.exists() && file.isFile()) {
            return realPath;
        }
        String strSyncExtractFile = ((PkgSources) bdpAppContext.getService(PkgSources.class)).syncExtractFile(str);
        if (strSyncExtractFile == null) {
            return null;
        }
        if (new File(strSyncExtractFile).exists()) {
            AppBrandLogger.d("streamload file unzip ok", new Object[0]);
            return strSyncExtractFile;
        }
        if (sb != null) {
            sb.append("error params.image");
        }
        return null;
    }

    public static void LIZ(RoundedImageView roundedImageView, String str, int i, int i2, final InterfaceC1801480ws3 interfaceC1801480ws3) {
        BdpLoadImageOptions bdpLoadImageOptions;
        if (str.startsWith("http")) {
            bdpLoadImageOptions = new BdpLoadImageOptions(str);
            bdpLoadImageOptions.error(R.drawable.__res_0x7f084807);
        } else {
            bdpLoadImageOptions = new BdpLoadImageOptions(new File(str));
        }
        final ImageView imageView = new ImageView(roundedImageView.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new C1465505hi(i, i2, 0, 0));
        bdpLoadImageOptions.resize(i, i2);
        bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0ws1
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onSuccess() {
                AppBrandLogger.d("tmg_GameButtonHelper", "applyImage success");
                InterfaceC1801480ws3 interfaceC1801480ws32 = interfaceC1801480ws3;
                if (interfaceC1801480ws32 != null) {
                    interfaceC1801480ws32.LIZ(imageView.getDrawable());
                }
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onFail(Exception exc) {
                AppBrandLogger.d("tmg_GameButtonHelper", "applyImage failed");
                InterfaceC1801480ws3 interfaceC1801480ws32 = interfaceC1801480ws3;
                if (interfaceC1801480ws32 != null) {
                    interfaceC1801480ws32.LIZ(imageView.getDrawable());
                }
            }
        });
        bdpLoadImageOptions.into(imageView);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(imageView.getContext(), bdpLoadImageOptions);
        int i3 = bdpLoadImageOptions.placeholderResId;
        if (i3 != 0) {
            roundedImageView.setImageResource(i3);
        }
    }
}
