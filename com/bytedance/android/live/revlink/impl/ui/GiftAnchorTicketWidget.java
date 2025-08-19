package com.bytedance.android.live.revlink.impl.ui;

import X.C1486800ogV;
import X.C15979067i;
import X.C175Y;
import X.C175Z;
import X.C20467514wA;
import X.C20867916eY;
import X.C20901916k2;
import X.C210139175a;
import X.C647580PLl;
import X.C658270Pl8;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC20938116ps;
import X.InterfaceC20996416zH;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ui.LinkGuestSendGiftView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes39.dex */
public final class GiftAnchorTicketWidget extends LiveRecyclableWidget implements Observer<KVData> {
    public LinkGuestSendGiftView a;
    public IRoom b;
    public final CompositeDisposable c = new CompositeDisposable();
    public final AObjectS180S0100000_43 d = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 89);

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3804;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a154";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.c.clear();
        ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).w70(this.d);
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.ui.GiftAnchorTicketWidget$onLoad$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<KVData, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, GiftAnchorTicketWidget.class, "onChanged", "onChanged(Lcom/bytedance/ies/sdk/widgets/KVData;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(KVData kVData) {
            invoke2(kVData);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(KVData kVData) {
            ((GiftAnchorTicketWidget) this.receiver).onChanged(kVData);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.sjc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (LinkGuestSendGiftView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(KVData kVData) {
        String key;
        C20867916eY c20867916eYLJIJ;
        AnonymousClass1 property = new PropertyReference1Impl() { // from class: com.bytedance.android.live.revlink.impl.ui.GiftAnchorTicketWidget.onChanged.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C175Y) obj).LIZJ());
            }
        };
        Intrinsics.checkNotNullParameter(property, "property");
        String strHJ0 = ((C175Z) C658270Pl8.LIZ(C175Z.class)).HJ0(property);
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(strHJ0, key) && (c20867916eYLJIJ = C20901916k2.LJIJ()) != null) {
            c20867916eYLJIJ.LIZ();
        }
    }

    public final void Ig(List<C647580PLl> list) {
        LinkGuestSendGiftView linkGuestSendGiftView = null;
        if (list.isEmpty()) {
            C20467514wA c20467514wA = C20467514wA.LIZ;
            c20467514wA.getClass();
            if (((Boolean) C20467514wA.LJ.getValue(c20467514wA, C20467514wA.LIZIZ[2])).booleanValue()) {
                LinkGuestSendGiftView linkGuestSendGiftView2 = this.a;
                if (linkGuestSendGiftView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guestSendGiftView");
                } else {
                    linkGuestSendGiftView = linkGuestSendGiftView2;
                }
                linkGuestSendGiftView.setAllowSendGift(false);
                return;
            }
            return;
        }
        C20867916eY c20867916eYLJIJ = C20901916k2.LJIJ();
        if (c20867916eYLJIJ != null) {
            c20867916eYLJIJ.LIZ();
        }
        LinkGuestSendGiftView linkGuestSendGiftView3 = this.a;
        if (linkGuestSendGiftView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestSendGiftView");
        } else {
            linkGuestSendGiftView = linkGuestSendGiftView3;
        }
        linkGuestSendGiftView.setAllowSendGift(false);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        IRoom iRoomK6;
        Observable<KVData> observableLIZ;
        Disposable disposableSubscribe;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            iRoomK6 = interfaceC1642330sjM.k6();
        } else {
            iRoomK6 = null;
        }
        this.b = iRoomK6;
        C20867916eY c20867916eYLJIJ = C20901916k2.LJIJ();
        if (c20867916eYLJIJ != null) {
            c20867916eYLJIJ.LIZ();
        }
        LinkGuestSendGiftView linkGuestSendGiftView = this.a;
        if (linkGuestSendGiftView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestSendGiftView");
            linkGuestSendGiftView = null;
        }
        linkGuestSendGiftView.setAllowSendGift(false);
        boolean zLIZJ = C210139175a.LIZIZ().LIZJ();
        LinkGuestSendGiftView linkGuestSendGiftView2 = this.a;
        if (linkGuestSendGiftView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestSendGiftView");
            linkGuestSendGiftView2 = null;
        }
        linkGuestSendGiftView2.setAllowSendGift(zLIZJ);
        ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).hV0(this.d);
        C2428001 c2428001 = new PropertyReference1Impl() { // from class: com.bytedance.android.live.revlink.impl.ui.GiftAnchorTicketWidget.onLoad.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C175Y) obj).LIZJ());
            }
        };
        if (C175Y.class == InterfaceC20996416zH.class) {
            observableLIZ = ((C175Z) C658270Pl8.LIZ(C175Z.class)).y01().LIZ(c2428001);
        } else {
            if (C175Y.class == C175Y.class) {
                observableLIZ = ((C175Z) C658270Pl8.LIZ(C175Z.class)).xE().LIZ(c2428001);
            }
            Ig(((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getOnlineList());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.containerView, new ACListenerS80S0100000_43(this, 97));
        }
        if (observableLIZ != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass2(this), 414))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.c);
        }
        Ig(((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getOnlineList());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.containerView, new ACListenerS80S0100000_43(this, 97));
    }
}
