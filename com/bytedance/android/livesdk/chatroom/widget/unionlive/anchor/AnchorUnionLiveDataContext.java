package com.bytedance.android.livesdk.chatroom.widget.unionlive.anchor;

import X.C1606420rnR;
import X.C1627510sLS;
import X.C1634230sWI;
import X.C1654906Tg;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1646006Pv;
import X.InterfaceC1702406ep;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.GuestAnchor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.UnionLiveInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.live.datacontext.ConstantKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS226S0300000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public final class AnchorUnionLiveDataContext extends C1627510sLS implements InterfaceC1646006Pv {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE c = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE d = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));

    @Override // X.InterfaceC1646006Pv
    /* renamed from: Zk1, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1162204Zt<Boolean> Am0() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, e[1]);
    }

    public final InterfaceC1702406ep<Map<Integer, String>> al1() {
        return (InterfaceC1702406ep) this.d.LIZ(this, e[2]);
    }

    @Override // X.InterfaceC1646006Pv
    public final InterfaceC1702406ep<Boolean> getEnable() {
        return (InterfaceC1702406ep) this.b.LIZ(this, e[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AnchorUnionLiveDataContext.class, "enable", "getEnable()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AnchorUnionLiveDataContext.class, "authorized", "getAuthorized()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AnchorUnionLiveDataContext.class, "schemaMap", "getSchemaMap()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void cl1(DataCenter dataCenter) {
        if (dataCenter == null || getEnable().hasValue()) {
            return;
        }
        Room room = DataCenterExtensionsKt.room(dataCenter);
        IUnionLiveApi.LIZ.getClass();
        Object service = LiveClient.get().getService(IUnionLiveApi.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        String ownerUserIdString = room.getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        ((InterfaceC918970Zue) ((IUnionLiveApi) service).getUnionLiveAccess(ownerUserIdString, room.getId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(dataCenter.lifecycleOwner))).LIZJ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 735), 492), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(460), 492));
    }

    public final void bl1(Context context, String str) {
        if (str == null) {
            return;
        }
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, str);
    }

    @Override // X.InterfaceC1646006Pv
    public final void ZF(Context context, DataCenter dataCenter) {
        List<GuestAnchor> list;
        Intrinsics.checkNotNullParameter(context, "context");
        if (dataCenter == null) {
            return;
        }
        Room room = DataCenterExtensionsKt.room(dataCenter);
        UnionLiveInfo unionLiveInfo = room.unionLiveInfo;
        boolean z = false;
        if (unionLiveInfo != null && unionLiveInfo.isOgcUnion()) {
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, C1654906Tg.LIZ(dataCenter));
            return;
        }
        if (Am0().getValue().booleanValue() && al1().hasValue()) {
            if (unionLiveInfo != null && (list = unionLiveInfo.guestAnchors) != null && (!list.isEmpty())) {
                z = true;
            }
            String str = null;
            if (!z) {
                Map<Integer, String> value = al1().getValue();
                if (value != null) {
                    str = value.get(2);
                }
                bl1(context, str);
                return;
            }
            Map<Integer, String> value2 = al1().getValue();
            if (value2 != null) {
                str = value2.get(3);
            }
            bl1(context, str);
            return;
        }
        IUnionLiveApi.LIZ.getClass();
        Object service = LiveClient.get().getService(IUnionLiveApi.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        String ownerUserIdString = room.getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        ((InterfaceC918970Zue) ((IUnionLiveApi) service).getUnionLiveAccess(ownerUserIdString, room.getId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(dataCenter.lifecycleOwner))).LIZJ(new AConsumerS91S0100000_3((Function1) new ALambdaS226S0300000_3(this, unionLiveInfo, context, 17), 492), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(459), 492));
    }
}
