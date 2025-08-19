package Y;

import X.C0PDH;
import X.C0PPY;
import X.C1621630sBy;
import X.C1766370vxQ;
import X.C269880Ab9;
import X.C648510PPa;
import X.C648520PPb;
import X.C648540PPd;
import X.InterfaceC648530PPc;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.TextureView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.soloktv.PracticeSongActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.R;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes8.dex */
public class AOSubscribeS364S0200000_15 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<T> observableEmitter) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS364S0200000_15 aOSubscribeS364S0200000_15, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aOSubscribeS364S0200000_15.l0).invoke((C0PDH) aOSubscribeS364S0200000_15.l1);
    }

    public static final void subscribe$1(AOSubscribeS364S0200000_15 aOSubscribeS364S0200000_15, ObservableEmitter it) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException {
        Intrinsics.checkNotNullParameter(it, "it");
        C0PPY c0ppy = C648520PPb.LIZ;
        final C648510PPa c648510PPa = (C648510PPa) aOSubscribeS364S0200000_15.l0;
        final WeakReference weakReference = (WeakReference) aOSubscribeS364S0200000_15.l1;
        c0ppy.getClass();
        DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
        downloadTaskWith.url(c648510PPa.LIZIZ);
        downloadTaskWith.name(C648540PPd.LJ(c648510PPa.LIZJ));
        downloadTaskWith.savePath(C648540PPd.LJII(c648510PPa.LIZJ));
        downloadTaskWith.monitorScene("musicpack_midi");
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.socialbase.downloader.model.DownloadTask");
            Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
            Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("setCacheLifeTimeMax", new Class[0]);
            Intrinsics.checkNotNullExpressionValue(declaredMethod, "getDeclaredMethod(...)");
            declaredMethod.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objNewInstance, new Object[]{1209600});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.mu.do.ktv17", "dowta", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set cache life time max fail : ");
            sb.append(e.getMessage());
            String strRelease = StringBuilderCache.release(sb);
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", invoke class :");
            sb2.append(C0PPY.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = downloadTaskWith.getDownloadId();
        downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0PPZ
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                super.onSuccessed(downloadInfo);
                InterfaceC648530PPc interfaceC648530PPc = weakReference.get();
                if (interfaceC648530PPc != null) {
                    C648510PPa c648510PPa2 = c648510PPa;
                    interfaceC648530PPc.LIZ(intRef.element, c648510PPa2.LIZ, c648510PPa2.LIZJ);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException e2) {
                Intrinsics.checkNotNullParameter(e2, "e");
                super.onFailed(downloadInfo, e2);
                InterfaceC648530PPc interfaceC648530PPc = weakReference.get();
                if (interfaceC648530PPc != null) {
                    e2.getErrorCode();
                    String errorMessage = e2.getErrorMessage();
                    if (errorMessage == null) {
                        errorMessage = "";
                    }
                    interfaceC648530PPc.onFailed(intRef.element, errorMessage);
                }
            }
        });
        downloadTaskWith.download();
    }

    public static final void subscribe$2(AOSubscribeS364S0200000_15 aOSubscribeS364S0200000_15, ObservableEmitter it) {
        Bitmap bitmap;
        int width;
        int height;
        Intrinsics.checkNotNullParameter(it, "it");
        PracticeSongActivity practiceSongActivity = (PracticeSongActivity) aOSubscribeS364S0200000_15.l0;
        if (practiceSongActivity.d == null) {
            View view = (View) aOSubscribeS364S0200000_15.l1;
            practiceSongActivity.getClass();
            int width2 = view.getWidth();
            int height2 = view.getHeight();
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            TextureView textureView = (TextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1dx_res_0x7f0ab25d);
            if (textureView != null) {
                bitmap = textureView.getBitmap();
            } else {
                bitmap = null;
            }
            if (bitmap != null) {
                width = bitmap.getWidth();
                height = bitmap.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            int i = (int) (height * (width2 / height2));
            int i2 = (int) ((width - i) / 2.0f);
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            if (bitmap != null) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, i2, 0, i, height);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, width2, height2, true);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                C1766370vxQ.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 150);
                canvas.drawColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7f000000"));
            }
            practiceSongActivity.d = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        Bitmap bitmap2 = ((PracticeSongActivity) aOSubscribeS364S0200000_15.l0).d;
        if (bitmap2 != null) {
            it.onNext(bitmap2);
        } else {
            it.onError(new Throwable());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AOSubscribeS364S0200000_15(Object obj, C648510PPa c648510PPa, WeakReference<InterfaceC648530PPc> weakReference) {
        this.$t = weakReference;
        this.l0 = obj;
        this.l1 = c648510PPa;
    }
}
