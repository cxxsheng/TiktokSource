package Y;

import X.InterfaceC558330LoK;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compliance.business.guestmode.uiwidget.fetchfeed.BasicFuncFeedFetchPresenter;
import com.ss.android.ugc.aweme.feed.cache.IFeedApi;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperImageHelper;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class AOSubscribeS764S0100000_13 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<FeedItemList> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS764S0100000_13(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$2(AOSubscribeS764S0100000_13 aOSubscribeS764S0100000_13, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WallpaperImageHelper.LIZJ((PhotoParam) aOSubscribeS764S0100000_13.l0, new InterfaceC558330LoK() { // from class: X.0LoV
            @Override // X.InterfaceC558370LoO
            public final void LIZIZ(double d) {
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZJ(C558620Lon c558620Lon) {
                it.onNext(new C558420LoT(c558620Lon));
                it.onComplete();
            }

            @Override // X.InterfaceC558330LoK
            public final void LJIILL(UrlModel urlModel, String str, boolean z) {
                it.onNext(new C558410LoS(urlModel, str, z));
                it.onComplete();
            }
        });
    }

    public static final void subscribe$3(AOSubscribeS764S0100000_13 aOSubscribeS764S0100000_13, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WallpaperImageHelper.LIZLLL((PhotoParam) aOSubscribeS764S0100000_13.l0, new InterfaceC558330LoK() { // from class: X.0LoW
            @Override // X.InterfaceC558370LoO
            public final void LIZIZ(double d) {
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZJ(C558620Lon c558620Lon) {
                it.onNext(new C558420LoT(c558620Lon));
            }

            @Override // X.InterfaceC558330LoK
            public final void LJIILL(UrlModel urlModel, String str, boolean z) {
                it.onNext(new C558410LoS(urlModel, str, z));
                it.onComplete();
            }
        });
    }

    public static final void subscribe$0(AOSubscribeS764S0100000_13 aOSubscribeS764S0100000_13, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Object value = ((BasicFuncFeedFetchPresenter) aOSubscribeS764S0100000_13.l0).LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        FeedItemList feedItemListFetchFeedList = ((IFeedApi) value).fetchFeedList(0, 0L, 0L, 12, null, null, 2, 0, "", null, null, 0L, null, null, 0, null);
        if (feedItemListFetchFeedList != null) {
            emitter.onNext(feedItemListFetchFeedList);
        } else {
            emitter.onError(new Throwable());
        }
    }

    public static final void subscribe$1(AOSubscribeS764S0100000_13 aOSubscribeS764S0100000_13, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Object value = ((BasicFuncFeedFetchPresenter) aOSubscribeS764S0100000_13.l0).LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        FeedItemList feedItemListFetchFeedList = ((IFeedApi) value).fetchFeedList(0, 0L, 0L, 20, null, null, 1, 0, "", null, null, 0L, null, null, 0, null);
        if (feedItemListFetchFeedList != null) {
            emitter.onNext(feedItemListFetchFeedList);
        } else {
            emitter.onError(new Throwable());
        }
    }
}
