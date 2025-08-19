package X;

import Y.ACallableS14S1000000_34;
import Y.ACallableS19S1100000_34;
import Y.AContinuationS61S0110000_34;
import Y.AContinuationS679S0100000_34;
import android.net.Uri;
import bolts.Task;
import bytedance.io.BdMediaFileSystem;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.EmojiSizeSettings;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0vOX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744740vOX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final PhotoParam param, final InterfaceC558330LoK interfaceC558330LoK, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(param, "param");
        InterfaceC558330LoK interfaceC558330LoK2 = new InterfaceC558330LoK(param, interfaceC558330LoK) { // from class: X.0vOW
            public final PhotoParam a;
            public final InterfaceC558330LoK b;
            public final String c = "tt_uploader";
            public final long d = System.currentTimeMillis();
            public boolean e;

            @Override // X.InterfaceC558370LoO
            public final void LIZIZ(double d) {
                InterfaceC558330LoK interfaceC558330LoK3 = this.b;
                if (interfaceC558330LoK3 != null) {
                    interfaceC558330LoK3.LIZIZ(d);
                }
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZJ(C558620Lon c558620Lon) {
                InterfaceC558330LoK interfaceC558330LoK3 = this.b;
                if (interfaceC558330LoK3 != null) {
                    interfaceC558330LoK3.LIZJ(c558620Lon);
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("upload_method", "batch_upload");
                c1849320y7D.LJIJJLI(System.currentTimeMillis() - this.d, "upload_duration");
                c1849320y7D.LJJIFFI("upload_type", this.c);
                PhotoParam photoParam = this.a;
                if (photoParam != null) {
                    MediaHelper.INSTANCE.getClass();
                    c1849320y7D.LJI(Double.valueOf(C1900090zR6.LJIIJJI(MediaHelper.LJ(photoParam))), "origin_size");
                }
                if (c558620Lon != null) {
                    c1849320y7D.LJI(c558620Lon.LIZ, "error_stage");
                    c1849320y7D.LJI(c558620Lon.LIZIZ, "error_code");
                    c1849320y7D.LJJIFFI("error_msg", c558620Lon.LIZJ);
                    c1849320y7D.LJJIFFI("error_source", c558620Lon.LIZLLL);
                }
                if (this.e) {
                    c1849320y7D.LJJIFFI(MiPushMessage.KEY_EXTRA, "repeatCall");
                }
                C1724830usQ.LIZIZ("custom_emoji", false, c1849320y7D);
                this.e = true;
            }

            {
                this.a = param;
                this.b = interfaceC558330LoK;
            }

            @Override // X.InterfaceC558330LoK
            public final void LJIILL(UrlModel urlModel, String str, boolean z2) {
                InterfaceC558330LoK interfaceC558330LoK3 = this.b;
                if (interfaceC558330LoK3 != null) {
                    interfaceC558330LoK3.LJIILL(urlModel, str, z2);
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("upload_method", "batch_upload");
                c1849320y7D.LJIJJLI(System.currentTimeMillis() - this.d, "upload_duration");
                c1849320y7D.LJJIFFI("upload_type", this.c);
                c1849320y7D.LJI(Double.valueOf(C1900090zR6.LJIIJJI(str)), "upload_size");
                c1849320y7D.LJJIFFI("url", GsonUtil.LJIIL(urlModel));
                PhotoParam photoParam = this.a;
                if (photoParam != null) {
                    MediaHelper.INSTANCE.getClass();
                    c1849320y7D.LJI(Double.valueOf(C1900090zR6.LJIIJJI(MediaHelper.LJ(photoParam))), "origin_size");
                }
                if (this.e) {
                    c1849320y7D.LJJIFFI(MiPushMessage.KEY_EXTRA, "repeatCall");
                }
                C1724830usQ.LIZIZ("custom_emoji", true, c1849320y7D);
                this.e = true;
            }
        };
        if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            if (z) {
                C1745020vOz.LIZIZ(C1740710vI2.LIZJ(), R.string.__res_0x7f114529, 0, 12);
            }
            C558610Lom c558610Lom = new C558610Lom(1);
            c558610Lom.LIZ(-2L);
            C558620Lon c558620Lon = c558610Lom.LIZ;
            c558620Lon.LIZLLL = "uploadImageAsync1";
            interfaceC558330LoK2.LIZJ(c558620Lon);
            return;
        }
        if (param.getWidth() > 40 && param.getHeight() > 40) {
            MediaHelper mediaHelper = MediaHelper.INSTANCE;
            String availableUploadPath = mediaHelper.getAvailableUploadPath(param, 4);
            if (!C1900090zR6.LIZ(availableUploadPath)) {
                C558610Lom c558610Lom2 = new C558610Lom(1);
                c558610Lom2.LIZ(-6L);
                C558620Lon c558620Lon2 = c558610Lom2.LIZ;
                c558620Lon2.LIZLLL = "uploadImageAsync3";
                interfaceC558330LoK2.LIZJ(c558620Lon2);
                return;
            }
            if (!C1900090zR6.LJIILL(availableUploadPath)) {
                String availableUploadPath2 = mediaHelper.getAvailableUploadPath(param, 4);
                if (!C1900090zR6.LIZ(availableUploadPath2)) {
                    C558610Lom c558610Lom3 = new C558610Lom(1);
                    c558610Lom3.LIZ(-6L);
                    C558620Lon c558620Lon3 = c558610Lom3.LIZ;
                    c558620Lon3.LIZLLL = "uploadImageByUri1";
                    interfaceC558330LoK2.LIZJ(c558620Lon3);
                    return;
                }
                if ((C1900090zR6.LJIILJJIL(availableUploadPath2) || C1900090zR6.LJIILLIIL(availableUploadPath2)) && BdMediaFileSystem.getLength(C1740710vI2.LIZJ(), Uri.parse(availableUploadPath2)) > EmojiSizeSettings.LIZ()) {
                    if (z) {
                        C1745020vOz.LIZIZ(C1740710vI2.LIZJ(), R.string.__res_0x7f113eb1, 0, 12);
                    }
                    ApmAgent.monitorStatusRate("aweme_im_upload_emoticon_status", 2, null);
                    C558610Lom c558610Lom4 = new C558610Lom(1);
                    c558610Lom4.LIZ(-4L);
                    C558620Lon c558620Lon4 = c558610Lom4.LIZ;
                    c558620Lon4.LIZLLL = "uploadImageByUri2";
                    interfaceC558330LoK2.LIZJ(c558620Lon4);
                    return;
                }
                Task.call(new ACallableS14S1000000_34(availableUploadPath2, 4), ImThreadManager.LIZ()).continueWith(new AContinuationS679S0100000_34(interfaceC558330LoK2, 28), Task.UI_THREAD_EXECUTOR);
                return;
            }
            File file = new File(availableUploadPath);
            if ((FileUtils.isGif(file) || C0HQ7.LIZ(file)) && file.length() > EmojiSizeSettings.LIZ()) {
                if (z) {
                    C1745020vOz.LIZIZ(C1740710vI2.LIZJ(), R.string.__res_0x7f113eb1, 0, 12);
                }
                ApmAgent.monitorStatusRate("aweme_im_upload_emoticon_status", 2, null);
                C558610Lom c558610Lom5 = new C558610Lom(1);
                c558610Lom5.LIZ(-4L);
                C558620Lon c558620Lon5 = c558610Lom5.LIZ;
                c558620Lon5.LIZLLL = "uploadImageAsync4";
                interfaceC558330LoK2.LIZJ(c558620Lon5);
                return;
            }
            Task.call(new ACallableS19S1100000_34(file, availableUploadPath, 11), ImThreadManager.LIZ()).continueWith(new AContinuationS61S0110000_34(interfaceC558330LoK2, z, 4), Task.UI_THREAD_EXECUTOR);
            return;
        }
        if (z) {
            C1745020vOz.LIZIZ(C1740710vI2.LIZJ(), R.string.__res_0x7f113eb2, 0, 12);
        }
        ApmAgent.monitorStatusRate("aweme_im_upload_emoticon_status", 4, null);
        C558610Lom c558610Lom6 = new C558610Lom(1);
        c558610Lom6.LIZ(-3L);
        C558620Lon c558620Lon6 = c558610Lom6.LIZ;
        c558620Lon6.LIZLLL = "uploadImageAsync2";
        interfaceC558330LoK2.LIZJ(c558620Lon6);
    }
}
