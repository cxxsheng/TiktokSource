package X;

import Y.AConsumerS116S0100000_29;
import Y.AFunctionS462S0100000_29;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.infoSticker.InfoStickerInstances;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerStateViewModel;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lMd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1359160lMd extends Fragment implements SceneInterface {
    public static final /* synthetic */ int f = 0;
    public boolean c;
    public C1359200lMh d;
    public final CompositeDisposable e = new CompositeDisposable();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/infoSticker/InfoStickerEmojiFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InfoStickerEmojiFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.e.dispose();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        CompositeDisposable compositeDisposable = this.e;
        Observable<Tuple3<Effect, Integer, CommonDataState>> observableLJIJ = this.d.LJIJ();
        AConsumerS116S0100000_29 aConsumerS116S0100000_29 = new AConsumerS116S0100000_29(this, 86);
        C0MAT c0mat = C567970M9g.LIZ;
        compositeDisposable.add(observableLJIJ.subscribe(aConsumerS116S0100000_29, c0mat));
        this.e.add(this.d.LJIJJLI().subscribe(new AConsumerS116S0100000_29(this, 87), c0mat));
        this.e.add(this.d.LJIJJ().subscribe(new AConsumerS116S0100000_29(this, 88), c0mat));
        this.d.loadData();
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0lEb, com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0lEf] */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Lazy lazy = InfoStickerInstances.LIZIZ;
        final InterfaceC1354390lEw interfaceC1354390lEw = (InterfaceC1354390lEw) lazy.getValue();
        ?? r5 = new BaseInfoStickerListViewModel<Effect>(this, interfaceC1354390lEw) { // from class: X.0lEb
            public final InterfaceC1354390lEw e;
            public C1354750lFW f;
            public ICukaieRawDataFixedIterator<Effect, CategoryEffectModel> g;

            @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel
            public final Single<List<Effect>> Yk1() {
                InterfaceC1354390lEw interfaceC1354390lEw2 = this.e;
                C1354750lFW c1354750lFW = this.f;
                if (c1354750lFW != null) {
                    ICukaieRawDataFixedIterator<Effect, CategoryEffectModel> iCukaieRawDataFixedIteratorLIZIZ = interfaceC1354390lEw2.LIZIZ(c1354750lFW);
                    this.g = iCukaieRawDataFixedIteratorLIZIZ;
                    return iCukaieRawDataFixedIteratorLIZIZ.next();
                }
                "ListMeta not fetched yet".toString();
                throw new IllegalArgumentException("ListMeta not fetched yet");
            }

            @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel
            public final Single<List<Effect>> Zk1() {
                Single<List<Effect>> next;
                ICukaieRawDataFixedIterator<Effect, CategoryEffectModel> iCukaieRawDataFixedIterator = this.g;
                if (iCukaieRawDataFixedIterator == null || (next = iCukaieRawDataFixedIterator.next()) == null) {
                    Single<List<Effect>> singleError = Single.error(new IllegalStateException("Illegal method invoke order, should request data before request more."));
                    Intrinsics.checkNotNullExpressionValue(singleError, "error(...)");
                    return singleError;
                }
                return next;
            }

            @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel, X.InterfaceC1354430lF0
            public final void Ww0(AbstractC1354770lFY meta) {
                Intrinsics.checkNotNullParameter(meta, "meta");
                if (meta instanceof C1354750lFW) {
                    this.f = (C1354750lFW) meta;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(interfaceC1354390lEw, "repository");
                this.e = interfaceC1354390lEw;
            }
        };
        r5.Ww0(new C1354750lFW("emoji-android", getString(R.string.__res_0x7f113e99)));
        final InterfaceC1354390lEw interfaceC1354390lEw2 = (InterfaceC1354390lEw) lazy.getValue();
        C1359200lMh c1359200lMh = new C1359200lMh(layoutInflater.getContext(), this, r5, new BaseInfoStickerStateViewModel<Effect>(this, interfaceC1354390lEw2) { // from class: X.0lEf
            public final InterfaceC1354390lEw e;

            @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerStateViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerStateViewModel
            public final Observable<Tuple3<Effect, CommonDataState, Integer>> Yk1(Effect effect) {
                Effect sticker = effect;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Observable map = this.e.LIZJ(sticker, true).map(new AFunctionS462S0100000_29((Function1) AFLambdaS387S0000000_29.get$arr$(443), 31));
                Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                return map;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(interfaceC1354390lEw2, "repository");
                this.e = interfaceC1354390lEw2;
            }
        }, viewGroup);
        this.d = c1359200lMh;
        c1359200lMh.LJIIL();
        return this.d.LJII();
    }
}
