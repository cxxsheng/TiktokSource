package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.window.base.dynamicview.virtualview.ConstraintOp;
import com.bytedance.android.ec.window.base.dynamicview.virtualview.MutableConstraintOptions;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O1c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616810O1c {
    public static final C0O1O LIZ = new C0O1U() { // from class: X.0O1O
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
        @Override // X.C0O1U
        public final AbstractC616910O1m LIZ(C0O1N dto, List<? extends C0O1N> siblings) {
            C03O7 c03o7;
            Map<String, Object> mapLIZIZ;
            C0O1Q mutableConstraintOptions;
            ?? EmptyList;
            List<C0O1S> listLIZ;
            ConstraintOp constraintOp;
            Integer numValueOf;
            Object next;
            String strLIZIZ;
            C0O1R c0o1r;
            Object objInvoke;
            Intrinsics.checkNotNullParameter(dto, "dto");
            Intrinsics.checkNotNullParameter(siblings, "siblings");
            try {
                c03o7 = (C03O7) C0O0Z.LIZ(dto.LIZ(), C03O7.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.dyn8.im.constraint.ConstraintGroupDynamicExtension$producer$1", "produceLayoutParams", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
                c03o7 = null;
            }
            List<C0O1R<? extends Object>> list = MutableConstraintOptions.LJIIIIZZ;
            if (c03o7 != null) {
                mapLIZIZ = c03o7.LIZIZ();
            } else {
                mapLIZIZ = null;
            }
            if (mapLIZIZ != null && !mapLIZIZ.isEmpty()) {
                mutableConstraintOptions = new MutableConstraintOptions();
                for (Map.Entry<String, Object> entry : mapLIZIZ.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null && (c0o1r = (C0O1R) ((LinkedHashMap) MutableConstraintOptions.LJIIIZ).get(key)) != null && (objInvoke = c0o1r.LIZIZ.invoke(value)) != null) {
                        Object key2 = c0o1r.LIZJ;
                        Intrinsics.checkNotNullParameter(key2, "key");
                        mutableConstraintOptions.LIZ.LIZIZ(key2, objInvoke);
                    }
                }
            } else {
                mutableConstraintOptions = C0O1Q.LIZIZ;
            }
            if (c03o7 != null && (listLIZ = c03o7.LIZ()) != null) {
                EmptyList = new ArrayList();
                for (C0O1S c0o1s : listLIZ) {
                    String strLIZIZ2 = c0o1s.LIZIZ();
                    if (strLIZIZ2 != null) {
                        Map<String, ConstraintOp> map = C0O1S.LIZJ;
                        String strLIZ = c0o1s.LIZ();
                        if (strLIZ != null && (constraintOp = (ConstraintOp) ((LinkedHashMap) C0O1S.LIZJ).get(strLIZ)) != null) {
                            if (Intrinsics.areEqual(strLIZIZ2, "parent")) {
                                numValueOf = 0;
                            } else {
                                Iterator it = siblings.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (Intrinsics.areEqual(((C0O1N) next).LIZLLL(), strLIZIZ2)) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                C0O1N c0o1n = (C0O1N) next;
                                if (c0o1n != null && (strLIZIZ = c0o1n.LIZIZ()) != null) {
                                    numValueOf = Integer.valueOf(C611810NsO.LIZ(strLIZIZ, strLIZIZ2));
                                }
                            }
                            if (numValueOf != null) {
                                EmptyList.add(new C0O1Y(strLIZIZ2, numValueOf.intValue(), constraintOp));
                            }
                        }
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            return new C0O1T(EmptyList, mutableConstraintOptions);
        }
    };
}
