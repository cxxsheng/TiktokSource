package X;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0PbE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C652130PbE {
    public final InterfaceC652190PbK LIZ;
    public final InterfaceC650880PYd LIZIZ;
    public final C0PZV LIZJ;
    public final C0PYT LIZLLL;

    public C652130PbE(final Context context, C0PYT c0pyt) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC652190PbK interfaceC652190PbK = new InterfaceC652190PbK(context) { // from class: X.0PbD
            public final Context LIZ;
            public DownloadTask LIZIZ;
            public final C652140PbF LIZJ;

            @Override // X.InterfaceC652190PbK
            public final boolean LIZJ() {
                return this.LIZJ.LIZ;
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.LIZ = context;
                this.LIZJ = new C652140PbF();
            }

            @Override // X.InterfaceC652190PbK
            public final void LIZ(C652110PbC request) {
                Intrinsics.checkNotNullParameter(request, "request");
                this.LIZJ.LIZ = false;
                Integer num = request.LJFF;
                if (num != null) {
                    Downloader.getInstance(this.LIZ).cancel(num.intValue());
                }
                this.LIZIZ = null;
            }

            @Override // X.InterfaceC652190PbK
            public final void LIZIZ(final InterfaceC652200PbL callback, final C652110PbC request) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(callback, "callback");
                LIZ(request);
                C652170PbI.LIZLLL("开始下载");
                this.LIZJ.LIZ = true;
                DownloadTask downloadTaskWith = BaseDownloader.with(this.LIZ);
                downloadTaskWith.url(request.LIZ);
                downloadTaskWith.name(request.LIZJ);
                downloadTaskWith.savePath(request.LIZIZ);
                downloadTaskWith.monitorScene("musicpack_lyrics");
                this.LIZIZ = downloadTaskWith;
                downloadTaskWith.autoRemoveCallback(true);
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.socialbase.downloader.model.DownloadTask");
                    Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
                    Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("setCacheLifeTimeMax", new Class[0]);
                    Intrinsics.checkNotNullExpressionValue(declaredMethod, "getDeclaredMethod(...)");
                    declaredMethod.setAccessible(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objNewInstance, new Object[]{1209600});
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.com3.lyr.lyr8", "dow1lo", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("set cache life time max fail : ");
                    sb.append(e.getMessage());
                    C652170PbI.LIZLLL(StringBuilderCache.release(sb));
                }
                final Context context2 = this.LIZ;
                final C652140PbF c652140PbF = this.LIZJ;
                AbsDownloadListener absDownloadListener = new AbsDownloadListener(context2, request, callback, c652140PbF) { // from class: X.0PbJ
                    public final C652110PbC a;
                    public final InterfaceC652200PbL b;
                    public final C652140PbF c;

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onPause(DownloadInfo downloadInfo) {
                        super.onPause(downloadInfo);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("LyricDownloadListener ;; onPause entity = ");
                        sb2.append(downloadInfo);
                        C652170PbI.LIZLLL(StringBuilderCache.release(sb2));
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onCanceled(DownloadInfo downloadInfo) {
                        super.onCanceled(downloadInfo);
                        this.b.LJIIJ(this.a);
                        this.c.LIZ = false;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("LyricDownloadListener ;; onCanceled entity = ");
                        sb2.append(downloadInfo);
                        C652170PbI.LIZLLL(StringBuilderCache.release(sb2));
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onProgress(DownloadInfo downloadInfo) {
                        if (downloadInfo != null && downloadInfo.getTotalBytes() != 0) {
                            long curBytes = (downloadInfo.getCurBytes() / downloadInfo.getTotalBytes()) * 100;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("LyricDownloadListener ;; downLoadProgress = ");
                            sb2.append(curBytes);
                            C652170PbI.LIZLLL(StringBuilderCache.release(sb2));
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        super.onSuccessed(downloadInfo);
                        this.b.LJIIJJI(this.a);
                        this.c.LIZ = false;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("LyricDownloadListener ;; onSuccessed entity = ");
                        sb2.append(downloadInfo);
                        C652170PbI.LIZLLL(StringBuilderCache.release(sb2));
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException e2) {
                        Intrinsics.checkNotNullParameter(e2, "e");
                        super.onFailed(downloadInfo, e2);
                        InterfaceC652200PbL interfaceC652200PbL = this.b;
                        C652110PbC c652110PbC = this.a;
                        int errorCode = e2.getErrorCode();
                        String errorMessage = e2.getErrorMessage();
                        if (errorMessage == null) {
                            errorMessage = "";
                        }
                        interfaceC652200PbL.LIZJ(c652110PbC, errorCode, errorMessage);
                        this.c.LIZ = false;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("LyricDownloadListener ;; onFailed entity = ");
                        sb2.append(downloadInfo);
                        sb2.append(", e = ");
                        sb2.append(e2);
                        C652170PbI.LIZLLL(StringBuilderCache.release(sb2));
                    }

                    {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(request, "request");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        Intrinsics.checkNotNullParameter(c652140PbF, "lyricDownloadState");
                        this.a = request;
                        this.b = callback;
                        this.c = c652140PbF;
                    }
                };
                DownloadTask downloadTask = this.LIZIZ;
                if (downloadTask != null) {
                    downloadTask.subThreadListener(absDownloadListener);
                    numValueOf = Integer.valueOf(downloadTask.download());
                } else {
                    numValueOf = null;
                }
                request.LJFF = numValueOf;
            }
        };
        InterfaceC650880PYd interfaceC650880PYd = new InterfaceC650880PYd() { // from class: X.0PYb
            @Override // X.InterfaceC650880PYd
            public final void LIZ(InterfaceC650870PYc callback, C652110PbC request) {
                int i;
                AbstractC656840Pip c656820Pin;
                TreeMap<Integer, C652880PcR> treeMap;
                Collection<C652880PcR> collectionValues;
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C652170PbI.LIZLLL("开始解析");
                request.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(request.LIZIZ);
                sb.append(request.LIZJ);
                String strRelease = StringBuilderCache.release(sb);
                File file = new File(strRelease);
                if (file.exists()) {
                    if (StringsKt__StringsJVMKt.endsWith$default(strRelease, ".lrc", false, 2, null)) {
                        i = 2;
                    } else if (StringsKt__StringsJVMKt.endsWith$default(strRelease, ".krc", false, 2, null)) {
                        i = 3;
                    } else {
                        i = request.LJII;
                    }
                    request.LJII = i;
                    try {
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.com3.lyr.lyr9", "lolyr1int1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (i != 2) {
                        if (i == 3) {
                            c656820Pin = new C656830Pio();
                        }
                        callback.LJII(request, "parse result is null or empty");
                        return;
                    }
                    c656820Pin = new C656820Pin();
                    C656850Piq c656850PiqLIZ = c656820Pin.LIZ(new FileInputStream(file));
                    if (c656850PiqLIZ != null && (treeMap = c656850PiqLIZ.LIZ) != null && (collectionValues = treeMap.values()) != null) {
                        List<C652880PcR> list = CollectionsKt___CollectionsKt.toList(collectionValues);
                        if (list != null && (!list.isEmpty())) {
                            request.LJI = list;
                            callback.LJIIIZ(request);
                            return;
                        }
                    }
                    callback.LJII(request, "parse result is null or empty");
                    return;
                }
                callback.LJII(request, "lyric file not exist");
            }
        };
        C0PZV c0pzv = new C0PZV() { // from class: X.0PbB
            @Override // X.C0PZV
            public final void LIZ(C652110PbC request, LyricsDisplayConfig config) {
                int size;
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(config, "config");
                List<C652880PcR> list = request.LJI;
                if (list != null && (!list.isEmpty())) {
                    for (C652880PcR c652880PcR : list) {
                        if (!TextUtils.isEmpty(c652880PcR.LIZLLL)) {
                            CopyOnWriteArrayList<C652880PcR> copyOnWriteArrayList = request.LJIIIIZZ;
                            Paint paint = config.LJIIJ;
                            float f = config.LIZLLL;
                            int i = request.LJII;
                            if (copyOnWriteArrayList != null) {
                                size = copyOnWriteArrayList.size();
                            } else {
                                size = 0;
                            }
                            LIZIZ(copyOnWriteArrayList, c652880PcR, paint, f, i, size);
                        }
                    }
                    C652880PcR c652880PcR2 = (C652880PcR) CollectionsKt___CollectionsKt.firstOrNull((List) request.LJIIIIZZ);
                    if (c652880PcR2 != null) {
                        request.LJIIIZ = new C652160PbH(c652880PcR2, request.LJII);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("生成drawnode，");
                sb.append(request.LJIIIIZZ.size());
                C652170PbI.LIZLLL(StringBuilderCache.release(sb));
            }

            @Override // X.C0PZV
            public final void LIZJ(C652110PbC request, long j) {
                C652160PbH c652160PbH;
                float fLIZLLL;
                String str;
                Intrinsics.checkNotNullParameter(request, "request");
                CopyOnWriteArrayList<C652880PcR> copyOnWriteArrayList = request.LJIIIIZZ;
                if (!(!copyOnWriteArrayList.isEmpty()) || (c652160PbH = request.LJIIIZ) == null) {
                    return;
                }
                c652160PbH.LIZIZ = j;
                int size = copyOnWriteArrayList.size();
                int size2 = 0;
                int i = 0;
                while (true) {
                    if (size2 < size) {
                        if (copyOnWriteArrayList.get(size2).LIZ == 0) {
                            if (j < copyOnWriteArrayList.get(0).LIZIZ) {
                                size2 = 0;
                                break;
                            }
                            if (j < copyOnWriteArrayList.get(size2).LIZIZ && size2 > 0) {
                                int i2 = size2 - 1;
                                C652880PcR c652880PcR = (C652880PcR) C652170PbI.LJ(i2, copyOnWriteArrayList);
                                if (c652880PcR != null && c652880PcR.LIZ == 0) {
                                    size2 = i2;
                                }
                            } else if (size2 == copyOnWriteArrayList.size() - 1 && j >= copyOnWriteArrayList.get(size2).LIZIZ) {
                                size2 = copyOnWriteArrayList.size() - 1;
                                break;
                            } else if (size2 < copyOnWriteArrayList.size() && j > copyOnWriteArrayList.get(size2).LIZIZ && j < copyOnWriteArrayList.get(size2).LIZJ) {
                                i = size2;
                            }
                        }
                        size2++;
                    } else {
                        size2 = i;
                        break;
                    }
                }
                c652160PbH.LIZ = size2;
                C652880PcR c652880PcR2 = (C652880PcR) C652170PbI.LJ(size2, copyOnWriteArrayList);
                if (c652880PcR2 != null) {
                    c652160PbH.LIZJ = c652880PcR2;
                }
                if (size2 >= 0 && size2 < copyOnWriteArrayList.size()) {
                    LyricsDisplayConfig config = request.LIZLLL;
                    Map<String, Float> cacheTextMap = request.LJIIJ;
                    C652880PcR c652880PcR3 = copyOnWriteArrayList.get(size2);
                    Intrinsics.checkNotNullExpressionValue(c652880PcR3, "get(...)");
                    C652880PcR lyricsLineInfo = c652880PcR3;
                    Intrinsics.checkNotNullParameter(config, "config");
                    Intrinsics.checkNotNullParameter(cacheTextMap, "cacheTextMap");
                    Intrinsics.checkNotNullParameter(lyricsLineInfo, "lyricsLineInfo");
                    String str2 = "";
                    if (j >= lyricsLineInfo.LIZIZ && !TextUtils.isEmpty(lyricsLineInfo.LIZLLL)) {
                        Paint paint = config.LJIIJJI;
                        String str3 = lyricsLineInfo.LIZLLL;
                        if (str3 == null) {
                            str3 = "";
                        }
                        float fLIZLLL2 = LIZLLL(paint, str3, cacheTextMap);
                        long j2 = j - lyricsLineInfo.LIZIZ;
                        StringBuilder sb = new StringBuilder();
                        int[] iArr = lyricsLineInfo.LJI;
                        if (iArr != null) {
                            int length = iArr.length;
                            long j3 = 0;
                            for (int i3 = 0; i3 < length; i3++) {
                                long j4 = iArr[i3];
                                j3 += j4;
                                String[] strArr = lyricsLineInfo.LJFF;
                                if (strArr == null || (str = strArr[i3]) == null) {
                                    str = "";
                                }
                                if (j2 < j3) {
                                    if (i3 > 0) {
                                        j2 -= j3 - j4;
                                    }
                                    fLIZLLL = (LIZLLL(config.LJIIJJI, str, cacheTextMap) / iArr[i3]) * j2;
                                } else {
                                    sb.append(str);
                                }
                            }
                            fLIZLLL = 0.0f;
                        } else {
                            fLIZLLL = 0.0f;
                        }
                        Paint paint2 = config.LJIIJJI;
                        String string = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        float fLIZLLL3 = fLIZLLL + LIZLLL(paint2, string, cacheTextMap);
                        c652160PbH.LIZLLL = fLIZLLL3 / fLIZLLL2;
                        c652160PbH.LJI = fLIZLLL3;
                        c652160PbH.LJFF = fLIZLLL2;
                        return;
                    }
                    c652160PbH.LIZLLL = 0.0f;
                    c652160PbH.LJI = 0.0f;
                    if (TextUtils.isEmpty(lyricsLineInfo.LIZLLL)) {
                        c652160PbH.LJFF = 0.0f;
                        return;
                    }
                    Paint paint3 = config.LJIIJJI;
                    String str4 = lyricsLineInfo.LIZLLL;
                    if (str4 != null) {
                        str2 = str4;
                    }
                    c652160PbH.LJFF = LIZLLL(paint3, str2, cacheTextMap);
                }
            }

            public static float LIZLLL(Paint paint, String content, Map cacheTextMap) {
                Intrinsics.checkNotNullParameter(cacheTextMap, "cacheTextMap");
                Intrinsics.checkNotNullParameter(paint, "paint");
                Intrinsics.checkNotNullParameter(content, "content");
                LinkedHashMap linkedHashMap = (LinkedHashMap) cacheTextMap;
                Float f = (Float) linkedHashMap.get(content);
                if (f != null) {
                    return f.floatValue();
                }
                float fMeasureText = paint.measureText(content);
                linkedHashMap.put(content, Float.valueOf(fMeasureText));
                return fMeasureText;
            }

            @Override // X.C0PZV
            public final void LIZIZ(CopyOnWriteArrayList<C652880PcR> lyricsLineInfos, C652880PcR lyricsLineInfo, Paint toolPaint, float f, int i, int i2) {
                Intrinsics.checkNotNullParameter(lyricsLineInfos, "lyricsLineInfos");
                Intrinsics.checkNotNullParameter(lyricsLineInfo, "lyricsLineInfo");
                Intrinsics.checkNotNullParameter(toolPaint, "toolPaint");
                String str = lyricsLineInfo.LIZLLL;
                int size = lyricsLineInfos.size();
                if (toolPaint.measureText(str) <= f) {
                    if (i2 < size + 1) {
                        lyricsLineInfos.add(lyricsLineInfo);
                        return;
                    }
                    return;
                }
                if (i != 2) {
                    if (i == 3) {
                        C652880PcR c652880PcR = new C652880PcR();
                        C652880PcR c652880PcR2 = new C652880PcR();
                        StringBuilder sb = new StringBuilder();
                        String[] strArr = lyricsLineInfo.LJFF;
                        if (strArr != null) {
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = new ArrayList();
                            StringBuilder sb2 = new StringBuilder();
                            StringBuilder sb3 = new StringBuilder();
                            ArrayList arrayList4 = new ArrayList();
                            int i3 = lyricsLineInfo.LIZIZ;
                            int length = strArr.length;
                            for (int i4 = 0; i4 < length; i4++) {
                                String str2 = strArr[i4];
                                sb.append(str2);
                                if (toolPaint.measureText(sb.toString()) > f) {
                                    arrayList3.add(str2);
                                    sb3.append(str2);
                                    int[] iArr = lyricsLineInfo.LJI;
                                    if (iArr != null && i4 < iArr.length) {
                                        arrayList4.add(Integer.valueOf(iArr[i4]));
                                    }
                                } else {
                                    arrayList.add(str2);
                                    sb2.append(str2);
                                    int[] iArr2 = lyricsLineInfo.LJI;
                                    if (iArr2 != null && i4 < iArr2.length) {
                                        arrayList2.add(Integer.valueOf(iArr2[i4]));
                                        i3 += iArr2[i4];
                                    }
                                }
                            }
                            c652880PcR.LIZIZ = lyricsLineInfo.LIZIZ;
                            c652880PcR.LJFF = (String[]) arrayList.toArray(new String[0]);
                            c652880PcR.LJI = new int[arrayList2.size()];
                            int size2 = arrayList2.size();
                            for (int i5 = 0; i5 < size2; i5++) {
                                int[] iArr3 = c652880PcR.LJI;
                                if (iArr3 != null) {
                                    Object obj = arrayList2.get(i5);
                                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                                    iArr3[i5] = ((Number) obj).intValue();
                                }
                            }
                            String string = sb2.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            c652880PcR.LIZLLL = StringsKt__StringsKt.trim((CharSequence) string).toString();
                            int i6 = size + 1;
                            if (i2 < i6) {
                                lyricsLineInfos.add(c652880PcR);
                            }
                            c652880PcR2.LIZIZ = i3;
                            c652880PcR2.LJFF = (String[]) arrayList3.toArray(new String[0]);
                            c652880PcR2.LJI = new int[arrayList4.size()];
                            int size3 = arrayList4.size();
                            for (int i7 = 0; i7 < size3; i7++) {
                                int[] iArr4 = c652880PcR2.LJI;
                                if (iArr4 != null) {
                                    Object obj2 = arrayList4.get(i7);
                                    Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                                    iArr4[i7] = ((Number) obj2).intValue();
                                }
                            }
                            c652880PcR2.LIZLLL = sb3.toString();
                            if (i2 < i6 + 1) {
                                lyricsLineInfos.add(c652880PcR2);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                C652880PcR c652880PcR3 = new C652880PcR();
                C652880PcR c652880PcR4 = new C652880PcR();
                StringBuilder sb4 = new StringBuilder();
                StringBuilder sb5 = new StringBuilder();
                StringBuilder sb6 = new StringBuilder();
                String str3 = lyricsLineInfo.LIZLLL;
                if (str3 != null) {
                    int length2 = str3.length();
                    for (int i8 = 0; i8 < length2; i8++) {
                        char cCharAt = str3.charAt(i8);
                        sb4.append(cCharAt);
                        if (toolPaint.measureText(sb4.toString()) > f) {
                            sb6.append(cCharAt);
                        } else {
                            sb5.append(cCharAt);
                        }
                    }
                    c652880PcR3.LIZIZ = lyricsLineInfo.LIZIZ;
                    c652880PcR3.LIZLLL = sb5.toString();
                    int i9 = size + 1;
                    if (i2 < i9) {
                        lyricsLineInfos.add(c652880PcR3);
                    }
                    c652880PcR4.LIZIZ = lyricsLineInfo.LIZIZ + ReportExperiment.REPORT_RANDOM_MAX;
                    c652880PcR4.LIZLLL = sb6.toString();
                    if (i2 < i9 + 1) {
                        lyricsLineInfos.add(c652880PcR4);
                    }
                }
            }
        };
        this.LIZ = interfaceC652190PbK;
        this.LIZIZ = interfaceC650880PYd;
        this.LIZJ = c0pzv;
        this.LIZLLL = c0pyt;
    }
}
