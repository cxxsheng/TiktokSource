package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.StatefulViewModel;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.ShortTouchLazyShowController;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.sti.ITempShortTermManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sLC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627350sLC extends StatefulViewModel<List<? extends C1627370sLE>, List<? extends C1627370sLE>> implements InterfaceC1627390sLG {
    public final LinkedList<C1627370sLE> c;
    public final Map<Integer, C265240AKx> d;
    public final PublishSubject<AbstractC1627460sLN> e;
    public Map<Integer, ? extends C265150AKo> f;
    public final ShortTouchLazyShowController g;
    public ITempShortTermManager h;

    @Override // X.InterfaceC1627390sLG
    public final PublishSubject J70() {
        return this.e;
    }

    @Override // X.AbstractC1627990sME
    public final Object Yk1() {
        return this.a;
    }

    @Override // X.InterfaceC1627390sLG
    public final ITempShortTermManager gY() {
        return this.h;
    }

    @Override // X.InterfaceC1627390sLG
    public final List<C1627370sLE> getIcons() {
        return (List) this.a;
    }

    public final String bl1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShortTermIndicatorManager@");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    public C1627350sLC() {
        super(CollectionsKt__CollectionsKt.emptyList());
        this.c = new LinkedList<>((Collection) this.a);
        this.d = new LinkedHashMap();
        PublishSubject<AbstractC1627460sLN> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.e = publishSubjectCreate;
        this.g = new ShortTouchLazyShowController(this);
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        String strBl1 = bl1();
        liveTraceLoggerInst.getClass();
        AbstractC212611182c.LJIIJ(strBl1, "init");
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        String strBl1 = bl1();
        liveTraceLoggerInst.getClass();
        AbstractC212611182c.LJIIJ(strBl1, "onCleared");
        this.c.clear();
        Zk1(CollectionsKt__CollectionsKt.emptyList());
        this.g.LIZJ.clear();
    }

    @Override // X.InterfaceC1627390sLG
    public final void fl0(Map<Integer, ? extends C265150AKo> map) {
        this.f = map;
    }

    @Override // X.InterfaceC1627390sLG
    public final void yr(C1627290sL6 c1627290sL6) {
        this.h = c1627290sL6;
    }

    @Override // X.InterfaceC1627390sLG
    public final void NG0(int i) {
        this.g.LIZJ.add(Integer.valueOf(i));
    }

    @Override // X.InterfaceC1627390sLG
    public final int re1(C1627370sLE icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        return this.c.indexOf(icon);
    }

    @Override // X.InterfaceC1627390sLG
    public final void OL0(ShortTermIndicatorConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Map<Integer, C265240AKx> map = this.d;
        Map<? extends Integer, ? extends C265240AKx> linkedHashMap = config.LIZ;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        map.putAll(linkedHashMap);
    }

    @Override // X.InterfaceC1627390sLG
    public final int getPriority(int i) {
        C265240AKx c265240AKx = (C265240AKx) ((LinkedHashMap) this.d).get(Integer.valueOf(i));
        if (c265240AKx != null) {
            return c265240AKx.LIZIZ;
        }
        return UserPublishActiveness.INVALID_VALUE;
    }

    @Override // X.InterfaceC1627390sLG
    public final void U70(C1627370sLE icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        boolean zRemove = this.c.remove(icon);
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        String strBl1 = bl1();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove: icon=");
        sb.append(icon);
        sb.append(" success=");
        sb.append(zRemove);
        String strRelease = StringBuilderCache.release(sb);
        liveTraceLoggerInst.getClass();
        AbstractC212611182c.LJIIJ(strBl1, strRelease);
        Zk1(CollectionsKt___CollectionsKt.toList(this.c));
    }

    @Override // X.InterfaceC1627390sLG
    public final void YA(AbstractC1627460sLN event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        String strBl1 = bl1();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notify: event=");
        sb.append(event);
        String strRelease = StringBuilderCache.release(sb);
        liveTraceLoggerInst.getClass();
        AbstractC212611182c.LJIIJ(strBl1, strRelease);
        this.e.onNext(event);
    }

    @Override // X.InterfaceC1627390sLG
    public final void kI(C1627370sLE icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        int iIndexOf = this.c.indexOf(icon);
        int iNextIndex = -1;
        if (iIndexOf == -1) {
            LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
            String strBl1 = bl1();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("activate: icon=");
            sb.append(icon);
            sb.append(" does not exist");
            String strRelease = StringBuilderCache.release(sb);
            liveTraceLoggerInst.getClass();
            AbstractC212611182c.LJIILL(strBl1, strRelease);
            return;
        }
        this.c.remove(iIndexOf);
        int priority = getPriority(icon.LIZ);
        LinkedList<C1627370sLE> linkedList = this.c;
        ListIterator<C1627370sLE> listIterator = linkedList.listIterator(linkedList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            } else if (getPriority(listIterator.previous().LIZ) < priority) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        int i = iNextIndex + 1;
        LiveTraceLogger liveTraceLoggerInst2 = LiveTraceLogger.inst();
        String strBl12 = bl1();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("activate: icon=");
        sb2.append(icon);
        sb2.append(" selfPos=");
        sb2.append(iIndexOf);
        sb2.append(" targetPos=");
        sb2.append(i);
        String strRelease2 = StringBuilderCache.release(sb2);
        liveTraceLoggerInst2.getClass();
        AbstractC212611182c.LJIIJ(strBl12, strRelease2);
        this.c.add(i, icon);
        Zk1(CollectionsKt___CollectionsKt.toList(this.c));
    }

    @Override // X.InterfaceC1627390sLG
    public final void Bx(C1627370sLE icon) {
        int iNextIndex;
        Map<Integer, ? extends C265150AKo> map;
        String str;
        Intrinsics.checkNotNullParameter(icon, "icon");
        final ShortTouchLazyShowController shortTouchLazyShowController = this.g;
        shortTouchLazyShowController.getClass();
        if (!icon.LJ && shortTouchLazyShowController.LIZJ.size() > 0) {
            if (shortTouchLazyShowController.LIZJ.contains(Integer.valueOf(icon.LIZ))) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ShortTouchLazyShowController_canAdd");
                transmitHandler.post(new Runnable() { // from class: X.0sLD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        shortTouchLazyShowController.LIZ();
                    }
                });
            } else {
                shortTouchLazyShowController.LIZLLL.add(icon);
                return;
            }
        }
        if (C1591780rPp.LIZ.getValue().booleanValue() && (map = this.f) != null && map.containsKey(Integer.valueOf(icon.LIZ))) {
            int iRe1 = re1(icon);
            C265150AKo c265150AKo = map.get(Integer.valueOf(icon.LIZ));
            if (c265150AKo == null || (str = c265150AKo.LIZIZ) == null) {
                str = "reason为空，异常";
            }
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("icon_name", String.valueOf(icon.LIZ)), TuplesKt.to("icon_order", String.valueOf(iRe1)), TuplesKt.to("icon_description", icon.LIZLLL), TuplesKt.to("limitation_type", str));
            C1673206a7.LIZ(mapMutableMapOf, icon);
            MiddlewareLiveLogger.inst().sendLog("icon_show_limited", mapMutableMapOf, IRoom.class, C274780Aj3.class);
            return;
        }
        int priority = getPriority(icon.LIZ);
        LinkedList<C1627370sLE> linkedList = this.c;
        ListIterator<C1627370sLE> listIterator = linkedList.listIterator(linkedList.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                if (getPriority(listIterator.previous().LIZ) < priority) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        int i = iNextIndex + 1;
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        String strBl1 = bl1();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add: icon=");
        sb.append(icon);
        sb.append(" priority=");
        sb.append(priority);
        sb.append(" currentSize=");
        sb.append(((List) this.a).size());
        sb.append(" position=");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        liveTraceLoggerInst.getClass();
        AbstractC212611182c.LJIIJ(strBl1, strRelease);
        this.c.add(i, icon);
        Zk1(CollectionsKt___CollectionsKt.toList(this.c));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1627390sLG
    public final Disposable Wu(InterfaceC1627390sLG manager, InterfaceC1628000sMF<List<C1627370sLE>> view) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(view, "view");
        if (manager instanceof C1627350sLC) {
            return ((StatefulViewModel) manager).al1(view);
        }
        return null;
    }
}
