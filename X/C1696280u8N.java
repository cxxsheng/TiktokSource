package X;

import com.ss.android.ugc.aweme.exp.PlayletPerfExp;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import com.ss.android.ugc.aweme.playlet.api.PlayletDetailApi;
import com.ss.android.ugc.aweme.playlet.api.PlayletFeedRecommendApi;
import com.ss.android.ugc.aweme.playlet.api.PlayletFeedRecommendResponse;
import com.ss.android.ugc.aweme.playlet.model.PlayletInfo;
import com.ss.android.ugc.aweme.playlet.model.PlayletList;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u8N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1696280u8N {
    public static final /* synthetic */ int LIZIZ = 0;
    public final PlayletDetailApi LIZ;

    public C1696280u8N() {
        this(false);
    }

    public C1696280u8N(boolean z) {
        PlayletDetailApi playletDetailApiLIZIZ;
        PlayletDetailApi.LIZ.getClass();
        if (PlayletPerfExp.LIZ().LJ()) {
            playletDetailApiLIZIZ = PlayletDetailApi.Companion.LIZIZ.getValue();
        } else {
            playletDetailApiLIZIZ = PlayletDetailApi.Companion.LIZIZ(z);
        }
        this.LIZ = playletDetailApiLIZIZ;
    }

    public static Observable LIZ(int i, int i2, String seriesList) {
        Intrinsics.checkNotNullParameter(seriesList, "seriesList");
        PlayletFeedRecommendApi.LIZ.getClass();
        Observable<PlayletFeedRecommendResponse> observableObserveOn = C412240FzH.LIZ().getRecommendPlaylet(seriesList, i, "", i2, 0L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public final Observable<PlayletInfo> LIZIZ(String seriesId, String str, int i, CampaignAdExtra campaignAdExtra, String str2) {
        Intrinsics.checkNotNullParameter(seriesId, "seriesId");
        Observable<PlayletInfo> observableObserveOn = this.LIZ.getPlayletInfo(seriesId, str, i, campaignAdExtra, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static Observable LIZJ(C1696280u8N c1696280u8N, String str, long j, int i, int i2, String str2, String str3, int i3, long j2, int i4, String str4, int i5, CampaignAdExtra campaignAdExtra, long j3, int i6, int i7, String str5, Integer num, String str6, String str7, String str8, Long l, Integer num2, Integer num3, int i8) {
        Integer num4 = num2;
        Long l2 = l;
        String str9 = str8;
        String str10 = str7;
        String str11 = str6;
        Integer num5 = num;
        String str12 = str5;
        int i9 = i7;
        int i10 = i6;
        long j4 = j3;
        CampaignAdExtra campaignAdExtra2 = campaignAdExtra;
        int i11 = i5;
        String str13 = str4;
        int i12 = i3;
        String scene = str2;
        long j5 = j2;
        int i13 = i4;
        int i14 = i2;
        if ((i8 & 8) != 0) {
            i14 = 15;
        }
        if ((i8 & 16) != 0) {
            scene = "default";
        }
        if ((i8 & 64) != 0) {
            i12 = 0;
        }
        if ((i8 & 128) != 0) {
            j5 = 0;
        }
        if ((i8 & 256) != 0) {
            i13 = 0;
        }
        Integer num6 = null;
        if ((i8 & 512) != 0) {
            str13 = null;
        }
        if ((i8 & 1024) != 0) {
            i11 = 0;
        }
        if ((i8 & 2048) != 0) {
            campaignAdExtra2 = null;
        }
        if ((i8 & 4096) != 0) {
            j4 = 0;
        }
        if ((i8 & 8192) != 0) {
            i10 = 0;
        }
        if ((i8 & 16384) != 0) {
            i9 = 0;
        }
        if ((32768 & i8) != 0) {
            str12 = null;
        }
        if ((65536 & i8) != 0) {
            num5 = null;
        }
        if ((131072 & i8) != 0) {
            str11 = null;
        }
        if ((262144 & i8) != 0) {
            str10 = null;
        }
        if ((524288 & i8) != 0) {
            str9 = null;
        }
        if ((1048576 & i8) != 0) {
            l2 = null;
        }
        if ((2097152 & i8) != 0) {
            num4 = null;
        }
        if ((i8 & 4194304) == 0) {
            num6 = num3;
        }
        c1696280u8N.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        Observable<PlayletList> observableObserveOn = c1696280u8N.LIZ.getPlayletListAweme(str, j, i14, i, scene, str3, i12, j5, i13, str13, i11, campaignAdExtra2, j4, i10, i9, str12, num5, str11, str10, str9, l2, num4, num6).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
