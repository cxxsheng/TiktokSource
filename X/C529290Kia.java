package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.changemusic.EditMusicStruct;
import com.ss.android.ugc.aweme.changemusic.EditOriginalAudioStruct;
import com.ss.android.ugc.aweme.shortvideo.edit.changebanmusic.EditAwemeMusicApi;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529290Kia {
    public static final void LIZ(long j, String videoId, EditMusicStruct musicStruct, EditOriginalAudioStruct editOriginalAudioStruct, int i, final Function1<? super BaseResponse, Unit> onSuccess, final Function1<? super Throwable, Unit> onFailed) {
        String json;
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(musicStruct, "musicStruct");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        if (editOriginalAudioStruct == null || (json = GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), editOriginalAudioStruct)) == null) {
            json = "";
        }
        EditAwemeMusicApi editAwemeMusicApi = (EditAwemeMusicApi) CreativeNetworkFactory.LIZ("https://aweme.snssdk.com", EditAwemeMusicApi.class, 1101, null);
        String json2 = GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), musicStruct);
        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
        editAwemeMusicApi.editAwemeMusic(j, videoId, json2, json, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<BaseResponse>() { // from class: X.02L2
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                onFailed.invoke(e);
            }

            @Override // io.reactivex.Observer
            public final void onNext(BaseResponse t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                onSuccess.invoke(t2);
            }
        });
    }
}
