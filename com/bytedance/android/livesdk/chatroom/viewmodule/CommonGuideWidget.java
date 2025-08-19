package com.bytedance.android.livesdk.chatroom.viewmodule;

import X.C0A7J;
import X.C1572805z1;
import X.C1633706Lc;
import X.C1779806rJ;
import X.InterfaceC1485280oe3;
import X.InterfaceC1542905uC;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.widget.CommonGuideDialog;
import com.bytedance.android.livesdk.viewmodel.CommonGuideViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes34.dex */
public final class CommonGuideWidget extends LiveWidget implements ViewModelProvider.Factory, InterfaceC1542905uC {
    public CommonGuideDialog a;
    public CommonGuideViewModel b;
    public Room c;
    public C0A7J d;
    public final CompositeDisposable e = new CompositeDisposable();

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a130";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    public final void Ig() {
        CommonGuideDialog commonGuideDialog = this.a;
        if (commonGuideDialog != null && commonGuideDialog.isShowing()) {
            commonGuideDialog.dismiss();
        }
        this.a = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        CommonGuideDialog commonGuideDialog = this.a;
        if (commonGuideDialog != null && commonGuideDialog.isShowing()) {
            commonGuideDialog.dismiss();
        }
        if (!this.e.isDisposed()) {
            this.e.dispose();
        }
        this.a = null;
        this.b = null;
        C1633706Lc.LIZLLL(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null) {
            C1572805z1.LJIILL(componentContext, InterfaceC1542905uC.class);
        }
    }

    public final Map<String, String> Jg() {
        Long lValueOf;
        String currentUserIdStr;
        String ownerUserIdString;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Pair[] pairArr = new Pair[4];
        Room room = this.c;
        Integer numValueOf = null;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("room_id", String.valueOf(lValueOf));
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        pairArr[1] = TuplesKt.to("user_id", String.valueOf(currentUserIdStr));
        Room room2 = this.c;
        if (room2 != null) {
            ownerUserIdString = room2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        pairArr[2] = TuplesKt.to("anchor_id", String.valueOf(ownerUserIdString));
        C0A7J c0a7j = this.d;
        if (c0a7j != null) {
            numValueOf = Integer.valueOf(c0a7j.a);
        }
        pairArr[3] = TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, String.valueOf(numValueOf));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        LayerContext componentContext;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            this.c = (Room) dataCenter.get("data_room", (String) null);
        }
        CommonGuideViewModel commonGuideViewModel = (CommonGuideViewModel) getViewModel(CommonGuideViewModel.class, this);
        this.b = commonGuideViewModel;
        if (commonGuideViewModel != null) {
            this.e.add(RxUtilKt.LIZLLL(commonGuideViewModel.a.LIZIZ).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS914S0100000_30(this, 1080), 351)));
        }
        if (C1572805z1.LJIILIIL(getComponentContext()) && (componentContext = getComponentContext()) != null) {
            C1572805z1.LJIILJJIL(componentContext, InterfaceC1542905uC.class, this);
        }
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new CommonGuideViewModel();
    }

    @Override // X.InterfaceC1542905uC
    public final void pP(C0A7J message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.d = message;
        CommonGuideViewModel commonGuideViewModel = this.b;
        if (commonGuideViewModel != null) {
            commonGuideViewModel.a.LIZ(new C1779806rJ(message));
        }
    }
}
