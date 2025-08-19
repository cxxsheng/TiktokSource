package X;

import com.ss.android.socialbase.downloader.model.DownloadInfo;
import org.json.JSONException;

/* renamed from: X.18jx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21411018jx implements C12EZ {
    public static int LIZIZ;
    public static int LIZJ;
    public static long LIZLLL;
    public static final C21411018jx LIZ = new C21411018jx();
    public static String LJ = "";

    @Override // X.C12EZ
    public final void onDownloadStart() {
    }

    @Override // X.C12EZ
    public final void LIZ(DownloadInfo downloadInfo) throws JSONException {
        String url;
        C19I4 c19i4 = C19I4.LIZ;
        if (downloadInfo == null || (url = downloadInfo.getUrl()) == null) {
            url = "";
        }
        c19i4.LJI(1, LIZIZ, LIZJ, url, String.valueOf(LIZLLL), LJ);
    }

    @Override // X.C12EZ
    public final void LIZIZ(DownloadInfo downloadInfo) throws JSONException {
        String url;
        C19I4 c19i4 = C19I4.LIZ;
        if (downloadInfo == null || (url = downloadInfo.getUrl()) == null) {
            url = "";
        }
        c19i4.LJI(0, LIZIZ, LIZJ, url, String.valueOf(LIZLLL), LJ);
    }
}
