package com.bytedance.android.live.ktv.common.tuningpanel.tuningeffect.view;

import X.C0XNL;
import X.C1621630sBy;
import X.C652020Pb3;
import X.C654720PfP;
import X.C654750PfS;
import X.InterfaceC1429805bx;
import X.InterfaceC650530PWu;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class TuningEffectListView extends RecyclerView implements InterfaceC1429805bx {
    public final Lazy a;
    public final InterfaceC650530PWu b;
    public final Lazy c;
    public final Lazy d;

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        return getLifecycleRegistry();
    }

    private final LifecycleRegistry getLifecycleRegistry() {
        return (LifecycleRegistry) this.a.getValue();
    }

    public final C654750PfS getTuningEffectAdapter() {
        return (C654750PfS) this.d.getValue();
    }

    public final C654720PfP getTuningEffectCallback() {
        return (C654720PfP) this.c.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getLifecycleRegistry().setCurrentState(Lifecycle.State.STARTED);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getLifecycleRegistry().setCurrentState(Lifecycle.State.DESTROYED);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.tun.tuningeffect.v.TuningEffectListView", "com_bytedance_android_live_ktv_common_tuningpanel_tuningeffect_view_TuningEffectListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDataAndNotify(List<TuningEffectItem> tuningList) {
        Intrinsics.checkNotNullParameter(tuningList, "tuningList");
        final C654750PfS tuningEffectAdapter = getTuningEffectAdapter();
        tuningEffectAdapter.getClass();
        if (((Boolean) KtvSettingHelper.LJJLJ.getValue()).booleanValue()) {
            ((ArrayList) tuningEffectAdapter.d).clear();
            List<TuningEffectItem> list = tuningEffectAdapter.d;
            List<TuningEffectItem> list2 = tuningEffectAdapter.c;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator it = ((ArrayList) list2).iterator();
            while (it.hasNext()) {
                arrayList.add(TuningEffectItem.LIZ((TuningEffectItem) it.next()));
            }
            ((ArrayList) list).addAll(arrayList);
            ((ArrayList) tuningEffectAdapter.c).clear();
            List<TuningEffectItem> list3 = tuningEffectAdapter.c;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tuningList, 10));
            Iterator<T> it2 = tuningList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(TuningEffectItem.LIZ((TuningEffectItem) it2.next()));
            }
            ((ArrayList) list3).addAll(arrayList2);
            Intrinsics.checkNotNullExpressionValue(Single.create(new SingleOnSubscribe() { // from class: X.0PfQ
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<DiffUtil.DiffResult> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    C654750PfS c654750PfS = tuningEffectAdapter;
                    final List<TuningEffectItem> list4 = c654750PfS.d;
                    final List<TuningEffectItem> list5 = c654750PfS.c;
                    emitter.onSuccess(DiffUtil.calculateDiff(new DiffUtil.Callback(list4, list5) { // from class: X.0PfT
                        public final List<Object> a;
                        public final List<Object> b;

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final int getNewListSize() {
                            return this.b.size();
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final int getOldListSize() {
                            return this.a.size();
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final boolean areItemsTheSame(int i, int i2) {
                            return areContentsTheSame(i, i2);
                        }

                        {
                            Intrinsics.checkNotNullParameter(list4, "origin");
                            Intrinsics.checkNotNullParameter(list5, "newList");
                            this.a = list4;
                            this.b = list5;
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final boolean areContentsTheSame(int i, int i2) {
                            if (i != i2) {
                                return false;
                            }
                            Object obj = this.a.get(i);
                            Object obj2 = this.b.get(i2);
                            if (!Intrinsics.areEqual(obj.getClass(), obj2.getClass()) || !(obj instanceof TuningEffectItem) || !(obj2 instanceof TuningEffectItem)) {
                                return false;
                            }
                            return ((TuningEffectItem) obj).LIZIZ((TuningEffectItem) obj2);
                        }
                    }));
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(tuningEffectAdapter, 101), 62), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(42), 62)), "subscribe(...)");
            return;
        }
        ((ArrayList) tuningEffectAdapter.c).clear();
        ((ArrayList) tuningEffectAdapter.c).addAll(tuningList);
        tuningEffectAdapter.notifyDataSetChanged();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TuningEffectListView(C652020Pb3 config, Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 115));
        InterfaceC650530PWu interfaceC650530PWu = config.LJIIJ;
        this.b = interfaceC650530PWu;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS540S0200000_15(config, this, 6));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS540S0200000_15(this, config, 5));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -2));
        setPadding(C1621630sBy.LIZJ(16.0f), C1621630sBy.LIZJ(14.0f), C1621630sBy.LIZJ(0.0f), C1621630sBy.LIZJ(10.0f));
        getLifecycleRegistry().setCurrentState(Lifecycle.State.CREATED);
        setItemAnimator(null);
        setAdapter(getTuningEffectAdapter());
        setLayoutManager(new SSLinearLayoutManager(context, 0));
        setItemViewCacheSize(8);
        if (interfaceC650530PWu != null) {
            interfaceC650530PWu.LJJIZ(this, new AObjectS153S0100000_15(this, 29));
            interfaceC650530PWu.LJIILIIL(this, new AObjectS153S0100000_15(this, 30));
        }
    }
}
