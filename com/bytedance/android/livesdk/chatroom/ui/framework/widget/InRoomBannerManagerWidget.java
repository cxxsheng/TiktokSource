package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.C1534105sm;
import X.C1543505uI;
import X.C1546005uh;
import X.C1572805z1;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C277990AoE;
import X.InterfaceC1540405tn;
import X.InterfaceC1543605uJ;
import X.InterfaceC1554905w8;
import X.InterfaceC1558805wl;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.banner.InRoomBannerManager;
import com.bytedance.android.livesdk.chatroom.event.VisibilityChangeEvent;
import com.bytedance.android.livesdk.chatroom.ui.framework.IComponentAbilityKt;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class InRoomBannerManagerWidget extends MiddlewareRoomWidget implements InterfaceC1543605uJ, Observer<KVData> {
    public InterfaceC1540405tn a;
    public InterfaceC1558805wl b;
    public InRoomBannerManager c;
    public final CompositeDisposable d = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    public final Room getRoom() {
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null) {
            return interfaceC1540405tn.getRoom();
        }
        return null;
    }

    @Override // X.InterfaceC1543605uJ
    public final void fetch() {
        Room room;
        if (this.c != null && (room = getRoom()) != null) {
            long id = room.getId();
            InRoomBannerManager inRoomBannerManager = this.c;
            if (inRoomBannerManager != null) {
                InRoomBannerManager.LIZJ(inRoomBannerManager, id, true);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        int iIntValue;
        super.onResume();
        InRoomBannerManager inRoomBannerManager = this.c;
        if (inRoomBannerManager != null) {
            Integer numValueOf = Integer.valueOf(DouPlusUtil.LJIIIIZZ(this.dataCenter));
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
            inRoomBannerManager.e = iIntValue;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null) {
            C1572805z1.LJIILL(componentContext, InterfaceC1543605uJ.class);
        }
        if (!this.d.isDisposed()) {
            this.d.dispose();
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.a = null;
        this.b = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        int iIntValue;
        PropertyOwner propertyOwnerIL;
        Disposable disposableSubscribe;
        PropertyOwner loadState;
        Disposable disposableLIZLLL;
        Long lValueOf;
        InterfaceC918970Zue interfaceC918970Zue;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null) {
            C1572805z1.LJIILJJIL(componentContext, InterfaceC1543605uJ.class, this);
        }
        this.a = C1572805z1.LIZIZ(getComponentContext());
        this.b = C1572805z1.LJI(getComponentContext());
        InRoomBannerManager inRoomBannerManager = new InRoomBannerManager(this);
        this.c = inRoomBannerManager;
        Integer numValueOf = Integer.valueOf(DouPlusUtil.LJIIIIZZ(this.dataCenter));
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        inRoomBannerManager.e = iIntValue;
        InRoomBannerManager inRoomBannerManager2 = this.c;
        if (inRoomBannerManager2 != null) {
            Room room = getRoom();
            if (room != null) {
                lValueOf = Long.valueOf(room.getId());
            } else {
                lValueOf = null;
            }
            Observable observableLJFF = inRoomBannerManager2.LJFF(0, lValueOf);
            if (observableLJFF != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableLJFF.as(C1634230sWI.LJFF(this))) != null) {
                interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 497), 266));
            }
        }
        InterfaceC1554905w8 interfaceC1554905w8LIZ = C1572805z1.LIZ(getComponentContext());
        if (interfaceC1554905w8LIZ != null && (loadState = interfaceC1554905w8LIZ.getLoadState()) != null && (disposableLIZLLL = IComponentAbilityKt.LIZLLL(loadState, new ALambdaS834S0100000_3(this, 227))) != null) {
            RxUtilKt.LIZIZ(disposableLIZLLL, this.d);
        }
        this.dataCenter.lambda$put$1("data_in_room_banner_manager", this.c);
        DataCenter dataCenter = this.dataCenter;
        dataCenter.observe("data_room_banner_status", this);
        dataCenter.observe("data_right_bottom_banner_container_show", this);
        dataCenter.observe("data_right_bottom_banner_show", this);
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && (propertyOwnerIL = interfaceC1540405tn.IL()) != null && (disposableSubscribe = propertyOwnerIL.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 496), 266))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.d);
        }
    }

    public final boolean Ig(boolean z) {
        Room room;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.LP0()) {
            return z;
        }
        if (z) {
            if (C277990AoE.LIZLLL(this.dataCenter) || (getRoom() != null && (room = getRoom()) != null && room.isMediaRoom())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        Integer value;
        Integer value2;
        VisibilityChangeEvent visibilityChangeEvent;
        InterfaceC1540405tn interfaceC1540405tn;
        boolean z;
        View viewQa1;
        int i;
        C1631206Kd c1631206KdLIZ;
        Room room;
        Room room2;
        RoomAuthStatus roomAuthStatus;
        View viewQa12;
        int i2;
        KVData kVData = (KVData) obj;
        if (isViewValid()) {
            View viewGm0 = null;
            if (kVData != null) {
                key = kVData.getKey();
            } else {
                key = null;
            }
            if (!TextUtils.isEmpty(key) && kVData != null && kVData.getData() != null) {
                String key2 = kVData.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "getKey(...)");
                int iHashCode = key2.hashCode();
                if (iHashCode != 297505362) {
                    int i3 = 0;
                    if (iHashCode != 1446063636) {
                        if (iHashCode == 2085465782 && key2.equals("data_room_banner_status") && (interfaceC1540405tn = this.a) != null && interfaceC1540405tn.Qj0()) {
                            if (getRoom() != null && (room = getRoom()) != null && room.getRoomAuthStatus() != null && (room2 = getRoom()) != null && (roomAuthStatus = room2.getRoomAuthStatus()) != null && roomAuthStatus.enableBanner()) {
                                z = true;
                                InterfaceC1558805wl interfaceC1558805wl = this.b;
                                if (interfaceC1558805wl != null) {
                                    viewQa12 = interfaceC1558805wl.Qa1();
                                } else {
                                    viewQa12 = null;
                                }
                                if (Ig(true)) {
                                    i2 = 0;
                                } else {
                                    i2 = 4;
                                }
                                UIUtils.setViewVisibility(viewQa12, i2);
                                InterfaceC1558805wl interfaceC1558805wl2 = this.b;
                                if (interfaceC1558805wl2 != null) {
                                    viewGm0 = interfaceC1558805wl2.Gm0();
                                }
                                if (!Ig(true)) {
                                    i3 = 4;
                                }
                                UIUtils.setViewVisibility(viewGm0, i3);
                                this.dataCenter.lambda$put$1("cmd_refresh_bottom_right_banner_content", "");
                            } else {
                                z = false;
                                InterfaceC1558805wl interfaceC1558805wl3 = this.b;
                                if (interfaceC1558805wl3 != null) {
                                    viewQa1 = interfaceC1558805wl3.Qa1();
                                } else {
                                    viewQa1 = null;
                                }
                                if (Ig(false)) {
                                    i = 0;
                                } else {
                                    i = 4;
                                }
                                UIUtils.setViewVisibility(viewQa1, i);
                                InterfaceC1558805wl interfaceC1558805wl4 = this.b;
                                if (interfaceC1558805wl4 != null) {
                                    viewGm0 = interfaceC1558805wl4.Gm0();
                                }
                                if (!Ig(false)) {
                                    i3 = 4;
                                }
                                UIUtils.setViewVisibility(viewGm0, i3);
                            }
                            DataCenter dataCenter = this.dataCenter;
                            if (dataCenter != null && (c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(dataCenter.hashCode()))) != null) {
                                c1631206KdLIZ.LIZIZ(new C1534105sm(z));
                            }
                            C1543505uI.LIZIZ(this.dataCenter, "DATA_ROOM_BANNER_STATUS");
                            return;
                        }
                        return;
                    }
                    if (!key2.equals("data_right_bottom_banner_show") || (value2 = C1546005uh.LIZ.getValue()) == null || value2.intValue() != 0 || !(kVData.getData() instanceof VisibilityChangeEvent) || (visibilityChangeEvent = (VisibilityChangeEvent) kVData.getData()) == null || visibilityChangeEvent.fromWho != 0) {
                        return;
                    }
                    C1543505uI.LIZJ(this.dataCenter, "DATA_RIGHT_BOTTOM_BANNER_SHOW");
                    return;
                }
                if (!key2.equals("data_right_bottom_banner_container_show") || (value = C1546005uh.LIZ.getValue()) == null || value.intValue() != 1) {
                    return;
                }
                C1543505uI.LIZIZ(this.dataCenter, "DATA_RIGHT_BOTTOM_BANNER_CONTAINER_SHOW");
            }
        }
    }
}
