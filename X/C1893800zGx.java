package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.ABUserProfileCustomDisk;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0zGx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893800zGx {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "dynamic_cover_style", 31744, 0);
    public static final boolean LIZIZ;

    static {
        boolean z = true;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (C464000I1j.LIZIZ() || ((NetworkUtils.isNetworkAvailable(applicationContext) && !C1326220kVV.LIZIZ(applicationContext)) || !C1331430kdu.LIZLLL())) {
            z = false;
        }
        LIZIZ = z;
    }

    public static boolean LIZ(UrlModel urlModel) {
        if (urlModel != null && urlModel.getUrlList() != null) {
            List<String> urlList = urlModel.getUrlList();
            Intrinsics.checkNotNull(urlList);
            if (!urlList.isEmpty()) {
                List<String> urlList2 = urlModel.getUrlList();
                Intrinsics.checkNotNull(urlList2);
                Iterator<String> it = urlList2.iterator();
                while (it.hasNext()) {
                    if (!TextUtils.isEmpty(it.next())) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(SmartImageView coverView, Video video, String sceneTag, boolean z, InterfaceC1893820zGz interfaceC1893820zGz, String str, boolean z2, ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(coverView, "coverView");
        Intrinsics.checkNotNullParameter(video, "video");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        if (z2 && !LIZIZ) {
            return false;
        }
        if ((Intrinsics.areEqual(str, "9frames") || LIZ == 1) && LIZ(video.getDynamicCover())) {
            UrlModel dynamicCover = video.getDynamicCover();
            if (dynamicCover != null) {
                LIZLLL(coverView, dynamicCover, video, false, sceneTag, "9frames", interfaceC1893820zGz, z, scaleType);
            }
            return true;
        }
        if (Intrinsics.areEqual(str, "6frames") || LIZ == 2) {
            if (LIZ(video.getAnimatedCover())) {
                UrlModel animatedCover = video.getAnimatedCover();
                if (animatedCover != null) {
                    LIZLLL(coverView, animatedCover, video, true, sceneTag, "6frames", interfaceC1893820zGz, z, scaleType);
                }
                return true;
            }
            if (LIZ(video.getDynamicCover())) {
                UrlModel dynamicCover2 = video.getDynamicCover();
                if (dynamicCover2 != null) {
                    LIZLLL(coverView, dynamicCover2, video, false, sceneTag, "9frames_test", interfaceC1893820zGz, z, scaleType);
                }
                return true;
            }
        }
        if (LIZ != 0 || !LIZ(video.getDynamicCover())) {
            return false;
        }
        UrlModel dynamicCover3 = video.getDynamicCover();
        if (dynamicCover3 != null) {
            LIZLLL(coverView, dynamicCover3, video, false, sceneTag, "", interfaceC1893820zGz, z, scaleType);
        }
        return true;
    }

    public static void LIZLLL(final SmartImageView smartImageView, final UrlModel urlModel, final Video video, final boolean z, String str, String str2, final InterfaceC1893820zGz interfaceC1893820zGz, final boolean z2, ScaleType scaleType) {
        int i;
        String strRelease;
        if (z) {
            i = C1890930zCK.LIZLLL.LIZ;
        } else {
            i = -1;
        }
        final C2226908hE c2226908hELIZ = C2227308hI.LIZ(urlModel);
        Intrinsics.checkNotNullExpressionValue(c2226908hELIZ, "convert(...)");
        String str3 = null;
        if (!TextUtils.isEmpty(str2) && !c2226908hELIZ.LIZ()) {
            List<String> list = c2226908hELIZ.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(list, "getUrls(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (String str4 : list) {
                Intrinsics.checkNotNull(str4);
                if (StringsKt__StringsKt.contains$default((CharSequence) str4, (CharSequence) "?", false, 2, (Object) null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str4);
                    sb.append("&ilog=");
                    sb.append(str2);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str4);
                    sb2.append("?ilog=");
                    sb2.append(str2);
                    strRelease = StringBuilderCache.release(sb2);
                }
                arrayList.add(strRelease);
            }
            c2226908hELIZ.LIZIZ = arrayList;
        }
        C1887150z6E c1887150z6E = C679100Qdd.LIZ;
        List<String> list2 = c2226908hELIZ.LIZIZ;
        if (list2 != null) {
            str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
        }
        CloseableReference<Bitmap> closeableReferenceLIZJ = c1887150z6E.LIZJ(str3);
        if (closeableReferenceLIZJ != null && closeableReferenceLIZJ.isValid()) {
            Bitmap bitmap = closeableReferenceLIZJ.get();
            Intrinsics.checkNotNullExpressionValue(bitmap, "get(...)");
            if (!bitmap.isRecycled() && interfaceC1893820zGz != null) {
                interfaceC1893820zGz.LIZJ();
            }
        }
        if (C237800pB.LIZ) {
            smartImageView.setUserVisibleHint(true);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(c2226908hELIZ);
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.into(smartImageView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_callerId(lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load, str);
        if (Intrinsics.areEqual(str, "AwemeViewHolder2_My") && ((C1893930zHA) ABUserProfileCustomDisk.LIZIZ.getValue()).LIZ()) {
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LJJIJ = CacheChoice.CUSTOM;
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LJJJJI = "my_profile_fresco_cache";
        }
        if (scaleType != null) {
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.actualImageScaleType(scaleType);
        }
        InterfaceC1890380zBR interfaceC1890380zBR = new InterfaceC1890380zBR() { // from class: X.0hgP
            @Override // X.InterfaceC1890380zBR
            public final void onError(final int i2) {
                final boolean z3 = z;
                final C2226908hE c2226908hE = c2226908hELIZ;
                final Video video2 = video;
                Task.call(new Callable() { // from class: X.0hgO
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Video video3;
                        if (z3 && i2 >= 6 && !c2226908hE.LIZ() && (video3 = video2) != null && video3.getPlayAddr() != null && !TextUtils.isEmpty(video2.getPlayAddr().getUri())) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("frames", i2);
                                jSONObject.put("vid", video2.getPlayAddr().getUri());
                                jSONObject.put("url", c2226908hE.LIZIZ.get(0));
                                TerminalMonitor.monitorCommonLog("aweme_animated_image_frames_error", jSONObject);
                                jSONObject.toString();
                                return null;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.DynamicCoverHelper$showDynamicCoverInternal$3$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }
                        return null;
                    }
                }, ThreadPoolHelper.getBackgroundExecutor());
            }
        };
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LJJJIL = i;
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LJJJJ = interfaceC1890380zBR;
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LIZJ();
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.display(new DummyImageDisplayListener() { // from class: X.0zGy
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                InterfaceC1893820zGz interfaceC1893820zGz2 = interfaceC1893820zGz;
                if (interfaceC1893820zGz2 != null) {
                    interfaceC1893820zGz2.LIZIZ(smartImageView);
                }
                if (z && !c2226908hELIZ.LIZ()) {
                    Video video2 = video;
                    String message = null;
                    if (video2 != null && video2.getPlayAddr() != null && !TextUtils.isEmpty(video.getPlayAddr().getUri())) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("frames", -1);
                            jSONObject.put("vid", video.getPlayAddr().getUri());
                            jSONObject.put("url", c2226908hELIZ.LIZIZ.get(0));
                            if (th != null) {
                                message = th.getMessage();
                            }
                            jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, message);
                            TerminalMonitor.monitorCommonLog("aweme_animated_image_frames_error", jSONObject);
                            jSONObject.toString();
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ima.DynamicCoverHelper$showDynamicCoverInternal$4", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                        }
                    }
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                if (!C237800pB.LIZ) {
                    smartImageView.setUserVisibleHint(true);
                }
                InterfaceC1893820zGz interfaceC1893820zGz2 = interfaceC1893820zGz;
                if (interfaceC1893820zGz2 != null) {
                    interfaceC1893820zGz2.LIZ(smartImageView, imageInfo);
                }
                if (z2) {
                    smartImageView.startAnimation();
                }
                UrlModel urlModel2 = new UrlModel();
                UrlModel urlModel3 = urlModel;
                C2226908hE c2226908hE = c2226908hELIZ;
                urlModel2.setUri(urlModel3.getUri());
                urlModel2.setUrlList(c2226908hE.LIZIZ);
                Video video2 = video;
                if (video2 != null) {
                    video2.setCachedOuterCoverUrl(urlModel2);
                }
            }
        });
    }
}
