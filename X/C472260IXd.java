package X;

import android.content.SharedPreferences;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IXd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472260IXd {
    public static final ConcurrentHashMap<String, Boolean> LIZ = new ConcurrentHashMap<>();

    public static C0IWL LIZ(String str) {
        File parentFile = new File(str).getParentFile();
        if (parentFile == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#getCounterFile get parentFile is null, dir=");
            sb.append(str);
            BdpLogger.e("UnityLatestVersionCodeManager", StringBuilderCache.release(sb));
            return null;
        }
        return new C0IWL(parentFile);
    }

    public static void LJ(MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        C472300IXh c472300IXhLIZIZ = C472290IXg.LIZIZ(fileDao);
        MiniAppMetaInfo miniAppMetaInfo = fileDao.metaInfo;
        String strLIZ = C472280IXf.LIZ(c472300IXhLIZIZ, miniAppMetaInfo.appId, miniAppMetaInfo.getVersionType().name());
        if (strLIZ != null) {
            new C0IWL(new File(strLIZ)).LIZIZ(fileDao.metaInfo.version);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        BdpLogger.e("UnityLatestVersionCodeManager", "#setLatestVersionCode getEngineInfo game engine is none, do nothing");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "appId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "versionType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.StarkGameManager r0 = com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.StarkGameManager.LIZ
            r0.getClass()
            X.0IXh r0 = com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.StarkGameManager.LJFF(r5)
            java.lang.String r2 = X.C472280IXf.LIZ(r0, r5, r6)
            r6 = 1
            r5 = 0
            if (r2 == 0) goto L3f
            int r0 = r2.length()
            if (r0 == 0) goto L3f
            r0 = 0
        L23:
            if (r0 == 0) goto L34
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.String r0 = "#getCounterFile getEngineFilesDir is null,return null"
            r1[r5] = r0
            java.lang.String r0 = "UnityLatestVersionCodeManager"
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r0, r1)
            r1 = 0
        L31:
            if (r1 == 0) goto L7c
            goto L41
        L34:
            X.0IWL r1 = new X.0IWL
            java.io.File r0 = new java.io.File
            r0.<init>(r2)
            r1.<init>(r0)
            goto L31
        L3f:
            r0 = 1
            goto L23
        L41:
            java.io.File r0 = r1.LIZ(r5)     // Catch: java.lang.Exception -> L63
            if (r0 == 0) goto L78
            java.lang.String r2 = r0.getName()     // Catch: java.lang.Exception -> L63
            kotlin.text.Regex r1 = r1.LIZJ     // Catch: java.lang.Exception -> L63
            java.lang.String r0 = "counterName"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Exception -> L63
            kotlin.text.MatchResult r0 = r1.matchEntire(r2)     // Catch: java.lang.Exception -> L63
            if (r0 == 0) goto L78
            java.util.List r0 = r0.getGroupValues()     // Catch: java.lang.Exception -> L63
            java.lang.Object r0 = r0.get(r6)     // Catch: java.lang.Exception -> L63
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L63
            goto L7a
        L63:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.mi.me.min1.ubasicbase.sta.com.pat2.ato1"
            java.lang.String r0 = "gstr"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object[] r1 = new java.lang.Object[r6]
            r1[r5] = r4
            java.lang.String r0 = "AtomicFileCounter"
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r0, r1)
        L78:
            java.lang.String r0 = "-1"
        L7a:
            if (r0 != 0) goto L7e
        L7c:
            java.lang.String r0 = "-2"
        L7e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C472260IXd.LIZIZ(java.lang.String, java.lang.String):java.lang.String");
    }

    public static void LIZJ(File file, File file2) {
        if (file.exists() && !Intrinsics.areEqual(file.getAbsolutePath(), file2.getAbsolutePath())) {
            if (!file2.exists()) {
                file2.mkdirs();
            }
            File file3 = new File(file2, file.getName());
            if (file.isFile()) {
                if (file3.exists()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("target exist,delete src. src=");
                    sb.append(file.getPath());
                    sb.append(" target=");
                    sb.append(file3.getPath());
                    BdpLogger.i("UnityLatestVersionCodeManager", StringBuilderCache.release(sb));
                    C480980Imr.LIZJ(file);
                    return;
                }
                SharedPreferences sharedPreferences = C472390IXq.LIZ;
                String path = file.getPath();
                Intrinsics.checkNotNullExpressionValue(path, "src.path");
                JSONObject jSONObjectLIZIZ = C472390IXq.LIZIZ();
                Iterator<String> itKeys = jSONObjectLIZIZ.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "softLinks.keys()");
                while (itKeys.hasNext()) {
                    String md5 = itKeys.next();
                    SharedPreferences sharedPreferences2 = C472390IXq.LIZ;
                    String strOptString = jSONObjectLIZIZ.optString(md5);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "softLinks.optString(md5)");
                    ArrayList arrayListLIZJ = C472390IXq.LIZJ(strOptString);
                    ArrayList arrayList = new ArrayList();
                    if (arrayListLIZJ != null) {
                        Iterator it = arrayListLIZJ.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            if (!Intrinsics.areEqual(next, path)) {
                                arrayList.add(next);
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        Map<String, ArrayList<String>> map = C472390IXq.LIZJ;
                        Intrinsics.checkNotNullExpressionValue(md5, "md5");
                        ((HashMap) map).put(md5, arrayList);
                    } else {
                        ((HashMap) C472390IXq.LIZJ).remove(md5);
                    }
                    Intrinsics.checkNotNullExpressionValue(md5, "md5");
                    C472390IXq.LIZLLL(md5, arrayList);
                }
                if (file.renameTo(file3)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("renameTo success. src=");
                    sb2.append(file.getPath());
                    sb2.append(" target=");
                    sb2.append(file3.getPath());
                    BdpLogger.i("UnityLatestVersionCodeManager", StringBuilderCache.release(sb2));
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("renameTo failed. src=");
                sb3.append(file.getPath());
                sb3.append(" target=");
                sb3.append(file3.getPath());
                BdpLogger.i("UnityLatestVersionCodeManager", StringBuilderCache.release(sb3));
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File it2 : fileArrListFiles) {
                    Intrinsics.checkNotNullExpressionValue(it2, "it");
                    LIZJ(it2, file3);
                }
            }
            C480980Imr.LIZJ(file);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C472260IXd.LIZLLL(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }
}
