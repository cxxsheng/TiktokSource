package X;

import android.content.Context;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.aweme.feed.model.AppRawData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.12Ic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19773912Ic {
    void LIZ(Context context, String str, String str2, long j, String str3, String str4, String str5, int i, int i2, String str6, boolean z);

    void LIZIZ(DownloadModel downloadModel);

    AdDownloadModel LIZJ(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9);

    void LIZLLL(boolean z);

    AdDownloadEventConfig LJ(String str, String str2, JSONObject jSONObject, boolean z, boolean z2);

    AdDownloadEventConfig LJFF(AwemeRawAd awemeRawAd, String str, String str2);

    AdDownloadEventConfig LJI(AdDownloadEventConfig.Builder builder);

    AdDownloadEventConfig LJII(AwemeRawAd awemeRawAd);

    AdDownloadModel LJIIIIZZ(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list);

    AdDownloadEventConfig LJIIIZ();

    AdDownloadModel LJIIJ(AwemeRawAd awemeRawAd, AppRawData appRawData);

    AdDownloadEventConfig LJIIJJI(AwemeRawAd awemeRawAd);

    DownloadEventConfig LJIIL(DownloadEventConfig downloadEventConfig, String str);

    AdDownloadEventConfig LJIILIIL(AwemeRawAd awemeRawAd);

    AdDownloadEventConfig LJIILJJIL(String str, String str2, JSONObject jSONObject, AwemeRawAd awemeRawAd);

    void LJIILL(PkgInfos pkgInfos);

    AdDownloadModel LJIILLIIL(String str, String str2, String str3, long j, long j2, JSONObject jSONObject);

    AdDownloadController LJIIZILJ(AwemeRawAd awemeRawAd);

    AdDownloadController LJIJ(int i, String str);

    AdDownloadEventConfig LJIJI(String str, AwemeRawAd awemeRawAd, String str2, Boolean bool);

    AdDownloadController LJIJJ(int i, int i2, String str);

    AdDownloadModel createDownloadModel(Context context, AwemeRawAd awemeRawAd);

    ITTDownloader getDownloader();
}
