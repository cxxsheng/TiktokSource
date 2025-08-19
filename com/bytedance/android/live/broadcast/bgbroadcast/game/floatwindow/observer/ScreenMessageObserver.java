package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer;

import X.AbstractC1443570nYm;
import X.AbstractC1452790nne;
import X.C01VT;
import X.C04YG;
import X.C1457080nuZ;
import X.C1457470nvC;
import X.C1457520nvH;
import X.C1709406fx;
import X.C1709906g2;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1456300ntJ;
import X.InterfaceC1708806fr;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ScreenMessageObserver extends AbstractC1452790nne {
    public final DataCenter b;
    public final C1457080nuZ c;
    public final int d;
    public final Integer e;
    public long f;
    public InterfaceC1456300ntJ g;
    public final StringBuilder h;
    public final StringBuilder i;
    public final StringBuilder j;
    public Disposable k;
    public final StringBuilder l;

    /* renamed from: m, reason: collision with root package name */
    public final StringBuilder f5579m;
    public final StringBuilder n;
    public final StringBuilder o;
    public final StringBuilder p;
    public final ArrayList<Integer> q;
    public final ArrayList<String> r;

    @Override // X.AbstractC1452790nne
    public final void LIZ() {
        this.b.removeObserver(this);
        this.a.clear();
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final long LJFF() {
        InterfaceC1162704Zy<InterfaceC1708806fr> interfaceC1162704ZyAl1;
        InterfaceC1708806fr value;
        C1709906g2.k.getClass();
        C1709906g2 c1709906g2LIZ = C1709406fx.LIZ();
        if (c1709906g2LIZ != null && (interfaceC1162704ZyAl1 = c1709906g2LIZ.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
            return value.getDiggCount();
        }
        return 0L;
    }

    @Override // X.AbstractC1452790nne
    public final void LIZJ() {
        InterfaceC1162704Zy<InterfaceC1708806fr> interfaceC1162704ZyAl1;
        Observable<AbstractC1443570nYm<InterfaceC1708806fr>> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162704Zy<InterfaceC1708806fr> interfaceC1162704ZyAl12;
        InterfaceC1162704Zy<InterfaceC1708806fr> interfaceC1162704ZyAl13;
        InterfaceC1708806fr value;
        Observable<Long> observableO6;
        List<C01VT> listLJFF = FloatWindowSetting.LJ().LJFF();
        if (!listLJFF.isEmpty()) {
            Iterator it = CollectionsKt___CollectionsKt.sortedWith(listLJFF, new Comparator() { // from class: X.02BE
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C01VT) t2).LIZIZ()), Integer.valueOf(((C01VT) t3).LIZIZ()));
                }
            }).iterator();
            while (it.hasNext()) {
                this.c.ml1().getValue().add(new C1457520nvH(((C01VT) it.next()).LIZ(), null, null, 6));
            }
            long size = this.c.ml1().getValue().size();
            this.f = size;
            this.c.ll1().setValue(Long.valueOf(size));
            this.c.il1().setValue(Long.valueOf(size));
        }
        LJI((InterfaceC1456300ntJ) this.b.get("data_room_text_message_presenter", (String) null));
        this.b.observeForever("data_room_text_message_presenter", this);
        C1709906g2.k.getClass();
        C1709906g2 c1709906g2LIZ = C1709406fx.LIZ();
        if (c1709906g2LIZ != null && (interfaceC1162704ZyAl12 = c1709906g2LIZ.al1()) != null && interfaceC1162704ZyAl12.getValue() != null) {
            C1709906g2 c1709906g2LIZ2 = C1709406fx.LIZ();
            if (c1709906g2LIZ2 != null && (interfaceC1162704ZyAl13 = c1709906g2LIZ2.al1()) != null && (value = interfaceC1162704ZyAl13.getValue()) != null && (observableO6 = value.O6()) != null) {
                observableO6.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 40), 37));
                return;
            }
            return;
        }
        C1709906g2 c1709906g2LIZ3 = C1709406fx.LIZ();
        if (c1709906g2LIZ3 == null || (interfaceC1162704ZyAl1 = c1709906g2LIZ3.al1()) == null || (observableOnValueChanged = interfaceC1162704ZyAl1.onValueChanged()) == null || (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 42), 37))) == null) {
            return;
        }
        RxUtilKt.LIZIZ(disposableSubscribe, this.a);
    }

    @Override // X.AbstractC1452790nne, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((KVData) obj);
    }

    @Override // X.AbstractC1452790nne
    /* renamed from: LIZIZ */
    public final void onChanged(KVData kVData) {
        if (kVData != null && Intrinsics.areEqual(kVData.getKey(), "data_room_text_message_presenter") && kVData.getData(null) != null) {
            LJI((InterfaceC1456300ntJ) kVData.getData());
        }
    }

    public final void LJI(InterfaceC1456300ntJ interfaceC1456300ntJ) {
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        Observable observableObserveOn;
        Disposable disposableSubscribe;
        Observable<T> observableObserveOn2;
        Disposable disposableSubscribe2;
        if (this.g != null) {
            return;
        }
        this.g = interfaceC1456300ntJ;
        if (interfaceC1456300ntJ != null) {
            PublishSubject publishSubjectLJFF = interfaceC1456300ntJ.LJFF();
            if (publishSubjectLJFF != null && (observableObserveOn2 = publishSubjectLJFF.observeOn(AndroidSchedulers.mainThread())) != 0 && (disposableSubscribe2 = observableObserveOn2.subscribe(new AConsumerS117S0100000_30(this, 36), RxUtil.LIZIZ)) != null) {
                this.a.add(disposableSubscribe2);
            }
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) roomContextLIZLLL.o9.LIZ(roomContextLIZLLL, RoomContext.S9[38])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null && (observableObserveOn = observableOnValueChanged.observeOn(AndroidSchedulers.mainThread())) != null) {
                final AFLambdaS354S0000000_2 aFLambdaS354S0000000_2 = AFLambdaS354S0000000_2.get$arr$(1);
                Observable observableFilter = observableObserveOn.filter(new Predicate(aFLambdaS354S0000000_2) { // from class: X.0nvG
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS354S0000000_2, "function");
                        this.a = aFLambdaS354S0000000_2;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                });
                if (observableFilter != null && (disposableSubscribe = observableFilter.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 38), 37))) != null) {
                    this.a.add(disposableSubscribe);
                }
            }
        }
    }

    public ScreenMessageObserver(C1457080nuZ dataContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.b = dataCenter;
        this.c = dataContext;
        this.d = C1457470nvC.LIZ.getValue().LJFF();
        this.e = new SettingKey<Integer>() { // from class: X.04TZ
        }.getValue();
        this.h = new StringBuilder("、");
        this.i = new StringBuilder("等");
        this.j = new StringBuilder("  申请加入组队");
        this.l = new StringBuilder();
        this.f5579m = new StringBuilder();
        this.n = new StringBuilder();
        this.o = new StringBuilder();
        this.p = new StringBuilder();
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(Integer.valueOf(MessageType.GIFT.getIntType()));
        arrayList.add(Integer.valueOf(MessageType.DOODLE_GIFT.getIntType()));
        arrayList.add(Integer.valueOf(MessageType.CHAT.getIntType()));
        arrayList.add(Integer.valueOf(MessageType.MEMBER.getIntType()));
        arrayList.add(Integer.valueOf(MessageType.SCREEN.getIntType()));
        if (FloatWindowSetting.LJFF()) {
            arrayList.add(Integer.valueOf(MessageType.LIKE_MESSAGE.getIntType()));
            arrayList.add(Integer.valueOf(MessageType.SOCIAL.getIntType()));
        }
        if (PublicScreenABHelper.LJ()) {
            arrayList.add(Integer.valueOf(MessageType.ROOM.getIntType()));
        }
        this.q = arrayList;
        ArrayList<String> arrayList2 = new ArrayList<>();
        arrayList2.add("GiftGroupMessage");
        this.r = arrayList2;
    }
}
