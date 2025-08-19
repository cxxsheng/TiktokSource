package X;

import Y.AActionS604S0100000_46;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS477S0100000_46;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.miniluna.api.TrackAndVideoApi;
import com.ss.android.ugc.aweme.miniluna.idl.media.GetTrackResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.playlist.PlayListDetailScene;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepository;
import com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.AFLambdaS460S0000000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AoU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194871AoU extends BaseMusicCardPlaylistViewModel {
    public final int v = 1;
    public String w;

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel
    public final int gl1() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel, X.AbstractC2194971Aoe
    public final void refresh() {
        String str = this.w;
        if (str != null && str.length() > 0) {
            Boolean bool = this.j;
            Boolean bool2 = Boolean.FALSE;
            if (!Intrinsics.areEqual(bool, bool2) && !Intrinsics.areEqual(this.k.getValue(), bool2)) {
                Integer value = this.f.getValue();
                if ((value == null || value.intValue() != 1) && !Intrinsics.areEqual(this.c.getValue(), Boolean.TRUE)) {
                    C2194861AoT c2194861AoT = LunaRepository.LIZ;
                    Observable<GetTrackResponse> observableOnErrorReturn = C2198151Atm.LIZ.getTrackResponse(new TrackAndVideoApi.GetTracksParam(str, NetMediaType.TRACK.getServerValue(), "", "guide_use_default")).subscribeOn(Schedulers.io()).onErrorReturn(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(243), 31));
                    int i = this.v;
                    long j = this.f11420t;
                    String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                    Intrinsics.checkNotNullExpressionValue(curSecUserId, "getCurSecUserId(...)");
                    Observable observableOnErrorReturn2 = LunaRepository.LJFF(null, i, false, j, 30, curSecUserId, this.u, PlayListDetailScene.Default, null).subscribeOn(Schedulers.io()).onErrorReturn(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(244), 31));
                    final AFLambdaS460S0000000_46 aFLambdaS460S0000000_46 = AFLambdaS460S0000000_46.get$arr$(8);
                    Disposable disposableSubscribe = Observable.zip(observableOnErrorReturn, observableOnErrorReturn2, new BiFunction(aFLambdaS460S0000000_46) { // from class: X.1Ap1
                        public final /* synthetic */ Function2 LIZ;

                        {
                            Intrinsics.checkNotNullParameter(aFLambdaS460S0000000_46, "function");
                            this.LIZ = aFLambdaS460S0000000_46;
                        }

                        @Override // io.reactivex.functions.BiFunction
                        public final /* synthetic */ Object apply(Object obj, Object obj2) {
                            return this.LIZ.invoke(obj, obj2);
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 680), 110)).doFinally(new AActionS604S0100000_46(this, 12)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 681), 110), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 682), 110));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    C2189431Afi.LIZ(disposableSubscribe, this);
                    return;
                }
                return;
            }
            return;
        }
        il1(false, true);
    }

    @Override // com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardPlaylistViewModel
    public final C2195261Ap7 Zk1(SongListInfo songListInfo) {
        C2195231Ap4 c2195231Ap4 = new C2195231Ap4();
        c2195231Ap4.LIZIZ = songListInfo;
        return c2195231Ap4;
    }
}
