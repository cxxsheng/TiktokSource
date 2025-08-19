package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.core.download.TTMusicFileLoader;
import com.ss.android.ugc.aweme.music.dependencies.IMusicInternalService;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.musicprovider.network.MainThreadMusicDownloadListener;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DRS, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DRS implements C1DRY {
    public final MusicBuzModel LIZ;
    public final InterfaceC20148213ll LIZIZ;
    public final CountDownLatch LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final Context LJFF;
    public final String LJI;
    public final String LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;
    public final boolean LJIIJ;
    public final TTMusicFileLoader LJIIJJI;
    public Boolean LJIIL;
    public long LJIILIIL;
    public final C1DRX LJIILJJIL;
    public C1DRT LJIILL;

    @Override // X.C1DRY
    public final void release() {
        this.LJIIJJI.LJFF();
        this.LJIILL = null;
    }

    @Override // X.C1DRY
    public final void cancel() {
        this.LJIIJJI.LIZ(this.LJI);
        this.LIZIZ.onCancel();
        C1234190i74.LIZ.LJFF().LJ(this.LJ, this.LJI, this.LIZ.getMusic().isNeedSetCookie(), this.LJIIL, this.LJII);
    }

    public final DownloadException LIZ(Integer num) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        return new DownloadException(iIntValue, this.LJFF.getString(R.string.__res_0x7f116018));
    }

    public final void onDownloadSuccessEvent(String str, long j, long j2) {
        IMusicInternalService iMusicInternalService = C1234190i74.LIZ;
        iMusicInternalService.LJFF().LJJ(j, this.LJII, this.LJIIIIZZ, str, j2, this.LIZ.getMusic().isNeedSetCookie(), this.LJ, this.LJIIL);
        iMusicInternalService.LJFF().LJIIJ(Long.valueOf(j), this.LJI, Long.valueOf(j2), this.LJ, this.LJII);
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJ);
        sb.append(", MusicDownloadSuccess: musicId=");
        sb.append(this.LJI);
        sb.append(", url=");
        sb.append(this.LJII);
        sb.append(", curUrl=");
        sb.append(str);
        sb.append(" musicSource=");
        sb.append(this.LJIIIIZZ);
        sb.append(" isPrivate=");
        sb.append(this.LIZ.getMusic().isNeedSetCookie());
        c1dqsLJIIJ.LIZLLL(StringBuilderCache.release(sb));
    }

    public final void onDownloadFailEvent(Integer num, String str, String str2, int i, long j, String str3) {
        int iIntValue;
        IMusicInternalService iMusicInternalService = C1234190i74.LIZ;
        C1DNW c1dnwLJFF = iMusicInternalService.LJFF();
        Context context = this.LJFF;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        c1dnwLJFF.LJIIIZ(context, iIntValue, str, this.LJI, this.LJII, this.LJIIIIZZ, this.LJ, str2, j, str3, i, this.LIZ.getMusic().isNeedSetCookie(), this.LJIIL);
        C1DNW c1dnwLJFF2 = iMusicInternalService.LJFF();
        Context appContext = this.LJFF;
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        c1dnwLJFF2.LJJJJ(appContext, this.LJI, this.LJ, this.LJII, str);
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJ);
        sb.append(", MusicDownloadError: errocode=");
        sb.append(num);
        sb.append("errorMsg=");
        sb.append(str);
        sb.append("musicId=");
        sb.append(this.LJI);
        sb.append(", url=");
        sb.append(this.LJII);
        sb.append(", curUrl=");
        sb.append(str2);
        sb.append(" musicSource=");
        sb.append(this.LJIIIIZZ);
        sb.append(" isPrivate=");
        sb.append(this.LIZ.getMusic().isNeedSetCookie());
        sb.append(" fileMagic=");
        sb.append(str3);
        sb.append(" fileSize=");
        sb.append(j);
        sb.append(" veErrorCode=");
        sb.append(i);
        c1dqsLJIIJ.LIZLLL(StringBuilderCache.release(sb));
    }

    public C1DRS(Context context, MusicBuzModel buzModel, MainThreadMusicDownloadListener downloadListener, CountDownLatch countDownLatch, boolean z, boolean z2, String str) {
        String urlKey;
        boolean z3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        Intrinsics.checkNotNullParameter(downloadListener, "downloadListener");
        this.LIZ = buzModel;
        this.LIZIZ = downloadListener;
        this.LIZJ = countDownLatch;
        this.LIZLLL = z2;
        this.LJ = str;
        this.LJFF = context.getApplicationContext();
        String mid = buzModel.getMusic().getMid();
        this.LJI = mid == null ? "" : mid;
        this.LJII = C2259911DQs.LJI(buzModel.getMusic().getPlayUrl());
        this.LJIIIIZZ = buzModel.getMusic().getSource();
        UrlModel playUrl = buzModel.getMusic().getPlayUrl();
        if (playUrl != null) {
            urlKey = playUrl.getUrlKey();
        } else {
            urlKey = null;
        }
        this.LJIIIZ = urlKey;
        if (!z && countDownLatch == null) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.LJIIJ = z3;
        this.LJIIJJI = TTMusicFileLoader.LJII.getValue();
        this.LJIILIIL = -1L;
        this.LJIILJJIL = IMusicExternalServiceKt.LIZ().LJFF();
    }
}
