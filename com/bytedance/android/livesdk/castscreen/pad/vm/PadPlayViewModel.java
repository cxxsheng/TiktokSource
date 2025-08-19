package com.bytedance.android.livesdk.castscreen.pad.vm;

import X.C07HG;
import X.C07HM;
import X.C07HN;
import X.C1617270s4w;
import X.C1621630sBy;
import X.C2214921Bfj;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC2213201Bcx;
import X.InterfaceC2213351BdC;
import X.InterfaceC2213481BdP;
import Y.AConsumerS134S0100000_47;
import android.content.Context;
import com.byted.cast.common.api.IBrowseListener;
import com.byted.cast.common.source.ServiceInfo;
import com.bytedance.android.live.core.arch.mvvm.MutableProperty;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.functional.Optional;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.PlayType;
import com.bytedance.android.livesdk.castscreen.pad.controller.LivePadPlayController;
import com.bytedance.android.livesdk.castscreen.pad.vm.PadPlayViewModel;
import com.bytedance.android.livesdk.castscreen.pc.vm.CommonPlayViewModel;
import com.bytedance.android.livesdk.castscreen.utils.LivePadPcLogger;
import com.bytedance.android.livesdk.castscreen.utils.LivePadPcTrace;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.cast.source.api.ByteCastSource;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS20S0001000_3;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class PadPlayViewModel extends CommonPlayViewModel {
    public static final long u;

    /* renamed from: m, reason: collision with root package name */
    public final PropertyOwner<List<C07HG>> f6237m;
    public final PropertyOwner n;
    public final PropertyOwner<Optional<C07HG>> o;
    public final PropertyOwner p;
    public C2214921Bfj q;
    public final List<InterfaceC2213201Bcx> r;
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f6238t;

    static {
        long jLongValue;
        Long lLJ = C1617270s4w.LIZ.getValue().LJ();
        if (lLJ != null) {
            jLongValue = lLJ.longValue();
        } else {
            jLongValue = 30000;
        }
        u = jLongValue;
    }

    public final void fl1() {
        Disposable disposable = this.s;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        this.s = null;
    }

    public PadPlayViewModel() {
        PropertyOwner<List<C07HG>> propertyOwner = new PropertyOwner<>(CollectionsKt__CollectionsKt.emptyList());
        this.f6237m = propertyOwner;
        this.n = propertyOwner;
        Optional<?> optional = Optional.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(optional, "empty(...)");
        PropertyOwner<Optional<C07HG>> propertyOwner2 = new PropertyOwner<>(optional);
        this.o = propertyOwner2;
        this.p = propertyOwner2;
        this.r = new CopyOnWriteArrayList();
    }

    @Override // com.bytedance.android.livesdk.castscreen.pc.vm.CommonPlayViewModel, X.C07HI
    public final void release() {
        Zk1(false);
        fl1();
        this.f6237m.LIZJ(CollectionsKt__CollectionsKt.emptyList());
        MutableProperty mutableProperty = this.o;
        Optional<?> optional = Optional.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(optional, "empty(...)");
        mutableProperty.LIZJ(optional);
        this.s = null;
        this.q = null;
        Disposable disposable = this.f6238t;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f6238t = null;
        ((CopyOnWriteArrayList) this.r).clear();
    }

    public static void el1(C07HM c07hm) {
        c07hm.LIZ(C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("enter_from_merge"), "enter_from");
        c07hm.LIZ("pad_cast", "cast_method");
        c07hm.LIZ("halfscreen", "panel_type");
        c07hm.LIZ("aweme_app", "cast_from_device_type");
        c07hm.LIZ(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getVersionName(), "cast_from_version");
        c07hm.LIZ("uc_login", "params_for_special");
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.1Bfj, java.lang.Object] */
    public final void hl1(final PlayType playType) {
        Intrinsics.checkNotNullParameter(playType, "playType");
        InterfaceC2213351BdC.LIZ.getClass();
        LivePadPlayController livePadPlayController = LivePadPlayController.LIZIZ;
        MutableProperty mutableProperty = this.o;
        Optional<?> optional = Optional.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(optional, "empty(...)");
        mutableProperty.LIZJ(optional);
        LivePadPcTrace.AlogParamsBuilder alogParamsBuilder = new LivePadPcTrace.AlogParamsBuilder();
        alogParamsBuilder.LIZLLL("PadPlayViewModel");
        alogParamsBuilder.LIZIZ("开始扫描pad设备");
        alogParamsBuilder.LIZJ();
        if (playType == PlayType.Pad) {
            LivePadPcLogger.LIZ("livesdk_screen_share_search_start", this.b, AFLambdaS355S0000000_3.get$arr$(83));
        }
        Zk1(true);
        this.f6237m.LIZJ(CollectionsKt__CollectionsKt.emptyList());
        if (this.q == null) {
            ?? r3 = new InterfaceC2213481BdP() { // from class: X.1Bfj
                @Override // X.InterfaceC2213481BdP
                public final void onBrowse(int i, List<? extends C07HG> devices) {
                    String data;
                    Object second;
                    Intrinsics.checkNotNullParameter(devices, "devices");
                    LivePadPcTrace.AlogParamsBuilder alogParamsBuilder2 = new LivePadPcTrace.AlogParamsBuilder();
                    alogParamsBuilder2.LIZLLL("PadPlayViewModel");
                    alogParamsBuilder2.LIZIZ("pad设备扫描回调");
                    Pair[] pairArr = {TuplesKt.to("code", Integer.valueOf(i)), TuplesKt.to("deviceList", LivePadPcTrace.LIZIZ(devices))};
                    int i2 = 0;
                    do {
                        Pair pair = pairArr[i2];
                        if (pair != null && (second = pair.getSecond()) != null) {
                            alogParamsBuilder2.LIZ(second, (String) pair.getFirst());
                        }
                        i2++;
                    } while (i2 < 2);
                    alogParamsBuilder2.LIZJ();
                    this.LIZ.fl1();
                    this.LIZ.Zk1(false);
                    PropertyOwner<List<C07HG>> propertyOwner = this.LIZ.f6237m;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : devices) {
                        C07HG c07hg = (C07HG) obj;
                        ArrayList<String> arrayList2 = C1163004a1.LIZ;
                        if (c07hg != null && (data = c07hg.getData()) != null && data.length() > 0 && 1 != 0) {
                            try {
                                if (new JSONObject(data).optInt("pad_cast_sink_for_aweme", 0) == 1) {
                                    arrayList.add(obj);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.cas1.ut.liv430", "isdou2dev", "java/lang/Exception", ProfileManager.VERSION);
                                SafetyGuard.ensureNotReachHere("LiveCastScreenUtil_isDouyinDevice", null, e);
                            }
                        }
                    }
                    propertyOwner.LIZJ(arrayList);
                    PadPlayViewModel padPlayViewModel = this.LIZ;
                    PlayType playType2 = playType;
                    int size = padPlayViewModel.f6237m.c.size();
                    if (playType2 == PlayType.Pad) {
                        LivePadPcLogger.LIZ("livesdk_screen_share_search_result", padPlayViewModel.b, new ALambdaS20S0001000_3(size, 0));
                    }
                }
            };
            final WeakReference weakReference = new WeakReference(r3);
            ByteCastSource byteCastSource = (ByteCastSource) LivePadPlayController.LIZJ.getValue();
            if (byteCastSource != null) {
                byteCastSource.setBrowseResultListener(new IBrowseListener() { // from class: X.1BdQ
                    @Override // com.byted.cast.common.api.IBrowseListener
                    public final /* synthetic */ void onBrowseInvalidDevice(int i, List list) {
                        IBrowseListener.CC.$default$onBrowseInvalidDevice(this, i, list);
                    }

                    @Override // com.byted.cast.common.api.IBrowseListener
                    public final /* synthetic */ void onError(int i, String str) {
                        IBrowseListener.CC.$default$onError(this, i, str);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
                    /* JADX WARN: Type inference failed for: r4v1, types: [X.1BdP] */
                    @Override // com.byted.cast.common.api.IBrowseListener
                    public final void onBrowse(int i, List<ServiceInfo> list) {
                        ?? EmptyList;
                        InterfaceC2213481BdP interfaceC2213481BdP = weakReference.get();
                        if (interfaceC2213481BdP != 0) {
                            if (list != null) {
                                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                for (ServiceInfo serviceInfo : list) {
                                    Intrinsics.checkNotNull(serviceInfo);
                                    EmptyList.add(new C2212611Bc0(serviceInfo));
                                }
                            } else {
                                EmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            interfaceC2213481BdP.onBrowse(i, EmptyList);
                        }
                    }
                });
            }
            this.q = r3;
        }
        ByteCastSource byteCastSource2 = (ByteCastSource) LivePadPlayController.LIZJ.getValue();
        if (byteCastSource2 != null) {
            byteCastSource2.startBrowse(LivePadPlayController.LIZLLL);
        }
        fl1();
        Observable<Long> observableTimer = Observable.timer(u, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
        this.s = RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 15), 8));
    }

    public final void gl1(long j, final PlayType playType, final C07HG device, final String scheme) {
        Intrinsics.checkNotNullParameter(playType, "playType");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        C07HG c07hg = (C07HG) KotlinUtilsKt.LIZJ(this.o.c);
        if (c07hg != null && c07hg.LIZ(device)) {
            return;
        }
        InterfaceC2213351BdC.LIZ.getClass();
        final LivePadPlayController livePadPlayController = LivePadPlayController.LIZIZ;
        this.o.LIZJ(KotlinUtilsKt.LIZ(device));
        Disposable disposable = this.f6238t;
        if (disposable != null) {
            disposable.dispose();
        }
        LivePadPcTrace.AlogParamsBuilder alogParamsBuilder = new LivePadPcTrace.AlogParamsBuilder();
        alogParamsBuilder.LIZLLL("PadPlayViewModel");
        alogParamsBuilder.LIZIZ("pad打开直播，开始检测是否可以投屏");
        alogParamsBuilder.LIZJ();
        Disposable disposableSubscribe = al1(j, PlayType.Pad, true).subscribe(new AConsumerS134S0100000_47((Function1) new Function1<Boolean, Unit>() { // from class: com.bytedance.android.livesdk.castscreen.pad.vm.PadPlayViewModel$chooseDevicePlay$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                LivePadPcTrace.AlogParamsBuilder alogParamsBuilder2 = new LivePadPcTrace.AlogParamsBuilder();
                alogParamsBuilder2.LIZLLL("PadPlayViewModel");
                alogParamsBuilder2.LIZIZ("pad打开直播，发送投屏信号");
                alogParamsBuilder2.LIZ(scheme, "schema");
                alogParamsBuilder2.LIZ(playType, "playType");
                alogParamsBuilder2.LIZJ();
                if (bool.booleanValue()) {
                    final PadPlayViewModel padPlayViewModel = this;
                    InterfaceC2213351BdC interfaceC2213351BdC = livePadPlayController;
                    final C07HG c07hg2 = device;
                    String str = scheme;
                    padPlayViewModel.getClass();
                    InterfaceC2213201Bcx interfaceC2213201Bcx = new InterfaceC2213201Bcx() { // from class: com.bytedance.android.livesdk.castscreen.pad.vm.PadPlayViewModel$openLiveOnPad$1
                        @Override // X.InterfaceC2213201Bcx
                        public final void onSuccess() {
                        }

                        /* JADX WARN: Removed duplicated region for block: B:22:0x0097 A[PHI: r1 r6
                          0x0097: PHI (r1v10 boolean) = (r1v5 boolean), (r1v11 boolean) binds: [B:38:0x00e1, B:21:0x0095] A[DONT_GENERATE, DONT_INLINE]
                          0x0097: PHI (r6v3 boolean) = (r6v1 boolean), (r6v0 boolean) binds: [B:38:0x00e1, B:21:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:37:0x00e0 A[PHI: r1
                          0x00e0: PHI (r1v5 boolean) = (r1v4 boolean), (r1v11 boolean) binds: [B:35:0x00dd, B:21:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
                        @Override // X.InterfaceC2213201Bcx
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onReceive(java.lang.String r9) {
                            /*
                                Method dump skipped, instructions count: 244
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.castscreen.pad.vm.PadPlayViewModel$openLiveOnPad$1.onReceive(java.lang.String):void");
                        }

                        @Override // X.InterfaceC2213201Bcx
                        public final void onFailure(int i, String str2) {
                            String string;
                            Object second;
                            LivePadPcTrace.AlogParamsBuilder alogParamsBuilder3 = new LivePadPcTrace.AlogParamsBuilder();
                            alogParamsBuilder3.LIZLLL("PadPlayViewModel");
                            alogParamsBuilder3.LIZIZ("pad打开直播失败");
                            Pair[] pairArr = {TuplesKt.to("code", Integer.valueOf(i)), TuplesKt.to("msg", str2)};
                            int i2 = 0;
                            do {
                                Pair pair = pairArr[i2];
                                if (pair != null && (second = pair.getSecond()) != null) {
                                    alogParamsBuilder3.LIZ(second, (String) pair.getFirst());
                                }
                                i2++;
                            } while (i2 < 2);
                            alogParamsBuilder3.LIZJ();
                            Context contextLJI = C1621630sBy.LJI();
                            if (contextLJI != null && (string = contextLJI.getString(R.string.__res_0x7f11a971)) != null) {
                                ToastUtil.centerToast(string);
                            } else {
                                string = null;
                            }
                            padPlayViewModel.dl1(new C07HN(false, string));
                            ((CopyOnWriteArrayList) padPlayViewModel.r).remove(this);
                            C07HG c07hg3 = (C07HG) KotlinUtilsKt.LIZJ(padPlayViewModel.o.c);
                            if (c07hg3 != null && c07hg3.LIZ(c07hg2)) {
                                MutableProperty mutableProperty = padPlayViewModel.o;
                                Optional<?> optional = Optional.LIZIZ;
                                Intrinsics.checkNotNullExpressionValue(optional, "empty(...)");
                                mutableProperty.LIZJ(optional);
                            }
                        }
                    };
                    ((CopyOnWriteArrayList) padPlayViewModel.r).add(interfaceC2213201Bcx);
                    interfaceC2213351BdC.LIZ(c07hg2, str, new WeakReference<>(interfaceC2213201Bcx));
                }
                return Unit.INSTANCE;
            }
        }, 8));
        RxUtilKt.LIZIZ(disposableSubscribe, this.k);
        this.f6238t = disposableSubscribe;
    }
}
