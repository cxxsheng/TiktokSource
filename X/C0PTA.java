package X;

import Y.AConsumerS102S0100000_15;
import Y.AObserverS245S0100000_15;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.api.MidiConfig;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.config.LIVE_KTV_MIDI_HIT_COMBO_TARGET;
import com.bytedance.android.livesdk.config.LIVE_KTV_MIDI_LYRIC_LOAD_TIME_OUT_DURATION;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvRoomApi;
import com.bytedance.android.livesdk.ktvimpl.base.component.AbsViewComponent;
import com.bytedance.android.livesdk.ktvimpl.base.component.midi.KaraokeMidiViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.midi.KtvComponentMidiView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import t.TimonTransmit;

/* renamed from: X.0PTA, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PTA extends AbsViewComponent {
    public final C0PTD g;
    public KaraokeMidiViewModel h;
    public KtvComponentMidiView i;
    public int j;
    public final C0PTE k;
    public final C0PTO l;

    @Override // com.bytedance.android.livesdk.ktvimpl.base.component.AbsViewComponent
    public final void LIZIZ() {
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.component.AbsViewComponent, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.component.AbsViewComponent
    public final void onDestroy() {
        KtvComponentMidiView ktvComponentMidiView = this.i;
        if (ktvComponentMidiView != null) {
            ktvComponentMidiView.onDetach();
        }
        super.onDestroy();
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.component.AbsViewComponent
    public final ViewGroup LIZLLL() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.b.getContext()), R.layout.__res_0x7f0d38df, this.b, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.component.AbsViewComponent
    public final void LJ() {
        KtvComponentMidiView ktvComponentMidiView;
        ViewGroup viewGroup = this.f;
        KtvComponentMidiView ktvComponentMidiView2 = null;
        if (viewGroup != null) {
            ktvComponentMidiView2 = (KtvComponentMidiView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.dky);
        }
        this.i = ktvComponentMidiView2;
        if (ktvComponentMidiView2 != null) {
            ktvComponentMidiView2.setPerformStrategy(this.l);
        }
        KtvComponentMidiView ktvComponentMidiView3 = this.i;
        if (ktvComponentMidiView3 != null) {
            ktvComponentMidiView3.ra(this.k);
        }
        final KtvComponentMidiView ktvComponentMidiView4 = this.i;
        if ((ktvComponentMidiView4 instanceof InterfaceC654430Pew) && ktvComponentMidiView4 != null) {
            this.g.LIZ();
            ViewGroup viewGroup2 = this.b;
            if (viewGroup2 != null) {
                Runnable runnable = new Runnable() { // from class: X.0PTB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Function2<Boolean, Long, Unit> oneDrawCallback = ktvComponentMidiView4.getOneDrawCallback();
                        if (oneDrawCallback != null) {
                            oneDrawCallback.invoke(Boolean.TRUE, Long.valueOf(System.currentTimeMillis()));
                        }
                    }
                };
                Long value = LIVE_KTV_MIDI_LYRIC_LOAD_TIME_OUT_DURATION.INSTANCE.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                TimonTransmit.android_view_View_postDelayed(viewGroup2, runnable, value.longValue());
            }
        }
        KaraokeMidiViewModel karaokeMidiViewModel = this.h;
        if (karaokeMidiViewModel != null && (ktvComponentMidiView = this.i) != null) {
            ktvComponentMidiView.eb(karaokeMidiViewModel, this.l);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.component.AbsViewComponent
    public final void LJFF() {
        MutableLiveData<Pair<Long, C656340Pi1>> mutableLiveData;
        MutableLiveData<MidiConfig> mutableLiveData2;
        MutableLiveData<List<C653970PeC>> mutableLiveData3;
        final C0PTD c0ptd = this.g;
        KaraokeMidiViewModel karaokeMidiViewModel = (KaraokeMidiViewModel) new ViewModelProvider(this, new ViewModelProvider.Factory(c0ptd) { // from class: X.0PTI
            public final C0PTD a;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            {
                Intrinsics.checkNotNullParameter(c0ptd, "midiRunContext");
                this.a = c0ptd;
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                if (modelClass.isAssignableFrom(KaraokeMidiViewModel.class)) {
                    return new KaraokeMidiViewModel(this.a);
                }
                return new KaraokeMidiViewModel(this.a);
            }
        }).get(KaraokeMidiViewModel.class);
        this.h = karaokeMidiViewModel;
        if (karaokeMidiViewModel != null) {
            Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0PT9
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Unit> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    C0PT8.LIZ(null);
                }
            });
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            singleCreate.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(145), 179), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(146), 179));
            Disposable disposableSubscribe = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).getMidiConfig(C918490Zts.LJFF(karaokeMidiViewModel.a.getRoomId())).compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(karaokeMidiViewModel, 414), 179), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(karaokeMidiViewModel, 415), 179));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, karaokeMidiViewModel.e);
            }
            karaokeMidiViewModel.f6681m.observeForever(karaokeMidiViewModel.p);
        }
        KaraokeMidiViewModel karaokeMidiViewModel2 = this.h;
        if (karaokeMidiViewModel2 != null && (mutableLiveData3 = karaokeMidiViewModel2.f6681m) != null) {
            mutableLiveData3.observe(this, new AObserverS245S0100000_15(this, 6));
        }
        KaraokeMidiViewModel karaokeMidiViewModel3 = this.h;
        if (karaokeMidiViewModel3 != null && (mutableLiveData2 = karaokeMidiViewModel3.n) != null) {
            mutableLiveData2.observe(this, new AObserverS245S0100000_15(this, 7));
        }
        KaraokeMidiViewModel karaokeMidiViewModel4 = this.h;
        if (karaokeMidiViewModel4 != null && (mutableLiveData = karaokeMidiViewModel4.o) != null) {
            mutableLiveData.observe(this, new AObserverS245S0100000_15(this, 8));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0PTE] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0PTO] */
    public C0PTA(LifecycleOwner owner, ViewGroup containerView, C648390POo midiRunContext) {
        super(owner, containerView);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(midiRunContext, "midiRunContext");
        this.g = midiRunContext;
        this.j = -1;
        this.k = new InterfaceC661600PqV() { // from class: X.0PTE
            @Override // X.InterfaceC661600PqV
            public final boolean LIZ() {
                return true;
            }

            @Override // X.InterfaceC661600PqV
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.InterfaceC661600PqV
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC661600PqV
            public final boolean LIZLLL() {
                return true;
            }
        };
        this.l = new C661950Pr4() { // from class: X.0PTO
            @Override // X.InterfaceC661320Pq3
            public final boolean LJZI() {
                return true;
            }

            @Override // X.InterfaceC661320Pq3
            public final boolean LLF() {
                return true;
            }

            @Override // X.InterfaceC661320Pq3
            public final int LJLLJ() {
                Integer value = LIVE_KTV_MIDI_HIT_COMBO_TARGET.INSTANCE.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value.intValue();
            }
        };
    }
}
