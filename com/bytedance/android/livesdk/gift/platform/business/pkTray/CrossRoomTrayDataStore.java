package com.bytedance.android.livesdk.gift.platform.business.pkTray;

import X.C07VH;
import X.C1479660oUz;
import X.C1621630sBy;
import X.C1641050shI;
import X.C1642480sjb;
import X.C1642500sjd;
import X.C1642680sjv;
import X.C21117317dg;
import X.C2481609hD;
import X.InterfaceC1459600nyd;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import X.InterfaceC1642510sje;
import X.InterfaceC21118217dp;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.message.model.ILightGiftMessage;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS157S1100000_32;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class CrossRoomTrayDataStore extends BaseMVIDataStore<CrossRoomTrayDataStore> implements C07VH, InterfaceC1642510sje, Observer<KVData> {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final C1642480sjb e;
    public final C1642680sjv f;
    public final DataCenter g;
    public final InterfaceC1642330sjM h;
    public final InterfaceC1641580si9 i;
    public final ILinkService j;
    public final ReadOnlyProperty k;
    public final ReadOnlyProperty l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, InterfaceC1459600nyd> f6526m;
    public final Map<String, TrayStatus> n;
    public final CompositeDisposable o;

    public final InterfaceC21118217dp<CrossRoomTrayDataStore, Map<String, C1642500sjd>> LJIIJ() {
        return (InterfaceC21118217dp) this.k.getValue(this, p[0]);
    }

    public final InterfaceC21118217dp<CrossRoomTrayDataStore, Map<String, Integer>> LJIIJJI() {
        return (InterfaceC21118217dp) this.l.getValue(this, p[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CrossRoomTrayDataStore.class, "newConsumeMessage", "getNewConsumeMessage()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CrossRoomTrayDataStore.class, "trayPosition", "getTrayPosition()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1641580si9 interfaceC1641580si9 = this.i;
        C2481609hD.LIZIZ.getClass();
        RxUtilKt.LIZIZ(interfaceC1641580si9.i91(C2481609hD.LJJIL, false, null).subscribe(new AConsumerS119S0100000_32((Function1) new AnonymousClass1(this), 214)), this.o);
        this.g.observeForever("cmd_what_audience_join_guest_link", this);
    }

    public final int LJIIIZ() {
        int i;
        C1479660oUz c1479660oUzBc = this.j.getPkService().Bc();
        float fLJJIIZ = 1.0f;
        if (C1621630sBy.LJJIIZ() > 1.0f) {
            fLJJIIZ = C1621630sBy.LJJIIZ();
        }
        int iLIZIZ = C1641050shI.LIZIZ(4);
        if (!this.h.isAnchor()) {
            i = (int) (28 * fLJJIIZ);
        } else {
            i = 0;
        }
        int i2 = iLIZIZ + i;
        return (((c1479660oUzBc.LIZ + c1479660oUzBc.LIZJ) - i2) - C1641050shI.LIZIZ(7)) - C1641050shI.LIZIZ(32);
    }

    @Override // X.C07VH
    public final void onStop() {
        C1642680sjv c1642680sjv = this.f;
        ((ArrayList) c1642680sjv.b).clear();
        ((ArrayList) c1642680sjv.c).clear();
        c1642680sjv.a.clear();
        Iterator it = ((LinkedHashMap) this.f6526m).values().iterator();
        while (it.hasNext()) {
            ((InterfaceC1459600nyd) it.next()).unbind();
        }
        ((LinkedHashMap) this.f6526m).clear();
        ((LinkedHashMap) this.e.a).clear();
        this.o.clear();
        this.g.removeObserver("cmd_what_audience_join_guest_link", this);
    }

    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.pkTray.CrossRoomTrayDataStore$onStart$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<ILightGiftMessage, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, CrossRoomTrayDataStore.class, "onReceiverTrayMessage", "onReceiverTrayMessage(Lcom/bytedance/android/livesdk/message/model/ILightGiftMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ILightGiftMessage iLightGiftMessage) {
            invoke2(iLightGiftMessage);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Removed duplicated region for block: B:69:0x01c9  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x020e  */
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void invoke2(com.bytedance.android.livesdk.message.model.ILightGiftMessage r23) {
            /*
                Method dump skipped, instructions count: 539
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.pkTray.CrossRoomTrayDataStore.AnonymousClass1.invoke2(com.bytedance.android.livesdk.message.model.ILightGiftMessage):void");
        }
    }

    public final void LJIIIIZZ(String key) {
        Object objPoll;
        if (((LinkedHashMap) this.n).get(key) == TrayStatus.Busy) {
            return;
        }
        C1642480sjb c1642480sjb = this.e;
        ALambdaS157S1100000_32 aLambdaS157S1100000_32 = new ALambdaS157S1100000_32(this, key, 4);
        c1642480sjb.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        PriorityQueue priorityQueue = (PriorityQueue) ((LinkedHashMap) c1642480sjb.a).get(key);
        if (priorityQueue != null && (objPoll = priorityQueue.poll()) != null) {
            aLambdaS157S1100000_32.invoke(objPoll);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        boolean zBooleanValue;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 1080946897 && key.equals("cmd_what_audience_join_guest_link")) {
            Boolean bool = (Boolean) kVData.getData(Boolean.FALSE);
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            LIZLLL(null, new CrossRoomTrayDataStore$adjustTrayPosition$1(this, zBooleanValue));
        }
    }

    public CrossRoomTrayDataStore(C1642480sjb messageQueue, C1642680sjv trayFacade, DataCenter dataCenter, InterfaceC1642330sjM roomDataService, InterfaceC1641580si9 roomMessageService, ILinkService revlinkService) {
        Intrinsics.checkNotNullParameter(messageQueue, "messageQueue");
        Intrinsics.checkNotNullParameter(trayFacade, "trayFacade");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(roomMessageService, "roomMessageService");
        Intrinsics.checkNotNullParameter(revlinkService, "revlinkService");
        this.e = messageQueue;
        this.f = trayFacade;
        this.g = dataCenter;
        this.h = roomDataService;
        this.i = roomMessageService;
        this.j = revlinkService;
        C21117317dg c21117317dgLIZ = LJFF(MapsKt__MapsKt.emptyMap()).LIZ();
        KProperty<Object>[] kPropertyArr = p;
        this.k = c21117317dgLIZ.LIZ(kPropertyArr[0]);
        this.l = LJFF(MapsKt__MapsKt.emptyMap()).LIZ().LIZ(kPropertyArr[1]);
        this.f6526m = new LinkedHashMap();
        this.n = new LinkedHashMap();
        this.o = new CompositeDisposable();
    }
}
