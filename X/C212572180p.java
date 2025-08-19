package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS465S0200000_43;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.kmp.livesdk.gift.platform.effect.GiftEffectQueue;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.180p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212572180p implements C07VH {
    public final InterfaceC1641570si8 a;
    public final InterfaceC212582180z b;
    public final InterfaceC212580180x c;
    public final InterfaceC1639520sep d;
    public final GiftEffectQueue e;
    public final GiftEffectQueue f;
    public Disposable g;
    public final CompositeDisposable h;
    public Pair<String, String> i;
    public C1639480sel j;
    public final C212576180t k;
    public final C212574180r l;

    @Override // X.C07VH
    public final void onStart() {
        C21223317um.LIZ("GiftEffectMessageService", "onStart");
        C1639510seo c1639510seoRa1 = this.d.ra1();
        if (c1639510seoRa1 != null) {
            DisposableKt.bind(((InterfaceC1616790s4A) c1639510seoRa1.b.LIZ(c1639510seoRa1, C1639510seo.e[0])).onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(c1639510seoRa1, this, 97), 891)), this.h);
        }
    }

    public final void LIZJ() {
        C21223317um.LIZ("whd-effect-messageService", "tryConsumeEffectMsg");
        if (this.b.isIdle() && this.c.isIdle()) {
            C21223317um.LIZ("whd-effect-messageService", "both playService is idle");
            C1639480sel c1639480selLIZIZ = this.f.LIZIZ();
            if (c1639480selLIZIZ == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("consume giftId = ");
            sb.append(c1639480selLIZIZ.b);
            C21223317um.LIZ("whd-effect-messageService", StringBuilderCache.release(sb));
            IAssetsModel iAssetsModelWa = this.a.Wa(c1639480selLIZIZ.c);
            if (iAssetsModelWa == null) {
                return;
            }
            C1642800sk7 c1642800sk7 = C1642800sk7.LIZ;
            C1642800sk7.LJJIJLIJ(c1639480selLIZIZ, new JSONObject());
            c1639480selLIZIZ.getClass();
            Disposable disposable = this.g;
            if (disposable != null) {
                disposable.dispose();
            }
            LIZJ();
            this.j = null;
            c1642800sk7.onPlayEffectGiftEvent(c1639480selLIZIZ, iAssetsModelWa, 0);
            return;
        }
        if (!this.c.isIdle()) {
            C21223317um.LIZ("whd-effect-messageService", "lynx is not idle");
            LIZ();
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        this.h.clear();
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        GiftEffectQueue giftEffectQueue = this.e;
        C212575180s<C1639480sel> c212575180s = giftEffectQueue.LIZ;
        c212575180s.b = null;
        c212575180s.c = 0;
        C212575180s<C1639480sel> c212575180s2 = giftEffectQueue.LIZIZ;
        c212575180s2.b = null;
        c212575180s2.c = 0;
        C212575180s<C1639480sel> c212575180s3 = giftEffectQueue.LIZJ;
        c212575180s3.b = null;
        c212575180s3.c = 0;
        C212575180s<C1639480sel> c212575180s4 = giftEffectQueue.LIZLLL;
        c212575180s4.b = null;
        c212575180s4.c = 0;
        GiftEffectQueue giftEffectQueue2 = this.f;
        C212575180s<C1639480sel> c212575180s5 = giftEffectQueue2.LIZ;
        c212575180s5.b = null;
        c212575180s5.c = 0;
        C212575180s<C1639480sel> c212575180s6 = giftEffectQueue2.LIZIZ;
        c212575180s6.b = null;
        c212575180s6.c = 0;
        C212575180s<C1639480sel> c212575180s7 = giftEffectQueue2.LIZJ;
        c212575180s7.b = null;
        c212575180s7.c = 0;
        C212575180s<C1639480sel> c212575180s8 = giftEffectQueue2.LIZLLL;
        c212575180s8.b = null;
        c212575180s8.c = 0;
    }

    public final void LIZ() {
        InterfaceC1162704Zy<C969720bEV> interfaceC1162704ZyZk1;
        C969720bEV value;
        int i;
        int iIntValue;
        int iIntValue2;
        C212573180q c212573180q;
        C212573180q c212573180q2;
        C21223317um.LIZ("whd-effect-messageService", "consumeSendTogetherMessage");
        C1639510seo c1639510seoRa1 = this.d.ra1();
        if (c1639510seoRa1 != null && (interfaceC1162704ZyZk1 = c1639510seoRa1.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
            int i2 = 1;
            if (!Intrinsics.areEqual(value, C969720bEV.LIZLLL)) {
                GiftEffectQueue workingQueue = this.f;
                AObjectS465S0200000_43 aObjectS465S0200000_43 = new AObjectS465S0200000_43(this, value, 6);
                Intrinsics.checkNotNullParameter(workingQueue, "workingQueue");
                List<C346901Ge> list = value.LIZIZ;
                if (list != null) {
                    new LinkedHashMap();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    Iterator<T> it = list.iterator();
                    if (!it.hasNext()) {
                        workingQueue.getClass();
                        C212577180u c212577180u = new C212577180u(workingQueue);
                        ArrayList arrayList = new ArrayList();
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        ArrayList arrayList2 = new ArrayList();
                        new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        JSONArray jSONArray2 = new JSONArray();
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            if (c212577180u.LIZ == null || !(!r0.hasNext())) {
                                break;
                            }
                            int i3 = c212577180u.LIZIZ + 1;
                            c212577180u.LIZIZ = i3;
                            if (i3 != 0) {
                                if (i3 != i2) {
                                    if (i3 != 2) {
                                        if (i3 != 3) {
                                            c212573180q2 = null;
                                        } else {
                                            C212575180s<C1639480sel> c212575180s = c212577180u.LIZJ.LIZLLL;
                                            c212575180s.getClass();
                                            c212573180q2 = new C212573180q(c212575180s);
                                        }
                                    } else {
                                        C212575180s<C1639480sel> c212575180s2 = c212577180u.LIZJ.LIZIZ;
                                        c212575180s2.getClass();
                                        c212573180q2 = new C212573180q(c212575180s2);
                                    }
                                } else {
                                    C212575180s<C1639480sel> c212575180s3 = c212577180u.LIZJ.LIZJ;
                                    c212575180s3.getClass();
                                    c212573180q2 = new C212573180q(c212575180s3);
                                }
                            } else {
                                C212575180s<C1639480sel> c212575180s4 = c212577180u.LIZJ.LIZ;
                                c212575180s4.getClass();
                                c212573180q2 = new C212573180q(c212575180s4);
                            }
                            c212577180u.LIZ = c212573180q2;
                            i2 = 1;
                        }
                        C212573180q c212573180q3 = c212577180u.LIZ;
                        if (c212573180q3 != null && c212573180q3.hasNext() && (c212573180q = c212577180u.LIZ) != null) {
                            c212573180q.next();
                        }
                        int i4 = 0;
                        for (int size = list.size() - 1; -1 < size; size--) {
                            C346901Ge c346901Ge = list.get(size);
                            c346901Ge.getClass();
                            String string = CollectionsKt___CollectionsKt.toList((Iterable) null).toString();
                            Integer num = (Integer) linkedHashMap.get(string);
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = c346901Ge.LIZ;
                            }
                            c346901Ge.LIZ = iIntValue;
                            Integer num2 = (Integer) linkedHashMap.get(string);
                            if (num2 != null) {
                                iIntValue2 = num2.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            i4 += iIntValue2;
                            List list2 = (List) linkedHashMap2.get(string);
                            if (list2 != null) {
                                for (Object obj : list2) {
                                    if (i4 > 0) {
                                        obj.getClass();
                                    }
                                }
                            }
                        }
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            JSONObject jSONObject2 = new JSONObject();
                            next.getClass();
                            jSONObject2.put("sender_user_id", "");
                            jSONObject2.put("sender_avatar", "");
                            jSONObject2.put("sender_name", "");
                            jSONArray2.put(jSONObject2);
                        }
                        loop4: while (true) {
                            int i5 = 0;
                            for (C346901Ge c346901Ge2 : list) {
                                i = c346901Ge2.LIZ;
                                if (i >= i5) {
                                    break;
                                } else if (i < i5) {
                                    i5 -= i;
                                    c346901Ge2.LIZ = 0;
                                }
                            }
                            c346901Ge2.LIZ = i - i5;
                        }
                        if (arrayList.size() > 0) {
                            Intrinsics.checkNotNullExpressionValue(sb.toString(), "toString(...)");
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("eventName", "push_together_message_list");
                            jSONObject3.put("assetIds", arrayList);
                            jSONObject3.put("waitCount", 0);
                            jSONObject3.put("gift_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            jSONObject3.put("send_info", jSONArray.toString());
                            jSONObject3.put("waiting_assets", jSONArray2.toString());
                            jSONObject3.put("diyItemInfoList", arrayList2);
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                            aObjectS465S0200000_43.invoke(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, new Pair(sb.toString(), String.valueOf(((Number) arrayList.get(0)).longValue())));
                            return;
                        }
                        return;
                    }
                    it.next().getClass();
                    CollectionsKt___CollectionsKt.toList((Iterable) null).toString();
                    throw null;
                }
            }
        }
    }

    public final void LIZIZ(InterfaceC212579180w interfaceC212579180w) {
        C21223317um.LIZ("whd-effect-messageService", "startTimeout");
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        Observable<Long> observableTimer = Observable.timer(30000, TimeUnit.MILLISECONDS, schedulerComputation);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        this.g = observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, interfaceC212579180w, 98), 892));
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.180t] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.180r] */
    public C212572180p(InterfaceC1641570si8 assetService, InterfaceC212582180z mp4EffectPlayService, InterfaceC212580180x lynxEffectPlayService, InterfaceC1639520sep kmpInRoomService) {
        Intrinsics.checkNotNullParameter(assetService, "assetService");
        Intrinsics.checkNotNullParameter(mp4EffectPlayService, "mp4EffectPlayService");
        Intrinsics.checkNotNullParameter(lynxEffectPlayService, "lynxEffectPlayService");
        Intrinsics.checkNotNullParameter(kmpInRoomService, "kmpInRoomService");
        this.a = assetService;
        this.b = mp4EffectPlayService;
        this.c = lynxEffectPlayService;
        this.d = kmpInRoomService;
        this.e = new GiftEffectQueue();
        this.f = new GiftEffectQueue();
        this.h = new CompositeDisposable();
        this.k = new InterfaceC1641490si0() { // from class: X.180t
            @Override // X.InterfaceC1641490si0
            public final void onCancel() throws JSONException {
                C1642800sk7.LJJI(0L, "onStop", true);
                this.LIZ.LIZJ();
            }

            @Override // X.InterfaceC1641490si0
            public final void onEnd() throws JSONException {
                C1642800sk7.LJJI(0L, "effect_play_end", true);
                this.LIZ.LIZJ();
            }

            @Override // X.InterfaceC1641490si0
            public final void onStart() throws JSONException {
                Disposable disposable = this.LIZ.g;
                if (disposable != null) {
                    disposable.dispose();
                }
                C1642800sk7.LJJI(0L, "onStart", false);
            }
        };
        this.l = new InterfaceC1641490si0() { // from class: X.180r
            @Override // X.InterfaceC1641490si0
            public final void onCancel() {
                InterfaceC1162704Zy<C969720bEV> interfaceC1162704ZyZk1;
                C1639510seo c1639510seoRa1 = this.LIZ.d.ra1();
                if (c1639510seoRa1 != null && (interfaceC1162704ZyZk1 = c1639510seoRa1.Zk1()) != null) {
                    interfaceC1162704ZyZk1.setValue(C969720bEV.LIZLLL);
                }
                this.LIZ.LIZJ();
            }

            @Override // X.InterfaceC1641490si0
            public final void onStart() throws JSONException {
                Disposable disposable = this.LIZ.g;
                if (disposable != null) {
                    disposable.dispose();
                }
                C1642800sk7.LJJI(0L, "onPlayAction onStart", false);
            }

            @Override // X.InterfaceC1641490si0
            public final void onEnd() throws JSONException {
                InterfaceC1162704Zy<C969720bEV> interfaceC1162704ZyZk1;
                C1639510seo c1639510seoRa1 = this.LIZ.d.ra1();
                if (c1639510seoRa1 != null && (interfaceC1162704ZyZk1 = c1639510seoRa1.Zk1()) != null) {
                    interfaceC1162704ZyZk1.setValue(C969720bEV.LIZLLL);
                }
                C1642800sk7.LJJI(0L, "effect_play_end", true);
                this.LIZ.LIZJ();
            }
        };
    }
}
