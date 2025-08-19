package X;

import Y.AComparatorS104S0101000_39;
import Y.AComparatorS89S0000000_39;
import android.text.TextUtils;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* renamed from: X.11UR, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11UR {
    public static ArrayList LIZLLL(List list) {
        TreeSet treeSet = new TreeSet(new AComparatorS89S0000000_39(2));
        treeSet.addAll(list);
        return new ArrayList(treeSet);
    }

    public final List<C11UN> LJ(List<DownloadInfo> list) {
        C11XA c11xaLJI;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (C11XO.LIZ() != null && list != null && list.size() != 0) {
            for (DownloadInfo downloadInfo : list) {
                if (C11UP.LIZJ(downloadInfo.getUrl()) || AppDownloadUtils.isApkMineType(downloadInfo.getMimeType())) {
                    if (-3 == downloadInfo.getStatus() && (c11xaLJI = C11MF.LIZ.LJI(downloadInfo)) != null && !C11ZL.LJJII(c11xaLJI)) {
                        C11UI c11ui = c11xaLJI.LIZ;
                        if (c11ui.LJJJ == 0) {
                            c11ui.LJJJ = downloadInfo.getDownloadFinishTimeStamp();
                        }
                        c11xaLJI.LIZ.LJJJI = downloadInfo.isHasDoInstallation() ? 1 : 0;
                        if (!DownloadUtils.isDownloadSuccessAndFileNotExist(downloadInfo.getStatus(), downloadInfo.getSavePath(), downloadInfo.getName()) && !LIZIZ(arrayList3, c11xaLJI) && !LIZIZ(arrayList2, c11xaLJI)) {
                            if (downloadInfo.isHasDoInstallation()) {
                                arrayList3.add(LIZJ(c11xaLJI, 3));
                            } else {
                                arrayList2.add(LIZJ(c11xaLJI, 3));
                            }
                        }
                    }
                }
            }
            LJI(arrayList2, 2);
            LJI(arrayList3, 2);
            arrayList.addAll(arrayList2);
            arrayList.addAll(arrayList3);
            return LIZLLL(arrayList);
        }
        return arrayList;
    }

    public final List<C11UN> LJFF(List<DownloadInfo> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        if (list != null && list.size() != 0) {
            for (DownloadInfo downloadInfo : list) {
                if (C11UP.LIZJ(downloadInfo.getUrl()) || AppDownloadUtils.isApkMineType(downloadInfo.getMimeType())) {
                    C11XA c11xaLJI = C11MF.LIZ.LJI(downloadInfo);
                    if (c11xaLJI != null) {
                        C11UI c11ui = c11xaLJI.LIZ;
                        if (c11ui.LJJJ == 0) {
                            if (c11ui.LJJIZ == 0) {
                                c11ui.LJJIZ = downloadInfo.getDownloadStartTimeStamp();
                            }
                            if (DownloadStatus.isDownloading(downloadInfo.getStatus())) {
                                int i = c11xaLJI.LIZ.LJJIJIL;
                                if (i != 9 && i != 10) {
                                    arrayList2.add(LIZJ(c11xaLJI, 2));
                                } else {
                                    arrayList2.add(LIZJ(c11xaLJI, 1));
                                }
                            }
                            if ((-2 == downloadInfo.getStatus() || -5 == downloadInfo.getStatus()) && c11xaLJI.LJJIJL == 0) {
                                arrayList3.add(LIZJ(c11xaLJI, 2));
                            }
                            if (DownloadStatus.isFailedStatus(downloadInfo.getStatus()) || DownloadUtils.isDownloadSuccessAndFileNotExist(downloadInfo.getStatus(), downloadInfo.getSavePath(), downloadInfo.getName())) {
                                if (!C11ZL.LJJII(c11xaLJI)) {
                                    arrayList4.add(LIZJ(c11xaLJI, 2));
                                }
                            }
                        }
                    }
                }
            }
            LJI(arrayList2, 1);
            LJI(arrayList3, 1);
            LJI(arrayList4, 1);
            arrayList.addAll(arrayList2);
            arrayList.addAll(arrayList3);
            arrayList.addAll(arrayList4);
            return LIZLLL(arrayList);
        }
        return arrayList;
    }

    public static C11UN LIZJ(C11XA c11xa, int i) {
        C11UN c11un = new C11UN();
        c11un.LIZIZ = c11xa.LIZ;
        c11un.LIZJ = c11xa.LIZJ;
        c11un.LIZ = i;
        return c11un;
    }

    public final void LJI(List<C11UN> list, int i) {
        Collections.sort(list, new AComparatorS104S0101000_39(this, i, 1));
    }

    public static boolean LIZ(List list, C11XA c11xa) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (c11xa.LIZ.LIZ == ((C11UN) it.next()).LIZIZ.getId()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(List list, C11XA c11xa) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C11UN c11un = (C11UN) it.next();
                if (!TextUtils.isEmpty(c11xa.LIZ.LJFF) && c11xa.LIZ.LJFF.equals(c11un.LIZIZ.getPackageName())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
