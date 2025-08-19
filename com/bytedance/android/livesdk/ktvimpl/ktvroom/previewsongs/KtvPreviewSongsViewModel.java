package com.bytedance.android.livesdk.ktvimpl.ktvroom.previewsongs;

import X.AbstractC650230PVq;
import X.C0C07;
import X.C0PRG;
import X.C0PV8;
import X.C0PV9;
import X.C0PVZ;
import X.C0PWC;
import X.C0PXP;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C1627510sLS;
import X.C1631590sS2;
import X.C269190Aa2;
import X.C269920AbD;
import X.C309360Bxj;
import X.C648950PQs;
import X.C650040PUx;
import X.C650160PVj;
import X.C650240PVr;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC649360PSh;
import X.InterfaceC649980PUr;
import Y.AActionS579S0100000_15;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.livesdk.BusinessDegradeStrategy;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.message.model.KtvPlayModeStartMessage;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class KtvPreviewSongsViewModel extends C1627510sLS implements OnMessageListener, C0PXP, InterfaceC649980PUr {
    public static final /* synthetic */ KProperty<Object>[] v;
    public final KtvContext b;
    public int c;
    public final long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final CompositeDisposable h;
    public final CompositeDisposable i;
    public boolean j;
    public final long k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList<MusicPanel> f6731m;
    public long n;
    public boolean o;
    public final C951570alE p;
    public final C951570alE q;
    public final C951570alE r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6732t;
    public final AActionS579S0100000_15 u;

    @Override // X.InterfaceC649980PUr
    public final void Q70() {
        this.e = false;
    }

    @Override // X.InterfaceC649980PUr
    public final void gp0() {
        this.e = true;
    }

    public final InterfaceC1162204Zt<Boolean> al1() {
        return (InterfaceC1162204Zt) this.r.LIZ(this, v[2]);
    }

    public final InterfaceC1162204Zt<Boolean> bl1() {
        return (InterfaceC1162204Zt) this.q.LIZ(this, v[1]);
    }

    public final boolean dl1() {
        return bl1().getValue().booleanValue();
    }

    public final C0PVZ el1() {
        InterfaceC649360PSh value = this.b.ol1().getValue();
        if (value != null) {
            return value.getCurState();
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(KtvPreviewSongsViewModel.class, "refreshView", "getRefreshView()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(KtvPreviewSongsViewModel.class, "showPreviewCard", "getShowPreviewCard()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(KtvPreviewSongsViewModel.class, "needDelayToShow", "getNeedDelayToShow()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void gl1() {
        this.s = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePreviewCardViewIfNeed ;; curState == ");
        sb.append(el1());
        ALogger.i("KtvPreviewSongsViewModel", StringBuilderCache.release(sb));
        if (cl1(this)) {
            fl1("KtvRoomEnterGetOrderSongSuccess", true);
        }
    }

    public final void onInit() {
        RxUtilKt.LIZIZ(al1().onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 579), 256)), this.h);
        C650040PUx.o.getClass();
        if (C269190Aa2.LIZ() == null) {
            gl1();
        }
    }

    @Override // X.InterfaceC649980PUr
    public final void sU0() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        this.g = false;
        if (!this.o) {
            this.b.Cl1().getValue().LJI(this);
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (interfaceC1702406epLJIIL = interfaceC1591810rPsLJIIJ.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.removeMessageListener(this);
        }
        this.i.clear();
    }

    @Override // X.InterfaceC649980PUr
    public final void O10() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        if (!this.o) {
            this.b.Cl1().getValue().LJI(this);
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (interfaceC1702406epLJIIL = interfaceC1591810rPsLJIIJ.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.removeMessageListener(this);
        }
        Disposable disposable = this.l;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.i.clear();
        this.h.clear();
    }

    @Override // X.InterfaceC649980PUr
    public final void Oe0() {
        boolean zAreEqual;
        Disposable disposableLl1;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        this.g = true;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null) {
            zAreEqual = Intrinsics.areEqual(interfaceC1591810rPsLJIIJ.isAnchor(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        this.o = zAreEqual;
        if (!zAreEqual) {
            this.b.Cl1().getValue().LIZJ(this, 6.0f);
        }
        if (interfaceC1591810rPsLJIIJ != null && (interfaceC1702406epLJIIL = interfaceC1591810rPsLJIIJ.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.addMessageListener(MessageType.KTV_PLAY_MODE_START_MESSAGE.getIntType(), this);
        }
        int i = C648950PQs.g;
        C648950PQs c648950PQsLIZ = C269920AbD.LIZ();
        if (c648950PQsLIZ != null && (disposableLl1 = c648950PQsLIZ.ll1(null, false, new AConsumerS102S0100000_15(this, 254))) != null) {
            RxUtilKt.LIZIZ(disposableLl1, this.i);
        }
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null) {
            if (((Boolean) ((InterfaceC1162304Zu) c650040PUxLIZ.n.LIZ(c650040PUxLIZ, C650040PUx.p[12])).getValue()).booleanValue()) {
                gl1();
            }
            RxUtilKt.LIZIZ(c650040PUxLIZ.il1(new AConsumerS102S0100000_15(this, 255)), this.i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zk1() {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.previewsongs.KtvPreviewSongsViewModel.Zk1():void");
    }

    @Override // X.C0PXP
    public final boolean je1(C650240PVr result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (!this.o && (result.LIZIZ instanceof C0PV8)) {
            return true;
        }
        return false;
    }

    public static boolean cl1(KtvPreviewSongsViewModel ktvPreviewSongsViewModel) {
        C0PVZ c0pvzEl1 = ktvPreviewSongsViewModel.el1();
        ktvPreviewSongsViewModel.getClass();
        if ((KtvSettingHelper.LJIJ() && ktvPreviewSongsViewModel.b.ol1().getValue() == null) || (c0pvzEl1 != null && !(c0pvzEl1 instanceof C650160PVj) && !(c0pvzEl1 instanceof C0PWC))) {
            return false;
        }
        return true;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        C0PVZ curState;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
        InterfaceC649360PSh value;
        if (iMessage instanceof KtvPlayModeStartMessage) {
            if (((KtvPlayModeStartMessage) iMessage).isForColdStartRecommend()) {
                KtvContext ktvContext = this.b;
                if (ktvContext != null && (interfaceC1162704ZyOl1 = ktvContext.ol1()) != null && (value = interfaceC1162704ZyOl1.getValue()) != null) {
                    curState = value.getCurState();
                } else {
                    curState = null;
                }
                if (curState instanceof C650160PVj) {
                    fl1("onMessage", true);
                } else {
                    System.currentTimeMillis();
                }
            }
            C0PRG.LIZIZ.LJJIL(LinkMonitorData.MsgKtvPlaymodeStartMessage, iMessage, new JSONObject());
        }
    }

    @Override // X.C0PXP
    public final void ad(C650240PVr result) {
        C0PV8 c0pv8;
        boolean z;
        C0PV8 c0pv82;
        Intrinsics.checkNotNullParameter(result, "result");
        boolean zDl1 = dl1();
        AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
        if (abstractC650230PVq instanceof C0PV8) {
            c0pv8 = (C0PV8) abstractC650230PVq;
        } else {
            c0pv8 = null;
        }
        if (c0pv8 != null && c0pv8.LJJIIJ() == 0) {
            z = true;
        } else {
            z = false;
        }
        AbstractC650230PVq abstractC650230PVq2 = result.LIZIZ;
        if ((abstractC650230PVq2 instanceof C0PV8) && (c0pv82 = (C0PV8) abstractC650230PVq2) != null && c0pv82.LJJIIJ() == 2 && (el1() instanceof C650160PVj)) {
            return;
        }
        if (!zDl1) {
            if (z && (el1() instanceof C650160PVj)) {
                C0PV9 c0pv9 = C0PV9.LIZ;
                KtvContext ktvContext = this.b;
                c0pv9.getClass();
                if (C0PV9.LJIIIZ(ktvContext)) {
                    fl1("onSeiResult", true);
                    return;
                }
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        fl1("onSeiResult", false);
    }

    public final void fl1(String logTrace, boolean z) {
        Intrinsics.checkNotNullParameter(logTrace, "logTrace");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setShowPreviewCard: ");
        sb.append(z);
        sb.append(" logTrace: ");
        sb.append(logTrace);
        ALogger.d("KtvPreviewSongsViewModel", StringBuilderCache.release(sb));
        if (z) {
            if (!C0C07.LLD.LIZ().booleanValue()) {
                ALogger.d("KtvPreviewSongsViewModel", "setShowPreviewCard but live_ktv_enable_cold_start_song_list is not allow");
                return;
            }
            if (!cl1(this)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setShowPreviewCard but currentState is not Idle or Closed ;; curState == ");
                sb2.append(el1());
                ALogger.d("KtvPreviewSongsViewModel", StringBuilderCache.release(sb2));
                return;
            }
            if (al1().getValue().booleanValue()) {
                ALogger.d("KtvPreviewSongsViewModel", "setShowPreviewCard but needDelayToShow is true");
                return;
            }
            C0PV9 c0pv9 = C0PV9.LIZ;
            KtvContext ktvContext = this.b;
            c0pv9.getClass();
            if (!C0PV9.LJIIIZ(ktvContext)) {
                ALogger.d("KtvPreviewSongsViewModel", "setShowPreviewCard but notSelfSeeingCount > 0");
                return;
            } else if (!this.o && !this.s) {
                ALogger.d("KtvPreviewSongsViewModel", "setShowPreviewCard but isOrderSongListGeted is false");
                return;
            }
        }
        if (z != bl1().getValue().booleanValue()) {
            bl1().setValue(Boolean.valueOf(z));
            if (BusinessDegradeStrategy.Companion.getDegradeStatus("ktv_cold_start_show")) {
                this.j = false;
            } else {
                this.j = z;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onPreviewCardStateChange isPreviewCardActive ");
            sb3.append(this.j);
            ALogger.i("KtvPreviewSongsViewModel", StringBuilderCache.release(sb3));
            if (this.j) {
                ALogger.i("KtvPreviewSongsViewModel", "prepareToRotateSongs");
                Disposable disposable = this.l;
                if (disposable != null && !disposable.isDisposed()) {
                    disposable.dispose();
                }
                Disposable disposableSubscribe = C1631590sS2.LIZIZ(1L, this.k, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 580), 256));
                this.l = disposableSubscribe;
                if (disposableSubscribe != null) {
                    this.h.add(disposableSubscribe);
                }
            } else {
                Disposable disposable2 = this.l;
                if (disposable2 != null && !disposable2.isDisposed()) {
                    disposable2.dispose();
                }
                Zk1();
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("open=");
            sb4.append(z);
            sb4.append(", logTrace=");
            sb4.append(logTrace);
            ALogger.d("KtvPreviewSongsViewModel", StringBuilderCache.release(sb4));
            if (z) {
                this.f6732t = Intrinsics.areEqual("getOrderSongList", logTrace);
                if (Intrinsics.areEqual("getOrderSongList", logTrace)) {
                    System.currentTimeMillis();
                    return;
                }
                return;
            }
            if (this.f6732t) {
                System.currentTimeMillis();
            }
            this.f6732t = false;
        }
    }

    public KtvPreviewSongsViewModel(KtvContext ktvContext, int i, long j) {
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        this.b = ktvContext;
        this.c = i;
        this.d = j;
        this.e = true;
        this.f = true;
        this.g = true;
        this.h = new CompositeDisposable();
        this.i = new CompositeDisposable();
        this.k = 5L;
        this.f6731m = new LinkedList<>();
        this.p = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        Boolean bool = Boolean.FALSE;
        this.q = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.r = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.u = new AActionS579S0100000_15(this, 7);
    }
}
