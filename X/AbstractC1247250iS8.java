package X;

import androidx.collection.RenamedSimpleArrayMap;
import androidx.fragment.app.Fragment;
import com.bytedance.helios.api.config.AnchorInfoModel;
import com.bytedance.helios.api.consumer.AnchorExtra;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.anchor.FloatingViewMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0iS8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1247250iS8 {
    public final Map<String, RunnableC1247240iS7> LIZ = new LinkedHashMap();

    public abstract String LIZIZ();

    public abstract boolean LIZJ(AnchorInfoModel anchorInfoModel, Object obj);

    public abstract boolean LJ();

    public void LIZ(AnchorInfoModel anchorInfoModel, Object obj, String str) {
        LJI(obj, str, "addAnchorRunnable");
        if (LJFF(anchorInfoModel, obj, "Add")) {
            return;
        }
        LJII(str, anchorInfoModel, obj, anchorInfoModel.LJIIIZ());
    }

    public List<PrivacyEventLegacy> LIZLLL(List<PrivacyEventLegacy> list, AnchorInfoModel anchorInfoModel, Object obj) {
        ArrayList arrayList = new ArrayList();
        for (PrivacyEventLegacy privacyEventLegacy : list) {
            if (anchorInfoModel.LJIIJ().contains(privacyEventLegacy.S) || (LJ() && anchorInfoModel.LJIIJ().isEmpty())) {
                arrayList.add(privacyEventLegacy);
            }
        }
        return arrayList;
    }

    public void LJI(Object obj, String str, String str2) {
        RunnableC1247240iS7 runnableC1247240iS7 = (RunnableC1247240iS7) ((LinkedHashMap) this.LIZ).get(str);
        if (runnableC1247240iS7 != null) {
            QmiHandler.removeCallbacks2(HandlerThreadC1247410iSO.LJ(), runnableC1247240iS7);
            this.LIZ.remove(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("anchorType=");
            sb.append(LIZIZ());
            sb.append(" removeAnchorRunnable key=");
            sb.append(str);
            sb.append(" tag=");
            sb.append(str2);
            C1247770iSy.LJ("Helios-Log-Detection-Task", StringBuilderCache.release(sb));
        }
    }

    public final boolean LJFF(AnchorInfoModel anchorInfoModel, Object obj, String str) {
        boolean z;
        Set<String> allFloatingViewPages = FloatingViewMonitor.INSTANCE.getAllFloatingViewPages();
        boolean zContains = anchorInfoModel.LJIIJJI().contains("floating_window_view");
        boolean zLIZJ = true;
        boolean z2 = !CollectionsKt___CollectionsKt.intersect(allFloatingViewPages, anchorInfoModel.LJIIJ()).isEmpty();
        if (LJ() && (!allFloatingViewPages.isEmpty()) && anchorInfoModel.LJIIJ().isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!zContains || (!z2 && !z)) {
            zLIZJ = false;
        }
        if (zLIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("anchorType=");
            sb.append(LIZIZ());
            sb.append(" needSkipAddOrRunAnchorCheck tag=");
            sb.append(str);
            sb.append(" needSkipByFloatingView=");
            sb.append(zLIZJ);
            sb.append(" model=");
            sb.append(anchorInfoModel);
            C1247770iSy.LJ("Helios-Log-Detection-Task", StringBuilderCache.release(sb));
        } else {
            zLIZJ = LIZJ(anchorInfoModel, obj);
            if (zLIZJ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("anchorType=");
                sb2.append(LIZIZ());
                sb2.append(" needSkipAddOrRunAnchorCheck tag=");
                sb2.append(str);
                sb2.append(" needCustomSkipAddOrRunAnchorCheck=");
                sb2.append(zLIZJ);
                sb2.append(" model=");
                sb2.append(anchorInfoModel);
                C1247770iSy.LJ("Helios-Log-Detection-Task", StringBuilderCache.release(sb2));
                return zLIZJ;
            }
        }
        return zLIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJII(String str, final AnchorInfoModel anchorInfoModel, final Object obj, final List<String> list) {
        Runnable runnable = new Runnable(anchorInfoModel, obj, list) { // from class: X.0iS7
            public CallbackRunnable _d_p;
            public final AnchorInfoModel a;
            public final Object b;
            public final List<String> c;

            @Override // java.lang.Runnable
            public final void run() {
                List<PrivacyEventLegacy> listLIZIZ;
                Set<Object> historyFloatingViewEvents;
                int anchorCheckCount;
                boolean z;
                long lastAnchorCheckTime;
                boolean z2;
                C1247770iSy.LIZIZ("Helios-Log-Detection-Task", "beginAnchorRunnable");
                if (this.d.LJFF(this.a, this.b, "Run")) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                RenamedSimpleArrayMap renamedSimpleArrayMap = C1247360iSJ.LIZ;
                Iterator<T> it = this.c.iterator();
                boolean z3 = false;
                while (it.hasNext()) {
                    InterfaceC1247450iSS interfaceC1247450iSS = (InterfaceC1247450iSS) renamedSimpleArrayMap.get(it.next());
                    if (interfaceC1247450iSS != null && (listLIZIZ = interfaceC1247450iSS.LIZIZ()) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : listLIZIZ) {
                            PrivacyEventLegacy privacyEventLegacy = (PrivacyEventLegacy) obj2;
                            AnchorExtra anchorExtra = privacyEventLegacy.x1;
                            if (anchorExtra != null) {
                                anchorCheckCount = anchorExtra.getAnchorCheckCount();
                            } else {
                                anchorCheckCount = 0;
                            }
                            if (anchorCheckCount < this.a.LJI()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            AnchorExtra anchorExtra2 = privacyEventLegacy.x1;
                            if (anchorExtra2 != null) {
                                lastAnchorCheckTime = anchorExtra2.getLastAnchorCheckTime();
                            } else {
                                lastAnchorCheckTime = 0;
                            }
                            if (jCurrentTimeMillis - lastAnchorCheckTime >= this.a.LIZJ()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z && z2) {
                                arrayList.add(obj2);
                            }
                        }
                        for (PrivacyEventLegacy privacyEventLegacy2 : this.d.LIZLLL(arrayList, this.a, this.b)) {
                            Object obj3 = this.b;
                            AnchorExtra anchorExtra3 = privacyEventLegacy2.x1;
                            if (anchorExtra3 != null) {
                                anchorExtra3.setAnchorCheckCount(anchorExtra3.getAnchorCheckCount() + 1);
                                anchorExtra3.setLastAnchorCheckTime(jCurrentTimeMillis);
                                Set setAsMutableSet = TypeIntrinsics.asMutableSet(privacyEventLegacy2.V.get("anchor_types"));
                                if (setAsMutableSet == null) {
                                    setAsMutableSet = new LinkedHashSet();
                                }
                                setAsMutableSet.add(this.d.LIZIZ());
                                privacyEventLegacy2.V.put("anchor_types", setAsMutableSet);
                                privacyEventLegacy2.g1 = true;
                                privacyEventLegacy2.p1 = true;
                                C1247770iSy.LJ("Helios-Log-Detection-Task", "anchorType=" + this.d.LIZIZ() + " handleResidueResourceEvent eventId=" + privacyEventLegacy2.K + " eventName=" + privacyEventLegacy2.L + " eventStartTime=" + privacyEventLegacy2.U + " eventAnchorReportCount=" + anchorExtra3.getAnchorCheckCount());
                                if (anchorExtra3.getAnchorCheckCount() == this.a.LJI()) {
                                    privacyEventLegacy2.L0 = 4;
                                    privacyEventLegacy2.P0.add("pair_not_close");
                                    privacyEventLegacy2.P0.remove("pair_delay_close");
                                    AnchorExtra anchorExtra4 = privacyEventLegacy2.x1;
                                    Set<Object> historyFloatingViewEvents2 = null;
                                    if (anchorExtra4 != null && (historyFloatingViewEvents = anchorExtra4.getHistoryFloatingViewEvents()) != null && !historyFloatingViewEvents.isEmpty()) {
                                        Map<String, Object> map = privacyEventLegacy2.V;
                                        AnchorExtra anchorExtra5 = privacyEventLegacy2.x1;
                                        if (anchorExtra5 != null) {
                                            historyFloatingViewEvents2 = anchorExtra5.getHistoryFloatingViewEvents();
                                        }
                                        map.put("floating_views", historyFloatingViewEvents2);
                                    }
                                    if (obj3 != null && (obj3 instanceof Fragment)) {
                                        privacyEventLegacy2.V.put("fragment", obj3.getClass().getName());
                                    }
                                    C1247580iSf.LIZIZ(privacyEventLegacy2);
                                } else if (anchorExtra3.getAnchorCheckCount() < this.a.LJI()) {
                                    privacyEventLegacy2.P0.add("pair_delay_close");
                                }
                            }
                            z3 = true;
                        }
                    }
                }
                if (z3) {
                    HandlerThreadC1247410iSO.LJ().postDelayed(this, this.a.LIZJ());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("anchorType=");
                    sb.append(this.d.LIZIZ());
                    sb.append(" continueAnchorCheck runnable=");
                    sb.append(hashCode());
                    sb.append(" model=");
                    sb.append(this.a);
                    C1247770iSy.LJ("Helios-Log-Detection-Task", StringBuilderCache.release(sb));
                }
            }

            {
                this.a = anchorInfoModel;
                this.b = obj;
                this.c = list;
            }
        };
        this.LIZ.put(str, runnable);
        HandlerThreadC1247410iSO.LJ().postDelayed(runnable, anchorInfoModel.LIZJ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchorType=");
        sb.append(LIZIZ());
        sb.append(" addAnchorRunnable key=");
        sb.append(str);
        sb.append(" resourceIds=");
        sb.append(list);
        sb.append(" model=");
        sb.append(anchorInfoModel);
        C1247770iSy.LJ("Helios-Log-Detection-Task", StringBuilderCache.release(sb));
    }
}
