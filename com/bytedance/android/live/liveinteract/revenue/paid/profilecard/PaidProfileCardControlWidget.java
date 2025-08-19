package com.bytedance.android.live.liveinteract.revenue.paid.profilecard;

import X.AbstractC1625090sHY;
import X.C06NX;
import X.C07YC;
import X.C0AZW;
import X.C0AZX;
import X.C0C3E;
import X.C1624910sHG;
import X.C1624930sHI;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.C21248617yr;
import X.C269250Aa8;
import X.C292570BSa;
import X.C293010BTs;
import X.C297740Bez;
import X.C297750Bf0;
import X.InterfaceC1162704Zy;
import X.InterfaceC1681406bR;
import X.InterfaceC1702506eq;
import X.InterfaceC297760Bf1;
import Y.AConsumerS94S0100000_6;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS58S0100100_32;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PaidProfileCardControlWidget extends MiddlewareRoomWidget implements C0AZX, InterfaceC1681406bR, Observer<KVData> {
    public boolean a;
    public IRoom b;
    public C0AZW c;
    public boolean d;
    public Disposable e;
    public C293010BTs f;
    public Disposable g;
    public AbstractC1625090sHY h;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1681406bR
    public final boolean kb() {
        return this.d;
    }

    @Override // X.C0AZX
    public final void Ap() {
        if (this.d) {
            cg();
        }
    }

    @Override // X.InterfaceC1681406bR
    public final void N2() {
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if ((c0c3eLIZ != null && c0c3eLIZ.dh()) || C292570BSa.LIZ().LJLJJLL(32)) {
            return;
        }
        Ap();
    }

    @Override // X.C0AZX, X.InterfaceC1681406bR
    public final void cg() {
        InterfaceC1162704Zy<C269250Aa8> interfaceC1162704ZyZk1;
        if (C07YC.LIZJ()) {
            AbstractC1625090sHY abstractC1625090sHY = this.h;
            if (abstractC1625090sHY != null) {
                abstractC1625090sHY.dismiss();
                return;
            }
            return;
        }
        if (!this.d) {
            return;
        }
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ != null) {
            c0c3eLIZ.Vg(this.f);
        }
        C297740Bez.e.getClass();
        C297740Bez c297740BezLIZ = C297750Bf0.LIZ();
        if (c297740BezLIZ != null && (interfaceC1162704ZyZk1 = c297740BezLIZ.Zk1()) != null) {
            interfaceC1162704ZyZk1.setValue(null);
        }
        this.f = null;
        this.d = false;
        this.e = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C0AZW c0azw = this.c;
        if (c0azw != null) {
            c0azw.detachView();
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.g;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.g = null;
        this.dataCenter.removeObserver(this);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        boolean zBooleanValue;
        super.onCreate();
        Boolean bool = (Boolean) this.dataCenter.get("data_is_anchor");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.a = zBooleanValue;
        Object obj = this.dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        ((Boolean) obj).booleanValue();
        this.b = (IRoom) this.dataCenter.get("data_room", (String) C21248617yr.LIZLLL(IRoom.class));
        C0AZW c0azw = new C0AZW(this.b, this.a);
        this.c = c0azw;
        c0azw.attachView(this);
        Pair pairLIZ = C183P.LIZ(PaidProfileCardControlWidget$onCreate$pair$1.INSTANCE);
        C297740Bez c297740Bez = (C297740Bez) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c297740Bez.b.LIZ(c297740Bez, C297740Bez.f[0])).LIZLLL(this);
        C183Q.LIZ(InterfaceC297760Bf1.class, (C1627510sLS) pairLIZ.getFirst());
        this.g = (Disposable) pairLIZ.getSecond();
        this.dataCenter.observe("data_promotion_right_card_container_show", this);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C0AZW c0azw;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            if ((Intrinsics.areEqual(kVData.getKey(), "data_bottom_right_state") || Intrinsics.areEqual(kVData.getKey(), "data_promotion_right_card_container_show")) && (c0azw = this.c) != null && c0azw.LJJJJLI()) {
                Ap();
            }
        }
    }

    @Override // X.C0AZX
    public final void KN(C269250Aa8 data) {
        ViewGroup viewGroup;
        InterfaceC1162704Zy<C269250Aa8> interfaceC1162704ZyZk1;
        C1624910sHG c1624910sHGLIZIZ;
        C06NX c06nxCardBuilder;
        C1624930sHI c1624930sHILIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.d) {
            return;
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        Widget widgetZg = null;
        if (C07YC.LIZJ()) {
            IMiddlewareMsgWindowService iMiddlewareMsgWindowService = (IMiddlewareMsgWindowService) ServiceManager.getService(IMiddlewareMsgWindowService.class);
            if (iMiddlewareMsgWindowService != null && (c06nxCardBuilder = iMiddlewareMsgWindowService.cardBuilder()) != null && (c1624930sHILIZ = c06nxCardBuilder.LIZ(new ALambdaS58S0100100_32(this, ImSdkSlowDbOpCostLimitSettings.DEFAULT, 2))) != null) {
                c1624910sHGLIZIZ = c1624930sHILIZ.LIZIZ();
            } else {
                c1624910sHGLIZIZ = null;
            }
            this.h = c1624910sHGLIZIZ;
        }
        if (!this.d) {
            C297740Bez.e.getClass();
            C297740Bez c297740BezLIZ = C297750Bf0.LIZ();
            if (c297740BezLIZ != null && (interfaceC1162704ZyZk1 = c297740BezLIZ.Zk1()) != null) {
                interfaceC1162704ZyZk1.setValue(data);
            }
            C0C3E c0c3eLIZ = C292570BSa.LIZ();
            if (c0c3eLIZ != null) {
                widgetZg = c0c3eLIZ.Zg();
            }
            this.f = (C293010BTs) widgetZg;
            if (C07YC.LIZJ()) {
                C293010BTs c293010BTs = this.f;
                if (c293010BTs != null && (viewGroup = c293010BTs.containerView) != null) {
                    UtilityKotlinExtentionsKt.LJIJI(viewGroup);
                }
                AbstractC1625090sHY abstractC1625090sHY = this.h;
                if (abstractC1625090sHY != null) {
                    abstractC1625090sHY.show();
                }
            } else {
                this.d = true;
            }
        }
        if (!C07YC.LIZJ()) {
            this.e = Observable.timer(ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 343), 166));
        }
    }
}
