package X;

import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.AlphaVideoPlayable;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CommerceConfigData;
import com.ss.android.ugc.aweme.feed.model.ConfigDataLikeEgg;
import com.ss.android.ugc.aweme.feed.model.FeedAdPreloadData;
import com.ss.android.ugc.aweme.feed.model.LynxResourcePreload;
import com.ss.android.ugc.aweme.feed.model.PreloadResources;
import com.ss.android.ugc.aweme.feed.model.SummerCharge;
import com.ss.android.ugc.aweme.feed.model.TransitionEggInfo;
import com.ss.android.ugc.aweme.feed.model.TransitionEggMore;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18h5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21393218h5 {
    public static final C21393218h5 LIZ = new C21393218h5();
    public static boolean LIZIZ;

    public static void LJ(String rootPath) {
        Intrinsics.checkNotNullParameter(rootPath, "rootPath");
        if (LIZIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(rootPath);
        sb.append("/cny");
        final String strRelease = StringBuilderCache.release(sb);
        C1289480jYF.LJ(new InterfaceC2221041Bpb(strRelease) { // from class: X.13wp
            public final String LIZ;

            @Override // X.InterfaceC2221041Bpb
            public final String getModule() {
                return "CACHE";
            }

            @Override // X.InterfaceC2221041Bpb
            public final long LIZ() {
                try {
                    return FileHelper.LJFF(LIZIZ().getAbsolutePath());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.tu.adt5", "gcandelsi", "java/lang/Exception", ProfileManager.VERSION);
                    return 0L;
                }
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                File file = new File(this.LIZ);
                if (!file.exists()) {
                    file.mkdir();
                }
                return file;
            }

            @Override // X.InterfaceC2221041Bpb
            public final boolean LIZJ() {
                try {
                    FileHelper.LJIJ(LIZIZ());
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.tu.adt5", "cle1saf1", "java/lang/Exception", ProfileManager.VERSION);
                    return true;
                }
            }

            {
                Intrinsics.checkNotNullParameter(strRelease, "rootPath");
                this.LIZ = strRelease;
            }
        });
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(rootPath);
        sb2.append("/effect");
        final String strRelease2 = StringBuilderCache.release(sb2);
        C1289480jYF.LJ(new InterfaceC2221041Bpb(strRelease2) { // from class: X.13wp
            public final String LIZ;

            @Override // X.InterfaceC2221041Bpb
            public final String getModule() {
                return "CACHE";
            }

            @Override // X.InterfaceC2221041Bpb
            public final long LIZ() {
                try {
                    return FileHelper.LJFF(LIZIZ().getAbsolutePath());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.tu.adt5", "gcandelsi", "java/lang/Exception", ProfileManager.VERSION);
                    return 0L;
                }
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                File file = new File(this.LIZ);
                if (!file.exists()) {
                    file.mkdir();
                }
                return file;
            }

            @Override // X.InterfaceC2221041Bpb
            public final boolean LIZJ() {
                try {
                    FileHelper.LJIJ(LIZIZ());
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.tu.adt5", "cle1saf1", "java/lang/Exception", ProfileManager.VERSION);
                    return true;
                }
            }

            {
                Intrinsics.checkNotNullParameter(strRelease2, "rootPath");
                this.LIZ = strRelease2;
            }
        });
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(rootPath);
        sb3.append("/summercharge");
        final String strRelease3 = StringBuilderCache.release(sb3);
        C1289480jYF.LJ(new InterfaceC2221041Bpb(strRelease3) { // from class: X.13wp
            public final String LIZ;

            @Override // X.InterfaceC2221041Bpb
            public final String getModule() {
                return "CACHE";
            }

            @Override // X.InterfaceC2221041Bpb
            public final long LIZ() {
                try {
                    return FileHelper.LJFF(LIZIZ().getAbsolutePath());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.tu.adt5", "gcandelsi", "java/lang/Exception", ProfileManager.VERSION);
                    return 0L;
                }
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                File file = new File(this.LIZ);
                if (!file.exists()) {
                    file.mkdir();
                }
                return file;
            }

            @Override // X.InterfaceC2221041Bpb
            public final boolean LIZJ() {
                try {
                    FileHelper.LJIJ(LIZIZ());
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.tu.adt5", "cle1saf1", "java/lang/Exception", ProfileManager.VERSION);
                    return true;
                }
            }

            {
                Intrinsics.checkNotNullParameter(strRelease3, "rootPath");
                this.LIZ = strRelease3;
            }
        });
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(rootPath);
        sb4.append("/lokibox");
        final String strRelease4 = StringBuilderCache.release(sb4);
        C1289480jYF.LJ(new InterfaceC2221041Bpb(strRelease4) { // from class: X.13wp
            public final String LIZ;

            @Override // X.InterfaceC2221041Bpb
            public final String getModule() {
                return "CACHE";
            }

            @Override // X.InterfaceC2221041Bpb
            public final long LIZ() {
                try {
                    return FileHelper.LJFF(LIZIZ().getAbsolutePath());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.tu.adt5", "gcandelsi", "java/lang/Exception", ProfileManager.VERSION);
                    return 0L;
                }
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                File file = new File(this.LIZ);
                if (!file.exists()) {
                    file.mkdir();
                }
                return file;
            }

            @Override // X.InterfaceC2221041Bpb
            public final boolean LIZJ() {
                try {
                    FileHelper.LJIJ(LIZIZ());
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.tu.adt5", "cle1saf1", "java/lang/Exception", ProfileManager.VERSION);
                    return true;
                }
            }

            {
                Intrinsics.checkNotNullParameter(strRelease4, "rootPath");
                this.LIZ = strRelease4;
            }
        });
        LIZIZ = true;
    }

    public static C1572920qvP LIZLLL(AwemeRawAd awemeRawAd, String str, String str2) {
        String string;
        String logExtra;
        Long creativeId;
        if (awemeRawAd == null || (creativeId = awemeRawAd.getCreativeId()) == null || (string = creativeId.toString()) == null) {
            string = "0";
        }
        String string2 = null;
        if (awemeRawAd != null) {
            logExtra = awemeRawAd.getLogExtra();
            Long groupId = awemeRawAd.getGroupId();
            if (groupId != null) {
                string2 = groupId.toString();
            }
        } else {
            logExtra = null;
        }
        return new C1572920qvP("draw_ad", str, string, logExtra, string2, null, str2, 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r7, com.ss.android.ugc.aweme.feed.model.Aweme r8, java.lang.String r9) {
        /*
            java.lang.String r5 = ""
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "absolutePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            if (r8 == 0) goto Ld1
            java.util.List r0 = r8.getCommerceConfigDataList()
            if (r0 == 0) goto Ld1
            java.util.Iterator r6 = r0.iterator()
        L18:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Ld1
            java.lang.Object r2 = r6.next()
            com.ss.android.ugc.aweme.feed.model.CommerceConfigData r2 = (com.ss.android.ugc.aweme.feed.model.CommerceConfigData) r2
            int r1 = r2.getType()
            r0 = 1
            r3 = 0
            if (r1 != r0) goto L78
            com.ss.android.ugc.aweme.feed.model.ItemLikeEggData r0 = r2.getItemLikeEggData()
            if (r0 == 0) goto L6c
            int r1 = r0.subType
            r0 = 2
            if (r1 != r0) goto L6c
        L37:
            com.ss.android.ugc.aweme.feed.model.ItemLikeEggData r1 = r2.getItemLikeEggData()
            if (r1 == 0) goto L6a
            java.lang.String r0 = r1.likeEggAlphaVideo
            if (r0 == 0) goto L48
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            X.C21410718ju.LJFF(r0, r3, r3)
        L48:
            if (r1 == 0) goto L6a
            java.lang.String r0 = r1.likeButtonAnimationUrl
        L4c:
            com.ss.android.ugc.aweme.base.FrescoHelper.LJIJJ(r0, r3)
            if (r1 == 0) goto L68
            java.lang.String r0 = r1.logoIconUrl
        L53:
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
            r1.with(r7)
            java.lang.String r0 = "ad_cny_egg"
            r1.callerId(r0)
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r1.bitmapConfig(r0)
            r1.download(r3)
            goto L18
        L68:
            r0 = r3
            goto L53
        L6a:
            r0 = r3
            goto L4c
        L6c:
            com.ss.android.ugc.aweme.feed.model.ItemLikeEggData r0 = r2.getItemLikeEggData()
            if (r0 == 0) goto L78
            int r1 = r0.subType
            r0 = 3
            if (r1 != r0) goto L78
            goto L37
        L78:
            int r1 = r2.getType()
            r0 = 25
            if (r1 == r0) goto L37
            int r1 = r2.getType()
            r0 = 22
            if (r1 != r0) goto L18
            java.lang.String r0 = r2.getData()
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L18
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r0 = r2.getData()     // Catch: java.lang.Throwable -> Lbc
            if (r0 != 0) goto L9c
            java.lang.String r0 = "{}"
        L9c:
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r0 = "like_egg_alpha_video"
            java.lang.String r2 = r1.optString(r0, r5)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r0 = "like_button_animation_url"
            java.lang.String r1 = r1.optString(r0, r5)     // Catch: java.lang.Throwable -> Lbc
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r2)     // Catch: java.lang.Throwable -> Lbc
            X.C21410718ju.LJFF(r0, r3, r3)     // Catch: java.lang.Throwable -> Lbc
            com.ss.android.ugc.aweme.base.FrescoHelper.LJIJJ(r1, r3)     // Catch: java.lang.Throwable -> Lbc
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lbc
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lbc
            goto L18
        Lbc:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ad.f.tu.fee167"
            java.lang.String r2 = "dowcnylikegres2"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            goto L18
        Ld1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21393218h5.LIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }

    public static void LIZJ(Context context, Aweme aweme, String absolutePath, final String rit) {
        List<String> awemeChannelNames;
        String strLJIILJJIL;
        List<String> channelNames;
        String strLJIILJJIL2;
        List<UrlModel> resourceUrls;
        String str;
        List<UrlModel> alphaVideoUrls;
        final AwemeRawAd awemeRawAdLIZIZ;
        List<TransitionEggMore> transitionEggMore;
        UrlModel imageUrl;
        List<String> urlList;
        String str2;
        String strHexDigest;
        List<String> urlList2;
        TransitionEggInfo transitionEggInfo;
        UrlModel imageUrl2;
        List<String> urlList3;
        String str3;
        PreloadResources preloadResources;
        UrlModel longClickProgressUrl;
        List<String> urlList4;
        String str4;
        PreloadResources preloadResources2;
        UrlModel longClickGuideUrl;
        List<String> urlList5;
        String str5;
        PreloadResources preloadResources3;
        UrlModel transitionImage;
        List<String> urlList6;
        String str6;
        String str7;
        List<String> urlList7;
        Object next;
        UrlModel webIconUrl;
        List<String> urlList8;
        String str8;
        List<String> urlList9;
        String str9;
        List<String> urlList10;
        String str10;
        List<String> urlList11;
        int i = 0;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            final FeedAdPreloadData feedAdPreloadData = awemeRawAdLIZIZ.getFeedAdPreloadData();
            if (feedAdPreloadData != null) {
                List<AlphaVideoPlayable> alphaVideoResource = feedAdPreloadData.getAlphaVideoResource();
                if (alphaVideoResource != null) {
                    for (final AlphaVideoPlayable alphaVideoPlayable : alphaVideoResource) {
                        UrlModel videoResource = alphaVideoPlayable.getVideoResource();
                        if (videoResource != null) {
                            urlList11 = videoResource.getUrlList();
                        } else {
                            urlList11 = null;
                        }
                        C21410718ju.LJFF(urlList11, null, new C12EO() { // from class: X.18gt
                            @Override // X.C12EO
                            public final void LIZJ(Map<String, ? extends Object> map) {
                                String str11;
                                List<String> urlList12;
                                UrlModel videoResource2 = alphaVideoPlayable.getVideoResource();
                                if (videoResource2 != null && (urlList12 = videoResource2.getUrlList()) != null) {
                                    str11 = urlList12.get(0);
                                } else {
                                    str11 = null;
                                }
                                C21393218h5 c21393218h5 = C21393218h5.LIZ;
                                AwemeRawAd awemeRawAd = awemeRawAdLIZIZ;
                                c21393218h5.getClass();
                                C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(C21393218h5.LIZLLL(awemeRawAd, "feed_ad_alpha_video_resource_download_start", "fs_lynx"));
                                c1570200qr1LIZ.LJIILIIL.LIZLLL(rit, "ad_rit");
                                Pair[] pairArr = new Pair[2];
                                if (str11 == null) {
                                    str11 = "";
                                }
                                pairArr[0] = TuplesKt.to("video_url", str11);
                                pairArr[1] = TuplesKt.to("is_fullscreen", Boolean.valueOf(feedAdPreloadData.isRealFullScreen()));
                                c1570200qr1LIZ.LJIILIIL.LIZ(MapsKt__MapsKt.mutableMapOf(pairArr));
                                c1570200qr1LIZ.LIZIZ();
                            }

                            @Override // X.C12EO
                            public final void LIZIZ(DownloadInfo downloadInfo, Map<String, ? extends Object> map) {
                                String str11;
                                List<String> urlList12;
                                UrlModel videoResource2 = alphaVideoPlayable.getVideoResource();
                                if (videoResource2 != null && (urlList12 = videoResource2.getUrlList()) != null) {
                                    str11 = urlList12.get(0);
                                } else {
                                    str11 = null;
                                }
                                C21393218h5 c21393218h5 = C21393218h5.LIZ;
                                AwemeRawAd awemeRawAd = awemeRawAdLIZIZ;
                                c21393218h5.getClass();
                                C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(C21393218h5.LIZLLL(awemeRawAd, "feed_ad_alpha_video_resource_download_result", "fs_lynx"));
                                c1570200qr1LIZ.LJIILIIL.LIZLLL(rit, "ad_rit");
                                Pair[] pairArr = new Pair[3];
                                if (str11 == null) {
                                    str11 = "";
                                }
                                pairArr[0] = TuplesKt.to("video_url", str11);
                                pairArr[1] = TuplesKt.to("is_fullscreen", Boolean.valueOf(feedAdPreloadData.isRealFullScreen()));
                                pairArr[2] = TuplesKt.to("result", Boolean.TRUE);
                                c1570200qr1LIZ.LJIILIIL.LIZ(MapsKt__MapsKt.mutableMapOf(pairArr));
                                c1570200qr1LIZ.LIZIZ();
                            }

                            @Override // X.C12EO
                            public final void LIZ(DownloadInfo downloadInfo, BaseException baseException, Map<String, ? extends Object> map) {
                                String str11;
                                List<String> urlList12;
                                UrlModel videoResource2 = alphaVideoPlayable.getVideoResource();
                                if (videoResource2 != null && (urlList12 = videoResource2.getUrlList()) != null) {
                                    str11 = urlList12.get(0);
                                } else {
                                    str11 = null;
                                }
                                C21393218h5 c21393218h5 = C21393218h5.LIZ;
                                AwemeRawAd awemeRawAd = awemeRawAdLIZIZ;
                                c21393218h5.getClass();
                                C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(C21393218h5.LIZLLL(awemeRawAd, "feed_ad_alpha_video_resource_download_result", "fs_lynx"));
                                c1570200qr1LIZ.LJIILIIL.LIZLLL(rit, "ad_rit");
                                Pair[] pairArr = new Pair[3];
                                if (str11 == null) {
                                    str11 = "";
                                }
                                pairArr[0] = TuplesKt.to("video_url", str11);
                                pairArr[1] = TuplesKt.to("is_fullscreen", Boolean.valueOf(feedAdPreloadData.isRealFullScreen()));
                                pairArr[2] = TuplesKt.to("result", Boolean.FALSE);
                                c1570200qr1LIZ.LJIILIIL.LIZ(MapsKt__MapsKt.mutableMapOf(pairArr));
                                c1570200qr1LIZ.LIZIZ();
                            }
                        });
                    }
                }
                List<String> preloadWebpResource = feedAdPreloadData.getPreloadWebpResource();
                if (preloadWebpResource != null) {
                    for (final String str11 : preloadWebpResource) {
                        LIZ.getClass();
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (str11 != null && str11.length() != 0) {
                            LJFF(str11, awemeRawAdLIZIZ, LiveAudienceAvatarConfig.V2, "ad_lynx_canvas_custom_player_event", "lynx_resource", "download_start");
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str11);
                            lightenImageRequestBuilderLoad.with(context);
                            lightenImageRequestBuilderLoad.callerId("ad_download_image");
                            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                            lightenImageRequestBuilderLoad.download(new ImageDownloadListener() { // from class: X.18gs
                                public final /* synthetic */ String LIZJ = LiveAudienceAvatarConfig.V2;
                                public final /* synthetic */ String LIZLLL = "ad_lynx_canvas_custom_player_event";
                                public final /* synthetic */ String LJ = "lynx_resource";

                                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                                public final void onCanceled() {
                                }

                                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                                public final void onProgress(float f) {
                                }

                                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                                public final void onCompleted(File file) {
                                    C21393218h5 c21393218h5 = C21393218h5.LIZ;
                                    String str12 = str11;
                                    AwemeRawAd awemeRawAd = awemeRawAdLIZIZ;
                                    String str13 = this.LIZJ;
                                    String str14 = this.LIZLLL;
                                    String str15 = this.LJ;
                                    c21393218h5.getClass();
                                    C21393218h5.LJFF(str12, awemeRawAd, str13, str14, str15, "download_success");
                                }

                                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                                public final void onFailed(Throwable th) {
                                    C21393218h5 c21393218h5 = C21393218h5.LIZ;
                                    String str12 = str11;
                                    AwemeRawAd awemeRawAd = awemeRawAdLIZIZ;
                                    String str13 = this.LIZJ;
                                    String str14 = this.LIZLLL;
                                    String str15 = this.LJ;
                                    c21393218h5.getClass();
                                    C21393218h5.LJFF(str12, awemeRawAd, str13, str14, str15, "download_fail");
                                }
                            });
                        }
                    }
                }
            }
            LynxResourcePreload lynxResourcePreload = awemeRawAdLIZIZ.getLynxResourcePreload();
            if (lynxResourcePreload != null) {
                UrlModel alphaVideoUrl = lynxResourcePreload.getAlphaVideoUrl();
                if (alphaVideoUrl != null) {
                    urlList10 = alphaVideoUrl.getUrlList();
                } else {
                    urlList10 = null;
                }
                C21410718ju.LJFF(urlList10, null, null);
                List<UrlModel> alphaVideoUrls2 = lynxResourcePreload.getAlphaVideoUrls();
                if (alphaVideoUrls2 != null) {
                    Iterator<T> it = alphaVideoUrls2.iterator();
                    while (it.hasNext()) {
                        C21410718ju.LJFF(((UrlModel) it.next()).getUrlList(), null, null);
                    }
                }
                List<UrlModel> resourceUrls2 = lynxResourcePreload.getResourceUrls();
                if (resourceUrls2 != null) {
                    for (UrlModel urlModel : resourceUrls2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(absolutePath);
                        sb.append("/transition/image/");
                        String strRelease = StringBuilderCache.release(sb);
                        C21393218h5 c21393218h5 = LIZ;
                        List<String> urlList12 = urlModel.getUrlList();
                        if (urlList12 != null && (!urlList12.isEmpty())) {
                            str10 = urlList12.get(0);
                        } else {
                            str10 = null;
                        }
                        String uri = urlModel.getUri();
                        if (uri == null) {
                            uri = aweme.getAid();
                        }
                        c21393218h5.getClass();
                        LIZIZ(context, str10, strRelease, uri, awemeRawAdLIZIZ, "effect_3d_webp", rit);
                    }
                }
            }
            UrlModel joyfulEggUrl = awemeRawAdLIZIZ.getJoyfulEggUrl();
            if (joyfulEggUrl != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(absolutePath);
                sb2.append("/cny/turnarounds/image/");
                String strRelease2 = StringBuilderCache.release(sb2);
                C21393218h5 c21393218h52 = LIZ;
                List<String> urlList13 = joyfulEggUrl.getUrlList();
                if ((urlList13 != null && urlList13.isEmpty()) || (urlList9 = joyfulEggUrl.getUrlList()) == null) {
                    str9 = null;
                } else {
                    str9 = urlList9.get(0);
                }
                String aid = aweme.getAid();
                c21393218h52.getClass();
                LIZIZ(context, str9, strRelease2, aid, awemeRawAdLIZIZ, "cny_egg_webp", rit);
            }
            List<AdLynxContainerModel> adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel();
            if (adLynxContainerModel != null) {
                Iterator<T> it2 = adLynxContainerModel.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((AdLynxContainerModel) next).getLynxType() == 15) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                AdLynxContainerModel adLynxContainerModel2 = (AdLynxContainerModel) next;
                if (adLynxContainerModel2 != null && (webIconUrl = adLynxContainerModel2.getWebIconUrl()) != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(absolutePath);
                    sb3.append("/cny/pendant/icon/");
                    String strRelease3 = StringBuilderCache.release(sb3);
                    C21393218h5 c21393218h53 = LIZ;
                    List<String> urlList14 = webIconUrl.getUrlList();
                    if ((urlList14 != null && urlList14.isEmpty()) || (urlList8 = webIconUrl.getUrlList()) == null) {
                        str8 = null;
                    } else {
                        str8 = urlList8.get(0);
                    }
                    String aid2 = aweme.getAid();
                    c21393218h53.getClass();
                    LIZIZ(context, str8, strRelease3, aid2, awemeRawAdLIZIZ, "cny_pendant_icon", rit);
                }
            }
            TransitionEggInfo transitionEggInfo2 = awemeRawAdLIZIZ.getTransitionEggInfo();
            if (transitionEggInfo2 != null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(absolutePath);
                sb4.append("/transition/image/");
                String strRelease4 = StringBuilderCache.release(sb4);
                C21393218h5 c21393218h54 = LIZ;
                UrlModel imageUrl3 = transitionEggInfo2.getImageUrl();
                if (imageUrl3 != null && (urlList7 = imageUrl3.getUrlList()) != null && (!urlList7.isEmpty())) {
                    str7 = urlList7.get(0);
                } else {
                    str7 = null;
                }
                String aid3 = aweme.getAid();
                c21393218h54.getClass();
                LIZIZ(context, str7, strRelease4, aid3, awemeRawAdLIZIZ, "effect_3d_webp", rit);
            }
            SummerCharge summerCharge = awemeRawAdLIZIZ.getSummerCharge();
            if (summerCharge != null && (preloadResources3 = summerCharge.getPreloadResources()) != null && (transitionImage = preloadResources3.getTransitionImage()) != null) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(absolutePath);
                sb5.append("/summercharge/turnarounds/image/");
                String strRelease5 = StringBuilderCache.release(sb5);
                C21393218h5 c21393218h55 = LIZ;
                List<String> urlList15 = transitionImage.getUrlList();
                if ((urlList15 != null && urlList15.isEmpty()) || (urlList6 = transitionImage.getUrlList()) == null) {
                    str6 = null;
                } else {
                    str6 = urlList6.get(0);
                }
                String uri2 = transitionImage.getUri();
                if (uri2 == null) {
                    uri2 = aweme.getAid();
                }
                c21393218h55.getClass();
                LIZIZ(context, str6, strRelease5, uri2, awemeRawAdLIZIZ, "summer_charge_webp", rit);
            }
            SummerCharge summerCharge2 = awemeRawAdLIZIZ.getSummerCharge();
            if (summerCharge2 != null && (preloadResources2 = summerCharge2.getPreloadResources()) != null && (longClickGuideUrl = preloadResources2.getLongClickGuideUrl()) != null) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(absolutePath);
                sb6.append("/summercharge/guide/image/");
                String strRelease6 = StringBuilderCache.release(sb6);
                C21393218h5 c21393218h56 = LIZ;
                List<String> urlList16 = longClickGuideUrl.getUrlList();
                if ((urlList16 != null && urlList16.isEmpty()) || (urlList5 = longClickGuideUrl.getUrlList()) == null) {
                    str5 = null;
                } else {
                    str5 = urlList5.get(0);
                }
                String uri3 = longClickGuideUrl.getUri();
                if (uri3 == null) {
                    uri3 = aweme.getAid();
                }
                c21393218h56.getClass();
                LIZIZ(context, str5, strRelease6, uri3, awemeRawAdLIZIZ, "summer_charge_guide", rit);
            }
            SummerCharge summerCharge3 = awemeRawAdLIZIZ.getSummerCharge();
            if (summerCharge3 != null && (preloadResources = summerCharge3.getPreloadResources()) != null && (longClickProgressUrl = preloadResources.getLongClickProgressUrl()) != null) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(absolutePath);
                sb7.append("/summercharge/longclick/image/");
                String strRelease7 = StringBuilderCache.release(sb7);
                C21393218h5 c21393218h57 = LIZ;
                List<String> urlList17 = longClickProgressUrl.getUrlList();
                if ((urlList17 != null && urlList17.isEmpty()) || (urlList4 = longClickProgressUrl.getUrlList()) == null) {
                    str4 = null;
                } else {
                    str4 = urlList4.get(0);
                }
                String uri4 = longClickProgressUrl.getUri();
                if (uri4 == null) {
                    uri4 = aweme.getAid();
                }
                c21393218h57.getClass();
                LIZIZ(context, str4, strRelease7, uri4, awemeRawAdLIZIZ, "summer_charge_long_click", rit);
            }
            FeedAdPreloadData feedAdPreloadData2 = awemeRawAdLIZIZ.getFeedAdPreloadData();
            if (feedAdPreloadData2 != null && (transitionEggInfo = feedAdPreloadData2.getTransitionEggInfo()) != null && (imageUrl2 = transitionEggInfo.getImageUrl()) != null) {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(absolutePath);
                sb8.append("/lokibox/playable/image/");
                String strRelease8 = StringBuilderCache.release(sb8);
                C21393218h5 c21393218h58 = LIZ;
                List<String> urlList18 = imageUrl2.getUrlList();
                if ((urlList18 != null && urlList18.isEmpty()) || (urlList3 = imageUrl2.getUrlList()) == null) {
                    str3 = null;
                } else {
                    str3 = urlList3.get(0);
                }
                String aid4 = aweme.getAid();
                c21393218h58.getClass();
                LIZIZ(context, str3, strRelease8, aid4, awemeRawAdLIZIZ, "fs_lynx", rit);
            }
            FeedAdPreloadData feedAdPreloadData3 = awemeRawAdLIZIZ.getFeedAdPreloadData();
            if (feedAdPreloadData3 != null && (transitionEggMore = feedAdPreloadData3.getTransitionEggMore()) != null) {
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(absolutePath);
                sb9.append("/lokibox/more/image/");
                String strRelease9 = StringBuilderCache.release(sb9);
                for (TransitionEggMore transitionEggMore2 : transitionEggMore) {
                    UrlModel imageUrl4 = transitionEggMore2.getImageUrl();
                    if ((imageUrl4 != null && (urlList2 = imageUrl4.getUrlList()) != null && urlList2.isEmpty()) || (imageUrl = transitionEggMore2.getImageUrl()) == null || (urlList = imageUrl.getUrlList()) == null) {
                        str2 = null;
                    } else {
                        str2 = urlList.get(0);
                        if (str2 != null && str2.length() != 0) {
                            strHexDigest = Md5Utils.hexDigest(str2);
                        }
                        LIZ.getClass();
                        LIZIZ(context, str2, strRelease9, strHexDigest, awemeRawAdLIZIZ, "fs_lynx", rit);
                    }
                    strHexDigest = null;
                    LIZ.getClass();
                    LIZIZ(context, str2, strRelease9, strHexDigest, awemeRawAdLIZIZ, "fs_lynx", rit);
                }
            }
        }
        LIZ(context, aweme, absolutePath);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        Intrinsics.checkNotNullParameter(rit, "rit");
        if (aweme != null) {
            try {
                List<CommerceConfigData> commerceConfigDataList = aweme.getCommerceConfigDataList();
                if (commerceConfigDataList != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : commerceConfigDataList) {
                        if (((CommerceConfigData) obj).getType() == 25) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        String data = ((CommerceConfigData) it3.next()).getData();
                        if (data != null) {
                            ConfigDataLikeEgg configDataLikeEgg = (ConfigDataLikeEgg) GsonUtil.fromJson(data, ConfigDataLikeEgg.class);
                            if (configDataLikeEgg != null) {
                                LynxResourcePreload lynxResourcePreload2 = configDataLikeEgg.getLynxResourcePreload();
                                if (lynxResourcePreload2 != null && (alphaVideoUrls = lynxResourcePreload2.getAlphaVideoUrls()) != null) {
                                    for (UrlModel urlModel2 : alphaVideoUrls) {
                                        StringBuilder sb10 = StringBuilderCache.get();
                                        sb10.append("下载非标广告数据:lynxResourcePreload_alphaVideoUrls: ");
                                        sb10.append(urlModel2.getUri());
                                        AdALogHelper.LIZIZ("FeedTurnaroundsHelper", StringBuilderCache.release(sb10));
                                        C21410718ju.LJFF(urlModel2.getUrlList(), null, null);
                                    }
                                }
                                LynxResourcePreload lynxResourcePreload3 = configDataLikeEgg.getLynxResourcePreload();
                                if (lynxResourcePreload3 != null && (resourceUrls = lynxResourcePreload3.getResourceUrls()) != null) {
                                    for (UrlModel urlModel3 : resourceUrls) {
                                        StringBuilder sb11 = StringBuilderCache.get();
                                        sb11.append("下载非标广告数据:lynxResourcePreload_resourceUrls: ");
                                        sb11.append(urlModel3.getUri());
                                        AdALogHelper.LIZIZ("FeedTurnaroundsHelper", StringBuilderCache.release(sb11));
                                        StringBuilder sb12 = StringBuilderCache.get();
                                        sb12.append(absolutePath);
                                        sb12.append("/transition/image/");
                                        String strRelease10 = StringBuilderCache.release(sb12);
                                        C21393218h5 c21393218h59 = LIZ;
                                        List<String> urlList19 = urlModel3.getUrlList();
                                        if (urlList19 != null && (!urlList19.isEmpty())) {
                                            str = urlList19.get(i);
                                        } else {
                                            str = null;
                                        }
                                        String uri5 = urlModel3.getUri();
                                        if (uri5 == null) {
                                            uri5 = aweme.getAid();
                                        }
                                        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                                        c21393218h59.getClass();
                                        LIZIZ(context, str, strRelease10, uri5, awemeRawAdLIZIZ2, "effect_3d_webp", rit);
                                        i = 0;
                                    }
                                }
                                FeedAdPreloadData feedAdPreloadData4 = configDataLikeEgg.getFeedAdPreloadData();
                                if (feedAdPreloadData4 != null && (channelNames = feedAdPreloadData4.getChannelNames()) != null) {
                                    for (String str12 : channelNames) {
                                        StringBuilder sb13 = StringBuilderCache.get();
                                        sb13.append("下载非标广告数据:feedAdPreloadData_channelNames: ");
                                        sb13.append(str12);
                                        AdALogHelper.LIZIZ("FeedTurnaroundsHelper", StringBuilderCache.release(sb13));
                                        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
                                        if (iAdLandPagePreloadServiceLJIILL != null) {
                                            strLJIILJJIL2 = iAdLandPagePreloadServiceLJIILL.LJIILJJIL("playable");
                                        } else {
                                            strLJIILJJIL2 = null;
                                        }
                                        InterfaceC1545710qDW interfaceC1545710qDWLIZIZ = C1033090csi.LIZ.LIZIZ();
                                        if (interfaceC1545710qDWLIZIZ != null) {
                                            interfaceC1545710qDWLIZIZ.LJI(str12, strLJIILJJIL2, "playable");
                                        }
                                    }
                                }
                                FeedAdPreloadData feedAdPreloadData5 = configDataLikeEgg.getFeedAdPreloadData();
                                if (feedAdPreloadData5 != null && (awemeChannelNames = feedAdPreloadData5.getAwemeChannelNames()) != null) {
                                    for (String str13 : awemeChannelNames) {
                                        StringBuilder sb14 = StringBuilderCache.get();
                                        sb14.append("下载非标广告数据:feedAdPreloadData_awemeChannelNames: ");
                                        sb14.append(str13);
                                        AdALogHelper.LIZIZ("FeedTurnaroundsHelper", StringBuilderCache.release(sb14));
                                        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL2 = AdLandPagePreloadServiceImpl.LJIILL();
                                        if (iAdLandPagePreloadServiceLJIILL2 != null) {
                                            strLJIILJJIL = iAdLandPagePreloadServiceLJIILL2.LJIILJJIL("lynx_splash");
                                        } else {
                                            strLJIILJJIL = null;
                                        }
                                        InterfaceC1545710qDW interfaceC1545710qDWLIZIZ2 = C1033090csi.LIZ.LIZIZ();
                                        if (interfaceC1545710qDWLIZIZ2 != null) {
                                            interfaceC1545710qDWLIZIZ2.LJI(str13, strLJIILJJIL, "lynx_splash");
                                        }
                                    }
                                }
                            }
                        }
                        i = 0;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.tu.fee167", "downloadConfigDataResource", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LJFF(String str, AwemeRawAd awemeRawAd, String str2, String str3, String str4, String str5) {
        if (str3 != null) {
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAd, str3, null);
            c19818112ZcLJ.LIZLLL(str4, "refer");
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("event_name", str5);
            if (str == null) {
                str = "";
            }
            pairArr[1] = TuplesKt.to("resource_url", str);
            if (str2 == null) {
                str2 = "";
            }
            pairArr[2] = TuplesKt.to("type", str2);
            c19818112ZcLJ.LIZ(MapsKt__MapsKt.mutableMapOf(pairArr));
            c19818112ZcLJ.LJIIIZ();
        }
    }

    public static void LIZIZ(Context context, final String str, String str2, String str3, final AwemeRawAd awemeRawAd, final String str4, final String str5) {
        if (context != null && str != null && str.length() != 0 && str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
            AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(str);
            absDownloadTaskWith.savePath(str2);
            absDownloadTaskWith.name(str3);
            absDownloadTaskWith.monitorScene("ad_feed_egg_webp");
            absDownloadTaskWith.setCacheLifeTimeMax(604800L);
            absDownloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.18h6
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onStart(DownloadInfo downloadInfo) {
                    super.onStart(downloadInfo);
                    C21393218h5 c21393218h5 = C21393218h5.LIZ;
                    AwemeRawAd awemeRawAd2 = awemeRawAd;
                    String str6 = str4;
                    c21393218h5.getClass();
                    C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(C21393218h5.LIZLLL(awemeRawAd2, "preload_start", str6));
                    c1570200qr1LIZ.LJIILIIL.LIZLLL(str5, "ad_rit");
                    c1570200qr1LIZ.LJIILIIL.LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("image_url", str)));
                    c1570200qr1LIZ.LIZIZ();
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onCanceled(DownloadInfo downloadInfo) {
                    super.onCanceled(downloadInfo);
                    C21393218h5 c21393218h5 = C21393218h5.LIZ;
                    AwemeRawAd awemeRawAd2 = awemeRawAd;
                    String str6 = str4;
                    c21393218h5.getClass();
                    C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(C21393218h5.LIZLLL(awemeRawAd2, "preload_result", str6));
                    c1570200qr1LIZ.LJIILIIL.LIZLLL(str5, "ad_rit");
                    c1570200qr1LIZ.LJIILIIL.LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 2), TuplesKt.to("image_url", str)));
                    c1570200qr1LIZ.LIZIZ();
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) {
                    super.onSuccessed(downloadInfo);
                    C21393218h5 c21393218h5 = C21393218h5.LIZ;
                    AwemeRawAd awemeRawAd2 = awemeRawAd;
                    String str6 = str4;
                    c21393218h5.getClass();
                    C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(C21393218h5.LIZLLL(awemeRawAd2, "preload_result", str6));
                    c1570200qr1LIZ.LJIILIIL.LIZLLL(str5, "ad_rit");
                    c1570200qr1LIZ.LJIILIIL.LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 0), TuplesKt.to("image_url", str)));
                    c1570200qr1LIZ.LIZIZ();
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    String errorMessage;
                    super.onFailed(downloadInfo, baseException);
                    C21393218h5 c21393218h5 = C21393218h5.LIZ;
                    AwemeRawAd awemeRawAd2 = awemeRawAd;
                    String str6 = str4;
                    c21393218h5.getClass();
                    C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(C21393218h5.LIZLLL(awemeRawAd2, "preload_result", str6));
                    c1570200qr1LIZ.LJIILIIL.LIZLLL(str5, "ad_rit");
                    Pair[] pairArr = new Pair[3];
                    pairArr[0] = TuplesKt.to("result", 1);
                    if (baseException == null || (errorMessage = baseException.getErrorMessage()) == null) {
                        errorMessage = "failed";
                    }
                    pairArr[1] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, errorMessage);
                    pairArr[2] = TuplesKt.to("image_url", str);
                    c1570200qr1LIZ.LJIILIIL.LIZ(MapsKt__MapsKt.mutableMapOf(pairArr));
                    c1570200qr1LIZ.LIZIZ();
                }
            });
            absDownloadTaskWith.download();
        }
    }
}
