package X;

import com.ss.android.ugc.aweme.ktv.download.KtvResourceFetcher;
import com.ss.android.ugc.aweme.music.model.KtvMusic;
import com.ss.android.ugc.aweme.music.service.KtvDownloadResponse;
import com.ss.android.ugc.music_legacy.DownloadException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DRf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2260041DRf implements InterfaceC2260051DRg {
    public final /* synthetic */ InterfaceC2260051DRg LIZ;
    public final /* synthetic */ InterfaceC2260051DRg LIZIZ;
    public final /* synthetic */ C2259971DQy LIZJ;
    public final /* synthetic */ long LIZLLL;
    public final /* synthetic */ KtvResourceFetcher LJ;

    @Override // X.InterfaceC2260051DRg
    public final void LIZJ(KtvDownloadResponse response, KtvMusic ktvModel) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(ktvModel, "ktvModel");
        this.LIZ.LIZJ(response, ktvModel);
    }

    @Override // X.InterfaceC2260051DRg
    public final void LIZLLL(String str) {
        this.LIZ.LIZLLL(str);
    }

    @Override // X.InterfaceC2260051DRg
    public final void LIZ(KtvDownloadResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZIZ.LIZ(response);
        C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
        C2259971DQy c2259971DQy = this.LIZJ;
        c1dnwLJFF.LJJIII(System.currentTimeMillis() - this.LIZLLL, c2259971DQy.LIZ, c2259971DQy.LIZIZ);
    }

    @Override // X.InterfaceC2260051DRg
    public final void LIZIZ(int i, DownloadException downloadException) {
        Integer[] numArr;
        this.LIZIZ.LIZIZ(i, downloadException);
        if (downloadException == null || downloadException.getErrorCode() != 10004 || !this.LIZJ.LJIIIIZZ) {
            this.LJ.getClass();
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            numArr = new Integer[]{0, 0, 0, 0};
                        } else {
                            numArr = new Integer[]{0, 0, 0, 1};
                        }
                    } else {
                        numArr = new Integer[]{0, 0, 1, 0};
                    }
                } else {
                    numArr = new Integer[]{0, 1, 0, 0};
                }
            } else {
                numArr = new Integer[]{1, 0, 0, 0};
            }
            int iIntValue = numArr[0].intValue();
            int iIntValue2 = numArr[1].intValue();
            int iIntValue3 = numArr[2].intValue();
            int iIntValue4 = numArr[3].intValue();
            C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
            C2259971DQy c2259971DQy = this.LIZJ;
            c1dnwLJFF.LJJJJL(iIntValue, iIntValue2, c2259971DQy.LIZ, c2259971DQy.LIZIZ, iIntValue3, iIntValue4, System.currentTimeMillis() - this.LIZLLL);
        }
    }

    public C2260041DRf(C2260181DRt c2260181DRt, C2259971DQy c2259971DQy, long j, KtvResourceFetcher ktvResourceFetcher) {
        this.LIZIZ = c2260181DRt;
        this.LIZJ = c2259971DQy;
        this.LIZLLL = j;
        this.LJ = ktvResourceFetcher;
        this.LIZ = c2260181DRt;
    }
}
