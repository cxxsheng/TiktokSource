package com.bytedance.android.gamecp.business.download;

import X.C11U6;
import X.C19545211Sd;
import android.util.LruCache;
import com.bytedance.android.gamecp.base.core.service.depend.InstalledFinishData;
import com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.downloadlib.addownload.model.DownloadInstallInfo;
import com.ss.android.downloadlib.utils.ToolUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameStatusCacheHelper {
    public static final LruCache<String, Triple<Integer, Object, Boolean>> LIZ = new LruCache<>(3);
    public static final LruCache<String, Boolean> LIZIZ = new LruCache<>(30);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(39));

    public static boolean LIZIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static void LIZ(DownloadView downloadView, C19545211Sd c19545211Sd) {
        String str;
        Long l;
        Triple<Integer, Object, Boolean> triple;
        boolean z;
        DownloadInstallInfo installedAppInfo;
        ProgressData progressData;
        ProgressData progressData2;
        String str2;
        InstalledFinishData installedFinishData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameStatusCacheHelper:checkGameDownloadStatus enable=");
        sb.append(LIZIZ());
        sb.append(",gameId=");
        if (c19545211Sd != null) {
            str = c19545211Sd.LJIIJ;
        } else {
            str = null;
        }
        sb.append(str);
        Logger.i("game-promote", StringBuilderCache.release(sb));
        if (c19545211Sd != null) {
            l = c19545211Sd.LJJJIL;
        } else {
            l = null;
        }
        if (C11U6.LJII(l) && LIZIZ() && c19545211Sd != null && (triple = LIZ.get(c19545211Sd.LJIIJ)) != null) {
            int iIntValue = triple.getFirst().intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue != 3) {
                            if (iIntValue != 6) {
                                if (iIntValue == 7) {
                                    LIZJ(7, c19545211Sd, downloadView);
                                    if (downloadView != null) {
                                        downloadView.onUpdate();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            LIZJ(6, c19545211Sd, downloadView);
                            Object second = triple.getSecond();
                            if (!(second instanceof InstalledFinishData) || (installedFinishData = (InstalledFinishData) second) == null || downloadView == null) {
                                return;
                            }
                            downloadView.onInstalled(installedFinishData);
                            return;
                        }
                        LIZJ(3, c19545211Sd, downloadView);
                        Object second2 = triple.getSecond();
                        if (!(second2 instanceof String) || (str2 = (String) second2) == null || downloadView == null) {
                            return;
                        }
                        downloadView.LJJI(str2);
                        return;
                    }
                    LIZJ(2, c19545211Sd, downloadView);
                    Object second3 = triple.getSecond();
                    if (!(second3 instanceof ProgressData) || (progressData2 = (ProgressData) second3) == null || downloadView == null) {
                        return;
                    }
                    downloadView.LJJLIIIIJ(progressData2);
                    return;
                }
                LIZJ(1, c19545211Sd, downloadView);
                Object second4 = triple.getSecond();
                if (!(second4 instanceof ProgressData) || (progressData = (ProgressData) second4) == null || downloadView == null) {
                    return;
                }
                downloadView.LJJLIIIJJI(progressData);
                return;
            }
            if (triple.getThird().booleanValue()) {
                String str3 = c19545211Sd.LJJLIIIJJIZ;
                if (str3 != null && str3.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && (installedAppInfo = ToolUtils.getInstalledAppInfo(c19545211Sd.LJJLIIIJJIZ, c19545211Sd.LJJLIIIJILLIZJL, "")) != null) {
                    if (installedAppInfo.isInstall()) {
                        LIZJ(6, c19545211Sd, downloadView);
                        if (downloadView == null) {
                            return;
                        }
                        downloadView.onInstalled(new InstalledFinishData(false, null));
                        return;
                    }
                    if (installedAppInfo.isNeedUpgrade()) {
                        LIZJ(7, c19545211Sd, downloadView);
                        if (downloadView == null) {
                            return;
                        }
                        downloadView.onUpdate();
                        return;
                    }
                }
                List<PlatformSupportPkg> list = c19545211Sd.LIZ;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        PlatformSupportPkg platformSupportPkg = (PlatformSupportPkg) next;
                        if (platformSupportPkg.getSupportOpen() && UtilsKt.LIZIZ(platformSupportPkg.getName())) {
                            LruCache<String, Boolean> lruCache = LIZIZ;
                            String name = platformSupportPkg.getName();
                            if (name == null) {
                                name = "";
                            }
                            if (Intrinsics.areEqual(lruCache.get(name), Boolean.TRUE)) {
                                if (next != null) {
                                    LIZJ(6, c19545211Sd, downloadView);
                                    if (downloadView == null) {
                                        return;
                                    }
                                    downloadView.onInstalled(new InstalledFinishData(true, null));
                                    return;
                                }
                            }
                        }
                    }
                }
                LIZJ(0, c19545211Sd, downloadView);
                if (downloadView == null) {
                    return;
                }
                downloadView.onReady();
                return;
            }
            LIZJ(0, c19545211Sd, downloadView);
            if (downloadView == null) {
                return;
            }
            downloadView.onReady();
        }
    }

    public static void LIZJ(int i, C19545211Sd c19545211Sd, DownloadView downloadView) {
        if (c19545211Sd != null) {
            c19545211Sd.LJJZZIII = i;
        }
        if (downloadView != null) {
            downloadView.P1();
        }
    }

    public static void LIZLLL(String str, int i, Object obj, boolean z, int i2) {
        if ((i2 & 4) != 0) {
            obj = null;
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        if (LIZIZ() && str != null && str.length() != 0) {
            if (z && LIZ.get(str) != null) {
                return;
            }
            LIZ.put(str, new Triple<>(Integer.valueOf(i), obj, Boolean.valueOf(z)));
        }
    }
}
