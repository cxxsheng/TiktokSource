package Y;

import X.C1737240vCR;
import X.C17C4;
import X.C20529615Et;
import X.C21028017Al;
import X.C21028417Ap;
import X.C21066317Pe;
import X.C21223317um;
import X.C2187001Abn;
import X.C906330ZaG;
import X.C906370ZaK;
import X.InterfaceC1630620sQT;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.revlink.impl.multianchor.feed.widget.FeedMultiWidget;
import com.bytedance.android.live.revlink.impl.pk.feedview.FeedPkWidget;
import com.bytedance.android.live.revlink.impl.pk.feedview.RevPkFullFeedView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.platform.depend.im.IMEmoji;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviOnboardingViewModel;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListManagerV1Impl;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListManagerV2Impl;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IImEmojiService;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class AOSubscribeS780S0100000_42 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<List<IMEmoji>> observableEmitter) {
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
            case 4:
                subscribe$4(this, observableEmitter);
                break;
            case 5:
                subscribe$5(this, observableEmitter);
                break;
            case 6:
                subscribe$6(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS780S0100000_42(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$1(AOSubscribeS780S0100000_42 aOSubscribeS780S0100000_42, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<C2187001Abn> list = ((ProfileNaviOnboardingViewModel) aOSubscribeS780S0100000_42.l0).a;
        if (list != null) {
            it.onNext(list);
        }
        it.onComplete();
    }

    public static final void subscribe$2(AOSubscribeS780S0100000_42 aOSubscribeS780S0100000_42, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((AnchorListManagerV1Impl) aOSubscribeS780S0100000_42.l0).getClass();
        if (AccountProxyService.userService().isLogin()) {
            it.onNext(EmptyDisposable.INSTANCE);
        } else {
            it.onError(new IllegalStateException("not login"));
        }
        it.onComplete();
    }

    public static final void subscribe$3(AOSubscribeS780S0100000_42 aOSubscribeS780S0100000_42, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((AnchorListManagerV2Impl) aOSubscribeS780S0100000_42.l0).getClass();
        if (AccountProxyService.userService().isLogin()) {
            it.onNext(EmptyDisposable.INSTANCE);
        } else {
            it.onError(new IllegalStateException("not login"));
        }
        it.onComplete();
    }

    public static final void subscribe$4(AOSubscribeS780S0100000_42 aOSubscribeS780S0100000_42, ObservableEmitter emitter) {
        final C906370ZaK c906370ZaKLIZLLL;
        C21066317Pe c21066317Pe = (C21066317Pe) aOSubscribeS780S0100000_42.l0;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C906330ZaG currentClient = c21066317Pe.b.getCurrentClient();
        if (currentClient != null && (c906370ZaKLIZLLL = currentClient.LIZLLL()) != null) {
            final AObjectS179S0100000_42 aObjectS179S0100000_42 = new AObjectS179S0100000_42(emitter, 156);
            emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.15CL
                @Override // X.InterfaceC1630620sQT
                public final void cancel() {
                    InterfaceC906490ZaW interfaceC906490ZaW = c906370ZaKLIZLLL;
                    interfaceC906490ZaW.getSeiUpdate().removeObserver(aObjectS179S0100000_42);
                }
            });
            c906370ZaKLIZLLL.getSeiUpdate().observeForever(aObjectS179S0100000_42);
        } else {
            C21223317um.LIZJ(4, "SeiServiceImpl", "roomEventHub is null", null);
            emitter.onComplete();
        }
    }

    public static final void subscribe$5(AOSubscribeS780S0100000_42 aOSubscribeS780S0100000_42, ObservableEmitter emitter) {
        final MutableLiveData<C17C4> mutableLiveData;
        RevPkFullFeedView revPkFullFeedView = (RevPkFullFeedView) aOSubscribeS780S0100000_42.l0;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        FeedPkWidget feedPkWidget = revPkFullFeedView.d;
        if (feedPkWidget != null) {
            mutableLiveData = feedPkWidget.d.LJIIZILJ;
        } else {
            mutableLiveData = null;
        }
        final AObjectS179S0100000_42 aObjectS179S0100000_42 = new AObjectS179S0100000_42(emitter, 162);
        emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.15CK
            @Override // X.InterfaceC1630620sQT
            public final void cancel() {
                MutableLiveData mutableLiveData2 = mutableLiveData;
                Observer observer = aObjectS179S0100000_42;
                if (mutableLiveData2 != null) {
                    mutableLiveData2.removeObserver(observer);
                }
            }
        });
        if (mutableLiveData != null) {
            mutableLiveData.observeForever(aObjectS179S0100000_42);
        }
    }

    public static final void subscribe$6(AOSubscribeS780S0100000_42 aOSubscribeS780S0100000_42, ObservableEmitter emitter) {
        final MutableLiveData<C17C4> mutableLiveData;
        C21028017Al c21028017Al;
        C21028417Ap c21028417Ap = (C21028417Ap) aOSubscribeS780S0100000_42.l0;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        FeedMultiWidget feedMultiWidget = c21028417Ap.f;
        if (feedMultiWidget != null && (c21028017Al = feedMultiWidget.f) != null) {
            mutableLiveData = c21028017Al.LJIIIIZZ;
        } else {
            mutableLiveData = null;
        }
        final AObjectS179S0100000_42 aObjectS179S0100000_42 = new AObjectS179S0100000_42(emitter, 164);
        emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.15CP
            @Override // X.InterfaceC1630620sQT
            public final void cancel() {
                MutableLiveData mutableLiveData2 = mutableLiveData;
                Observer observer = aObjectS179S0100000_42;
                if (mutableLiveData2 != null) {
                    mutableLiveData2.removeObserver(observer);
                }
            }
        });
        if (mutableLiveData != null) {
            mutableLiveData.observeForever(aObjectS179S0100000_42);
        }
    }

    public static final void subscribe$0(AOSubscribeS780S0100000_42 aOSubscribeS780S0100000_42, ObservableEmitter emitter) {
        IImEmojiService emojiService;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && iHostBusiness.getHostIMService() != null) {
            EmojiServiceProxy.get().LJJIL();
            C1737240vCR c1737240vCR = C1737240vCR.LIZ;
            List<Emoji> interactiveEmojiShowData = c1737240vCR.getInteractiveEmojiShowData();
            if (interactiveEmojiShowData.isEmpty() && !C20529615Et.LIZ) {
                C20529615Et.LIZ = true;
                IIMService iIMService = IMProxy.get();
                if (iIMService != null && (emojiService = iIMService.getEmojiService()) != null) {
                    emojiService.LIZ();
                }
                EmojiServiceProxy.get().LJJIL();
                interactiveEmojiShowData = c1737240vCR.getInteractiveEmojiShowData();
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(interactiveEmojiShowData, 10));
            Iterator<T> it = interactiveEmojiShowData.iterator();
            while (true) {
                ImageModel imageModel = null;
                if (!it.hasNext()) {
                    break;
                }
                Emoji emoji = (Emoji) it.next();
                IMEmoji iMEmoji = new IMEmoji();
                iMEmoji.LIZ = emoji.getId();
                iMEmoji.LIZIZ = emoji.getDisplayName();
                UrlModel staticUrl = emoji.getStaticUrl();
                if (staticUrl != null) {
                    imageModel = new ImageModel();
                    imageModel.setUri(staticUrl.getUri());
                    List<String> urlList = staticUrl.getUrlList();
                    if (urlList != null) {
                        imageModel.setUrls(urlList);
                    }
                }
                iMEmoji.LIZJ = imageModel;
                arrayList.add(iMEmoji);
            }
            List list = (List) aOSubscribeS780S0100000_42.l0;
            if (arrayList.isEmpty()) {
                if (!emitter.isDisposed()) {
                    emitter.onError(new RuntimeException("no emoji data"));
                    return;
                }
                return;
            }
            ArrayList arrayList2 = new ArrayList(list.size());
            for (Object obj : list) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next = it2.next();
                        if (Intrinsics.areEqual(((IMEmoji) next).LIZIZ, obj)) {
                            if (next != null) {
                                arrayList2.add(next);
                            }
                        }
                    }
                }
            }
            emitter.onNext(arrayList2);
            return;
        }
        emitter.onNext(CollectionsKt__CollectionsKt.emptyList());
    }
}
