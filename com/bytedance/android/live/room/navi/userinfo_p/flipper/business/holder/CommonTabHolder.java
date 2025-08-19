package com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder;

import X.C1612310rww;
import X.C1613010ry4;
import X.C1613940rzZ;
import X.InterfaceC1612340rwz;
import X.InterfaceC1613350ryc;
import X.InterfaceC1613910rzW;
import X.InterfaceC1613920rzX;
import android.view.View;
import android.view.ViewParent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.room.navi.userinfo.model.TabLabelType;
import com.bytedance.android.live.room.navi.userinfo_p.UserInfoContextExtKt;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.executor.AudienceCommonNextTabExecutor;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.core.BaseTabFlipper;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorTabLabel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public abstract class CommonTabHolder implements InterfaceC1613920rzX {
    public static final /* synthetic */ int g = 0;
    public IRoom a;
    public final DataCenter b;
    public final View c;
    public int d;
    public final IMessageManager e;
    public final CompositeDisposable f;

    @Override // X.InterfaceC1613920rzX
    public boolean LIZLLL(InterfaceC1613350ryc interfaceC1613350ryc) {
        return false;
    }

    public void LJII(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
    }

    public abstract void LJIIIZ(C1613010ry4 c1613010ry4);

    public void LJIIJ() {
    }

    public void LJIIL() {
    }

    @Override // X.InterfaceC1613920rzX
    public int LIZIZ() {
        return this.d;
    }

    @Override // X.InterfaceC1613920rzX
    public final View getItemView() {
        return this.c;
    }

    @Override // X.InterfaceC1613920rzX
    public C1613940rzZ LIZ() {
        return new C1613940rzZ();
    }

    @Override // X.InterfaceC1613920rzX
    public boolean LJ() {
        return DataCenterMiddlewareExKt.isMiddlewareAnchor(this.b, false);
    }

    @Override // X.InterfaceC1613920rzX
    public InterfaceC1613910rzW LJFF() {
        return new AudienceCommonNextTabExecutor();
    }

    public void LJIILJJIL() {
        this.f.clear();
    }

    public final void LJIIJJI() {
        LJIIJ();
        InterfaceC1612340rwz interfaceC1612340rwzLIZ = C1612310rww.LIZ(this.b);
        if (interfaceC1612340rwzLIZ != null) {
            LJIIIIZZ(UserInfoContextExtKt.LIZIZ(interfaceC1612340rwzLIZ.Ra0(), new ALambdaS916S0100000_32(this, 97)));
            LJIIIIZZ(UserInfoContextExtKt.LIZIZ(interfaceC1612340rwzLIZ.nK0(), new ALambdaS916S0100000_32(this, 98)));
            LJIIIIZZ(UserInfoContextExtKt.LIZIZ(interfaceC1612340rwzLIZ.iC(), new ALambdaS916S0100000_32(this, 99)));
            LJIIIIZZ(UserInfoContextExtKt.LIZIZ(interfaceC1612340rwzLIZ.FY(), new ALambdaS916S0100000_32(this, 100)));
            return;
        }
        ALogger.e("CommonTabHolder", "UserInfoWidgetLifecycleContext获取为null");
    }

    @Override // X.InterfaceC1613920rzX
    public void LIZJ(int i) {
        this.d = i;
    }

    public void LJIILIIL(IRoom iRoom) {
        this.a = iRoom;
    }

    public final void LJIIIIZZ(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.f.add(disposable);
    }

    public final void LJIILL(final String tagType) {
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        TimonTransmit.android_view_View_post(this.c, new Runnable() { // from class: X.0rx2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iLJFF;
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("tag_type", tagType);
                CommonTabHolder commonTabHolder = this;
                Intrinsics.checkNotNullParameter(commonTabHolder, "<this>");
                ViewParent parent = commonTabHolder.getItemView().getParent();
                while (true) {
                    if (parent != null) {
                        if (parent instanceof BaseTabFlipper) {
                            iLJFF = ((BaseTabFlipper) parent).LJFF(commonTabHolder.getItemView());
                            break;
                        }
                        parent = parent.getParent();
                    } else {
                        iLJFF = -1;
                        break;
                    }
                }
                pairArr[1] = TuplesKt.to("tag_order", String.valueOf(iLJFF + 1));
                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                this.LJII(mapMutableMapOf);
                middlewareLiveLoggerInst.sendLog("livesdk_tag_show", mapMutableMapOf, C274780Aj3.class, IRoom.class);
            }
        });
    }

    public final void LJI(Map<String, String> map) {
        AnchorTabLabel anchorTabLabel;
        Intrinsics.checkNotNullParameter(map, "map");
        IRoom iRoom = this.a;
        if (iRoom != null && (anchorTabLabel = iRoom.getAnchorTabLabel()) != null) {
            int iIntValue = Integer.valueOf(anchorTabLabel.type).intValue();
            if (iIntValue == TabLabelType.QualityGeek.value) {
                map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
            }
            map.put("tag_name", String.valueOf(iIntValue));
        }
    }

    public CommonTabHolder(DataCenter dataCenter, View itemView, IRoom iRoom) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = iRoom;
        this.b = dataCenter;
        this.c = itemView;
        this.e = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        this.f = new CompositeDisposable();
    }
}
