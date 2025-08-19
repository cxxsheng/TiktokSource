package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pizza_impl.component.PzComponent;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wZs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790210wZs extends AbstractC1790110wZi implements InterfaceC1790640waZ {
    public int LJFF;
    public int LJI = 1;
    public AnonymousClass0397 LJII;

    @Override // X.InterfaceC1790810waq
    public final boolean LJI() {
        return true;
    }

    @Override // X.AbstractC1790110wZi, X.InterfaceC1790810waq
    public final void LIZJ(C1790480waJ model) {
        Object obj;
        int iDoubleValue;
        Object obj2;
        int iDoubleValue2;
        Double d;
        Double d2;
        Intrinsics.checkNotNullParameter(model, "model");
        super.LIZJ(model);
        Map<Object, Object> mapLIZ = model.LIZ();
        Object objCreateFailure = null;
        if (mapLIZ != null) {
            obj = mapLIZ.get("time_limit");
        } else {
            obj = null;
        }
        if ((obj instanceof Double) && (d2 = (Double) obj) != null) {
            iDoubleValue = (int) d2.doubleValue();
        } else {
            iDoubleValue = 0;
        }
        this.LJFF = iDoubleValue;
        Map<Object, Object> mapLIZ2 = model.LIZ();
        if (mapLIZ2 != null) {
            obj2 = mapLIZ2.get("show_limit");
        } else {
            obj2 = null;
        }
        if ((obj2 instanceof Double) && (d = (Double) obj2) != null) {
            iDoubleValue2 = (int) d.doubleValue();
        } else {
            iDoubleValue2 = 1;
        }
        this.LJI = iDoubleValue2;
        try {
            Map<Object, Object> mapLIZ3 = model.LIZ();
            if (mapLIZ3 != null) {
                String json = GsonUtil.getGson().toJson(mapLIZ3);
                if (!TextUtils.isEmpty(json)) {
                    this.LJII = (AnonymousClass0397) GsonUtil.fromJson(json, AnonymousClass0397.class);
                }
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.str.com.pzc2", "in", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1790600waV.LIZ.LIZIZ("PzComponentGroupPeriodShowLimit", O.C("process avoid groups error. ", thM1869exceptionOrNullimpl.getMessage()), thM1869exceptionOrNullimpl);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    @Override // X.InterfaceC1790640waZ
    public final boolean LIZIZ(InterfaceC1791130wbM pzEngine, InterfaceC1790950wb4 component) throws Throwable {
        ?? EmptyList;
        PzComponent pzComponent;
        C1790490waK c1790490waK;
        List<List<C1790020wZZ>> listLIZ;
        Intrinsics.checkNotNullParameter(pzEngine, "pzEngine");
        Intrinsics.checkNotNullParameter(component, "component");
        C1790600waV c1790600waV = C1790600waV.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verify, timeLimit:");
        sb.append(this.LJFF);
        sb.append(", showLimit:");
        sb.append(this.LJI);
        sb.append(", id:");
        sb.append(component.id());
        sb.append(", type:");
        sb.append(component.type());
        c1790600waV.LIZJ("PzComponentGroupPeriodShowLimit", StringBuilderCache.release(sb));
        boolean z = true;
        if (this.LJFF > 0 && this.LJI > 0) {
            long jLJIIIIZZ = AbstractC1790110wZi.LJIIIIZZ() - this.LJFF;
            if (!(component instanceof PzComponent) || (pzComponent = (PzComponent) component) == null || (c1790490waK = pzComponent.LIZJ) == null) {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                EmptyList = new ArrayList();
                AnonymousClass0397 anonymousClass0397 = this.LJII;
                if (anonymousClass0397 != null && (listLIZ = anonymousClass0397.LIZ()) != null) {
                    Iterator it = listLIZ.iterator();
                    while (it.hasNext()) {
                        List listEmptyList = (List) it.next();
                        if (listEmptyList != null) {
                            Iterator it2 = listEmptyList.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Object next = it2.next();
                                if (C1790360wa7.LIZ(pzComponent, c1790490waK, (C1790020wZZ) next)) {
                                    if (next != null) {
                                        C1790600waV c1790600waV2 = C1790600waV.LIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("exclude scopes: ");
                                        sb2.append(listEmptyList);
                                        c1790600waV2.LIZJ("PzComponentGroupPeriodShowLimit", StringBuilderCache.release(sb2));
                                        if (listEmptyList == null) {
                                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                        }
                                        EmptyList.addAll(listEmptyList);
                                    }
                                }
                            }
                        }
                        C1790600waV c1790600waV3 = C1790600waV.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("include scopes: ");
                        sb3.append(listEmptyList);
                        c1790600waV3.LIZJ("PzComponentGroupPeriodShowLimit", StringBuilderCache.release(sb3));
                    }
                }
            }
            String strId = component.id();
            String strDomain = component.domain();
            if (strDomain == null) {
                strDomain = "";
            }
            List listLJIIIZ = LJIIIZ(jLJIIIIZZ, strId, null, strDomain);
            C1790600waV c1790600waV4 = C1790600waV.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("records size: ");
            sb4.append(listLJIIIZ.size());
            c1790600waV4.LIZJ("PzComponentGroupPeriodShowLimit", StringBuilderCache.release(sb4));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJIIIZ) {
                C1789860wZJ c1789860wZJ = (C1789860wZJ) obj;
                if (C1790000wZX.LIZ(c1789860wZJ, EmptyList)) {
                    C1790600waV c1790600waV5 = C1790600waV.LIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("exclude record: ");
                    sb5.append(c1789860wZJ);
                    c1790600waV5.LIZJ("PzComponentGroupPeriodShowLimit", StringBuilderCache.release(sb5));
                } else {
                    C1790600waV c1790600waV6 = C1790600waV.LIZ;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("include record: ");
                    sb6.append(c1789860wZJ);
                    c1790600waV6.LIZJ("PzComponentGroupPeriodShowLimit", StringBuilderCache.release(sb6));
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            if (size >= this.LJI) {
                z = false;
            }
            C1790600waV c1790600waV7 = C1790600waV.LIZ;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("showCount:");
            sb7.append(size);
            sb7.append(", result:");
            sb7.append(z);
            c1790600waV7.LIZJ("PzComponentGroupPeriodShowLimit", StringBuilderCache.release(sb7));
        }
        return z;
    }
}
