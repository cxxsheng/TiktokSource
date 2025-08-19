package X;

import androidx.collection.RenamedArrayMap;
import com.bytedance.helios.api.config.AnchorInfoModel;
import com.bytedance.helios.api.consumer.AnchorExtra;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iSJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247360iSJ implements InterfaceC1248070iTS {
    public static final C1247360iSJ LIZJ = new C1247360iSJ();
    public static RenamedArrayMap<String, InterfaceC1247450iSS> LIZ = new RenamedArrayMap<>();
    public static final List<AbstractC1247250iS8> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(new AbstractC1247250iS8() { // from class: X.0iSL
        @Override // X.AbstractC1247250iS8
        public final String LIZIZ() {
            return "multiple_page";
        }

        @Override // X.AbstractC1247250iS8
        public final boolean LJ() {
            return false;
        }

        @Override // X.AbstractC1247250iS8
        public final boolean LIZJ(AnchorInfoModel anchorInfoModel, Object obj) {
            C1247950iTG c1247950iTG = C1247950iTG.LJIILIIL;
            Intrinsics.checkExpressionValueIsNotNull(c1247950iTG, "LifecycleMonitor.get()");
            return anchorInfoModel.LJIIJ().contains(c1247950iTG.LIZLLL);
        }
    }, new AbstractC1247250iS8() { // from class: X.0iSK
        @Override // X.AbstractC1247250iS8
        public final String LIZIZ() {
            return "main_page";
        }

        @Override // X.AbstractC1247250iS8
        public final boolean LJ() {
            return true;
        }

        @Override // X.AbstractC1247250iS8
        public final boolean LIZJ(AnchorInfoModel anchorInfoModel, Object obj) {
            Intrinsics.checkExpressionValueIsNotNull(C1247950iTG.LJIILIIL, "LifecycleMonitor.get()");
            return !anchorInfoModel.LIZIZ().contains(r1.LIZLLL);
        }
    }, new AbstractC1247250iS8() { // from class: X.0iSM
        @Override // X.AbstractC1247250iS8
        public final String LIZIZ() {
            return "app_state";
        }

        @Override // X.AbstractC1247250iS8
        public final boolean LJ() {
            return true;
        }

        @Override // X.AbstractC1247250iS8
        public final boolean LIZJ(AnchorInfoModel anchorInfoModel, Object obj) {
            C1247950iTG c1247950iTG = C1247950iTG.LJIILIIL;
            Intrinsics.checkExpressionValueIsNotNull(c1247950iTG, "LifecycleMonitor.get()");
            return c1247950iTG.LJFF();
        }
    }, new AbstractC1247250iS8() { // from class: X.0iSI
        @Override // X.AbstractC1247250iS8
        public final String LIZIZ() {
            return "floating_view";
        }

        @Override // X.AbstractC1247250iS8
        public final boolean LJ() {
            return false;
        }

        public final String LJIIIIZZ(Object obj, String str) {
            if (obj != null && (obj instanceof C471460IUb) && obj != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key=");
                sb.append(str);
                sb.append(",viewId=");
                C471460IUb c471460IUb = (C471460IUb) obj;
                sb.append(c471460IUb.LIZ);
                sb.append(",hashCode=");
                sb.append(c471460IUb.LIZIZ);
                return StringBuilderCache.release(sb);
            }
            return str;
        }

        @Override // X.AbstractC1247250iS8
        public final boolean LIZJ(AnchorInfoModel anchorInfoModel, Object obj) {
            Set<Object> floatingViewEvents;
            C1247950iTG c1247950iTG = C1247950iTG.LJIILIIL;
            Intrinsics.checkExpressionValueIsNotNull(c1247950iTG, "LifecycleMonitor.get()");
            if (anchorInfoModel.LJIIJ().contains(c1247950iTG.LIZLLL)) {
                return true;
            }
            if (obj != null && (obj instanceof C471460IUb) && obj != null) {
                Iterator<Map.Entry<String, InterfaceC1247450iSS>> it = C1247360iSJ.LIZ.entrySet().iterator();
                while (it.hasNext()) {
                    Iterator<T> it2 = it.next().getValue().LIZIZ().iterator();
                    while (it2.hasNext()) {
                        AnchorExtra anchorExtra = ((PrivacyEventLegacy) it2.next()).x1;
                        if (anchorExtra != null && (floatingViewEvents = anchorExtra.getFloatingViewEvents()) != null) {
                            for (Object obj2 : floatingViewEvents) {
                                if (obj2 != null) {
                                    C471460IUb c471460IUb = (C471460IUb) obj2;
                                    C471460IUb c471460IUb2 = (C471460IUb) obj;
                                    if (c471460IUb.LIZ == c471460IUb2.LIZ && c471460IUb.LIZIZ == c471460IUb2.LIZIZ) {
                                        return true;
                                    }
                                } else {
                                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.sdk.anchor.FloatingViewEvent");
                                }
                            }
                        }
                    }
                }
                return false;
            }
            return false;
        }

        @Override // X.AbstractC1247250iS8
        public final void LIZ(AnchorInfoModel anchorInfoModel, Object obj, String str) {
            super.LIZ(anchorInfoModel, obj, LJIIIIZZ(obj, str));
        }

        @Override // X.AbstractC1247250iS8
        public final void LJI(Object obj, String str, String str2) {
            super.LJI(obj, LJIIIIZZ(obj, str), str2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:53:0x0011, code lost:
        
            continue;
         */
        @Override // X.AbstractC1247250iS8
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.util.List<com.bytedance.helios.api.consumer.PrivacyEventLegacy> LIZLLL(java.util.List<com.bytedance.helios.api.consumer.PrivacyEventLegacy> r9, com.bytedance.helios.api.config.AnchorInfoModel r10, java.lang.Object r11) {
            /*
                r8 = this;
                if (r11 == 0) goto L75
                boolean r0 = r11 instanceof X.C471460IUb
                if (r0 == 0) goto L75
                if (r11 == 0) goto L75
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                java.util.Iterator r7 = r9.iterator()
            L11:
                boolean r0 = r7.hasNext()
                if (r0 == 0) goto L79
                java.lang.Object r5 = r7.next()
                r1 = r5
                com.bytedance.helios.api.consumer.PrivacyEventLegacy r1 = (com.bytedance.helios.api.consumer.PrivacyEventLegacy) r1
                com.bytedance.helios.api.consumer.AnchorExtra r0 = r1.x1
                if (r0 == 0) goto L6b
                java.util.Set r0 = r0.getFloatingViewEvents()
            L26:
                if (r0 == 0) goto L2e
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L11
            L2e:
                com.bytedance.helios.api.consumer.AnchorExtra r0 = r1.x1
                if (r0 == 0) goto L11
                java.util.Set r1 = r0.getHistoryFloatingViewEvents()
                if (r1 == 0) goto L11
                boolean r0 = r1 instanceof java.util.Collection
                if (r0 == 0) goto L46
                r0 = r1
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L46
                goto L11
            L46:
                java.util.Iterator r4 = r1.iterator()
            L4a:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L11
                java.lang.Object r3 = r4.next()
                if (r3 == 0) goto L6d
                X.0IUb r3 = (X.C471460IUb) r3
                int r1 = r3.LIZ
                r2 = r11
                X.0IUb r2 = (X.C471460IUb) r2
                int r0 = r2.LIZ
                if (r1 != r0) goto L4a
                int r1 = r3.LIZIZ
                int r0 = r2.LIZIZ
                if (r1 != r0) goto L4a
                r6.add(r5)
                goto L11
            L6b:
                r0 = 0
                goto L26
            L6d:
                kotlin.TypeCastException r1 = new kotlin.TypeCastException
                java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.helios.sdk.anchor.FloatingViewEvent"
                r1.<init>(r0)
                throw r1
            L75:
                java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
            L79:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1247350iSI.LIZLLL(java.util.List, com.bytedance.helios.api.config.AnchorInfoModel, java.lang.Object):java.util.List");
        }
    }, new C0O51());

    @Override // X.InterfaceC1248070iTS
    public final void onNewSettings(C1248410iU0 c1248410iU0) {
        Iterator<Map.Entry<String, InterfaceC1247450iSS>> it = LIZ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZ();
        }
    }

    public static List LIZ(AbstractC1247250iS8 abstractC1247250iS8, Object obj) {
        List list;
        List<String> listLJIIJ;
        boolean z;
        if (obj instanceof String) {
            list = CollectionsKt__CollectionsJVMKt.listOf(obj);
        } else if (obj instanceof C471460IUb) {
            list = CollectionsKt___CollectionsKt.toList(((C471460IUb) obj).LIZJ);
        } else {
            list = null;
        }
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        List<AnchorInfoModel> listLJ = heliosEnvImpl.LJIIL.LJ();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listLJ) {
            AnchorInfoModel anchorInfoModel = (AnchorInfoModel) obj2;
            String strLIZIZ = abstractC1247250iS8.LIZIZ();
            boolean zAreEqual = Intrinsics.areEqual(anchorInfoModel.LIZLLL(), strLIZIZ);
            boolean zAreEqual2 = Intrinsics.areEqual(strLIZIZ, "floating_view");
            if (!zAreEqual || !zAreEqual2) {
                boolean zAreEqual3 = Intrinsics.areEqual(strLIZIZ, "fragment_cover");
                if (!zAreEqual || !zAreEqual3) {
                    if (Intrinsics.areEqual(strLIZIZ, "main_page")) {
                        listLJIIJ = anchorInfoModel.LIZIZ();
                    } else {
                        listLJIIJ = anchorInfoModel.LJIIJ();
                    }
                    if (list != null && !(!CollectionsKt___CollectionsKt.intersect(list, listLJIIJ).isEmpty())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!zAreEqual || !z) {
                    }
                }
            }
            arrayList.add(obj2);
        }
        return arrayList;
    }

    @JvmStatic
    public static final void LIZJ(Object obj, String str) {
        for (AbstractC1247250iS8 abstractC1247250iS8 : LIZIZ) {
            List listLIZ = LIZ(abstractC1247250iS8, obj);
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) listLIZ).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((AnchorInfoModel) next).LIZ().contains(str)) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                AnchorInfoModel anchorInfoModel = (AnchorInfoModel) it2.next();
                abstractC1247250iS8.LIZ(anchorInfoModel, obj, anchorInfoModel.LJIIJ().toString());
            }
        }
        for (AbstractC1247250iS8 abstractC1247250iS82 : LIZIZ) {
            List listLIZ2 = LIZ(abstractC1247250iS82, obj);
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = ((ArrayList) listLIZ2).iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                if (((AnchorInfoModel) next2).LJIIIIZZ().contains(str)) {
                    arrayList2.add(next2);
                }
            }
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                String string = ((AnchorInfoModel) it4.next()).LJIIJ().toString();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stopAnchorCheck(");
                sb.append(str);
                sb.append(')');
                abstractC1247250iS82.LJI(obj, string, StringBuilderCache.release(sb));
            }
        }
    }
}
