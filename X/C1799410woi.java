package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpplatform.service.image.PreviewImageActivity;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.0woi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1799410woi implements BdpImageService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService
    public final void prefetchImage(Context context, BdpLoadImageOptions bdpLoadImageOptions) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService
    public final void preload(Context context) {
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap LIZ(com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions r9) throws java.lang.Throwable {
        /*
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r5 = "dowim"
            java.lang.String r4 = "c.b.bd.bdp1.se.ima.bdp24"
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService> r0 = com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService r0 = (com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService) r0
            android.app.Application r8 = r0.getHostApplication()
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService> r0 = com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r2 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService r2 = (com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService) r2
            com.bytedance.bdp.serviceapi.defaults.network.BdpRequest r1 = new com.bytedance.bdp.serviceapi.defaults.network.BdpRequest
            r1.<init>()
            java.lang.String r0 = r9.url
            r1.setUrl(r0)
            r3 = 0
            com.bytedance.bdp.serviceapi.defaults.network.BdpResponse r0 = r2.request(r8, r1)     // Catch: java.lang.Exception -> L40 java.lang.Throwable -> L49
            java.io.InputStream r2 = r0.getBody()     // Catch: java.lang.Exception -> L40 java.lang.Throwable -> L49
            android.graphics.Bitmap r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(r2)     // Catch: java.lang.Exception -> L3e java.lang.Throwable -> L46
            if (r2 == 0) goto L5f
            goto L57
        L3e:
            r0 = move-exception
            goto L42
        L40:
            r0 = move-exception
            r2 = r3
        L42:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L46
            goto L55
        L46:
            r1 = move-exception
            r3 = r2
            goto L4a
        L49:
            r1 = move-exception
        L4a:
            if (r3 == 0) goto L54
            r3.close()     // Catch: java.lang.Exception -> L50
            throw r1
        L50:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L54:
            throw r1
        L55:
            if (r2 == 0) goto L5f
        L57:
            r2.close()     // Catch: java.lang.Exception -> L5b
            return r3
        L5b:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L5f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1799410woi.LIZ(com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions):android.graphics.Bitmap");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService
    public final void getBitmap(String str, BdpImageService.GetBitmapListener getBitmapListener) {
        BdpImageService.CC.getBitmapImpl(str, getBitmapListener);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService
    public final void loadImage(final Context context, final BdpLoadImageOptions bdpLoadImageOptions) {
        if (context != null && bdpLoadImageOptions != null) {
            View view = bdpLoadImageOptions.targetView;
            final BdpBitmapLoadCallback bdpBitmapLoadCallback = bdpLoadImageOptions.bitmapLoadCallBack;
            if (!(view instanceof ImageView)) {
                if (bdpBitmapLoadCallback != null) {
                    bdpBitmapLoadCallback.onFail(new Exception("targetView is not ImageView, load fail"));
                    return;
                }
                return;
            }
            final ImageView imageView = (ImageView) view;
            final BdpThreadService bdpThreadService = (BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class);
            if (bdpLoadImageOptions.url != null) {
                bdpThreadService.executeIO(new Runnable() { // from class: X.0wog
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        C1799410woi c1799410woi = this.e;
                        BdpLoadImageOptions bdpLoadImageOptions2 = bdpLoadImageOptions;
                        c1799410woi.getClass();
                        Bitmap bitmapLIZ = C1799410woi.LIZ(bdpLoadImageOptions2);
                        C1799410woi c1799410woi2 = this.e;
                        BdpThreadService bdpThreadService2 = bdpThreadService;
                        ImageView imageView2 = imageView;
                        BdpBitmapLoadCallback bdpBitmapLoadCallback2 = bdpBitmapLoadCallback;
                        c1799410woi2.getClass();
                        bdpThreadService2.runOnUIThread(new RunnableC1799430wok(bitmapLIZ, bdpBitmapLoadCallback2, imageView2));
                    }
                });
                return;
            }
            if (bdpLoadImageOptions.file != null) {
                bdpThreadService.executeIO(new Runnable() { // from class: X.0woh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(bdpLoadImageOptions.file.getAbsolutePath());
                        C1799410woi c1799410woi = this.e;
                        BdpThreadService bdpThreadService2 = bdpThreadService;
                        ImageView imageView2 = imageView;
                        BdpBitmapLoadCallback bdpBitmapLoadCallback2 = bdpBitmapLoadCallback;
                        c1799410woi.getClass();
                        bdpThreadService2.runOnUIThread(new RunnableC1799430wok(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, bdpBitmapLoadCallback2, imageView2));
                    }
                });
            } else if (bdpLoadImageOptions.drawableResId != 0) {
                bdpThreadService.executeIO(new Runnable() { // from class: X.0woj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), bdpLoadImageOptions.drawableResId);
                        C1799410woi c1799410woi = this;
                        BdpThreadService bdpThreadService2 = bdpThreadService;
                        ImageView imageView2 = imageView;
                        BdpBitmapLoadCallback bdpBitmapLoadCallback2 = bdpBitmapLoadCallback;
                        c1799410woi.getClass();
                        bdpThreadService2.runOnUIThread(new RunnableC1799430wok(bitmapDecodeResource, bdpBitmapLoadCallback2, imageView2));
                    }
                });
            } else if (bdpLoadImageOptions.uri != null) {
                bdpThreadService.executeIO(new Runnable() { // from class: X.0wof
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
                        Uri uri = bdpLoadImageOptions.uri;
                        if (uri != null && uri.toString().startsWith("http")) {
                            BdpLoadImageOptions bdpLoadImageOptions2 = bdpLoadImageOptions;
                            bdpLoadImageOptions2.url = bdpLoadImageOptions2.uri.toString();
                            C1799410woi c1799410woi = this;
                            BdpLoadImageOptions bdpLoadImageOptions3 = bdpLoadImageOptions;
                            c1799410woi.getClass();
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = C1799410woi.LIZ(bdpLoadImageOptions3);
                        } else {
                            try {
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(context.getContentResolver().openInputStream(bdpLoadImageOptions.uri));
                            } catch (FileNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.bd.bdp1.se.ima.BdpImageServiceImpl$4", "ru", "java/io/FileNotFoundException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = null;
                            }
                        }
                        C1799410woi c1799410woi2 = this;
                        BdpThreadService bdpThreadService2 = bdpThreadService;
                        ImageView imageView2 = imageView;
                        BdpBitmapLoadCallback bdpBitmapLoadCallback2 = bdpBitmapLoadCallback;
                        c1799410woi2.getClass();
                        bdpThreadService2.runOnUIThread(new RunnableC1799430wok(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, bdpBitmapLoadCallback2, imageView2));
                    }
                });
            }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService
    public final boolean startImagePreviewActivity(Activity activity, String str, List<Pair<String, BdpNetHeaders>> list, int i, BdpImageService.OnLongClickListener onLongClickListener) {
        if (list == null) {
            return false;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<Pair<String, BdpNetHeaders>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getFirst());
        }
        Intent intent = new Intent(activity, (Class<?>) PreviewImageActivity.class);
        intent.putExtra("selectedIndex", i);
        intent.putExtra("params", str);
        intent.putStringArrayListExtra("images", arrayList);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        return true;
    }
}
