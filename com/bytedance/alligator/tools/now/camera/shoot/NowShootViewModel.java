package com.bytedance.alligator.tools.now.camera.shoot;

import X.AbstractC1765940vwj;
import X.C1406830mbW;
import X.C1769690w2m;
import X.C1769710w2o;
import X.C1769790w2w;
import X.C1769960w3D;
import X.C1770070w3O;
import X.C1770100w3R;
import X.C1770710w4Q;
import X.C1770870w4g;
import X.C1771850w6G;
import X.C1771900w6L;
import X.C1772090w6e;
import X.C370600EYd;
import X.C942780aX3;
import Y.AConsumerS122S0100000_35;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing;
import com.bytedance.alligator.tools.now.camera.recorder.NowAudioPageEvent;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecordEvent;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder;
import com.bytedance.alligator.tools.now.camera.utils.CameraPictureQualityParameters;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio;
import com.ss.android.ugc.aweme.services.social.closefriends.NowRecordConfig;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS59S0210000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes30.dex */
public final class NowShootViewModel extends ViewModel {
    public static boolean L;
    public boolean A;
    public boolean B;
    public volatile boolean C;
    public final PublishSubject<Unit> D;
    public final Lazy E;
    public NowCameraRatio F;
    public final MutableLiveData<NowCameraRecordEvent> G;
    public final MutableLiveData H;
    public final MutableLiveData<NowAudioPageEvent> I;

    /* renamed from: J, reason: collision with root package name */
    public final MutableLiveData f5248J;
    public C1406830mbW K;
    public final CoroutineScope a = CoroutineScopeKt.MainScope();
    public final CompositeDisposable b = new CompositeDisposable();
    public NowRecordConfig c = new NowRecordConfig();
    public final List<Float> d = new ArrayList();
    public final MutableLiveData<Float> e;
    public final MutableLiveData<Float> f;
    public final MutableLiveData<Boolean> g;
    public float h;
    public float i;
    public final MutableStateFlow<Boolean> j;
    public final StateFlow<Boolean> k;
    public final List<Effect> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<FilterBean> f5249m;
    public final MutableSharedFlow<C370600EYd<Boolean>> n;
    public final SharedFlow<C370600EYd<Boolean>> o;
    public final MutableStateFlow<NowCameraFacing> p;
    public final StateFlow<NowCameraFacing> q;
    public final MutableSharedFlow<Unit> r;
    public final SharedFlow<Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Result<C1772090w6e>> f5250t;
    public final MutableSharedFlow<C370600EYd<Boolean>> u;
    public final SharedFlow v;
    public final C1770710w4Q w;
    public NowCameraController x;
    public boolean y;
    public final CopyOnWriteArrayList<Float> z;

    public final NowCameraFacing bl1() {
        return this.p.getValue();
    }

    public final boolean el1() {
        return this.j.getValue().booleanValue();
    }

    public final NowCameraRatio cl1() {
        NowCameraRatio nowCameraRatio;
        Pair pair = (Pair) ((LiveData) this.E.getValue()).getValue();
        if (pair == null || (nowCameraRatio = (NowCameraRatio) pair.getFirst()) == null) {
            return C1770870w4g.LIZIZ;
        }
        return nowCameraRatio;
    }

    public final float dl1() {
        Float value = this.f.getValue();
        if (value != null) {
            return value.floatValue();
        }
        return 1.0f;
    }

    public final boolean gl1() {
        NowCameraController nowCameraController = this.x;
        if (nowCameraController == null || !nowCameraController.LJ() || this.w.LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        C1771850w6G.LJI("NowShootViewModel", "onCleared");
        this.b.clear();
        CoroutineScopeKt.cancel$default(this.a, null, 1, null);
        NowCameraController nowCameraController = this.x;
        if (nowCameraController != null) {
            nowCameraController.destroy();
        }
        this.x = null;
    }

    public final void nl1() {
        boolean zLJFF;
        NowCameraController nowCameraController = this.x;
        if (nowCameraController != null) {
            zLJFF = nowCameraController.LJFF();
        } else {
            zLJFF = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchCamera, current isBack: ");
        sb.append(zLJFF);
        C1771850w6G.LJIIIZ(StringBuilderCache.release(sb));
        if (gl1()) {
            C1771850w6G.LJIIIZ("switchCamera blocking, skip");
        } else {
            BuildersKt__Builders_commonKt.launch$default(this.a, Dispatchers.getMain().getImmediate(), null, new NowShootViewModel$switchCamera$1(this, zLJFF, null), 2, null);
        }
    }

    public NowShootViewModel() {
        Float fValueOf = Float.valueOf(1.0f);
        this.e = new MutableLiveData<>(fValueOf);
        this.f = new MutableLiveData<>(fValueOf);
        this.g = new MutableLiveData<>();
        this.h = 3.0f;
        this.i = 1.0f;
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.j = MutableStateFlow;
        this.k = FlowKt.asStateFlow(MutableStateFlow);
        this.l = new ArrayList();
        this.f5249m = new MutableLiveData<>();
        MutableSharedFlow<C370600EYd<Boolean>> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.n = mutableSharedFlowMutableSharedFlow$default;
        this.o = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        MutableStateFlow<NowCameraFacing> MutableStateFlow2 = StateFlowKt.MutableStateFlow(NowCameraFacing.Rear);
        this.p = MutableStateFlow2;
        this.q = FlowKt.asStateFlow(MutableStateFlow2);
        MutableSharedFlow<Unit> mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.r = mutableSharedFlowMutableSharedFlow$default2;
        this.s = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default2);
        this.f5250t = new MutableLiveData<>();
        MutableSharedFlow<C370600EYd<Boolean>> mutableSharedFlowMutableSharedFlow$default3 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.u = mutableSharedFlowMutableSharedFlow$default3;
        this.v = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default3);
        this.w = new C1770710w4Q();
        this.z = new CopyOnWriteArrayList<>();
        PublishSubject<Unit> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.D = publishSubjectCreate;
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(23));
        this.F = cl1();
        MutableLiveData<NowCameraRecordEvent> mutableLiveData = new MutableLiveData<>(NowCameraRecordEvent.IDLE);
        this.G = mutableLiveData;
        this.H = mutableLiveData;
        MutableLiveData<NowAudioPageEvent> mutableLiveData2 = new MutableLiveData<>();
        this.I = mutableLiveData2;
        this.f5248J = mutableLiveData2;
        this.K = C1406830mbW.LIZLLL;
    }

    public final void Yk1(boolean z) {
        this.w.LIZ(z);
    }

    public final void Zk1(NowAudioPageEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.I.setValue(event);
    }

    public final void hl1(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onZoomChange: ");
        sb.append(dl1());
        sb.append(" -> ");
        sb.append(f);
        C1771850w6G.LJI("zoom", StringBuilderCache.release(sb));
        this.f.postValue(Float.valueOf(f));
    }

    public final void il1(boolean z) {
        NowCameraController nowCameraController = this.x;
        if (nowCameraController != null) {
            Disposable disposable = nowCameraController.e;
            if (disposable != null) {
                disposable.dispose();
            }
            nowCameraController.e = null;
            nowCameraController.LJII(bl1(), z, false);
        }
        BuildersKt__Builders_commonKt.launch$default(this.a, null, null, new NowShootViewModel$openCamera$2(this, null), 3, null);
    }

    public final Observable<Result<Bitmap>> ll1(long j) {
        Observable observableTimeout = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel$shotScreenAndBlur$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Result<Bitmap>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C1771850w6G.LJII("shotScreenAndBlur start");
                NowCameraController nowCameraController = this.LIZ.x;
                if (nowCameraController != null) {
                    nowCameraController.LJIIIIZZ(null, null, new ALambdaS919S0100000_35(emitter, (ObservableEmitter<Result<AbstractC1765940vwj>>) 67));
                }
            }
        }).timeout(j, TimeUnit.MILLISECONDS);
        Object objCreateFailure = ResultKt.createFailure(new RuntimeException("shot screen timeout failed"));
        Result.m1866constructorimpl(objCreateFailure);
        Observable<Result<Bitmap>> observableOnErrorReturnItem = observableTimeout.onErrorReturnItem(Result.m1865boximpl(objCreateFailure));
        Intrinsics.checkNotNullExpressionValue(observableOnErrorReturnItem, "onErrorReturnItem(...)");
        return observableOnErrorReturnItem;
    }

    public final void ml1(Function1<? super Long, Unit> onDone) {
        NowCameraRecorder nowCameraRecorder;
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        NowCameraController nowCameraController = this.x;
        if (nowCameraController != null && (nowCameraRecorder = nowCameraController.b) != null) {
            nowCameraRecorder.LJJIJ(new ALambdaS508S0200000_35((Function1) onDone, (Function1<? super Long, Unit>) this, (NowShootViewModel) 9));
        }
        this.G.setValue(NowCameraRecordEvent.END);
        C1771850w6G.LJI("NotesMoment", "stopRecordAudio");
    }

    public final void jl1(NowCameraRatio currentRatio) {
        Intrinsics.checkNotNullParameter(currentRatio, "currentRatio");
        Keva keva = C1770870w4g.LIZ;
        CameraPictureQualityParameters cameraPictureQualityParameters = CameraPictureQualityParameters.LIZ;
        C1769790w2w c1769790w2wLIZ = C1770870w4g.LIZ(currentRatio);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("to: ");
        sb.append(currentRatio);
        sb.append(' ');
        sb.append(c1769790w2wLIZ.LIZ);
        C1771850w6G.LIZ("lizx", StringBuilderCache.release(sb));
        NowCameraController nowCameraController = this.x;
        if (nowCameraController != null) {
            C1769690w2m c1769690w2m = c1769790w2wLIZ.LIZ;
            int i = c1769690w2m.LIZJ;
            int i2 = c1769690w2m.LIZLLL;
            nowCameraController.d = i2 / i;
            NowCameraRecorder nowCameraRecorder = nowCameraController.b;
            if (nowCameraRecorder != null) {
                nowCameraRecorder.LJJII(i, i2);
            }
        }
    }

    public final void kl1(final float f) {
        if (gl1()) {
            C1771850w6G.LJII("blocking, skip switchZoom");
            return;
        }
        if (this.x == null || !bl1().isBack()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setZoom ");
        sb.append(dl1());
        sb.append(" -> ");
        sb.append(f);
        C1771850w6G.LJIIIZ(StringBuilderCache.release(sb));
        Yk1(true);
        NowCameraController nowCameraController = this.x;
        if (nowCameraController != null) {
            Function1<NowCameraFacing, Unit> function1 = new Function1<NowCameraFacing, Unit>() { // from class: com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel$setCameraZoom$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(NowCameraFacing nowCameraFacing) {
                    float fFloatValue;
                    NowCameraFacing it = nowCameraFacing;
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.this$0.Yk1(false);
                    this.this$0.p.setValue(it);
                    if (!it.isBack()) {
                        NowShootViewModel nowShootViewModel = this.this$0;
                        float f2 = f;
                        nowShootViewModel.getClass();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onFrontZoomChange: ");
                        Float value = nowShootViewModel.e.getValue();
                        if (value != null) {
                            fFloatValue = value.floatValue();
                        } else {
                            fFloatValue = 1.0f;
                        }
                        sb2.append(fFloatValue);
                        sb2.append(" -> ");
                        sb2.append(f2);
                        C1771850w6G.LJI("zoom", StringBuilderCache.release(sb2));
                        nowShootViewModel.e.postValue(Float.valueOf(f2));
                    } else {
                        this.this$0.hl1(f);
                    }
                    return Unit.INSTANCE;
                }
            };
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start zoom ");
            sb2.append(f);
            C1771850w6G.LJII(StringBuilderCache.release(sb2));
            NowCameraRecorder nowCameraRecorder = nowCameraController.b;
            if (nowCameraRecorder != null) {
                nowCameraRecorder.LJJIIZ(f, function1);
            }
        }
    }

    public final void ol1(boolean z) {
        NowCameraRatio nowCameraRatio;
        if (C1770100w3R.LIZ[cl1().ordinal()] == 1) {
            nowCameraRatio = NowCameraRatio.Four2Three;
        } else {
            nowCameraRatio = NowCameraRatio.One2One;
        }
        if (gl1()) {
            C1771850w6G.LJII("blocking, skip switchCameraRatio");
            return;
        }
        Yk1(true);
        C1771850w6G.LJII("shotScreenAndBlur start");
        Disposable disposableSubscribe = ll1(200L).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS59S0210000_35(this, nowCameraRatio, z, 0), 3), new AConsumerS122S0100000_35(AFLambdaS356S0000000_4.get$arr$(5), 3));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.b.add(disposableSubscribe);
    }

    public final void al1(C1769710w2o c1769710w2o) {
        int i = C1770100w3R.LIZIZ[c1769710w2o.LIZ.ordinal()];
        if (i != 2) {
            if (i != 3) {
                return;
            }
            this.h = c1769710w2o.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deal camera zoom callback: max Rear: ");
            sb.append(this.h);
            C1771850w6G.LJI("zoom", StringBuilderCache.release(sb));
        } else {
            this.i = c1769710w2o.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("deal camera zoom callback: max Front: ");
            sb2.append(this.i);
            C1771850w6G.LJI("zoom", StringBuilderCache.release(sb2));
        }
        if (c1769710w2o.LIZ == NowCameraFacing.Rear && ((ArrayList) this.d).isEmpty()) {
            if (c1769710w2o.LIZIZ) {
                ((ArrayList) this.d).add(Float.valueOf(0.5f));
            }
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(3.0f)});
            ArrayList arrayList = new ArrayList();
            for (Object obj : listListOf) {
                if (((Number) obj).floatValue() <= c1769710w2o.LIZJ) {
                    arrayList.add(obj);
                }
            }
            ((ArrayList) this.d).addAll(arrayList);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("init back cameraZoom: supportWide=");
            sb3.append(c1769710w2o.LIZIZ);
            sb3.append(" maxZoom=");
            sb3.append(c1769710w2o.LIZJ);
            C1771850w6G.LJIIIZ(StringBuilderCache.release(sb3));
            if (!L) {
                L = true;
                C942780aX3 c942780aX3 = new C942780aX3();
                c942780aX3.LJFF("enable_wide_angle", c1769710w2o.LIZIZ);
                c942780aX3.LIZJ(Float.valueOf(c1769710w2o.LIZJ), "max_zoom");
                Map<String, String> map = c942780aX3.LIZ;
                Intrinsics.checkNotNull(map);
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(MapsKt___MapsKt.toList(map), null, null, null, 0, null, (NowShootViewModel$mobDeviceCameraInfo$msg$1) new Function1<Pair<? extends String, ? extends String>, CharSequence>() { // from class: com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel$mobDeviceCameraInfo$msg$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ CharSequence invoke(Pair<? extends String, ? extends String> pair) {
                        Pair<? extends String, ? extends String> it = pair;
                        Intrinsics.checkNotNullParameter(it, "it");
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(it.getFirst());
                        sb4.append(':');
                        sb4.append(it.getSecond());
                        return StringBuilderCache.release(sb4);
                    }
                }, 31, null);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("shoot page, on device info query, ");
                sb4.append(strJoinToString$default);
                C1771850w6G.LJIIIZ(StringBuilderCache.release(sb4));
                C1771900w6L.LIZ("rd_moment_camera_info", map);
            }
            this.g.postValue(Boolean.valueOf(!((ArrayList) this.d).isEmpty()));
        }
    }

    public final void fl1(Context context, LifecycleOwner lifecycleOwner) {
        NowCameraRecorder nowCameraRecorder;
        boolean z;
        NowCameraRecorder nowCameraRecorder2;
        PublishSubject<C1769960w3D> publishSubject;
        Observable<C1769960w3D> observableObserveOn;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        NowCameraController nowCameraController = this.x;
        Disposable disposableSubscribe = null;
        if (nowCameraController != null) {
            nowCameraRecorder = nowCameraController.b;
        } else {
            nowCameraRecorder = null;
        }
        if (nowCameraRecorder != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1771850w6G.LJI("NowShootViewModel", "initCamera cameraController has been initialized");
            return;
        }
        this.x = new NowCameraController();
        C1770070w3O c1770070w3O = new C1770070w3O(context, lifecycleOwner, new NowShootViewModel$initCamera$cameraConfig$1(this), 2044);
        this.p.setValue(c1770070w3O.LJ);
        this.f.setValue(Float.valueOf(c1770070w3O.LJFF.LIZIZ));
        this.e.setValue(Float.valueOf(c1770070w3O.LJFF.LIZ));
        this.j.setValue(Boolean.TRUE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initCamera | is One2One  now_render_size_width=(width=");
        sb.append(c1770070w3O.LIZLLL.LIZ.LIZJ);
        sb.append(", height=");
        sb.append(c1770070w3O.LIZLLL.LIZ.LIZLLL);
        sb.append("), nowTakePhotoShootConfig=");
        CameraPictureQualityParameters cameraPictureQualityParameters = CameraPictureQualityParameters.LIZ;
        sb.append(CameraPictureQualityParameters.LIZIZ(false, false));
        sb.append(", One2OneTakePhotoShootConfig=");
        sb.append(CameraPictureQualityParameters.LIZJ(false, false));
        sb.append(",now_resolution_size=(width=");
        sb.append(c1770070w3O.LIZLLL.LIZ.LIZ);
        sb.append(", height=");
        sb.append(c1770070w3O.LIZLLL.LIZ.LIZIZ);
        sb.append("), ");
        C1771850w6G.LJI("NowShootViewModel", StringBuilderCache.release(sb));
        NowCameraController nowCameraController2 = this.x;
        if (nowCameraController2 != null) {
            C1771850w6G.LJII("camera init");
            NowCameraRecorder nowCameraRecorder3 = new NowCameraRecorder();
            nowCameraController2.b = nowCameraRecorder3;
            nowCameraRecorder3.LJIIZILJ(c1770070w3O);
            C1769690w2m c1769690w2m = c1770070w3O.LIZLLL.LIZ;
            nowCameraController2.d = c1769690w2m.LIZLLL / c1769690w2m.LIZJ;
            NowCameraRecorder nowCameraRecorder4 = nowCameraController2.b;
            NowFramePlaceholderController nowFramePlaceholderController = nowCameraController2.a;
            nowFramePlaceholderController.f = nowCameraRecorder4;
            if (nowCameraRecorder4 != null && (publishSubject = nowCameraRecorder4.LJIJI) != null) {
                final AFLambdaS393S0000000_35 aFLambdaS393S0000000_35 = AFLambdaS393S0000000_35.get$arr$(8);
                Observable<C1769960w3D> observableFilter = publishSubject.filter(new Predicate(aFLambdaS393S0000000_35) { // from class: X.0w4c
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS393S0000000_35, "function");
                        this.a = aFLambdaS393S0000000_35;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                });
                if (observableFilter != null && (observableObserveOn = observableFilter.observeOn(AndroidSchedulers.mainThread())) != null) {
                    disposableSubscribe = observableObserveOn.subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(nowFramePlaceholderController, 63), 2));
                }
            }
            nowFramePlaceholderController.e = disposableSubscribe;
        }
        NowCameraController nowCameraController3 = this.x;
        if (nowCameraController3 != null && (nowCameraRecorder2 = nowCameraController3.b) != null) {
            Disposable disposableSubscribe2 = nowCameraRecorder2.LJIJJLI().subscribe(new AConsumerS122S0100000_35(AFLambdaS393S0000000_35.get$arr$(9), 3), new AConsumerS122S0100000_35(AFLambdaS393S0000000_35.get$arr$(10), 3));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            this.b.add(disposableSubscribe2);
            Disposable disposableSubscribe3 = nowCameraRecorder2.LJIL().subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 66), 3));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
            this.b.add(disposableSubscribe3);
        }
    }
}
