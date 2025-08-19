package X;

import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.ext.DataContextExtKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageChangeSource;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPagerLayout;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r7j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580560r7j extends LiveTetris implements InterfaceC1631406Kf, InterfaceC1668106Yi, Observer {
    public View o;
    public DataCenter p;
    public RoomContext q;
    public PublicScreenAreaPagerLayout r;
    public InterfaceC1579360r5n s;

    /* renamed from: t, reason: collision with root package name */
    public CompositeDisposable f3449t;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsJVMKt.listOf(C1559205wp.class);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        super.onDestroy();
        DataCenter dataCenter = this.p;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        CompositeDisposable compositeDisposable = this.f3449t;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    public final void LJJJIL() {
        boolean zBooleanValue;
        Boolean bool;
        DataCenter dataCenter = this.p;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_live_interactive_component_show", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        int iLIZJ = C1621630sBy.LIZJ(12.0f);
        int iLIZJ2 = C1621630sBy.LIZJ(27.0f);
        if (zBooleanValue) {
            iLIZJ2 = Math.max(iLIZJ2, C1621630sBy.LIZJ(130.0f) + iLIZJ);
        }
        PublicScreenAreaPagerLayout publicScreenAreaPagerLayout = this.r;
        if (publicScreenAreaPagerLayout != null) {
            LayoutParamExtensionsKt.LJIILIIL(publicScreenAreaPagerLayout, iLIZJ2);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        RoomContext roomContextLIZLLL;
        C1578920r55 value;
        InterfaceC1162204Zt<C1578920r55> state;
        Disposable disposableLIZ;
        InterfaceC1162204Zt<C1578920r55> state2;
        Observable<C1578920r55> observableOnValueChanged;
        Disposable disposableSubscribe;
        this.f3449t = new CompositeDisposable();
        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2);
        if (dataCenter != null && roomContextLIZLLL2 != null) {
            this.p = dataCenter;
            this.q = roomContextLIZLLL2;
            dataCenter.observe("data_live_interactive_component_show", this);
            this.s = ChatChannelUtils.LJII(this.q);
            PublicScreenAreaPagerLayout publicScreenAreaPagerLayout = this.r;
            if (publicScreenAreaPagerLayout != null) {
                publicScreenAreaPagerLayout.setEnableSmoothScroll(false);
            }
            PublicScreenAreaPagerLayout publicScreenAreaPagerLayout2 = this.r;
            if (publicScreenAreaPagerLayout2 != null) {
                publicScreenAreaPagerLayout2.setPagerTabVisible(false);
            }
            PublicScreenAreaPagerLayout publicScreenAreaPagerLayout3 = this.r;
            if (publicScreenAreaPagerLayout3 != null) {
                publicScreenAreaPagerLayout3.c = new InterfaceC1586480rHH() { // from class: X.0r7k
                    @Override // X.InterfaceC1586480rHH
                    public final LiveTetris LIZ() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC1586480rHH
                    public final DataCenter getDataCenter() {
                        return this.LIZ.p;
                    }

                    @Override // X.InterfaceC1586480rHH
                    public final Context getActivity() {
                        View view = this.LIZ.o;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("containerView");
                            view = null;
                        }
                        Context context = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        return context;
                    }
                };
            }
            ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 983);
            InterfaceC1579360r5n interfaceC1579360r5n = this.s;
            if (interfaceC1579360r5n != null && (state2 = interfaceC1579360r5n.getState()) != null && (observableOnValueChanged = state2.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32((Function1) aLambdaS916S0100000_32, 982), 432))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.f3449t);
            }
            ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(this, 377);
            InterfaceC1702406ep<InterfaceC1579000r5D> interfaceC1702406epLJIILL = ChatChannelUtils.LJIILL(C04YG.LIZLLL(c04yg, null, 0L, 3));
            if (interfaceC1702406epLJIILL != null && (disposableLIZ = DataContextExtKt.LIZ(interfaceC1702406epLJIILL, new ALambdaS505S0200000_32((Function0) aLambdaS863S0100000_32, (Function0<Unit>) this, (C1580560r7j) 263))) != null) {
                RxUtilKt.LIZIZ(disposableLIZ, this.f3449t);
            }
            final InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(C04YG.LIZLLL(c04yg, this.p, 0L, 2));
            if (interfaceC1579000r5DLIZIZ != null) {
                PublicScreenAreaPagerLayout publicScreenAreaPagerLayout4 = this.r;
                if (publicScreenAreaPagerLayout4 != null) {
                    publicScreenAreaPagerLayout4.setSwitchListener(new InterfaceC1578940r57() { // from class: X.0r5A
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.InterfaceC1578940r57
                        public final void LIZ(InterfaceC1578960r59 currentPage) {
                            long channelId;
                            Intrinsics.checkNotNullParameter(currentPage, "currentPage");
                            InterfaceC1579180r5V interfaceC1579180r5VIR = (InterfaceC1579180r5V) C1579790r6U.LIZIZ((AbstractC1443570nYm) interfaceC1579000r5DLIZIZ.x3().c);
                            if (interfaceC1579180r5VIR == null && (interfaceC1579180r5VIR = interfaceC1579000r5DLIZIZ.IR()) == null) {
                                channelId = 0;
                            } else {
                                channelId = interfaceC1579180r5VIR.getChannelId();
                            }
                            InterfaceC1579360r5n interfaceC1579360r5n2 = this.s;
                            if (interfaceC1579360r5n2 != null) {
                                interfaceC1579360r5n2.DQ(currentPage.getPageType(), channelId, PublicScreenAreaPageChangeSource.Manual);
                            }
                        }
                    });
                }
                InterfaceC1579360r5n interfaceC1579360r5n2 = this.s;
                if (interfaceC1579360r5n2 == null || (state = interfaceC1579360r5n2.getState()) == null || (value = state.getValue()) == null) {
                    C1580590r7m.f.getClass();
                    value = C1580590r7m.h;
                }
                aLambdaS916S0100000_32.invoke(value);
            }
            LJJJIL();
            if (PadConfigUtils.LIZJ() && (roomContextLIZLLL = C04YG.LIZLLL(c04yg, ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), 0L, 2)) != null) {
                if (OrientationUtils.LJIIL()) {
                    UIUtils.updateLayout(LJJIJIIJIL(), (int) (ScreenUtils.getScreenWidth() * 0.3f), -3);
                }
                ((InterfaceC918970Zue) roomContextLIZLLL.mm1().onValueChanged().as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS887S0100000_3(this, 978), 432));
                return;
            }
            return;
        }
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on error!!! , attach to layer get datacenter : ");
        sb.append(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
        sb.append(", data context: ");
        sb.append(C04YG.LIZLLL(c04yg, dataCenter, 0L, 2));
        TextMessageTracer.LJJIFFI(StringBuilderCache.release(sb));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == -1518101862 && key.equals("data_live_interactive_component_show")) {
                LJJJIL();
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d4196);
        this.o = viewLIZJ;
        if (viewLIZJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
            viewLIZJ = null;
        }
        this.r = (PublicScreenAreaPagerLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.u4__res_0x7f0a8a6e);
        View view = this.o;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
            return null;
        }
        return view;
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        RoomContext roomContext;
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        C1718006hL c1718006hLProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtRl1;
        Intrinsics.checkNotNullParameter(key, "key");
        DataCenter dataCenter = this.p;
        if (dataCenter == null || (roomContext = this.q) == null || !PadConfigUtils.LIZJ() || roomContext.mm1().getValue() != PadOrientation.LANDSCAPE || (iPlayerProgressServiceProvideVSProgressService = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSProgressService(dataCenter)) == null || (c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(dataCenter)) == null || (interfaceC1162204ZtRl1 = c1718006hLProvideContext.rl1()) == null || interfaceC1162204ZtRl1.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0097  */
    @Override // X.InterfaceC1631406Kf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEvent(X.C1528505rs r8) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1580560r7j.onEvent(X.05rs):void");
    }
}
