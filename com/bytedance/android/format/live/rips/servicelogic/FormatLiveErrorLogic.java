package com.bytedance.android.format.live.rips.servicelogic;

import X.C2268281Djb;
import X.C2277141Dxt;
import X.C2277361DyF;
import X.C2277871Dz4;
import X.C2277931DzA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1728110uxi;
import com.bytedance.android.format.live.FormatLiveEvent$FormatCommonEvent;
import com.bytedance.android.format.live.model.FormatLiveErrorStatus;
import com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveErrorApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveLoadingApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveMessageApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveMiniPlayApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveVideoApi;
import com.bytedance.android.format.model.FormatLivePlayType;
import com.bytedance.android.format.utils.ConstValue$LeaveReason;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes46.dex */
public final class FormatLiveErrorLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final InterfaceC1728110uxi c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final Lazy f;
    public final ReadOnlyProperty g;
    public final ReadOnlyProperty h;
    public final ReadOnlyProperty i;
    public final ReadOnlyProperty j;
    public final ReadOnlyProperty k;
    public final ReadOnlyProperty l;

    /* renamed from: m, reason: collision with root package name */
    public final ReadOnlyProperty f5363m;
    public volatile boolean n;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final C2277931DzA LJIILLIIL() {
        return (C2277931DzA) this.f.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveErrorLogic.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveErrorLogic.class, "explainServiceLogic", "getExplainServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveExplainServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatLiveErrorLogic.class, "engine", "getEngine()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveEngineServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FormatLiveErrorLogic.class, "formatLiveMessageApi", "getFormatLiveMessageApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveMessageApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(FormatLiveErrorLogic.class, "formatLiveContentApi", "getFormatLiveContentApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveConvContentPlayerApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(FormatLiveErrorLogic.class, "liveVideoApi", "getLiveVideoApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveVideoApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(FormatLiveErrorLogic.class, "formatLiveLoadingApi", "getFormatLiveLoadingApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(FormatLiveErrorLogic.class, "formatLiveErrorApi", "getFormatLiveErrorApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveErrorApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(FormatLiveErrorLogic.class, "formatLiveMiniPlayUI", "getFormatLiveMiniPlayUI()Lcom/bytedance/android/format/live/rips/api/IFormatLiveMiniPlayApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2277141Dxt event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIJ(FormatLiveErrorStatus.NORMAL);
    }

    public final void LJIIZILJ(FormatLiveEvent$FormatCommonEvent.CODE code) {
        Intrinsics.checkNotNullParameter(code, "code");
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("刷新RTC, 错误码");
        sb.append(code);
        FormatUtil.LJIIZILJ(StringBuilderCache.release(sb));
        FormatLiveEngineServiceLogic formatLiveEngineServiceLogic = (FormatLiveEngineServiceLogic) this.g.getValue(this, o[2]);
        if (formatLiveEngineServiceLogic != null) {
            formatLiveEngineServiceLogic.f.LIZ(C2277871Dz4.class, null);
        }
        C2277931DzA c2277931DzALJIILLIIL = LJIILLIIL();
        if (c2277931DzALJIILLIIL != null && C2277361DyF.LIZLLL(c2277931DzALJIILLIIL)) {
            return;
        }
        LJIJ(FormatLiveErrorStatus.LOADING);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveErrorLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = ripsContext;
        this.d = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.e = getInjectionAware().LJI(this, FormatLiveExplainServiceLogic.class, null);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 53));
        this.g = getInjectionAware().LJI(this, FormatLiveEngineServiceLogic.class, null);
        this.h = getInjectionAware().LJI(this, IFormatLiveMessageApi.class, null);
        this.i = getInjectionAware().LJI(this, IFormatLiveConvContentPlayerApi.class, null);
        this.j = getInjectionAware().LJI(this, IFormatLiveVideoApi.class, null);
        this.k = getInjectionAware().LJI(this, IFormatLiveLoadingApi.class, null);
        this.l = getInjectionAware().LJI(this, IFormatLiveErrorApi.class, null);
        this.f5363m = getInjectionAware().LJI(this, IFormatLiveMiniPlayApi.class, null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(FormatLiveEvent$FormatCommonEvent event) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        Intrinsics.checkNotNullParameter(event, "event");
        FormatLiveEvent$FormatCommonEvent.CODE code = event.LIZ;
        int[] iArr = C2268281Djb.LIZ;
        switch (iArr[code.ordinal()]) {
            case 1:
                LJIIZILJ(event.LIZ);
                break;
            case 2:
            case 3:
            case 4:
                FormatLiveEvent$FormatCommonEvent.CODE code2 = event.LIZ;
                Intrinsics.checkNotNullParameter(code2, "code");
                int i = iArr[code2.ordinal()];
                if (i == 2 || i == 3 || i == 4) {
                    if (this.n) {
                        FormatUtil.LJIIZILJ("重试次数达到上限，不再重试，显示错误页");
                        C2277931DzA c2277931DzALJIILLIIL = LJIILLIIL();
                        if (c2277931DzALJIILLIIL != null && C2277361DyF.LIZLLL(c2277931DzALJIILLIIL)) {
                            FormatLiveEngineServiceLogic formatLiveEngineServiceLogic = (FormatLiveEngineServiceLogic) this.g.getValue(this, o[2]);
                            if (formatLiveEngineServiceLogic != null) {
                                formatLiveEngineServiceLogic.LJIJJLI(ConstValue$LeaveReason.XPLAY_ERROR);
                            }
                        } else {
                            LJIJ(FormatLiveErrorStatus.ERROR);
                        }
                    } else {
                        LJIIZILJ(code2);
                        this.n = true;
                    }
                }
                IFormatLiveMessageApi iFormatLiveMessageApi = (IFormatLiveMessageApi) this.h.getValue(this, o[3]);
                if (iFormatLiveMessageApi != null) {
                    iFormatLiveMessageApi.updateChatMsgQueryAndAnswerCountPair(new Pair<>(0, 0));
                }
                EventBusWrapper.post(new Object() { // from class: X.1Dxs
                });
                break;
            case 5:
                C2277931DzA c2277931DzALJIILLIIL2 = LJIILLIIL();
                if (c2277931DzALJIILLIIL2 != null && C2277361DyF.LIZLLL(c2277931DzALJIILLIIL2)) {
                    FormatLiveEngineServiceLogic formatLiveEngineServiceLogic2 = (FormatLiveEngineServiceLogic) this.g.getValue(this, o[2]);
                    if (formatLiveEngineServiceLogic2 != null) {
                        formatLiveEngineServiceLogic2.LJIJJLI(ConstValue$LeaveReason.XPLAY_ERROR);
                        break;
                    }
                } else {
                    LJIJ(FormatLiveErrorStatus.ERROR);
                    break;
                }
                break;
            case 6:
                C2277931DzA c2277931DzALJIILLIIL3 = LJIILLIIL();
                if (c2277931DzALJIILLIIL3 != null && (interfaceC1162204ZtAl1 = c2277931DzALJIILLIIL3.Al1()) != null && interfaceC1162204ZtAl1.getValue().intValue() == FormatLivePlayType.V4.getType()) {
                    LJIJ(FormatLiveErrorStatus.NORMAL);
                    break;
                }
                break;
        }
    }

    public final void LJIJ(FormatLiveErrorStatus status) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtXl1;
        C2277931DzA c2277931DzALJIILLIIL;
        InterfaceC1162204Zt<FormatLiveErrorStatus> interfaceC1162204ZtIl1;
        InterfaceC1162204Zt<FormatLiveErrorStatus> interfaceC1162204ZtIl12;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl12;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtXl12;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl13;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtXl13;
        Intrinsics.checkNotNullParameter(status, "status");
        int i = C2268281Djb.LIZIZ[status.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ReadOnlyProperty readOnlyProperty = this.l;
                    KProperty<?>[] kPropertyArr = o;
                    IFormatLiveErrorApi iFormatLiveErrorApi = (IFormatLiveErrorApi) readOnlyProperty.getValue(this, kPropertyArr[7]);
                    if (iFormatLiveErrorApi != null) {
                        iFormatLiveErrorApi.showErrorPage(false);
                    }
                    IFormatLiveLoadingApi iFormatLiveLoadingApi = (IFormatLiveLoadingApi) this.k.getValue(this, kPropertyArr[6]);
                    if (iFormatLiveLoadingApi != null) {
                        iFormatLiveLoadingApi.showLoading(false);
                    }
                    C2277931DzA c2277931DzALJIILLIIL2 = LJIILLIIL();
                    if (c2277931DzALJIILLIIL2 != null && (interfaceC1162204ZtXl13 = c2277931DzALJIILLIIL2.xl1()) != null) {
                        interfaceC1162204ZtXl13.setValue(Boolean.TRUE);
                    }
                    C2277931DzA c2277931DzALJIILLIIL3 = LJIILLIIL();
                    if (c2277931DzALJIILLIIL3 != null && (interfaceC1162204ZtDl13 = c2277931DzALJIILLIIL3.dl1()) != null) {
                        interfaceC1162204ZtDl13.setValue(Boolean.TRUE);
                    }
                    IFormatLiveConvContentPlayerApi iFormatLiveConvContentPlayerApi = (IFormatLiveConvContentPlayerApi) this.i.getValue(this, kPropertyArr[4]);
                    if (iFormatLiveConvContentPlayerApi != null) {
                        iFormatLiveConvContentPlayerApi.changeBGMVolPercentage(1.0f);
                    }
                    IFormatLiveMiniPlayApi iFormatLiveMiniPlayApi = (IFormatLiveMiniPlayApi) this.f5363m.getValue(this, kPropertyArr[8]);
                    if (iFormatLiveMiniPlayApi != null) {
                        iFormatLiveMiniPlayApi.showMiniPlayIcon(true);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                ReadOnlyProperty readOnlyProperty2 = this.k;
                KProperty<?>[] kPropertyArr2 = o;
                IFormatLiveLoadingApi iFormatLiveLoadingApi2 = (IFormatLiveLoadingApi) readOnlyProperty2.getValue(this, kPropertyArr2[6]);
                if (iFormatLiveLoadingApi2 != null) {
                    iFormatLiveLoadingApi2.showLoading(true);
                }
                IFormatLiveErrorApi iFormatLiveErrorApi2 = (IFormatLiveErrorApi) this.l.getValue(this, kPropertyArr2[7]);
                if (iFormatLiveErrorApi2 != null) {
                    iFormatLiveErrorApi2.showErrorPage(false);
                }
                IFormatLiveVideoApi iFormatLiveVideoApi = (IFormatLiveVideoApi) this.j.getValue(this, kPropertyArr2[5]);
                if (iFormatLiveVideoApi != null) {
                    iFormatLiveVideoApi.onPause();
                }
                IFormatLiveConvContentPlayerApi iFormatLiveConvContentPlayerApi2 = (IFormatLiveConvContentPlayerApi) this.i.getValue(this, kPropertyArr2[4]);
                if (iFormatLiveConvContentPlayerApi2 != null) {
                    iFormatLiveConvContentPlayerApi2.changeBGMVolPercentage(0.0f);
                }
                C2277931DzA c2277931DzALJIILLIIL4 = LJIILLIIL();
                if (c2277931DzALJIILLIIL4 != null && (interfaceC1162204ZtXl12 = c2277931DzALJIILLIIL4.xl1()) != null) {
                    interfaceC1162204ZtXl12.setValue(Boolean.FALSE);
                }
                C2277931DzA c2277931DzALJIILLIIL5 = LJIILLIIL();
                if (c2277931DzALJIILLIIL5 != null && (interfaceC1162204ZtDl12 = c2277931DzALJIILLIIL5.dl1()) != null) {
                    interfaceC1162204ZtDl12.setValue(Boolean.FALSE);
                }
            }
        } else {
            ReadOnlyProperty readOnlyProperty3 = this.l;
            KProperty<?>[] kPropertyArr3 = o;
            IFormatLiveErrorApi iFormatLiveErrorApi3 = (IFormatLiveErrorApi) readOnlyProperty3.getValue(this, kPropertyArr3[7]);
            if (iFormatLiveErrorApi3 != null) {
                iFormatLiveErrorApi3.showErrorPage(true);
            }
            IFormatLiveLoadingApi iFormatLiveLoadingApi3 = (IFormatLiveLoadingApi) this.k.getValue(this, kPropertyArr3[6]);
            if (iFormatLiveLoadingApi3 != null) {
                iFormatLiveLoadingApi3.showLoading(false);
            }
            IFormatLiveVideoApi iFormatLiveVideoApi2 = (IFormatLiveVideoApi) this.j.getValue(this, kPropertyArr3[5]);
            if (iFormatLiveVideoApi2 != null) {
                iFormatLiveVideoApi2.onPause();
            }
            IFormatLiveConvContentPlayerApi iFormatLiveConvContentPlayerApi3 = (IFormatLiveConvContentPlayerApi) this.i.getValue(this, kPropertyArr3[4]);
            if (iFormatLiveConvContentPlayerApi3 != null) {
                iFormatLiveConvContentPlayerApi3.changeBGMVolPercentage(0.0f);
            }
            IFormatLiveMiniPlayApi iFormatLiveMiniPlayApi2 = (IFormatLiveMiniPlayApi) this.f5363m.getValue(this, kPropertyArr3[8]);
            if (iFormatLiveMiniPlayApi2 != null) {
                iFormatLiveMiniPlayApi2.showMiniPlayIcon(false);
            }
            C2277931DzA c2277931DzALJIILLIIL6 = LJIILLIIL();
            if (c2277931DzALJIILLIIL6 != null && (interfaceC1162204ZtXl1 = c2277931DzALJIILLIIL6.xl1()) != null) {
                interfaceC1162204ZtXl1.setValue(Boolean.FALSE);
            }
            C2277931DzA c2277931DzALJIILLIIL7 = LJIILLIIL();
            if (c2277931DzALJIILLIIL7 != null && (interfaceC1162204ZtDl1 = c2277931DzALJIILLIIL7.dl1()) != null) {
                interfaceC1162204ZtDl1.setValue(Boolean.FALSE);
            }
            FormatLiveExplainServiceLogic formatLiveExplainServiceLogic = (FormatLiveExplainServiceLogic) this.e.getValue(this, kPropertyArr3[1]);
            if (formatLiveExplainServiceLogic != null) {
                FormatLiveExplainServiceLogic.LJIJ(formatLiveExplainServiceLogic, "enter error page");
            }
        }
        C2277931DzA c2277931DzALJIILLIIL8 = LJIILLIIL();
        if (c2277931DzALJIILLIIL8 != null && c2277931DzALJIILLIIL8.isCleared()) {
            return;
        }
        C2277931DzA c2277931DzALJIILLIIL9 = LJIILLIIL();
        if ((c2277931DzALJIILLIIL9 == null || (interfaceC1162204ZtIl12 = c2277931DzALJIILLIIL9.il1()) == null || interfaceC1162204ZtIl12.getValue() != status) && (c2277931DzALJIILLIIL = LJIILLIIL()) != null && (interfaceC1162204ZtIl1 = c2277931DzALJIILLIIL.il1()) != null) {
            interfaceC1162204ZtIl1.setValue(status);
        }
    }
}
