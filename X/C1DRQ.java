package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.core.download.TTMusicFileLoader;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DRQ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DRQ implements C1DRY {
    public final UrlModel LIZ;
    public final InterfaceC20148213ll LIZIZ;
    public final boolean LIZJ;
    public final Context LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final TTMusicFileLoader LJI;
    public Boolean LJII;
    public long LJIIIIZZ;
    public final C1DRX LJIIIZ;
    public C1DRT LJIIJ;

    @Override // X.C1DRY
    public final void release() {
        this.LJI.LJFF();
        this.LJIIJ = null;
    }

    @Override // X.C1DRY
    public final void cancel() {
        TTMusicFileLoader tTMusicFileLoader = this.LJI;
        String downloadKey = this.LJFF;
        Intrinsics.checkNotNullExpressionValue(downloadKey, "downloadKey");
        tTMusicFileLoader.LIZ(downloadKey);
        this.LIZIZ.onCancel();
        C1234190i74.LIZ.LJFF().LJJJLIIL(this.LJII, this.LJ);
    }

    public final DownloadException LIZ(Integer num) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        return new DownloadException(iIntValue, this.LIZLLL.getString(R.string.__res_0x7f116018));
    }

    public final void onDownloadSuccessEvent(String str, long j, long j2) {
        C1234190i74.LIZ.LJFF().LJJJJLI(Long.valueOf(j), Long.valueOf(j2), this.LJ);
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Download Ktv Audio MusicDownloadSuccess:  url=");
        sb.append(this.LJ);
        sb.append(", curUrl=");
        sb.append(str);
        c1dqsLJIIJ.LIZLLL(StringBuilderCache.release(sb));
    }

    public C1DRQ(Context context, UrlModel urlModel, InterfaceC20148213ll downloadListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        Intrinsics.checkNotNullParameter(downloadListener, "downloadListener");
        this.LIZ = urlModel;
        this.LIZIZ = downloadListener;
        this.LIZJ = true;
        this.LIZLLL = context.getApplicationContext();
        this.LJ = C2259911DQs.LJI(urlModel);
        this.LJFF = C20063913Vq.LIZ(Uri.parse(C2259911DQs.LIZJ(urlModel)).getPath());
        this.LJI = TTMusicFileLoader.LJII.getValue();
        this.LJIIIIZZ = -1L;
        this.LJIIIZ = IMusicExternalServiceKt.LIZ().LJFF();
    }

    public final void onDownloadFailEvent(Integer num, String str, String str2, int i, long j, String str3) {
        C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
        Context appContext = this.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        c1dnwLJFF.LJIIZILJ(appContext, this.LJ, str);
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Download Ktv Audio MusicDownloadError: errocode=");
        sb.append(num);
        sb.append("errorMsg=");
        sb.append(str);
        sb.append(" url=");
        sb.append(this.LJ);
        sb.append(", curUrl=");
        sb.append(str2);
        sb.append(" fileMagic=");
        sb.append(str3);
        sb.append(" fileSize=");
        sb.append(j);
        sb.append(" veErrorCode=");
        sb.append(i);
        c1dqsLJIIJ.LIZLLL(StringBuilderCache.release(sb));
    }
}
