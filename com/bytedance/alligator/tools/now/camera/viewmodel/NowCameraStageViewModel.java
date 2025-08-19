package com.bytedance.alligator.tools.now.camera.viewmodel;

import X.C1765930vwi;
import X.C1771800w6B;
import X.C1771850w6G;
import X.C1771880w6J;
import X.C1772360w75;
import X.C1795780wir;
import X.C694510R5y;
import Y.AConsumerS122S0100000_35;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentLandingParams;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTab;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTabChangedEvent;
import com.ss.android.ugc.aweme.closefriends.api.model.TabIndexChangeEvent;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentStageChangeEvent;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NowCameraStageViewModel extends ViewModel implements IMomentCameraStageViewModel {
    public static final /* synthetic */ int r = 0;
    public final CopyOnWriteArrayList<Function1<MomentStageChangeEvent, Unit>> a;
    public final CopyOnWriteArrayList<Function1<MomentStageChangeEvent, Unit>> b;
    public final CopyOnWriteArrayList<Function1<MomentStageChangeEvent, Unit>> c;
    public MomentPageStage d;
    public MomentPageStage e;
    public final PublishSubject<MomentStageChangeEvent> f;
    public final MutableLiveData<MomentStageChangeEvent> g;
    public final MutableLiveData<MomentPageStage> h;
    public final MutableLiveData<TabIndexChangeEvent> i;
    public final MutableLiveData<NotesMomentTabChangedEvent> j;
    public final MutableLiveData k;
    public final C694510R5y<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final C694510R5y f5254m;
    public MomentLandingParams n;
    public final MutableLiveData<Boolean> o;
    public final C1771800w6B p;
    public boolean q;

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel
    public final LiveData<Boolean> getBlockShowNoteSoftInput() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel
    public final MomentPageStage getCurrentState() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel
    public final MomentLandingParams getMomentLandingParams() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel
    public final LiveData<TabIndexChangeEvent> getTabIndexChanged() {
        return this.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean Yk1() {
        MomentTabState curTab;
        TabIndexChangeEvent value = this.i.getValue();
        NotesMomentTab curTab2 = null;
        if (value != null) {
            curTab = value.getCurTab();
        } else {
            curTab = null;
        }
        if (curTab == MomentTabState.NOTES_MOMENT) {
            NotesMomentTabChangedEvent notesMomentTabChangedEvent = (NotesMomentTabChangedEvent) this.k.getValue();
            if (notesMomentTabChangedEvent != null) {
                curTab2 = notesMomentTabChangedEvent.getCurTab();
            }
            if (curTab2 == NotesMomentTab.AUDIO) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void bl1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetLastStage currentStage=");
        sb.append(this.d);
        sb.append(" lastStage=");
        sb.append(this.e);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        onStageChange(this.e);
    }

    public NowCameraStageViewModel() {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.a = new CopyOnWriteArrayList<>();
        this.b = new CopyOnWriteArrayList<>();
        this.c = new CopyOnWriteArrayList<>();
        MomentPageStage momentPageStage = MomentPageStage.SHOOT;
        this.d = momentPageStage;
        this.e = momentPageStage;
        PublishSubject<MomentStageChangeEvent> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.f = publishSubjectCreate;
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        Disposable disposableSubscribe = publishSubjectCreate.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 86), 8));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        compositeDisposable.add(disposableSubscribe);
        this.i = new MutableLiveData<>(null);
        MutableLiveData<NotesMomentTabChangedEvent> mutableLiveData = new MutableLiveData<>(new NotesMomentTabChangedEvent(C1772360w75.LIZ(), C1772360w75.LIZ(), true));
        this.j = mutableLiveData;
        this.k = mutableLiveData;
        C694510R5y<Unit> c694510R5y = new C694510R5y<>();
        this.l = c694510R5y;
        this.f5254m = c694510R5y;
        this.n = new MomentLandingParams(null, false, null, 7, null);
        this.o = new MutableLiveData<>();
        new MomentLandingParams(null, false, null, 7, null);
        this.p = new C1771800w6B(LandingState.LANDING);
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel
    public final void setMomentLandingParams(MomentLandingParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.n = params;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel
    public final void notifyBlockShowNoteSoftInput(boolean z) {
        this.o.setValue(Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel
    public final void setInitStage(MomentPageStage stageValue) {
        Intrinsics.checkNotNullParameter(stageValue, "stageValue");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setInitStage -> ");
        sb.append(stageValue);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        this.d = stageValue;
        this.e = stageValue;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel
    public final void onStageChange(MomentPageStage newStage) {
        Intrinsics.checkNotNullParameter(newStage, "newStage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStageChange from ");
        sb.append(this.d);
        sb.append(" -> ");
        sb.append(newStage);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        this.f.onNext(new MomentStageChangeEvent(this.d, newStage));
        this.h.setValue(newStage);
        this.e = this.d;
        this.d = newStage;
    }

    public final void al1(LifecycleOwner lifecycleOwner, Priority priority, Function1<? super MomentStageChangeEvent, Unit> callback) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Zk1(lifecycleOwner, priority, new ALambdaS919S0100000_35(callback, (Function1<? super C1765930vwi, Unit>) 87));
    }

    public final void Zk1(final LifecycleOwner lifecycleOwner, final Priority priority, final Function1<? super MomentStageChangeEvent, Unit> callback) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            C1795780wir.LIZ().getMonitorService().w("moment_camera", "observeStageChange lifecycleOwner state is DESTROYED");
            return;
        }
        int i = C1771880w6J.LIZ[priority.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.c.add(callback);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                this.b.add(callback);
            }
        } else {
            this.a.add(callback);
        }
        lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0w6H
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    lifecycleOwner.getLifecycle().removeObserver(this);
                    int i2 = C1771870w6I.LIZ[priority.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                this.c.remove(callback);
                                return;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        this.b.remove(callback);
                        return;
                    }
                    this.a.remove(callback);
                }
            }
        });
    }
}
