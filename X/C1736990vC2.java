package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadDepend;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.CommonResources;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.abtest.CommonResourceDownloadSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0vC2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1736990vC2 {
    public static final String LIZLLL;
    public final Map<String, List<CommonResources>> LIZ = new LinkedHashMap();
    public final Map<String, List<CommonResources>> LIZIZ = new LinkedHashMap();
    public boolean LIZJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1740710vI2.LIZJ()).getAbsolutePath());
        sb2.append('/');
        sb2.append("im_common_resource");
        sb.append(StringBuilderCache.release(sb2));
        sb.append('/');
        sb.append("common_resource");
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        LIZLLL = absolutePath;
    }

    public static ArrayList LIZLLL(File file) {
        if (file == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (file.exists()) {
            if (file.isFile()) {
                arrayList.add(file);
            } else {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
                    while (it.hasNext()) {
                        ArrayList arrayListLIZLLL = LIZLLL((File) it.next());
                        if (arrayListLIZLLL != null) {
                            arrayList.addAll(arrayListLIZLLL);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static String LJ(CommonResources commonResources, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZLLL);
        sb.append('/');
        sb.append(str);
        sb.append('/');
        sb.append(commonResources.getName());
        return StringBuilderCache.release(sb);
    }

    public static String LJFF(CommonResources commonResources, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJ(commonResources, str));
        sb.append('/');
        sb.append(commonResources.LJ());
        return StringBuilderCache.release(sb);
    }

    public static void LIZ(String str, String str2, boolean z) {
        String str3;
        HashMap map = new HashMap();
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        map.put("success", str3);
        if (str == null) {
            str = "";
        }
        map.put("action_name", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("error_msg", str2);
        C1866710yZG.LJFF("im_common_res_download_ret", map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(long j, String scene, boolean z) {
        File[] fileArrListFiles;
        ArrayList arrayListLIZLLL;
        Intrinsics.checkNotNullParameter(scene, "scene");
        List list = (List) ((LinkedHashMap) this.LIZIZ).get(scene);
        if (list != null && (!list.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            if (((Boolean) CommonResourceDownloadSetting.LIZ.getValue()).booleanValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LIZLLL);
                sb.append('/');
                sb.append(scene);
                fileArrListFiles = new File(StringBuilderCache.release(sb)).listFiles();
            } else {
                fileArrListFiles = new File(LIZLLL).listFiles();
            }
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    CommonResources commonResources = null;
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (Intrinsics.areEqual(((CommonResources) next).getName(), file.getName())) {
                                commonResources = next;
                                break;
                            }
                        }
                        commonResources = commonResources;
                    }
                    if (commonResources == null) {
                        String absolutePath = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        arrayList.add(absolutePath);
                    } else {
                        File[] fileArrListFiles2 = file.listFiles();
                        if (fileArrListFiles2 != null) {
                            for (File file2 : fileArrListFiles2) {
                                if (!Intrinsics.areEqual(String.valueOf(commonResources.LJ()), file2.getName())) {
                                    String absolutePath2 = file2.getAbsolutePath();
                                    Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                                    arrayList.add(absolutePath2);
                                } else if (commonResources.LIZ() && (arrayListLIZLLL = LIZLLL(file2)) != null && !arrayListLIZLLL.isEmpty()) {
                                    Iterator it2 = arrayListLIZLLL.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            File file3 = (File) it2.next();
                                            boolean zLJIJ = IMInternalProxy.get().getExperimentService().LJIJ(j, file3, z);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("clearCommonResources fileExpired videoFilePath = ");
                                            sb2.append(file3.getAbsolutePath());
                                            IMLog.i(StringBuilderCache.release(sb2));
                                            if (zLJIJ) {
                                                String absolutePath3 = file2.getAbsolutePath();
                                                Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
                                                arrayList.add(absolutePath3);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("clearCommonResources, size: ");
            sb3.append(arrayList.size());
            IMLog.i(StringBuilderCache.release(sb3));
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                String str = (String) it3.next();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("clearCommonResources clearSpecial, path: ");
                sb4.append(str);
                IMLog.i(StringBuilderCache.release(sb4));
                C0HQ8.LJII(str);
            }
        }
    }

    public final void LIZJ(final CommonResources commonResources, final String str, final Function2<? super Boolean, ? super String, Unit> function2) {
        Integer numLIZJ;
        Integer numLIZJ2;
        File[] fileArrListFiles;
        Integer numLIZJ3 = commonResources.LIZJ();
        if ((numLIZJ3 != null && numLIZJ3.intValue() == 1) || (((numLIZJ = commonResources.LIZJ()) != null && numLIZJ.intValue() == 2) || ((numLIZJ2 = commonResources.LIZJ()) != null && numLIZJ2.intValue() == 3))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(commonResources.getName());
            sb.append('_');
            sb.append(commonResources.LJ());
            sb.append(".zip");
            final String strRelease = StringBuilderCache.release(sb);
            String strLJFF = LJFF(commonResources, str);
            String strLJFF2 = LJFF(commonResources, str);
            File file = new File(strLJFF2);
            if (C0HQ8.LJIILL(strLJFF2) && file.length() > 0 && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                if (function2 != null) {
                    function2.invoke(Boolean.TRUE, "exist");
                }
                IMModuleTag iMModuleTag = IMModuleTag.DISK_OPT;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("downloadZipResource isFileExist name: ");
                sb2.append(commonResources.getName());
                sb2.append(" version: ");
                sb2.append(commonResources.LJ());
                sb2.append(" startTime = ");
                sb2.append(SystemClock.elapsedRealtime());
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("isFileExist name ");
            sb3.append(commonResources.getName());
            sb3.append(" exist ");
            sb3.append(file.exists());
            IMLog.i(StringBuilderCache.release(sb3));
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            C1737480vCp c1737480vCp = new C1737480vCp();
            c1737480vCp.LIZIZ = commonResources.LIZLLL();
            c1737480vCp.LIZJ = LJ(commonResources, str);
            c1737480vCp.LIZLLL = strRelease;
            c1737480vCp.LJFF = true;
            c1737480vCp.LJI = strLJFF;
            c1737480vCp.LJIIIZ = new IDownloadDepend() { // from class: X.0vCl
                /* JADX WARN: Removed duplicated region for block: B:21:0x007a A[PHI: r6
                  0x007a: PHI (r6v2 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:8:0x001a, B:6:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // com.ss.android.socialbase.downloader.depend.IDownloadDepend
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void monitorLogSend(com.ss.android.socialbase.downloader.model.DownloadInfo r8, com.ss.android.socialbase.downloader.exception.BaseException r9, int r10) {
                    /*
                        r7 = this;
                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.CommonResourceMobSetting.LIZ
                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.CommonResourceMobSetting.LIZ
                        java.lang.Object r0 = r0.getValue()
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L74
                        if (r8 == 0) goto L18
                        java.lang.String r6 = r8.getUrl()
                        if (r6 != 0) goto L7a
                    L18:
                        java.lang.String r6 = ""
                        if (r8 != 0) goto L7a
                        r4 = 0
                    L1e:
                        if (r9 == 0) goto L78
                        int r3 = r9.getErrorCode()
                    L24:
                        java.util.HashMap r2 = new java.util.HashMap
                        r2.<init>()
                        java.lang.String r1 = "name"
                        java.lang.String r0 = r2
                        r2.put(r1, r0)
                        com.ss.android.ugc.aweme.emoji.emojichoose.model.CommonResources r0 = r1
                        java.lang.Integer r0 = r0.LJ()
                        java.lang.String r1 = java.lang.String.valueOf(r0)
                        java.lang.String r0 = "version"
                        r2.put(r0, r1)
                        java.lang.String r0 = "url"
                        r2.put(r0, r6)
                        java.lang.String r1 = "total_bytes"
                        java.lang.String r0 = java.lang.String.valueOf(r4)
                        r2.put(r1, r0)
                        java.lang.String r1 = "status"
                        java.lang.String r0 = java.lang.String.valueOf(r10)
                        r2.put(r1, r0)
                        java.lang.String r1 = "error_code"
                        java.lang.String r0 = java.lang.String.valueOf(r3)
                        r2.put(r1, r0)
                        if (r8 == 0) goto L75
                        boolean r1 = r8.isCacheExistsInDownloading()
                        r0 = 1
                        if (r1 != r0) goto L75
                        java.lang.String r1 = "1"
                    L6a:
                        java.lang.String r0 = "cache"
                        r2.put(r0, r1)
                        java.lang.String r0 = "im_common_res_download_result"
                        X.C1866710yZG.LJFF(r0, r2)
                    L74:
                        return
                    L75:
                        java.lang.String r1 = "0"
                        goto L6a
                    L78:
                        r3 = 0
                        goto L24
                    L7a:
                        long r4 = r8.getTotalBytes()
                        goto L1e
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1737440vCl.monitorLogSend(com.ss.android.socialbase.downloader.model.DownloadInfo, com.ss.android.socialbase.downloader.exception.BaseException, int):void");
                }
            };
            c1737480vCp.LJIIIIZZ = new InterfaceC1737520vCt() { // from class: X.0vC1
                @Override // X.InterfaceC1737520vCt
                public final void unZipFailed() {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("zyh downloadCommonResources unZipFailed, name: ");
                    sb4.append(commonResources.getName());
                    sb4.append(" version: ");
                    sb4.append(commonResources.LJ());
                    IMLog.i(StringBuilderCache.release(sb4));
                    booleanRef.element = false;
                    Function2<Boolean, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.FALSE, "unZipFailed");
                    }
                    IMModuleTag iMModuleTag2 = IMModuleTag.DISK_OPT;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("downloadZipResource unZipFailed name: ");
                    sb5.append(commonResources.getName());
                    sb5.append(" version: ");
                    sb5.append(commonResources.LJ());
                    sb5.append(" startTime = ");
                    sb5.append(SystemClock.elapsedRealtime());
                    IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb5), null);
                    C1736990vC2 c1736990vC2 = this;
                    String name = commonResources.getName();
                    c1736990vC2.getClass();
                    C1736990vC2.LIZ(name, "unZipFailed", false);
                    commonResources.getClass();
                    C531270Klm.LJFF("unZipFailed", "commonResource zip");
                }

                @Override // X.InterfaceC1737520vCt
                public final void unZipSucceed(String str2) {
                    booleanRef.element = true;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("zyh downloadCommonResources unZipSucceed, name: ");
                    sb4.append(commonResources.getName());
                    sb4.append(" version: ");
                    sb4.append(commonResources.LJ());
                    IMLog.i(StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    C1736990vC2 c1736990vC2 = this;
                    CommonResources commonResources2 = commonResources;
                    String str3 = str;
                    c1736990vC2.getClass();
                    sb5.append(C1736990vC2.LJ(commonResources2, str3));
                    sb5.append('/');
                    sb5.append(strRelease);
                    C0HQ8.LJII(StringBuilderCache.release(sb5));
                    if (booleanRef2.element && booleanRef.element) {
                        Function2<Boolean, String, Unit> function22 = function2;
                        if (function22 != null) {
                            function22.invoke(Boolean.TRUE, "unZipSucceed");
                        }
                        IMModuleTag iMModuleTag2 = IMModuleTag.DISK_OPT;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("downloadCommonResources success name: ");
                        sb6.append(commonResources.getName());
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb6), null);
                        C1736990vC2 c1736990vC22 = this;
                        String name = commonResources.getName();
                        c1736990vC22.getClass();
                        C1736990vC2.LIZ(name, null, true);
                        commonResources.getClass();
                        C531270Klm.LJFF("", "commonResource zip");
                        return;
                    }
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("zyh downloadCommonResources unZipSucceed, but downFailed, name: ");
                    sb7.append(commonResources.getName());
                    sb7.append(" version: ");
                    sb7.append(commonResources.LJ());
                    IMLog.i(StringBuilderCache.release(sb7));
                }
            };
            c1737480vCp.LJII = new AbsDownloadListener() { // from class: X.0vC5
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onCanceled(DownloadInfo downloadInfo) {
                    super.onCanceled(downloadInfo);
                    Function2<Boolean, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.FALSE, "onCanceled");
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("zyh download name: ");
                    sb4.append(commonResources.getName());
                    sb4.append(" cancel");
                    IMLog.i(StringBuilderCache.release(sb4));
                    C1736990vC2 c1736990vC2 = this;
                    String name = commonResources.getName();
                    c1736990vC2.getClass();
                    C1736990vC2.LIZ(name, "onCanceled", false);
                    commonResources.getClass();
                    C531270Klm.LJFF("onCanceled", "commonResource download");
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) {
                    super.onSuccessed(downloadInfo);
                    booleanRef2.element = true;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("zyh download name: ");
                    sb4.append(commonResources.getName());
                    sb4.append(" success");
                    IMLog.i(StringBuilderCache.release(sb4));
                    if (booleanRef2.element && booleanRef.element) {
                        Function2<Boolean, String, Unit> function22 = function2;
                        if (function22 != null) {
                            function22.invoke(Boolean.TRUE, "onSuccessed");
                        }
                        IMLog.i("zyh downloadCommonResources success");
                        C1736990vC2 c1736990vC2 = this;
                        String name = commonResources.getName();
                        c1736990vC2.getClass();
                        C1736990vC2.LIZ(name, null, true);
                        commonResources.getClass();
                        C531270Klm.LJFF("onSuccessed", "commonResource download");
                        return;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("zyh downloadCommonResources downSuccess, but unZip failed, name: ");
                    sb5.append(commonResources.getName());
                    sb5.append(" version: ");
                    sb5.append(commonResources.LJ());
                    IMLog.i(StringBuilderCache.release(sb5));
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    super.onFailed(downloadInfo, baseException);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("zyh download name: ");
                    sb4.append(commonResources.getName());
                    sb4.append(" fail");
                    IMLog.i(StringBuilderCache.release(sb4));
                    Function2<Boolean, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Boolean.FALSE, "onFailed");
                    }
                    C1736990vC2 c1736990vC2 = this;
                    String name = commonResources.getName();
                    c1736990vC2.getClass();
                    C1736990vC2.LIZ(name, "onFailed", false);
                    commonResources.getClass();
                    C531270Klm.LJFF("onFailed", "commonResource download");
                }
            };
            boolean zLIZ = C1737470vCo.LIZ(c1737480vCp, "common_resource");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("downloadCommonResources start name: ");
            sb4.append(commonResources.getName());
            sb4.append(", version ");
            sb4.append(commonResources.LJ());
            sb4.append(", startDownload ");
            sb4.append(zLIZ);
            IMLog.i(StringBuilderCache.release(sb4));
            return;
        }
        if (function2 == null) {
            return;
        }
        Boolean bool = Boolean.FALSE;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("type is not support : ");
        sb5.append(commonResources.LIZJ());
        function2.invoke(bool, StringBuilderCache.release(sb5));
    }
}
