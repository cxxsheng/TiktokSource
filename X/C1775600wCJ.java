package X;

import android.app.Application;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$ImageInfo;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$VideoInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0wCJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775600wCJ {
    public static final int LIZIZ(int i) {
        return (int) UIUtils.dip2Px(C2317371Fga.LIZ, i);
    }

    public static final void LIZ(final Function0<Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MediaChooserUtilsKt_doInUIThread");
            transmitHandler.post(new Runnable(function) { // from class: X.0wCK
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(function, "function");
                    this.a = function;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
            return;
        }
        function.invoke();
    }

    public static final boolean LIZLLL(AlbumInfoSet$MediaInfo media) {
        Intrinsics.checkNotNullParameter(media, "media");
        if (media instanceof AlbumInfoSet$VideoInfo) {
            AlbumInfoSet$VideoInfo albumInfoSet$VideoInfo = (AlbumInfoSet$VideoInfo) media;
            if (albumInfoSet$VideoInfo.getDuration() > 0 && albumInfoSet$VideoInfo.getWidth() > 0 && albumInfoSet$VideoInfo.getHeight() > 0) {
                return true;
            }
            return false;
        }
        if ((media instanceof AlbumInfoSet$ImageInfo) && media.getImageWidth() > 0 && media.getImageHeight() > 0) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(Uri uri) throws IOException {
        Application application = C2317371Fga.LIZ;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        if (uri != null) {
            if (StringsKt__StringsJVMKt.equals("file", uri.getScheme(), true)) {
                String path = uri.getPath();
                if (!TextUtils.isEmpty(path)) {
                    File file = new File(path);
                    if (file.isFile() && file.exists()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            try {
                AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = application.getContentResolver().openAssetFileDescriptor(uri, "r");
                if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                    assetFileDescriptorOpenAssetFileDescriptor.close();
                    return true;
                }
                return false;
            } catch (FileNotFoundException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            } catch (IOException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return false;
            }
        }
        return false;
    }
}
