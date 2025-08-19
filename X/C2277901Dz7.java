package X;

import com.bytedance.android.format.api.FormatApi;
import com.bytedance.android.format.model.CommodityData;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.model.GetSongListResultResponse;
import com.bytedance.android.live.network.LiveClient;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dz7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277901Dz7 {
    public static final FormatApi LIZ = (FormatApi) LiveClient.get().getService(FormatApi.class);

    public static Observable LIZ(C2271241DoN enterFormatLiveRequest) {
        Observable<C12M5<FormatLiveRoom>> observableEnterLiveFormat;
        Intrinsics.checkNotNullParameter(enterFormatLiveRequest, "enterFormatLiveRequest");
        FormatApi formatApi = LIZ;
        if (formatApi == null || (observableEnterLiveFormat = formatApi.enterLiveFormat(enterFormatLiveRequest)) == null) {
            Observable observableError = Observable.error(new IllegalStateException("formatApi is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        return observableEnterLiveFormat;
    }

    public static Observable LIZJ(C2271251DoO getFormatLiveInfoRequest) {
        Observable<C12M5<FormatLivePlayInfo>> formatLiveDetailInfo;
        Intrinsics.checkNotNullParameter(getFormatLiveInfoRequest, "getFormatLiveInfoRequest");
        FormatApi formatApi = LIZ;
        if (formatApi == null || (formatLiveDetailInfo = formatApi.getFormatLiveDetailInfo(getFormatLiveInfoRequest)) == null) {
            Observable observableError = Observable.error(new IllegalStateException("formatApi is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        return formatLiveDetailInfo;
    }

    public static Observable LJFF(C2271241DoN request) {
        Observable<C12M5<FormatLiveRoom>> observableResumeLiveFormat;
        Intrinsics.checkNotNullParameter(request, "request");
        FormatApi formatApi = LIZ;
        if (formatApi == null || (observableResumeLiveFormat = formatApi.resumeLiveFormat(request)) == null) {
            Observable observableError = Observable.error(new IllegalStateException("formatApi is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        return observableResumeLiveFormat;
    }

    public static Observable LJ(String str, int i) {
        Observable<C12M5<AbstractC19783912Ly>> observableLeaveLiveFormat;
        FormatApi formatApi = LIZ;
        if (formatApi == null || (observableLeaveLiveFormat = formatApi.leaveLiveFormat(str, i)) == null) {
            Observable observableError = Observable.error(new IllegalStateException("formatApi is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        return observableLeaveLiveFormat;
    }

    public static Observable LIZIZ(long j, long j2, int i) {
        Observable<C12M5<CommodityData>> commodity;
        FormatApi formatApi = LIZ;
        if (formatApi == null || (commodity = formatApi.getCommodity(j, j2, 1, i)) == null) {
            Observable observableError = Observable.error(new IllegalStateException("formatApi is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        return commodity;
    }

    public static Observable LIZLLL(int i, long j, String playId) {
        Observable<C12M5<GetSongListResultResponse>> songListResult;
        Intrinsics.checkNotNullParameter(playId, "playId");
        FormatApi formatApi = LIZ;
        if (formatApi == null || (songListResult = formatApi.getSongListResult(String.valueOf(j), String.valueOf(0L), playId, i)) == null) {
            Observable observableError = Observable.error(new IllegalStateException("formatApi is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        return songListResult;
    }
}
