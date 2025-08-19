package com.bytedance.android.live.revlink.impl.plantform;

import X.C1627510sLS;
import X.C20872616fJ;
import X.C20887916hm;
import X.C20937016ph;
import X.C21223317um;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641590siA;
import X.InterfaceC20901816k1;
import X.InterfaceC20920216mz;
import Y.AObjectS180S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.IMultiChannelData;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelDataBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RevLinkMultiChannelDataContext extends C1627510sLS implements Observer<IMultiChannelData> {
    public static final /* synthetic */ int j = 0;
    public final InterfaceC20901816k1 b;
    public final InterfaceC1641590siA c;
    public final MutableLiveData<IMultiChannelInfo> d;
    public final MutableLiveData e;
    public final InterfaceC20920216mz f;
    public C20937016ph g;
    public final AObjectS180S0100000_43 h;
    public final CompositeDisposable i;

    /* renamed from: com.bytedance.android.live.revlink.impl.plantform.RevLinkMultiChannelDataContext$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, RevLinkMultiChannelDataContext.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            this.receiver.getClass();
            if (p0 instanceof ILinkerMessageBridge) {
                C20872616fJ.LIZJ((ILinkerMessageBridge) ((FlexModel) p0).castTo(ILinkerMessage.class));
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        IMultiChannelInfo iMultiChannelInfo;
        IMultiChannelInfoBridge multiChannel;
        IMultiChannelDataBridge iMultiChannelDataBridge = (IMultiChannelDataBridge) obj;
        if (iMultiChannelDataBridge != null && (multiChannel = iMultiChannelDataBridge.getMultiChannel()) != null) {
            iMultiChannelInfo = (IMultiChannelInfo) multiChannel.castToOrNull(IMultiChannelInfo.class);
        } else {
            iMultiChannelInfo = null;
        }
        al1(iMultiChannelInfo, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livesdk.link.model.IMultiChannelInfo al1(com.bytedance.android.livesdk.link.model.IMultiChannelInfo r7, boolean r8) {
        /*
            r6 = this;
            androidx.lifecycle.MutableLiveData<com.bytedance.android.livesdk.link.model.IMultiChannelInfo> r0 = r6.d
            java.lang.Object r2 = r0.getValue()
            com.bytedance.android.livesdk.link.model.IMultiChannelInfo r2 = (com.bytedance.android.livesdk.link.model.IMultiChannelInfo) r2
            if (r7 == 0) goto L4c
            if (r2 == 0) goto L73
            r3 = 0
            if (r8 == 0) goto L4d
            X.0s2C r5 = X.C1615570s2C.LIZ
            r5.getClass()
            kotlin.properties.ReadOnlyProperty r4 = X.C1615570s2C.LIZLLL
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C1615570s2C.LIZIZ
            r0 = 1
            r0 = r1[r0]
            java.lang.Object r0 = r4.getValue(r5, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4d
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r2.setChannelMap(r0)
        L2f:
            java.util.Map r0 = r2.getChannelMap()
            if (r0 == 0) goto L49
            java.util.Map r1 = kotlin.collections.MapsKt.toMutableMap(r0)
            if (r1 == 0) goto L49
            java.util.Map r0 = r7.getChannelMap()
            if (r0 != 0) goto L45
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
        L45:
            r1.putAll(r0)
            r3 = r1
        L49:
            r2.setChannelMap(r3)
        L4c:
            return r2
        L4d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "incremental update current="
            r1.append(r0)
            java.lang.String r0 = X.C263050ACm.LIZ(r2)
            r1.append(r0)
            java.lang.String r0 = " new="
            r1.append(r0)
            java.lang.String r0 = X.C263050ACm.LIZ(r7)
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ttlive_revlink_MultiChannelData"
            X.C21223317um.LJ(r0, r1, r3)
            goto L2f
        L73:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.plantform.RevLinkMultiChannelDataContext.al1(com.bytedance.android.livesdk.link.model.IMultiChannelInfo, boolean):com.bytedance.android.livesdk.link.model.IMultiChannelInfo");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RevLinkMultiChannelDataContext(X.InterfaceC20901816k1 r6, X.InterfaceC1641590siA r7) {
        /*
            r5 = this;
            r5.<init>()
            r5.b = r6
            r5.c = r7
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r5.d = r0
            r5.e = r0
            if (r6 == 0) goto L84
            X.16mz r3 = r6.LJZ()
        L16:
            r5.f = r3
            X.16pF r2 = new X.16pF
            r2.<init>()
            Y.AObjectS180S0100000_43 r1 = new Y.AObjectS180S0100000_43
            r0 = 15
            r1.<init>(r5, r0)
            r5.h = r1
            io.reactivex.disposables.CompositeDisposable r4 = new io.reactivex.disposables.CompositeDisposable
            r4.<init>()
            r5.i = r4
            boolean r0 = X.C20864816e3.LIZ()
            if (r0 != 0) goto L81
            if (r3 == 0) goto L49
            int r0 = X.C20891516iM.LIZ()
            r3.gx0(r0, r2)
        L3c:
            r0 = 7
            r3.gx0(r0, r2)
            androidx.lifecycle.MutableLiveData r0 = r3.Cg()
            if (r0 == 0) goto L49
            r0.observeForever(r1)
        L49:
            if (r7 == 0) goto L6e
            X.09hO r0 = X.C2482709hO.LJFF
            X.0AHR r2 = X.C2482809hP.LIZ(r0)
            r1 = 0
            r0 = 0
            io.reactivex.Observable r3 = r7.i91(r2, r1, r0)
            if (r3 == 0) goto L6e
            com.bytedance.android.live.revlink.impl.plantform.RevLinkMultiChannelDataContext$1 r2 = new com.bytedance.android.live.revlink.impl.plantform.RevLinkMultiChannelDataContext$1
            r2.<init>(r5)
            Y.AConsumerS130S0100000_43 r1 = new Y.AConsumerS130S0100000_43
            r0 = 1006(0x3ee, float:1.41E-42)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
            if (r0 == 0) goto L6e
            com.bytedance.revenue.platform.api.core.rx.DisposableKt.bind(r0, r4)
        L6e:
            io.reactivex.Completable r2 = r5.Yk1()
            Y.AActionS602S0100000_43 r1 = new Y.AActionS602S0100000_43
            r0 = 60
            r1.<init>(r5, r0)
            io.reactivex.disposables.Disposable r0 = r2.subscribe(r1)
            com.bytedance.revenue.platform.api.core.rx.DisposableKt.bind(r0, r4)
            return
        L81:
            if (r3 == 0) goto L49
            goto L3c
        L84:
            r3 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.plantform.RevLinkMultiChannelDataContext.<init>(X.16k1, X.0siA):void");
    }

    public final void Zk1(long j2, boolean z) {
        Map map;
        Set setKeySet;
        Set<Long> setKeySet2;
        Map<Long, String> channelMap;
        Map<Long, String> mapEmptyMap;
        Map<Long, String> channelMap2;
        C20887916hm c20887916hm = C20887916hm.LIZ;
        c20887916hm.getClass();
        if (!((Boolean) C20887916hm.LJIIIZ.getValue(c20887916hm, C20887916hm.LIZIZ[7])).booleanValue()) {
            return;
        }
        IMultiChannelInfo value = this.d.getValue();
        if (value != null && (channelMap2 = value.getChannelMap()) != null) {
            map = MapsKt__MapsKt.toMap(channelMap2);
        } else {
            map = null;
        }
        IMultiChannelInfo value2 = this.d.getValue();
        if (value2 != null) {
            Map<Long, String> channelMap3 = value2.getChannelMap();
            if (channelMap3 != null && (mapEmptyMap = MapsKt__MapsKt.toMutableMap(channelMap3)) != null) {
                mapEmptyMap.remove(Long.valueOf(j2));
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            value2.setChannelMap(mapEmptyMap);
        }
        if (z && value2 != null) {
            value2.setChannelMap(new LinkedHashMap());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStopForward ");
        sb.append(j2);
        sb.append(" rtcForwardEmpty=");
        sb.append(z);
        sb.append(", ");
        if (map != null) {
            setKeySet = map.keySet();
        } else {
            setKeySet = null;
        }
        sb.append(setKeySet);
        sb.append(" -> ");
        if (value2 != null && (channelMap = value2.getChannelMap()) != null) {
            setKeySet2 = channelMap.keySet();
        } else {
            setKeySet2 = null;
        }
        sb.append(setKeySet2);
        C21223317um.LJ("ttlive_revlink_MultiChannelData", StringBuilderCache.release(sb), null);
    }
}
