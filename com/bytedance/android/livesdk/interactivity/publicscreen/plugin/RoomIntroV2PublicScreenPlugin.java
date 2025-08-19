package com.bytedance.android.livesdk.interactivity.publicscreen.plugin;

import X.AbstractC1588240rK7;
import X.C0AQP;
import X.C0ATO;
import X.C0ATP;
import X.C12M5;
import X.C265080AKh;
import X.InterfaceC1585630rFu;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import Y.AConsumerS93S0100000_5;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.interactivity.api.PoiStoreInfoApi;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorLocationPoiInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.com.bytedance.android.livesdkapi.message.AppointmentInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public final class RoomIntroV2PublicScreenPlugin extends AbstractC1588240rK7 implements OnMessageListener {
    public static final /* synthetic */ int g = 0;
    public final DataCenter b;
    public final InterfaceC1591810rPs c;
    public final WeakReference<Context> d;
    public Disposable e;
    public final Lazy f;

    @Override // X.AbstractC1588240rK7
    public final void LJIILLIIL() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL = this.c.LJIIL();
        if (interfaceC1702406epLJIIL != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS889S0100000_5(this, 120));
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.AbstractC1588240rK7
    public final void LJIILL(InterfaceC1585630rFu publicScreenContext) {
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL = this.c.LJIIL();
        if (interfaceC1702406epLJIIL != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS889S0100000_5(this, 119));
        }
    }

    public final void LJIIZILJ(C265080AKh c265080AKh) {
        InterfaceC1702406ep<? extends C0ATP> interfaceC1702406epPz0;
        C0ATP value;
        ALogger.i("RoomIntroV2PublicScreenPlugin", "insert RoomIntroMessage");
        if (c265080AKh.isFromFirstRequest()) {
            c265080AKh.setIsFromFirstRequest(false);
        }
        c265080AKh.o = true;
        InterfaceC1585630rFu interfaceC1585630rFuLJIILJJIL = LJIILJJIL();
        if (interfaceC1585630rFuLJIILJJIL != null && (interfaceC1702406epPz0 = interfaceC1585630rFuLJIILJJIL.Pz0()) != null && (value = interfaceC1702406epPz0.getValue()) != null) {
            value.LIZ(c265080AKh);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        C265080AKh c265080AKh;
        String appointmentId;
        AnchorLocationPoiInfo anchorLocationPoiInfo;
        List<Integer> scheduledWeekdays;
        List<IToolbarComponentData> toolbarDataList;
        String currentUserAddress;
        Long longOrNull;
        Observable<C12M5<C0AQP>> observableSubscribeOn;
        Observable<C12M5<C0AQP>> observableObserveOn;
        String string = null;
        disposableSubscribe = null;
        disposableSubscribe = null;
        disposableSubscribe = null;
        Disposable disposableSubscribe = null;
        Disposable disposableQueryAnnouncementStatus = null;
        if ((iMessage instanceof C265080AKh) && (c265080AKh = (C265080AKh) iMessage) != null) {
            AppointmentInfo appointmentInfo = c265080AKh.l;
            if (appointmentInfo != null) {
                appointmentId = appointmentInfo.getAppointmentId();
            } else {
                appointmentId = null;
            }
            String strOptString = "RoomIntroV2PublicScreenPlugin";
            ALogger.i("RoomIntroV2PublicScreenPlugin", "receive RoomIntroMessage");
            boolean z = false;
            if (c265080AKh.k) {
                LiveToolbarData liveToolbarData = DataCenterExtensionsKt.room(this.b).toolbarData;
                if (liveToolbarData != null && (toolbarDataList = liveToolbarData.getToolbarDataList()) != null) {
                    Iterator<T> it = toolbarDataList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((IToolbarComponentData) next).getId() == 1) {
                            if (next != null) {
                                ALogger.i("RoomIntroV2PublicScreenPlugin", "room has COMMERCE_CART");
                                Disposable disposable = this.e;
                                if (disposable != null) {
                                    disposable.dispose();
                                }
                                IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
                                if (iMiddlewareHostBusiness != null) {
                                    currentUserAddress = iMiddlewareHostBusiness.getCurrentUserAddress(this.d.get(), null, -1);
                                } else {
                                    currentUserAddress = null;
                                }
                                String str = (String) this.b.get("data_enter_ecom_live_params", "");
                                if (str != null && str.length() != 0) {
                                    try {
                                        strOptString = new JSONObject(str).optString("store_id");
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.plu.roo15", "gsto1id", "java/lang/Exception", ProfileManager.VERSION);
                                        ALogger.e(strOptString, "get storeId error: " + e.getMessage());
                                    }
                                } else {
                                    strOptString = null;
                                }
                                Room room = DataCenterExtensionsKt.room(this.b);
                                String anchorId = room.getAnchorId();
                                long roomId = room.getRoomId();
                                PoiStoreInfoApi poiStoreInfoApi = (PoiStoreInfoApi) LiveClient.get().getService(PoiStoreInfoApi.class);
                                if (poiStoreInfoApi != null) {
                                    if (strOptString != null) {
                                        longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString);
                                    } else {
                                        longOrNull = null;
                                    }
                                    Observable<C12M5<C0AQP>> poiStoreInfo = poiStoreInfoApi.getPoiStoreInfo(1001, longOrNull, currentUserAddress, anchorId, Long.valueOf(roomId));
                                    if (poiStoreInfo != null && (observableSubscribeOn = poiStoreInfo.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                                        disposableSubscribe = observableObserveOn.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS478S0200000_5(c265080AKh, this, 12), 23), new AConsumerS93S0100000_5((Function1) new ALambdaS478S0200000_5(this, c265080AKh, 13), 23));
                                    }
                                }
                                this.e = disposableSubscribe;
                                return;
                            }
                        }
                    }
                }
                ALogger.i("RoomIntroV2PublicScreenPlugin", "room has not COMMERCE_CART");
            }
            if (C0ATO.LIZ.getValue().booleanValue() && Intrinsics.areEqual(this.c.isAnchor(), Boolean.FALSE) && IsNotNullOrEmptyKt.isNotNullOrEmpty(appointmentId)) {
                AppointmentInfo appointmentInfo2 = c265080AKh.l;
                if (appointmentInfo2 != null && (scheduledWeekdays = appointmentInfo2.getScheduledWeekdays()) != null && scheduledWeekdays.isEmpty()) {
                    z = true;
                }
                boolean z2 = !z;
                try {
                    Disposable disposable2 = this.e;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                    IMiddlewareAnnouncementService iMiddlewareAnnouncementService = (IMiddlewareAnnouncementService) ServiceManager.getService(IMiddlewareAnnouncementService.class);
                    if (iMiddlewareAnnouncementService != null) {
                        Intrinsics.checkNotNull(appointmentId);
                        disposableQueryAnnouncementStatus = iMiddlewareAnnouncementService.queryAnnouncementStatus(Long.parseLong(appointmentId), z2, new ALambdaS478S0200000_5(c265080AKh, this, 14), new ALambdaS478S0200000_5(this, c265080AKh, 15));
                    }
                    this.e = disposableQueryAnnouncementStatus;
                    return;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.int.pub.plu.roo15", "ome", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("RoomIntroV2PublicScreenPlugin", "appointmentId query crash");
                    ALogger.e("RoomIntroV2PublicScreenPlugin", e2);
                    LJIIZILJ(c265080AKh);
                    return;
                }
            }
            if (((Boolean) this.f.getValue()).booleanValue() && Intrinsics.areEqual(this.c.isAnchor(), Boolean.FALSE) && (anchorLocationPoiInfo = c265080AKh.p) != null && anchorLocationPoiInfo.getPoiId() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("has local life poi = ");
                AnchorLocationPoiInfo anchorLocationPoiInfo2 = c265080AKh.p;
                if (anchorLocationPoiInfo2 != null) {
                    string = anchorLocationPoiInfo2.toString();
                }
                sb.append(string);
                ALogger.i("RoomIntroV2PublicScreenPlugin", StringBuilderCache.release(sb));
                LJIIZILJ(c265080AKh);
                return;
            }
            ALogger.i("RoomIntroV2PublicScreenPlugin", "no local life poi & no poi & no appointment");
            LJIIZILJ(c265080AKh);
        }
    }

    public RoomIntroV2PublicScreenPlugin(DataCenter dataCenter, InterfaceC1591810rPs roomContext, WeakReference<Context> contextRef) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        this.b = dataCenter;
        this.c = roomContext;
        this.d = contextRef;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(396));
    }
}
