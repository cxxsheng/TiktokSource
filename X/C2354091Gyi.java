package X;

import android.content.Context;
import android.util.LruCache;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMediaVideoOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.EncryptedVideoApiManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.File;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS273S0300000_51;
import kotlin.jvm.internal.ALambdaS30S0300100_51;
import kotlin.jvm.internal.ALambdaS74S1300000_51;
import kotlin.jvm.internal.ALambdaS8S1300100_51;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gyi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354091Gyi {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZ() {
        AbstractC2354141Gyn<C2353931GyS, C2354121Gyl> abstractC2354141Gyn = new AbstractC2354141Gyn<C2353931GyS, C2354121Gyl>() { // from class: X.1GyW
            @Override // X.AbstractC2354141Gyn
            public final void LIZ(C2353931GyS c2353931GyS, Function1<? super C2354121Gyl, Unit> outputcallback) {
                String strLIZLLL;
                EncryptUrlModel originUrl;
                List<String> urlListForSize;
                final C2353931GyS inputContext = c2353931GyS;
                Intrinsics.checkNotNullParameter(inputContext, "inputContext");
                Intrinsics.checkNotNullParameter(outputcallback, "outputcallback");
                Message message = inputContext.LIZLLL;
                String str = null;
                Object objFirstOrNull = null;
                str = null;
                if (message == null) {
                    strLIZLLL = null;
                } else {
                    Object contentObj = message.getContentObj();
                    if ((contentObj != null || (contentObj = C1754270vdu.LIZIZ().LJLIL(message, true)) != null) && !(contentObj instanceof StoryPictureContent)) {
                        contentObj = null;
                    }
                    StoryPictureContent storyPictureContent = (StoryPictureContent) contentObj;
                    if (storyPictureContent != null) {
                        strLIZLLL = storyPictureContent.getPicturePath(message);
                    } else {
                        strLIZLLL = null;
                    }
                    if (!C1900090zR6.LIZ(strLIZLLL)) {
                        LruCache<String, String> lruCache = C0MGX.LIZ;
                        strLIZLLL = C0MGX.LIZLLL(storyPictureContent, message, false);
                    }
                }
                boolean zLIZ = C1900090zR6.LIZ(strLIZLLL);
                IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PictureUrlObtainProcess checkLocalFileExists ");
                sb.append(zLIZ);
                sb.append(" localPath: ");
                sb.append(strLIZLLL);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (zLIZ) {
                    inputContext.LJIIIZ = strLIZLLL;
                    AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn2 = this.LIZIZ;
                    if (abstractC2354141Gyn2 == 0) {
                        C2354121Gyl c2354121Gyl = new C2354121Gyl();
                        c2354121Gyl.LIZ = true;
                        c2354121Gyl.LJFF = strLIZLLL;
                        c2354121Gyl.LIZIZ = this.LIZ;
                        outputcallback.invoke(c2354121Gyl);
                        return;
                    }
                    abstractC2354141Gyn2.LIZ(inputContext, outputcallback);
                    return;
                }
                final ALambdaS273S0300000_51 aLambdaS273S0300000_51 = new ALambdaS273S0300000_51(inputContext, (C2353931GyS) this, (C2353971GyW) outputcallback, (Function1<? super C2354121Gyl, Unit>) 14);
                Message message2 = inputContext.LIZLLL;
                if (message2 == null) {
                    IMLog2.LJIIJ(iMModuleTag, "getDownloadUrl from input urlModel", null);
                    UrlModel urlModel = inputContext.LIZJ;
                    if (urlModel != null) {
                        List<String> urlList = urlModel.getUrlList();
                        if (urlList != null) {
                            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList);
                        }
                        aLambdaS273S0300000_51.invoke(new Pair(objFirstOrNull, "getDownloadUrl from urlModel"));
                        return;
                    }
                    C559630LqQ.LJFF("getDownloadUrl no urlModel", false, false, false, 14);
                    return;
                }
                IMLog2.LJIIJ(iMModuleTag, "getDownloadUrl from message", null);
                Object contentObj2 = message2.getContentObj();
                if ((contentObj2 != null || (contentObj2 = C1754270vdu.LIZIZ().LJLIL(message2, true)) != null) && !(contentObj2 instanceof StoryPictureContent)) {
                    contentObj2 = null;
                }
                StoryPictureContent storyPictureContent2 = (StoryPictureContent) contentObj2;
                if (storyPictureContent2 != null) {
                    originUrl = storyPictureContent2.getOriginUrl();
                } else {
                    originUrl = null;
                }
                String str2 = inputContext.LJIIJ.LJ;
                if (str2 == null) {
                    C559630LqQ.LJFF("getDownloadUrl no size", false, false, false, 14);
                }
                if (originUrl != null && (urlListForSize = originUrl.getUrlListForSize(str2)) != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlListForSize);
                }
                if (C1748690vUu.LIZ(str)) {
                    aLambdaS273S0300000_51.invoke(new Pair(str, "getDownloadUrl from local"));
                    return;
                }
                final long jCurrentTimeMillis = System.currentTimeMillis();
                if (originUrl == null) {
                    return;
                }
                originUrl.fetchUrlList(str2, new InterfaceC558320LoJ() { // from class: X.1Fn3
                    @Override // X.InterfaceC558320LoJ
                    public final void onFailure(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        inputContext.LIZIZ.LIZLLL = System.currentTimeMillis() - jCurrentTimeMillis;
                        Function1<Pair<String, String>, Unit> function1 = aLambdaS273S0300000_51;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getUrlList error ");
                        sb2.append(t2);
                        function1.invoke(new Pair<>(null, StringBuilderCache.release(sb2)));
                    }

                    @Override // X.InterfaceC558320LoJ
                    public final void LIZ(C408980Fu1 result) {
                        Object objFirstOrNull2;
                        Intrinsics.checkNotNullParameter(result, "result");
                        inputContext.LIZIZ.LIZLLL = System.currentTimeMillis() - jCurrentTimeMillis;
                        Function1<Pair<String, String>, Unit> function1 = aLambdaS273S0300000_51;
                        List<String> listLIZIZ = result.LIZIZ();
                        if (listLIZIZ != null) {
                            objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) listLIZIZ);
                        } else {
                            objFirstOrNull2 = null;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getUrlList from Server, cost ");
                        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        sb2.append('}');
                        function1.invoke(new Pair<>(objFirstOrNull2, StringBuilderCache.release(sb2)));
                    }
                });
            }
        };
        AbstractC2354141Gyn abstractC2354141Gyn2 = new AbstractC2354141Gyn<C2353931GyS, C2354121Gyl>() { // from class: X.1GyZ
            /* JADX WARN: Removed duplicated region for block: B:28:0x00b2  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x0124  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x012c  */
            @Override // X.AbstractC2354141Gyn
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C2353931GyS r16, kotlin.jvm.functions.Function1<? super X.C2354121Gyl, kotlin.Unit> r17) {
                /*
                    Method dump skipped, instructions count: 357
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2354001GyZ.LIZ(java.lang.Object, kotlin.jvm.functions.Function1):void");
            }
        };
        AbstractC2354141Gyn abstractC2354141Gyn3 = new AbstractC2354141Gyn<C2353931GyS, C2354121Gyl>() { // from class: X.1GyX
            /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x010c  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0151  */
            @Override // X.AbstractC2354141Gyn
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C2353931GyS r10, kotlin.jvm.functions.Function1<? super X.C2354121Gyl, kotlin.Unit> r11) {
                /*
                    Method dump skipped, instructions count: 504
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2353981GyX.LIZ(java.lang.Object, kotlin.jvm.functions.Function1):void");
            }
        };
        abstractC2354141Gyn.LIZIZ = abstractC2354141Gyn3;
        AbstractC2354141Gyn abstractC2354141Gyn4 = new AbstractC2354141Gyn<C2353931GyS, C2354121Gyl>() { // from class: X.1Gyh
            @Override // X.AbstractC2354141Gyn
            public final void LIZ(C2353931GyS c2353931GyS, Function1<? super C2354121Gyl, Unit> outputcallback) {
                final C2353931GyS inputContext = c2353931GyS;
                Intrinsics.checkNotNullParameter(inputContext, "inputContext");
                Intrinsics.checkNotNullParameter(outputcallback, "outputcallback");
                if (C1900090zR6.LIZ(inputContext.LJIIIZ)) {
                    IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "PictureDownloadProcess has decryptPath no need download", null);
                    AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn5 = this.LIZIZ;
                    if (abstractC2354141Gyn5 == 0) {
                        C2354121Gyl c2354121Gyl = new C2354121Gyl();
                        c2354121Gyl.LIZ = true;
                        c2354121Gyl.LIZIZ = this.LIZ;
                        c2354121Gyl.LJFF = inputContext.LJIIIZ;
                        outputcallback.invoke(c2354121Gyl);
                        return;
                    }
                    abstractC2354141Gyn5.LIZ(inputContext, outputcallback);
                    return;
                }
                String str = inputContext.LJII;
                final ALambdaS273S0300000_51 aLambdaS273S0300000_51 = new ALambdaS273S0300000_51(inputContext, (C2353931GyS) this, (C2354081Gyh) outputcallback, (Function1<? super C2354121Gyl, Unit>) 13);
                if (str != null && str.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("picture_download_");
                    sb.append(inputContext.LIZ);
                    final String strLIZ = C1752010vaG.LIZ(str, StringBuilderCache.release(sb));
                    if (C1900090zR6.LIZ(strLIZ)) {
                        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("downloadPicture no need, ");
                        sb2.append(strLIZ);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                        aLambdaS273S0300000_51.invoke(new Pair(strLIZ, ""));
                        return;
                    }
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    File file = new File(strLIZ);
                    IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("start downloadPicture parent ");
                    sb3.append(file.getParent());
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("start downloadPicture name ");
                    sb4.append(file.getName());
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb4), null);
                    C1737480vCp c1737480vCp = new C1737480vCp();
                    c1737480vCp.LIZIZ = str;
                    c1737480vCp.LIZJ = file.getParent();
                    c1737480vCp.LIZLLL = file.getName();
                    c1737480vCp.LJ = 3;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("downloadPicture finalPath ");
                    sb5.append(strLIZ);
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb5), null);
                    c1737480vCp.LJII = new AbsDownloadListener() { // from class: X.1GAO
                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onProgress(DownloadInfo downloadInfo) {
                            super.onProgress(downloadInfo);
                            if (downloadInfo != null) {
                                C2353931GyS c2353931GyS2 = inputContext;
                                int downloadProcess = downloadInfo.getDownloadProcess();
                                IMModuleTag iMModuleTag3 = IMModuleTag.IM_MEDIA;
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("downloadPicture onProgress ");
                                sb6.append(downloadProcess);
                                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb6), null);
                                C1GAP c1gap = c2353931GyS2.LJIIJ.LIZLLL;
                                if (c1gap != null) {
                                    c1gap.onProgress(downloadProcess);
                                }
                            }
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onSuccessed(DownloadInfo entity) {
                            Intrinsics.checkNotNullParameter(entity, "entity");
                            super.onSuccessed(entity);
                            inputContext.LIZIZ.LIZJ = System.currentTimeMillis() - jCurrentTimeMillis;
                            IMModuleTag iMModuleTag3 = IMModuleTag.IM_MEDIA;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("downloadPicture onSuccessed ");
                            sb6.append(C1900090zR6.LIZ(strLIZ));
                            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb6), null);
                            aLambdaS273S0300000_51.invoke(new Pair<>(strLIZ, ""));
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                            super.onFailed(downloadInfo, baseException);
                            IMModuleTag iMModuleTag3 = IMModuleTag.IM_MEDIA;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("downloadPicture onFailed ");
                            sb6.append(downloadInfo);
                            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb6), null);
                            aLambdaS273S0300000_51.invoke(new Pair<>(null, String.valueOf(baseException)));
                        }
                    };
                    EmojiServiceProxy.get().LJJIIJZLJL(c1737480vCp, "PictureDownloadProcess");
                    return;
                }
                aLambdaS273S0300000_51.invoke(new Pair(null, "downloadUrl isNullOrEmpty"));
            }
        };
        abstractC2354141Gyn3.LIZIZ = abstractC2354141Gyn4;
        abstractC2354141Gyn4.LIZIZ = abstractC2354141Gyn2;
        return TuplesKt.to(abstractC2354141Gyn, abstractC2354141Gyn2);
    }

    public static Pair LIZIZ() {
        AbstractC2354141Gyn<C2353921GyR, C2354131Gym> abstractC2354141Gyn = new AbstractC2354141Gyn<C2353921GyR, C2354131Gym>() { // from class: X.1Gyd
            @Override // X.AbstractC2354141Gyn
            public final void LIZ(C2353921GyR c2353921GyR, Function1<? super C2354131Gym, Unit> outputcallback) {
                String strLJFF;
                C2353921GyR inputContext = c2353921GyR;
                Intrinsics.checkNotNullParameter(inputContext, "inputContext");
                Intrinsics.checkNotNullParameter(outputcallback, "outputcallback");
                Message message = inputContext.LIZLLL;
                if (message == null) {
                    strLJFF = null;
                } else {
                    LruCache<String, String> lruCache = C0MGX.LIZ;
                    strLJFF = C0MGX.LJFF(message);
                }
                boolean zLIZ = C1900090zR6.LIZ(strLJFF);
                IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VideoUrlObtainProcess checkLocalFileExists ");
                sb.append(zLIZ);
                sb.append(" localPath: ");
                sb.append(strLJFF);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (zLIZ) {
                    inputContext.LJIIL = strLJFF;
                    AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn2 = this.LIZIZ;
                    if (abstractC2354141Gyn2 == 0) {
                        C2354131Gym c2354131Gym = new C2354131Gym(0);
                        c2354131Gym.LIZ = true;
                        c2354131Gym.LJFF = strLJFF;
                        c2354131Gym.LIZIZ = this.LIZ;
                        outputcallback.invoke(c2354131Gym);
                        return;
                    }
                    abstractC2354141Gyn2.LIZ(inputContext, outputcallback);
                    return;
                }
                String str = inputContext.LJIIIIZZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str2 = EncryptedVideoApiManager.LIZ;
                if (str == null) {
                    str = "";
                }
                EncryptedVideoApiManager.LIZLLL(str, inputContext.LIZLLL, new ALambdaS30S0300100_51(inputContext, (C2353921GyR) jCurrentTimeMillis, (long) outputcallback, (Function1<? super C2354131Gym, Unit>) this, (C2354041Gyd) 1));
            }
        };
        AbstractC2354141Gyn abstractC2354141Gyn2 = new AbstractC2354141Gyn<C2353921GyR, C2354131Gym>() { // from class: X.1Gyc
            @Override // X.AbstractC2354141Gyn
            public final void LIZ(C2353921GyR c2353921GyR, Function1<? super C2354131Gym, Unit> outputcallback) {
                String str;
                C2353921GyR inputContext = c2353921GyR;
                Intrinsics.checkNotNullParameter(inputContext, "inputContext");
                Intrinsics.checkNotNullParameter(outputcallback, "outputcallback");
                if (C1900090zR6.LIZ(inputContext.LJIIL)) {
                    IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "VideoDecryptProcess has decryptPath no need to decryptFile", null);
                    AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn3 = this.LIZIZ;
                    if (abstractC2354141Gyn3 == 0) {
                        C2354131Gym c2354131Gym = new C2354131Gym(0);
                        c2354131Gym.LIZ = true;
                        c2354131Gym.LIZIZ = this.LIZ;
                        c2354131Gym.LJFF = inputContext.LJIIL;
                        outputcallback.invoke(c2354131Gym);
                        return;
                    }
                    abstractC2354141Gyn3.LIZ(inputContext, outputcallback);
                    return;
                }
                String str2 = inputContext.LJIIJJI;
                String str3 = inputContext.LJIIJ;
                if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                    String strLJI = C1752010vaG.LJI(inputContext.LJIIIZ, inputContext);
                    StringBuilder sb = StringBuilderCache.get();
                    C2344011GiS c2344011GiS = inputContext.LJIILIIL;
                    if (c2344011GiS != null) {
                        str = c2344011GiS.LIZJ;
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    sb.append(strLJI);
                    String strRelease = StringBuilderCache.release(sb);
                    IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("decryptVideo start downloadPath ");
                    sb2.append(inputContext.LJIIJJI);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("decryptVideo start secretKey ");
                    sb3.append(str3);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("decryptVideo start finalSavePath ");
                    sb4.append(strRelease);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    InterfaceC1745160vPD avTools = PlatformAbility.LIZIZ.getAvTools();
                    Context contextLIZJ = C1740710vI2.LIZJ();
                    String str4 = inputContext.LJIIJJI;
                    if (str4 == null) {
                        str4 = "";
                    }
                    avTools.LJJIII(contextLIZJ, str4, strRelease, str3, new ALambdaS8S1300100_51(inputContext, (C2353921GyR) jCurrentTimeMillis, (long) strRelease, (String) this, (C2354031Gyc) outputcallback, (Function1<? super C2354131Gym, Unit>) 3));
                    return;
                }
                C2354131Gym c2354131Gym2 = new C2354131Gym(0);
                c2354131Gym2.LIZ = false;
                c2354131Gym2.LIZLLL = "downloadPath or secretKey is empty";
                c2354131Gym2.LIZIZ = this.LIZ;
                outputcallback.invoke(c2354131Gym2);
            }
        };
        AbstractC2354141Gyn abstractC2354141Gyn3 = new AbstractC2354141Gyn<C2353921GyR, C2354131Gym>() { // from class: X.1Gya
            @Override // X.AbstractC2354141Gyn
            public final void LIZ(C2353921GyR c2353921GyR, Function1<? super C2354131Gym, Unit> outputcallback) {
                String strLJ;
                boolean z;
                C2353921GyR inputContext = c2353921GyR;
                Intrinsics.checkNotNullParameter(inputContext, "inputContext");
                Intrinsics.checkNotNullParameter(outputcallback, "outputcallback");
                Message message = inputContext.LIZLLL;
                if (message != null) {
                    strLJ = C1752010vaG.LJ(message, ".mp4");
                } else {
                    strLJ = null;
                }
                if (ImMediaVideoOptExperiment.LIZ() && FileUtils.LIZ(strLJ)) {
                    IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoFileCacheProcess has localOriginVideoPath no need download ");
                    sb.append(strLJ);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    inputContext.LJIIL = strLJ;
                    AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn4 = this.LIZIZ;
                    if (abstractC2354141Gyn4 != 0) {
                        abstractC2354141Gyn4.LIZ(inputContext, outputcallback);
                        return;
                    }
                    C2354131Gym c2354131Gym = new C2354131Gym(0);
                    c2354131Gym.LIZ = true;
                    c2354131Gym.LJFF = strLJ;
                    c2354131Gym.LIZIZ = this.LIZ;
                    outputcallback.invoke(c2354131Gym);
                    return;
                }
                if (C1900090zR6.LIZ(inputContext.LJIIL)) {
                    IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "VideoFileCacheProcess has decryptPath no need download", null);
                    AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn5 = this.LIZIZ;
                    if (abstractC2354141Gyn5 == 0) {
                        C2354131Gym c2354131Gym2 = new C2354131Gym(0);
                        c2354131Gym2.LIZ = true;
                        c2354131Gym2.LIZIZ = this.LIZ;
                        c2354131Gym2.LJFF = inputContext.LJIIL;
                        outputcallback.invoke(c2354131Gym2);
                        return;
                    }
                    abstractC2354141Gyn5.LIZ(inputContext, outputcallback);
                    return;
                }
                boolean zLIZLLL = inputContext.LJIILIIL.LIZ.LIZLLL();
                String str = inputContext.LJIIIZ;
                String strLJI = C1752010vaG.LJI(str, inputContext);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(inputContext.LJIILIIL.LIZJ);
                sb2.append(strLJI);
                String strRelease = StringBuilderCache.release(sb2);
                IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("VideoFileCacheProcess get video cache file, isUseCacheFile ");
                sb3.append(zLIZLLL);
                sb3.append(" file path ");
                sb3.append(strRelease);
                sb3.append(' ');
                sb3.append(FileUtils.LIZ(strRelease));
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
                if (str != null && str.length() != 0 && zLIZLLL && FileUtils.LIZ(strRelease)) {
                    z = false;
                } else {
                    z = true;
                }
                inputContext.LIZIZ.LIZ = !z;
                if (z) {
                    IMLog2.LJIIJ(iMModuleTag2, "cache file fail", null);
                    AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn6 = this.LIZIZ;
                    if (abstractC2354141Gyn6 == 0) {
                        IMLog2.LJIIJ(iMModuleTag2, "nextProcess == null", null);
                        C2354131Gym c2354131Gym3 = new C2354131Gym(0);
                        c2354131Gym3.LIZ = true;
                        outputcallback.invoke(c2354131Gym3);
                        return;
                    }
                    abstractC2354141Gyn6.LIZ(inputContext, outputcallback);
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("get video cache file suc,file path ");
                sb4.append(strRelease);
                sb4.append(' ');
                sb4.append(FileUtils.LIZ(strRelease));
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb4), null);
                AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn7 = this.LIZIZ;
                if (abstractC2354141Gyn7 != 0) {
                    abstractC2354141Gyn7.LIZ(inputContext, outputcallback);
                    return;
                }
                C2354131Gym c2354131Gym4 = new C2354131Gym(0);
                c2354131Gym4.LIZ = true;
                c2354131Gym4.LJFF = strRelease;
                c2354131Gym4.LIZIZ = this.LIZ;
                outputcallback.invoke(c2354131Gym4);
            }
        };
        abstractC2354141Gyn.LIZIZ = abstractC2354141Gyn3;
        AbstractC2354141Gyn abstractC2354141Gyn4 = new AbstractC2354141Gyn<C2353921GyR, C2354131Gym>() { // from class: X.1Gyg
            @Override // X.AbstractC2354141Gyn
            public final void LIZ(C2353921GyR c2353921GyR, Function1<? super C2354131Gym, Unit> outputcallback) {
                final C2353921GyR inputContext = c2353921GyR;
                Intrinsics.checkNotNullParameter(inputContext, "inputContext");
                Intrinsics.checkNotNullParameter(outputcallback, "outputcallback");
                if (C1900090zR6.LIZ(inputContext.LJIIL)) {
                    IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "PictureDownloadProcess has decryptPath no need download", null);
                    AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn5 = this.LIZIZ;
                    if (abstractC2354141Gyn5 == 0) {
                        C2354131Gym c2354131Gym = new C2354131Gym(0);
                        c2354131Gym.LIZ = true;
                        c2354131Gym.LIZIZ = this.LIZ;
                        c2354131Gym.LJFF = inputContext.LJIIL;
                        outputcallback.invoke(c2354131Gym);
                        return;
                    }
                    abstractC2354141Gyn5.LIZ(inputContext, outputcallback);
                    return;
                }
                String str = inputContext.LJIIIZ;
                final ALambdaS74S1300000_51 aLambdaS74S1300000_51 = new ALambdaS74S1300000_51(inputContext, (C2353921GyR) this, (C2354071Gyg) outputcallback, (Function1<? super C2354131Gym, Unit>) str, (String) 3);
                if (str != null && str.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("video_download_");
                    sb.append(inputContext.LIZ);
                    final String strLIZ = C1752010vaG.LIZ(str, StringBuilderCache.release(sb));
                    if (C1900090zR6.LIZ(strLIZ)) {
                        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("downloadVideo no need, ");
                        sb2.append(strLIZ);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                        aLambdaS74S1300000_51.invoke(new Pair(strLIZ, ""));
                        return;
                    }
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    File file = new File(strLIZ);
                    IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("start downloadVideo parent ");
                    sb3.append(file.getParent());
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("start downloadVideo name ");
                    sb4.append(file.getName());
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb4), null);
                    C1737480vCp c1737480vCp = new C1737480vCp();
                    c1737480vCp.LIZIZ = str;
                    c1737480vCp.LIZJ = file.getParent();
                    c1737480vCp.LIZLLL = file.getName();
                    c1737480vCp.LJ = 3;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("downloadVideo fileDownloadPath ");
                    sb5.append(strLIZ);
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb5), null);
                    c1737480vCp.LJII = new AbsDownloadListener() { // from class: X.1GAQ
                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onProgress(DownloadInfo downloadInfo) {
                            C1GAP c1gap;
                            super.onProgress(downloadInfo);
                            if (downloadInfo != null) {
                                C2353921GyR c2353921GyR2 = inputContext;
                                int downloadProcess = downloadInfo.getDownloadProcess();
                                IMModuleTag iMModuleTag3 = IMModuleTag.IM_MEDIA;
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("downloadVideo onProgress ");
                                sb6.append(downloadProcess);
                                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb6), null);
                                C2344011GiS c2344011GiS = c2353921GyR2.LJIILIIL;
                                if (c2344011GiS != null && (c1gap = c2344011GiS.LIZLLL) != null) {
                                    c1gap.onProgress(downloadProcess);
                                }
                            }
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onSuccessed(DownloadInfo entity) {
                            Intrinsics.checkNotNullParameter(entity, "entity");
                            super.onSuccessed(entity);
                            inputContext.LIZIZ.LIZJ = System.currentTimeMillis() - jCurrentTimeMillis;
                            IMModuleTag iMModuleTag3 = IMModuleTag.IM_MEDIA;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("downloadVideo onSuccessed ");
                            sb6.append(C1900090zR6.LIZ(strLIZ));
                            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb6), null);
                            aLambdaS74S1300000_51.invoke(new Pair<>(strLIZ, ""));
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                            super.onFailed(downloadInfo, baseException);
                            IMModuleTag iMModuleTag3 = IMModuleTag.IM_MEDIA;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("downloadVideo onFailed ");
                            sb6.append(downloadInfo);
                            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb6), null);
                            aLambdaS74S1300000_51.invoke(new Pair<>(null, String.valueOf(baseException)));
                        }
                    };
                    EmojiServiceProxy.get().LJJIIJZLJL(c1737480vCp, "VideoDownloadProcess");
                    return;
                }
                aLambdaS74S1300000_51.invoke(new Pair(null, "downloadUrl isNullOrEmpty"));
            }
        };
        abstractC2354141Gyn3.LIZIZ = abstractC2354141Gyn4;
        abstractC2354141Gyn4.LIZIZ = abstractC2354141Gyn2;
        return TuplesKt.to(abstractC2354141Gyn, abstractC2354141Gyn2);
    }
}
