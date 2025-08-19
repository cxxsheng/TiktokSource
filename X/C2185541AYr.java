package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCoverConfig;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.redpacket.widget.RedPacketCoverImageView;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.service.IImUtilService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.File;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AYr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2185541AYr {
    public static final C2185541AYr LIZ = new C2185541AYr();

    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ() throws java.lang.Throwable {
        /*
            r6 = 0
            X.0pre r0 = X.C1532150pre.LJ     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            java.lang.String r3 = r0.LIZ()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            android.content.Context r2 = r0.getApplicationContext()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r2)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            java.lang.String r0 = r0.getCanonicalPath()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            r1.append(r0)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            java.lang.String r0 = "/offlineX/"
            r1.append(r0)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            X.0q5L r5 = new X.0q5L     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            r5.<init>(r2, r0, r3)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L62
            java.lang.String r0 = "im_redpacket_bg_picture"
            r1.append(r0)     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L62
            java.lang.String r0 = java.io.File.separator     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L62
            r1.append(r0)     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L62
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L62
            java.lang.String r0 = r5.LIZIZ(r0)     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L62
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L62
            goto L5e
        L49:
            r4 = move-exception
            goto L4f
        L4b:
            r0 = move-exception
            goto L64
        L4d:
            r4 = move-exception
            r5 = r6
        L4f:
            java.lang.String r3 = "c.s.a.u.aw.fun.red.ut.red6"
            java.lang.String r2 = "gcha2pat"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L62
            java.lang.String r0 = ""
            if (r5 == 0) goto L61
        L5e:
            r5.LIZJ()
        L61:
            return r0
        L62:
            r0 = move-exception
            r6 = r5
        L64:
            if (r6 == 0) goto L69
            r6.LIZJ()
        L69:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2185541AYr.LIZIZ():java.lang.String");
    }

    public final void LIZLLL(final FragmentActivity ctx, final RedPacketCoverImageView redPacketCoverImageView, String imageAddr) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(imageAddr, "imageAddr");
        if (redPacketCoverImageView != null && imageAddr.length() != 0) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(imageAddr));
            LIZJ(ctx, urlModel, new DummyImageLoadListener() { // from class: X.04FY
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    Activity activity;
                    RedPacketCoverImageView redPacketCoverImageView2;
                    if (bitmap != null && (activity = ctx) != null && !activity.isFinishing() && !ctx.isDestroyed() && (redPacketCoverImageView2 = redPacketCoverImageView) != null) {
                        redPacketCoverImageView2.setClipToOutline(true);
                        redPacketCoverImageView2.setOutlineProvider(new ViewOutlineProvider() { // from class: X.045z
                            @Override // android.view.ViewOutlineProvider
                            public final void getOutline(View view, Outline outline) {
                                Intrinsics.checkNotNullParameter(view, "view");
                                Intrinsics.checkNotNullParameter(outline, "outline");
                                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            }
                        });
                        redPacketCoverImageView2.LJI(bitmap, false);
                        redPacketCoverImageView2.setVisibility(0);
                    }
                }
            }, -1, -1);
        }
    }

    public final void LIZ(Context context, String path, final Function1<? super Bitmap, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (path.length() == 0) {
            callback.invoke(null);
            return;
        }
        UrlModel urlModel = new UrlModel();
        StringBuilder sb = StringBuilderCache.get();
        String cdn = IMRedPacketCoverConfig.LIZ().getCdn();
        if (cdn == null) {
            cdn = "https://lf3-static.bytednsdoc.com/obj/eden-cn/zly_zvp_fhwqj/ljhwZthlaukjlkulzlp/redpacket";
        }
        sb.append(cdn);
        sb.append(path);
        urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(StringBuilderCache.release(sb)));
        LIZJ(context, urlModel, new DummyImageLoadListener() { // from class: X.08ZN
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                callback.invoke(null);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                if (bitmap != null) {
                    callback.invoke(bitmap);
                } else {
                    callback.invoke(null);
                }
            }
        }, -1, -1);
    }

    public final void LJFF(FragmentActivity context, String str, Function1 callback) {
        C1540640q5L c1540640q5L;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1540640q5L c1540640q5L2 = null;
        if (StringExtKt.isNotNullOrEmpty(str) && StringExtKt.isNotNullOrEmpty("im_red_packet_cover.png")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/cover_list/");
            sb.append(str);
            sb.append('/');
            sb.append("im_red_packet_cover.png");
            String path = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(path, "path");
            String strLIZ = C1532150pre.LJ.LIZ();
            if (StringExtKt.isNotNullOrEmpty(path) && StringExtKt.isNotNullOrEmpty(strLIZ)) {
                try {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getCanonicalPath());
                    sb2.append("/offlineX/");
                    c1540640q5L = new C1540640q5L(context, new File(StringBuilderCache.release(sb2)), strLIZ);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("im_redpacket_bg_picture");
                    sb3.append(path);
                    String strRelease = StringBuilderCache.release(sb3);
                    String strLIZIZ = c1540640q5L.LIZIZ(strRelease);
                    if (StringExtKt.isNotNullOrEmpty(strLIZIZ) && C0HQ8.LJIILL(strLIZIZ)) {
                        callback.invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(c1540640q5L.LIZ.LJ(strRelease)));
                    } else {
                        LIZ(context, path, callback);
                    }
                    c1540640q5L.LIZJ();
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    c1540640q5L2 = c1540640q5L;
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.red.ut.red6", "segecim", "java/lang/Throwable", ProfileManager.VERSION);
                        LIZ(context, path, callback);
                        if (c1540640q5L2 != null) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        if (c1540640q5L2 != null) {
                            c1540640q5L2.LIZJ();
                        }
                    }
                }
            }
            callback.invoke(null);
            return;
        }
        callback.invoke(null);
    }

    public static void LIZJ(Context context, UrlModel urlModel, DummyImageLoadListener imageLoadListener, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        Intrinsics.checkNotNullParameter(imageLoadListener, "imageLoadListener");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlModel.getUrlList()));
        lightenImageRequestBuilderLoad.with(context);
        lightenImageRequestBuilderLoad.resize(i, i2);
        lightenImageRequestBuilderLoad.loadBitmap(imageLoadListener);
    }

    public static void LJI(RemoteImageView remoteImageView, String str, String imageName, float f, Function0 function0) {
        Intrinsics.checkNotNullParameter(imageName, "imageName");
        if (remoteImageView != null && str != null && str.length() != 0 && imageName.length() != 0) {
            RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
            float fApplyDimension = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            redPacketUtils.getClass();
            RedPacketUtils.LIZLLL(fApplyDimension, remoteImageView);
            LJ(remoteImageView, str, imageName, "setGeckoRadiusImage", function0);
            return;
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0ZTr] */
    public static void LJ(ImageView imageView, String str, String imageName, String callerId, final Function0 function0) {
        C1540640q5L c1540640q5L;
        IImUtilService utilService;
        IImUtilService utilService2;
        IImUtilService utilService3;
        String str2 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/zly_zvp_fhwqj/ljhwZthlaukjlkulzlp/redpacket";
        Intrinsics.checkNotNullParameter(imageName, "imageName");
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        if (imageView != null && str != null && str.length() != 0 && imageName.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/cover_list/");
            sb.append(str);
            sb.append('/');
            sb.append(imageName);
            String path = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(path, "path");
            C1532150pre c1532150pre = C1532150pre.LJ;
            String strLIZ = c1532150pre.LIZ();
            if (path.length() != 0 && strLIZ != null && strLIZ.length() != 0) {
                ?? r6 = new BaseControllerListener<ImageInfo>() { // from class: X.0ZTr
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFailure(String str3, Throwable th) {
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                };
                String strLIZ2 = c1532150pre.LIZ();
                try {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(imageView.getContext()).getCanonicalPath());
                    sb2.append("/offlineX/");
                    c1540640q5L = new C1540640q5L(imageView.getContext(), new File(StringBuilderCache.release(sb2)), strLIZ2);
                    try {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("im_redpacket_bg_picture");
                        sb3.append(path);
                        String strLIZIZ = c1540640q5L.LIZIZ(StringBuilderCache.release(sb3));
                        if (StringExtKt.isNotNullOrEmpty(strLIZIZ) && C0HQ8.LJIILL(strLIZIZ)) {
                            IIMInternalService iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin = IMInternalService.createIIMInternalServicebyMonsterPlugin(false);
                            if (iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin != null && (utilService3 = iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin.getUtilService()) != 0) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("file://");
                                sb4.append(strLIZIZ);
                                utilService3.LJIIL(imageView, StringBuilderCache.release(sb4), callerId, r6);
                            }
                        } else {
                            IIMInternalService iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin2 = IMInternalService.createIIMInternalServicebyMonsterPlugin(false);
                            if (iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin2 != null && (utilService2 = iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin2.getUtilService()) != 0) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                String cdn = IMRedPacketCoverConfig.LIZ().getCdn();
                                if (cdn == null) {
                                    cdn = "https://lf3-static.bytednsdoc.com/obj/eden-cn/zly_zvp_fhwqj/ljhwZthlaukjlkulzlp/redpacket";
                                }
                                sb5.append(cdn);
                                sb5.append(path);
                                utilService2.LJIIL(imageView, StringBuilderCache.release(sb5), callerId, r6);
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.red.ut.red6", "segecim", "java/lang/Throwable", ProfileManager.VERSION);
                            IIMInternalService iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin3 = IMInternalService.createIIMInternalServicebyMonsterPlugin(false);
                            if (iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin3 != null && (utilService = iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin3.getUtilService()) != 0) {
                                StringBuilder sb6 = StringBuilderCache.get();
                                String cdn2 = IMRedPacketCoverConfig.LIZ().getCdn();
                                if (cdn2 != null) {
                                    str2 = cdn2;
                                }
                                sb6.append(str2);
                                sb6.append(path);
                                utilService.LJIIL(imageView, StringBuilderCache.release(sb6), callerId, r6);
                            }
                            if (c1540640q5L == null) {
                                return;
                            }
                            return;
                        } finally {
                            if (c1540640q5L != null) {
                                c1540640q5L.LIZJ();
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c1540640q5L = null;
                }
                return;
            }
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (function0 != null) {
            function0.invoke();
        }
    }
}
