package com.bytedance.android.livesdk.chatroom.widget.landscape;

import X.C04T6;
import X.C063J;
import X.C06A7;
import X.C06FD;
import X.C06FF;
import X.C06OO;
import X.C06OV;
import X.C076D;
import X.C078V;
import X.C1546005uh;
import X.C1572805z1;
import X.C1614890s16;
import X.C1621630sBy;
import X.C1623206Hb;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C1646530sq8;
import X.C1673506aA;
import X.C1709406fx;
import X.C1709906g2;
import X.C1713006gX;
import X.C1732106jc;
import X.C1805406vR;
import X.C944710aaA;
import X.InterfaceC1144304Sw;
import X.InterfaceC1162704Zy;
import X.InterfaceC1574805zL;
import X.InterfaceC1584170rDY;
import X.InterfaceC1708806fr;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.api.IVisibilityControlBrickService;
import com.bytedance.android.live.room.api.IVisibilityControlService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LandscapeRootViewChangeManager;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.WannaSendGiftEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.info.WidgetInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LandscapeVisibilityControllerWidget extends LiveRecyclableWidget implements Observer<KVData>, InterfaceC1574805zL {
    public static final List<ToolbarButton> G = CollectionsKt__CollectionsKt.listOf((Object[]) new ToolbarButton[]{ToolbarButton.FAST_GIFT, ToolbarButton.AIRDROP_GIFT});
    public final Lazy A;
    public final Lazy B;
    public long C;
    public final Lazy D;
    public boolean E;
    public boolean F;
    public final View a;
    public final C06OO b;
    public final InterfaceC1144304Sw<LandscapeRootViewChangeManager> c;
    public final long d;
    public final Set<Integer> e;
    public final Map<Integer, Float> f;
    public final int[] g;
    public final int[] h;
    public final Set<Integer> i;
    public boolean j;
    public boolean k;
    public final SparseArray<View> l;

    /* renamed from: m, reason: collision with root package name */
    public final SparseArray<View> f6421m;
    public final SparseArray<View> n;
    public final SparseArray<View> o;
    public final SparseArray<View> p;
    public final SparseArray<Integer> q;
    public final List<View> r;
    public Observable<Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f6422t;
    public Room u;
    public boolean v;
    public int w;
    public long x;
    public boolean y;
    public final Lazy z;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a273";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    public final void onEvent(C063J c063j) {
        if (c063j == null) {
            return;
        }
        if (c063j.LIZ) {
            if (zh()) {
                Ih(8, true, false);
            }
            Ch(new C06A7(false, false, false, false, 31), false);
            this.E = false;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.sgl);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                return;
            }
            return;
        }
        if (zh()) {
            Ih(0, true, false);
            Kh(this.F);
        }
        this.E = true;
        Ch(new C06A7(false, false, false, false, 31), true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.sgl);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        zB();
    }

    @Override // X.InterfaceC1574805zL
    public final void s01() {
        if (this.E && this.j && this.k) {
            Bh();
        }
    }

    public final C06FF uh() {
        return (C06FF) this.D.getValue();
    }

    public final boolean Ah() {
        if (C1713006gX.LIZLLL().LJ().isRecording() && C1713006gX.LIZLLL().LJ().LJ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1574805zL
    public final void UZ0() {
        if (this.j) {
            return;
        }
        Eh(new C06A7(!this.F, false, false, false, 30), true);
    }

    public final boolean zh() {
        boolean z = this.v;
        Room room = this.u;
        if (room == null) {
            Intrinsics.throwUninitializedPropertyAccessException("room");
            room = null;
        }
        return LandscapePublicScreenUtils.isSpiltMode(z, room);
    }

    public final void th() {
        Iterator<T> it = this.e.iterator();
        while (it.hasNext()) {
            View viewVh = vh(this.l, ((Number) it.next()).intValue());
            if (viewVh != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewVh);
            }
        }
    }

    @Override // X.InterfaceC1574805zL
    public final void zB() {
        IVisibilityControlService iVisibilityControlServiceProvideVisibilityControlService;
        Disposable disposable = this.f6422t;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        IVisibilityControlBrickService iVisibilityControlBrickService = (IVisibilityControlBrickService) ServiceManager.getService(IVisibilityControlBrickService.class);
        if (iVisibilityControlBrickService != null && (iVisibilityControlServiceProvideVisibilityControlService = iVisibilityControlBrickService.provideVisibilityControlService(this.dataCenter)) != null) {
            iVisibilityControlServiceProvideVisibilityControlService.stopVisibilityTimer();
        }
    }

    @Override // X.InterfaceC1574805zL
    public final void AA() {
        Room room = this.u;
        if (room == null) {
            Intrinsics.throwUninitializedPropertyAccessException("room");
            room = null;
        }
        if (room.isMediaRoom()) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_is_hiding_landscape_buttons", Boolean.valueOf(this.k));
            }
            Dh(new C06A7(false, false, false, false, 31), !this.k);
            uh().b.setValue(Lg(this.k, false, false));
            return;
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("data_is_hiding_landscape_buttons", Boolean.valueOf(this.j));
        }
        Ch(new C06A7(!this.F, false, false, false, 30), !this.j);
        uh().b.setValue(Lg(this.j, false, false));
    }

    public final void Bh() {
        Observable<Unit> observableObserveOn;
        Disposable disposableSubscribe;
        IVisibilityControlService iVisibilityControlServiceProvideVisibilityControlService = ((IVisibilityControlBrickService) ServiceManager.LJIIJ(IVisibilityControlBrickService.class)).provideVisibilityControlService(this.dataCenter);
        if (iVisibilityControlServiceProvideVisibilityControlService == null || (observableObserveOn = iVisibilityControlServiceProvideVisibilityControlService.startVisibilityTimer()) == null) {
            observableObserveOn = Observable.timer(5000L, TimeUnit.MILLISECONDS).map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(457), 29)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        }
        this.s = observableObserveOn;
        Disposable disposable = this.f6422t;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable<Unit> observable = this.s;
        if (observable != null) {
            disposableSubscribe = observable.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 732), 488), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(458), 488));
        } else {
            disposableSubscribe = null;
        }
        this.f6422t = disposableSubscribe;
    }

    public final void Hh() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (InterfaceC1584170rDY.LJI.LIZ().booleanValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.n9b);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.n86);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.n9c);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
            }
            xh(8);
            wh(new C06A7(false, false, false, false, 31), false);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.n7y);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
            }
            Room room = this.u;
            if (room == null) {
                Intrinsics.throwUninitializedPropertyAccessException("room");
                room = null;
            }
            if (room.isMediaRoom() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.x_3_res_0x7f0a9e9f)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1633706Lc.LIZLLL(this);
        C1572805z1.LJIILL(getComponentContext(), InterfaceC1574805zL.class);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_is_hiding_landscape_buttons", Boolean.FALSE);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver(this);
        }
        if (this.x != 0) {
            this.C += System.currentTimeMillis() - this.x;
            this.x = 0L;
        }
        DataCenter dataCenter3 = this.dataCenter;
        Room room = this.u;
        if (room == null) {
            Intrinsics.throwUninitializedPropertyAccessException("room");
            room = null;
        }
        C076D.LIZIZ("landscape_room_interaction_show", dataCenter3, room, new ALambdaS887S0100000_3(this, 731));
        this.C = 0L;
    }

    @Override // X.InterfaceC1574805zL
    public final void ga1(boolean z) {
        this.E = z;
    }

    @Override // X.InterfaceC1574805zL
    public final void setVisibility(boolean z) {
        Eh(new C06A7(false, false, false, false, 31), z);
    }

    public static void Fh(int i) {
        InterfaceC1162704Zy<InterfaceC1708806fr> interfaceC1162704ZyAl1;
        InterfaceC1708806fr value;
        C1709906g2.k.getClass();
        C1709906g2 c1709906g2LIZ = C1709406fx.LIZ();
        if (c1709906g2LIZ != null && (interfaceC1162704ZyAl1 = c1709906g2LIZ.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
            value.c9(i);
        }
    }

    public final void onEvent(C1732106jc c1732106jc) {
        boolean z;
        if (c1732106jc != null) {
            z = c1732106jc.LIZ;
        } else {
            z = true;
        }
        this.y = z;
        if (z) {
            Eh(new C06A7(false, false, false, !this.F, 15), false);
        } else {
            setVisibility(false);
        }
    }

    public final void Kh(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.yse);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            Room room = this.u;
            if (room == null) {
                Intrinsics.throwUninitializedPropertyAccessException("room");
                room = null;
            }
            RoomAuthStatus roomAuthStatus = room.getRoomAuthStatus();
            int i = 0;
            if ((roomAuthStatus != null && !roomAuthStatus.isEnableLandscapeChat()) || InterfaceC1584170rDY.LJI.LIZ().booleanValue() || Ah() || z) {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
    }

    public final void onEvent(UserProfileEvent userProfileEvent) {
        if (userProfileEvent == null) {
            return;
        }
        Eh(new C06A7(!this.F, false, false, false, 30), false);
    }

    public final void xh(int i) {
        if (!InterfaceC1584170rDY.LJI.LIZ().booleanValue() && i == 0) {
            this.dataCenter.lambda$put$1("data_landscape_left_bottom_banner_visible", Boolean.TRUE);
        } else {
            if (i != 8) {
                return;
            }
            this.dataCenter.lambda$put$1("data_landscape_left_bottom_banner_visible", Boolean.FALSE);
        }
    }

    public final void onEvent(C944710aaA c944710aaA) {
        if (c944710aaA == null) {
            return;
        }
        Eh(new C06A7(!this.F, false, false, false, 30), false);
    }

    public final void Ig(boolean z) {
        Integer num;
        int height;
        for (Map.Entry entry : ((LinkedHashMap) this.f).entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            float fFloatValue = ((Number) entry.getValue()).floatValue();
            int[] iArr = new int[2];
            View viewVh = vh(this.p, iIntValue);
            if (viewVh != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(viewVh, iArr);
            }
            int iIntValue2 = 0;
            if (this.q.get(iIntValue) == null) {
                int portraitWidth = ScreenUtils.getPortraitWidth();
                int i = iArr[1];
                View viewVh2 = vh(this.p, iIntValue);
                if (viewVh2 != null) {
                    height = viewVh2.getHeight();
                } else {
                    height = 0;
                }
                this.q.put(iIntValue, Integer.valueOf((portraitWidth - (i + height)) - C1621630sBy.LIZJ(fFloatValue)));
            }
            View viewVh3 = vh(this.p, iIntValue);
            if (z && (num = this.q.get(iIntValue)) != null) {
                iIntValue2 = num.intValue();
            }
            translateY(viewVh3, iIntValue2);
        }
    }

    public final void onEvent(WannaSendGiftEvent wannaSendGiftEvent) {
        if (wannaSendGiftEvent == null) {
            return;
        }
        Eh(new C06A7(!this.F, false, false, false, 30), false);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fb  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget.onChanged(java.lang.Object):void");
    }

    public final void onEvent(C1805406vR c1805406vR) {
        if (!((Boolean) this.z.getValue()).booleanValue()) {
            uh().d.setValue(Boolean.TRUE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEvent(X.C1722006hz r18) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget.onEvent(X.06hz):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r10) {
        /*
            Method dump skipped, instructions count: 742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget.onLoad(java.lang.Object[]):void");
    }

    public final void onEvent(C06OV event) {
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C1646530sq8.LIZ.getValue().LJ()) {
            if (event.LIZ) {
                i = 0;
            } else {
                i = 8;
            }
            Ih(i, true, false);
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ysi);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        if (event.LIZ) {
            UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        } else {
            UtilityKotlinExtentionsKt.LJIJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }

    public final void translateY(View view, int i) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (duration = viewPropertyAnimatorAnimate.setDuration(this.d)) != null && (viewPropertyAnimatorTranslationY = duration.translationY(i)) != null) {
            viewPropertyAnimatorTranslationY.start();
        }
    }

    public final View vh(SparseArray<View> sparseArray, int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (sparseArray == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = sparseArray.get(i)) == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, i);
            if (sparseArray != null) {
                sparseArray.put(i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void Eh(C06A7 c06a7, boolean z) {
        if (!isAlive()) {
            return;
        }
        th();
        if (Ah()) {
            return;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_is_hiding_landscape_buttons", Boolean.valueOf(!z));
        }
        uh().b.setValue(Lg(z, c06a7.LIZIZ, c06a7.LIZJ));
        Room room = this.u;
        if (room == null) {
            Intrinsics.throwUninitializedPropertyAccessException("room");
            room = null;
        }
        if (room.isMediaRoom()) {
            Dh(c06a7, z);
        } else {
            Ch(c06a7, z);
        }
        s01();
        wh(c06a7, z);
    }

    public final void wh(C06A7 c06a7, boolean z) {
        if (InterfaceC1584170rDY.LJI.LIZ().booleanValue()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.wl);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.n9b);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.n9c);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                return;
            }
            return;
        }
        if (c06a7.LIZJ && !z) {
            return;
        }
        if (C1623206Hb.LIZ(this.v) == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.wl);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
                return;
            }
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.wl);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
    }

    public final void Dh(C06A7 c06a7, boolean z) {
        IVisibilityControlService iVisibilityControlServiceProvideVisibilityControlService;
        this.k = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("设置Landscape中view的显隐，同步控制LiveVisibilityControl中的visible值为");
        sb.append(z);
        ALogger.d("visibilityControlTag", StringBuilderCache.release(sb));
        IVisibilityControlBrickService iVisibilityControlBrickService = (IVisibilityControlBrickService) ServiceManager.getService(IVisibilityControlBrickService.class);
        if (iVisibilityControlBrickService != null && (iVisibilityControlServiceProvideVisibilityControlService = iVisibilityControlBrickService.provideVisibilityControlService(this.dataCenter)) != null) {
            iVisibilityControlServiceProvideVisibilityControlService.setVisibilityStatus(z);
        }
        int i = 0;
        if (!z) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.x_2_res_0x7f0a9e9e);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.x_3_res_0x7f0a9e9f);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.n9c);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.n9b);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.n86);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
            }
            wh(c06a7, z);
        } else {
            if (!this.F) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.x_2_res_0x7f0a9e9e);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(0);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.x_3_res_0x7f0a9e9f);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(0);
                }
            }
            if (this.F) {
                return;
            }
        }
        Jg(c06a7, !z);
        Ig(!z);
        Kg(c06a7, !z);
        if (!z) {
            i = 8;
        }
        Fh(i);
        if (zh()) {
            Kh(this.F);
        }
        wh(c06a7, z);
    }

    public final void Jg(C06A7 c06a7, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int height;
        int iLIZJ;
        for (int i : this.h) {
            Lh(0, c06a7);
            if (i != R.id.vu1 && i != R.id.b_b) {
                iLIZJ = C1621630sBy.LIZJ(100.0f);
            } else {
                Integer value = C1546005uh.LIZ.getValue();
                if (value != null && value.intValue() == 1) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.vu1);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.b_b);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
                } else {
                    height = 0;
                }
                iLIZJ = height + C1621630sBy.LIZJ(84.0f);
            }
            View viewVh = vh(this.o, i);
            if (!z) {
                iLIZJ = 0;
            }
            translateY(viewVh, iLIZJ);
        }
        if (z) {
            if (((Boolean) this.z.getValue()).booleanValue()) {
                uh().d.setValue(Boolean.FALSE);
                return;
            }
            if (c06a7.LJ) {
                uh().d.setValue(Boolean.TRUE);
            }
            if (c06a7.LIZ) {
                return;
            }
            uh().d.setValue(Boolean.FALSE);
            return;
        }
        uh().d.setValue(Boolean.TRUE);
    }

    public final void Lh(int i, C06A7 c06a7) {
        Object tag;
        ToolbarButton toolbarButton;
        ViewGroup viewGroup;
        ToolbarButton toolbarButton2;
        if (i == 8) {
            ((ArrayList) this.r).clear();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ej);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ej)).getChildAt(i2);
                    if (childAt.getVisibility() != 8) {
                        Object tag2 = childAt.getTag();
                        if ((!c06a7.LIZ || (!CollectionsKt___CollectionsKt.contains(G, tag2) && tag2 != ToolbarButton.GIFT)) && (!c06a7.LIZLLL || tag2 != ToolbarButton.INTERACTION)) {
                            ((ArrayList) this.r).add(childAt);
                            if (tag2 == ToolbarButton.INTERACTION) {
                                C1673506aA.LJFF().LIZLLL(ToolbarButton.INTERACTION, new C04T6(8));
                            } else if ((tag2 instanceof ToolbarButton) && (toolbarButton2 = (ToolbarButton) tag2) != null) {
                                C1673506aA.LJFF().LIZ(toolbarButton2.extended());
                            }
                        }
                    }
                }
                return;
            }
            return;
        }
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view != null) {
                tag = view.getTag();
            } else {
                tag = null;
            }
            if ((tag instanceof ToolbarButton) && (toolbarButton = (ToolbarButton) tag) != null) {
                C078V c078vLJFF = C1673506aA.LJFF();
                if ((c078vLJFF instanceof C078V) && c078vLJFF != null && c078vLJFF.LJIILIIL(toolbarButton) != null) {
                    if (toolbarButton == ToolbarButton.INTERACTION) {
                        C1673506aA.LJFF().LIZLLL(ToolbarButton.INTERACTION, new C04T6(i));
                    } else if (toolbarButton == ToolbarButton.COMMERCE) {
                        C1673506aA.LJFF().LIZLLL(ToolbarButton.COMMERCE, new C04T6(i));
                    } else {
                        C1673506aA.LJFF().LIZ(toolbarButton.extended());
                    }
                }
            }
        }
    }

    public final void Ch(C06A7 c06a7, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        IVisibilityControlService iVisibilityControlServiceProvideVisibilityControlService;
        if (!isViewValid()) {
            return;
        }
        if (z) {
            this.x = System.currentTimeMillis();
            this.w++;
        } else if (this.x != 0) {
            this.C += System.currentTimeMillis() - this.x;
            this.x = 0L;
        }
        if (((Boolean) this.B.getValue()).booleanValue() && !c06a7.LIZIZ && this.j == z) {
            return;
        }
        this.j = z;
        IVisibilityControlBrickService iVisibilityControlBrickService = (IVisibilityControlBrickService) ServiceManager.getService(IVisibilityControlBrickService.class);
        if (iVisibilityControlBrickService != null && (iVisibilityControlServiceProvideVisibilityControlService = iVisibilityControlBrickService.provideVisibilityControlService(this.dataCenter)) != null) {
            iVisibilityControlServiceProvideVisibilityControlService.setVisibilityStatus(z);
        }
        if (z && this.F) {
            return;
        }
        int[] iArr = this.g;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (int i2 : iArr) {
            if (!LandscapeNewStyleUtils.LIZIZ() || i2 != R.id.n9c) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            int i3 = 8;
            if (!it.hasNext()) {
                break;
            }
            View viewVh = vh(this.f6421m, ((Number) it.next()).intValue());
            if (viewVh != null) {
                if (z) {
                    i3 = 0;
                }
                viewVh.setVisibility(i3);
            }
        }
        if (!z) {
            i = 8;
        }
        Lh(i, c06a7);
        Hh();
        Jg(c06a7, !z);
        Ig(!z);
        Kg(c06a7, !z);
        Fh(i);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            Object obj = dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ((Boolean) obj).booleanValue();
        }
        Room room = this.u;
        if (room == null) {
            Intrinsics.throwUninitializedPropertyAccessException("room");
            room = null;
        }
        if (room.isMediaRoom() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.n9c)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        wh(c06a7, z);
        if (c06a7.LIZIZ && ((Boolean) this.A.getValue()).booleanValue()) {
            this.dataCenter.lambda$put$1("data_landscape_right_card_visible_from_lock", Boolean.valueOf(z));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Kg(X.C06A7 r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget.Kg(X.06A7, boolean):void");
    }

    public final C06FD Lg(boolean z, boolean z2, boolean z3) {
        int contentViewHeight;
        float fLJIIIZ;
        float fLJIIIZ2 = UtilityKotlinExtentionsKt.LJIIIZ(60.0f);
        WidgetInfo widgetInfo = getWidgetInfo(C1614890s16.class);
        if (widgetInfo != null) {
            contentViewHeight = widgetInfo.getContentViewHeight();
        } else {
            contentViewHeight = 0;
        }
        Room room = this.u;
        if (room == null) {
            Intrinsics.throwUninitializedPropertyAccessException("room");
            room = null;
        }
        if (room.isMediaRoom()) {
            fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(100.0f);
        } else {
            fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(92.0f);
        }
        return new C06FD(z, z2, fLJIIIZ2, fLJIIIZ + contentViewHeight, z3);
    }

    public LandscapeVisibilityControllerWidget(View rootView, C06OO c06oo, InterfaceC1144304Sw<LandscapeRootViewChangeManager> landscapeRootViewChangeManagerGetter) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(landscapeRootViewChangeManagerGetter, "landscapeRootViewChangeManagerGetter");
        this.a = rootView;
        this.b = c06oo;
        this.c = landscapeRootViewChangeManagerGetter;
        this.d = 200L;
        this.e = SetsKt__SetsKt.mutableSetOf(Integer.valueOf(R.id.o32), Integer.valueOf(R.id.j_r_res_0x7f0a460c));
        this.f = new LinkedHashMap();
        this.g = new int[]{R.id.n9c, R.id.n9b, R.id.n86, R.id.wl, R.id.n7y, R.id.wx7};
        this.h = new int[]{R.id.n7x, R.id.vu1, R.id.b_b, R.id.wx7, R.id.u2j};
        this.i = SetsKt__SetsKt.mutableSetOf(Integer.valueOf(R.id.z2u), Integer.valueOf(R.id.n87), Integer.valueOf(R.id._0sd_res_0x7f0aae5c), Integer.valueOf(R.id._02d_res_0x7f0aaff1), Integer.valueOf(R.id._0y4_res_0x7f0aaf6c), Integer.valueOf(R.id.n9c), Integer.valueOf(R.id.n9a), Integer.valueOf(R.id.pk5), Integer.valueOf(R.id.n9b), Integer.valueOf(R.id.n86), Integer.valueOf(R.id.wl), Integer.valueOf(R.id.o_h_res_0x7f0a65d3), Integer.valueOf(R.id._1ew_res_0x7f0ab284), Integer.valueOf(R.id._1ez_res_0x7f0ab287), Integer.valueOf(R.id._1e1_res_0x7f0ab289), Integer.valueOf(R.id._1e2_res_0x7f0ab28a), Integer.valueOf(R.id._1e3_res_0x7f0ab28b), Integer.valueOf(R.id._1e4_res_0x7f0ab28c), Integer.valueOf(R.id._1e0_res_0x7f0ab288), Integer.valueOf(R.id.k0o), Integer.valueOf(R.id.n84), Integer.valueOf(R.id.vx1));
        this.j = true;
        this.k = true;
        this.l = new SparseArray<>();
        this.f6421m = new SparseArray<>();
        this.n = new SparseArray<>();
        this.o = new SparseArray<>();
        this.p = new SparseArray<>();
        this.q = new SparseArray<>();
        this.r = new ArrayList();
        this.y = true;
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(255));
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(254));
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(253));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 324));
        this.E = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ih(int r17, boolean r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeVisibilityControllerWidget.Ih(int, boolean, boolean):void");
    }
}
