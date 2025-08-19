package com.bytedance.android.live.liveinteract.plantform.datamerge.handler.revenue;

import X.C0BZ6;
import X.C0CBI;
import X.C0CHR;
import X.C0CI6;
import X.C294930BaS;
import X.C297730Bey;
import X.C306470Bt4;
import X.C306480Bt5;
import X.C307040Btz;
import X.C307260BuL;
import X.C307270BuM;
import X.C307660Buz;
import X.C310000Byl;
import X.C315210CHc;
import X.InterfaceC294910BaQ;
import X.InterfaceC303700Bob;
import X.InterfaceC307300BuP;
import X.InterfaceC309610By8;
import X.InterfaceC315330CHo;
import Y.AObjectS146S0100000_6;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PaidLinkMicPlayModeHandler extends C0CHR implements Observer<KVData> {
    public final LifecycleOwner b;
    public final InterfaceC315330CHo c;
    public final ILinkUserInfoCenter<ILinkPlayerInfoBridge> d;
    public final DataCenter e;
    public boolean f;
    public final List<ILinkPlayerInfoBridge> g;
    public final Map<String, Long> h;
    public final AObjectS146S0100000_6 i;
    public final List<ILinkPlayerInfoBridge> j;
    public final C307260BuL k;
    public final C307270BuM l;

    @Override // X.C0CHV
    public final void detach() {
        DataCenter dataCenter;
        NextLiveData<C294930BaS> nextLiveDataTO0;
        C297730Bey.h.getClass();
        InterfaceC294910BaQ interfaceC294910BaQLIZIZ = C0BZ6.LIZIZ();
        if (interfaceC294910BaQLIZIZ != null && (nextLiveDataTO0 = interfaceC294910BaQLIZIZ.tO0()) != null) {
            nextLiveDataTO0.removeObserver(this.i);
        }
        if (C307660Buz.LIZLLL()) {
            this.d.B(this.k);
        }
        InterfaceC307300BuP interfaceC307300BuPLIZ = C307040Btz.LIZ();
        if (interfaceC307300BuPLIZ != null) {
            interfaceC307300BuPLIZ.LIZIZ(this.l);
        }
        if (KtvSettingHelper.LJIILIIL().booleanValue() && (dataCenter = this.e) != null) {
            dataCenter.removeObserver(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    @Override // X.C0CHV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r5 = this;
            X.0BZ6 r0 = X.C297730Bey.h
            r0.getClass()
            X.0BaQ r0 = X.C0BZ6.LIZIZ()
            r4 = 0
            if (r0 == 0) goto L1d
            com.bytedance.ies.sdk.widgets.NextLiveData r2 = r0.tO0()
            if (r2 == 0) goto L1d
            androidx.lifecycle.LifecycleOwner r1 = r5.b
            Y.AObjectS146S0100000_6 r0 = r5.i
            r2.observe(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L26
        L1d:
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r5.e
            if (r1 == 0) goto L26
            java.lang.String r0 = "cmd_paid_linkmic_widget_ready"
            r1.observe(r0, r5)
        L26:
            boolean r0 = X.C307660Buz.LIZLLL()
            if (r0 == 0) goto L4e
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter<com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge> r1 = r5.d
            X.0BuL r0 = r5.k
            r1.K(r0)
            com.bytedance.android.livesdk.rxbus.RxBus r1 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
            java.lang.Class<X.0BuN> r0 = X.C307280BuN.class
            io.reactivex.Observable r3 = r1.LIZIZ(r0)
            kotlin.jvm.internal.ALambdaS890S0100000_6 r2 = new kotlin.jvm.internal.ALambdaS890S0100000_6
            r0 = 286(0x11e, float:4.01E-43)
            r2.<init>(r5, r0)
            Y.AConsumerS94S0100000_6 r1 = new Y.AConsumerS94S0100000_6
            r0 = 128(0x80, float:1.794E-43)
            r1.<init>(r2, r0)
            r3.subscribe(r1)
        L4e:
            X.0BuP r1 = X.C307040Btz.LIZ()
            if (r1 == 0) goto L59
            X.0BuM r0 = r5.l
            r1.LIZ(r0)
        L59:
            X.0C62 r0 = X.C309360Bxj.LJFF()
            X.06ep r0 = r0.LLIIZ()
            if (r0 == 0) goto L88
            java.lang.Object r0 = r0.getValue()
            X.0CCE r0 = (X.C0CCE) r0
            if (r0 == 0) goto L88
            io.reactivex.subjects.BehaviorSubject r3 = r0.jj()
            if (r3 == 0) goto L88
            kotlin.jvm.internal.ALambdaS890S0100000_6 r2 = new kotlin.jvm.internal.ALambdaS890S0100000_6
            r0 = 287(0x11f, float:4.02E-43)
            r2.<init>(r5, r0)
            Y.AConsumerS94S0100000_6 r1 = new Y.AConsumerS94S0100000_6
            r0 = 128(0x80, float:1.794E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
            if (r0 == 0) goto L88
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r0, r4)
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.datamerge.handler.revenue.PaidLinkMicPlayModeHandler.LIZIZ():void");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        NextLiveData<C294930BaS> nextLiveDataTO0;
        KVData kVData = (KVData) obj;
        if (kVData != null && kVData.getData() != null) {
            String key = kVData.getKey();
            if (key.hashCode() == -403549272 && key.equals("cmd_paid_linkmic_widget_ready")) {
                C297730Bey.h.getClass();
                InterfaceC294910BaQ interfaceC294910BaQLIZIZ = C0BZ6.LIZIZ();
                if (interfaceC294910BaQLIZIZ != null && (nextLiveDataTO0 = interfaceC294910BaQLIZIZ.tO0()) != null) {
                    nextLiveDataTO0.observe(this.b, this.i);
                }
            }
        }
    }

    @Override // X.C0CHR, X.C0CHV
    public final C315210CHc LIZJ(List<C0CI6> oldMergeDataList) {
        String idString;
        long jLongValue;
        String idString2;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10));
        C0CI6 c0ci6 = null;
        for (C0CI6 c0ci62 : oldMergeDataList) {
            HashMap map = new HashMap(c0ci62.LIZLLL);
            map.put("EXT_KEY_UPDATE_PAID_TIME_REMAIN", Boolean.TRUE);
            Map<String, Long> map2 = this.h;
            IBaseUser user = c0ci62.LIZ.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            Long l = (Long) ((LinkedHashMap) map2).get(idString);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            map.put("EXT_KEY_UPDATE_PAID_TIME_REMAIN_VALUE", Long.valueOf(jLongValue));
            C0CI6 c0ci6LIZ = C0CI6.LIZ(c0ci62, null, null, null, map, 7);
            IBaseUser user2 = c0ci6LIZ.LIZ.getUser();
            if (user2 != null) {
                idString2 = user2.getIdString();
            } else {
                idString2 = null;
            }
            if (Intrinsics.areEqual(idString2, C307660Buz.LIZJ()) && c0ci6LIZ != c0ci62) {
                c0ci6 = c0ci6LIZ;
            }
            arrayList.add(c0ci6LIZ);
        }
        return new C315210CHc(true, arrayList, c0ci6);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0BuL] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0BuM] */
    public PaidLinkMicPlayModeHandler(LifecycleOwner lifeCycleOwner, C0CBI c0cbi, ILinkUserInfoCenter linkUserCenter, DataCenter dataCenter) {
        boolean zCf;
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(linkUserCenter, "linkUserCenter");
        this.b = lifeCycleOwner;
        this.c = c0cbi;
        this.d = linkUserCenter;
        this.e = dataCenter;
        C306480Bt5.h.getClass();
        InterfaceC303700Bob interfaceC303700BobLIZLLL = C306470Bt4.LIZLLL();
        if (interfaceC303700BobLIZLLL != null) {
            zCf = interfaceC303700BobLIZLLL.Cf();
        } else {
            zCf = false;
        }
        this.f = zCf;
        this.g = new ArrayList();
        this.h = new LinkedHashMap();
        this.i = new AObjectS146S0100000_6(this, 29);
        this.j = new ArrayList();
        this.k = new C310000Byl() { // from class: X.0BuL
            @Override // X.C310000Byl, X.C0CAI
            public final void LJIILJJIL(List<ILinkPlayerInfoBridge> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                LJIIJ(list);
            }

            /* JADX WARN: Code restructure failed: missing block: B:32:0x00c4, code lost:
            
                r6.add(r7);
             */
            @Override // X.C310000Byl, X.C0CAI
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIIJ(java.util.List<com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge> r13) {
                /*
                    Method dump skipped, instructions count: 471
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C307260BuL.LJIIJ(java.util.List):void");
            }
        };
        this.l = new InterfaceC309610By8() { // from class: X.0BuM
            @Override // X.InterfaceC309610By8
            public final void LJJLI(long j) {
            }

            @Override // X.InterfaceC309610By8
            public final void LLZZZIL(Map<String, Long> guestTimeRemaining) {
                Intrinsics.checkNotNullParameter(guestTimeRemaining, "guestTimeRemaining");
                C307660Buz.LIZ("PaidLinkMicPlayModeHandler", "onGuestRemainingTimeChanged", true);
                ((LinkedHashMap) this.a.h).clear();
                this.a.h.putAll(guestTimeRemaining);
                this.a.LJ();
            }
        };
    }
}
