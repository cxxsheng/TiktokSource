package com.bytedance.android.live.broadcast.viewmodel;

import X.C0QTI;
import X.C0QTJ;
import X.C0QTK;
import X.C0QTL;
import X.C0QTM;
import X.C0QTN;
import X.C0QTQ;
import X.C0QTS;
import X.C1430760nE7;
import X.C1484700od7;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C188V;
import X.C189F;
import X.C945080aal;
import X.C951570alE;
import X.InterfaceC1162704Zy;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS266S0300000_43;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class AcbAnnounceVM extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final C188V b;
    public final C951570alE c;
    public final C951570alE d;
    public Disposable e;
    public Disposable f;
    public String g;
    public final AtomicBoolean h;
    public final Lazy i;

    public final InterfaceC1162704Zy<C0QTS> Zk1() {
        return (InterfaceC1162704Zy) this.c.LIZ(this, j[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AcbAnnounceVM.class, "state", "getState()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AcbAnnounceVM.class, "dismiss", "getDismiss()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public AcbAnnounceVM(C188V config) throws Throwable {
        Intrinsics.checkNotNullParameter(config, "config");
        this.b = config;
        this.c = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.d = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.g = "";
        this.h = new AtomicBoolean(false);
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(13));
        Yk1().subscribe(new AActionS602S0100000_43(this, 1));
    }

    public final void al1(C0QTK intent) {
        IBaseLiveActionHandler iBaseLiveActionHandler;
        String str;
        List<C0QTQ> list;
        C0QTS value;
        List<C0QTQ> list2;
        C0QTS value2;
        List<C0QTQ> list3;
        Intrinsics.checkNotNullParameter(intent, "intent");
        String str2 = null;
        Object obj = null;
        Object obj2 = null;
        if (intent instanceof C0QTN) {
            Observable announcementInfoListV2$default = AnnouncementApi.CC.getAnnouncementInfoListV2$default((AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class), 0, 0, 3, null);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.e = announcementInfoListV2$default.compose(new C945080aal()).doOnSubscribe(new AConsumerS130S0100000_43((Function1) AFLambdaS401S0000000_42.get$arr$(1), 87)).doFinally(new Action() { // from class: X.188X
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            }).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 75), 87), new AConsumerS130S0100000_43((Function1) AFLambdaS399S0000000_41.get$arr$(3), 87));
            return;
        }
        if (intent instanceof C0QTL) {
            if (Zk1().getValue() != null && (value2 = Zk1().getValue()) != null && (list3 = value2.LIZ) != null) {
                Iterator<T> it = list3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((C0QTQ) next).LJ == ((C0QTL) intent).LIZ) {
                        obj = next;
                        break;
                    }
                }
                C0QTQ c0qtq = (C0QTQ) obj;
                if (c0qtq == null) {
                    return;
                }
                c0qtq.LIZLLL = true;
                InterfaceC1162704Zy<C0QTS> interfaceC1162704ZyZk1 = Zk1();
                C0QTS value3 = Zk1().getValue();
                Intrinsics.checkNotNull(value3);
                interfaceC1162704ZyZk1.setValue(new C0QTS(list3, value3.LIZIZ));
                return;
            }
            return;
        }
        if (intent instanceof C0QTM) {
            if (Zk1().getValue() != null && (value = Zk1().getValue()) != null && (list2 = value.LIZ) != null) {
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (((C0QTQ) next2).LJ == ((C0QTM) intent).LIZ) {
                        obj2 = next2;
                        break;
                    }
                }
                C0QTQ c0qtq2 = (C0QTQ) obj2;
                if (c0qtq2 == null) {
                    return;
                }
                c0qtq2.LIZLLL = false;
                InterfaceC1162704Zy<C0QTS> interfaceC1162704ZyZk12 = Zk1();
                C0QTS value4 = Zk1().getValue();
                Intrinsics.checkNotNull(value4);
                interfaceC1162704ZyZk12.setValue(new C0QTS(list2, value4.LIZIZ));
                return;
            }
            return;
        }
        if (intent instanceof C0QTJ) {
            if (Zk1().getValue() == null) {
                return;
            }
            Map<String, String> map = this.b.LIZIZ;
            if (map != null) {
                str = map.get("group_id");
            } else {
                str = null;
            }
            Map<String, String> map2 = this.b.LIZIZ;
            if (map2 != null) {
                str2 = map2.get("source");
            }
            StringBuilder sb = new StringBuilder();
            if (str == null) {
                return;
            }
            try {
                C0QTS value5 = Zk1().getValue();
                if (value5 != null && (list = value5.LIZ) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list) {
                        if (((C0QTQ) obj3).LIZLLL) {
                            arrayList.add(obj3);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    Iterator it3 = arrayList.iterator();
                    boolean z = true;
                    while (it3.hasNext()) {
                        C0QTQ c0qtq3 = (C0QTQ) it3.next();
                        if (z) {
                            sb.append(String.valueOf(c0qtq3.LJ));
                            z = false;
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append('|');
                            sb2.append(c0qtq3.LJ);
                            sb.append(StringBuilderCache.release(sb2));
                        }
                    }
                    long j2 = Long.parseLong(str);
                    if (str2 == null) {
                        str2 = "";
                    }
                    bl1(j2, str2, arrayList);
                    String str3 = (String) this.i.getValue();
                    str3.toString();
                    C189F.LJI("livesdk_live_announce_group_list_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("group_id", str), TuplesKt.to("anchor_id", str3), TuplesKt.to("appointment_id", sb.toString())));
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.vie1.AcbAnnounceVM", "processAcbIntent", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        if (intent instanceof C0QTI) {
            if (this.g.length() <= 0 || (iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class)) == null) {
                return;
            }
            iBaseLiveActionHandler.handle(this.b.LIZ, this.g);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void bl1(long j2, String str, List list) {
        if (this.h.get()) {
            return;
        }
        this.h.set(true);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long j3 = ((C0QTQ) it.next()).LJ;
            AnnouncementApi announcementApi = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
            String str2 = (String) this.i.getValue();
            Intrinsics.checkNotNullExpressionValue(str2, "<get-anchorId>(...)");
            Observable<C1430760nE7<C1484700od7, Extra>> observableSendLiveAppointmentDirect = announcementApi.sendLiveAppointmentDirect(j3, str2, true, j2, str);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable observableSubscribeOn = observableSendLiveAppointmentDirect.compose(new C945080aal()).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            arrayList.add(observableSubscribeOn);
        }
        Observable observableZip = Observable.zip(arrayList, new AFunctionS475S0100000_43((Function1) AFLambdaS399S0000000_41.get$arr$(5), 13));
        Toast toastMakeText = Toast.makeText(this.b.LIZ, "正在分享...", 0);
        this.f = observableZip.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS890S0100000_6(toastMakeText, 36), 87)).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS266S0300000_43(toastMakeText, Toast.makeText(this.b.LIZ, "分享成功", 0), this, 4), 87), new AConsumerS130S0100000_43((Function1) AFLambdaS399S0000000_41.get$arr$(4), 87));
    }
}
