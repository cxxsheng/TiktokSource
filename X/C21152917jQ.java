package X;

import com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17jQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21152917jQ implements InterfaceC21153217jT {
    public static final C21152917jQ LIZ;
    public static final List<InterfaceC21153117jS> LIZIZ;

    static {
        C21152917jQ c21152917jQ = new C21152917jQ();
        LIZ = c21152917jQ;
        LIZIZ = new ArrayList();
        c21152917jQ.LIZ(new InterfaceC21153117jS() { // from class: X.17jM
            @Override // X.InterfaceC21153117jS
            public final void LIZ(String eventName, Collection eventContext, Map eventProperties) {
                InterfaceC21156717k2 value;
                boolean zBooleanValue;
                Object obj;
                Object obj2;
                long jLongValue;
                Boolean boolValueOf;
                InterfaceC21157917kE<InterfaceC21156717k2> interfaceC21157917kELJI;
                C21155217jn c21155217jnLIZ;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(eventProperties, "eventProperties");
                Intrinsics.checkNotNullParameter(eventContext, "eventContext");
                InterfaceC21157517kA interfaceC21157517kALIZ = C21154017jb.LIZ();
                if (interfaceC21157517kALIZ != null && (c21155217jnLIZ = interfaceC21157517kALIZ.LIZ()) != null) {
                    C21150117iy.LIZ(c21155217jnLIZ, eventProperties);
                }
                Boolean boolValueOf2 = null;
                if (interfaceC21157517kALIZ != null && (interfaceC21157917kELJI = interfaceC21157517kALIZ.LJI()) != null) {
                    value = interfaceC21157917kELJI.getValue();
                    if (value != null) {
                        boolValueOf2 = Boolean.valueOf(value.LJI());
                    }
                } else {
                    value = null;
                }
                if (boolValueOf2 != null) {
                    zBooleanValue = boolValueOf2.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                String str = ProfileManager.VERSION;
                if (!zBooleanValue) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                eventProperties.put("is_first_recharge", obj);
                if (value == null || (boolValueOf = Boolean.valueOf(value.LJIIIZ())) == null || !boolValueOf.booleanValue()) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                eventProperties.put("is_integration_recharge", obj2);
                C21060817Nb.LIZJ(eventProperties);
                C21060817Nb.LIZIZ(eventProperties);
                if (!C21046517Ho.LIZJ()) {
                    str = "0";
                }
                eventProperties.put("is_in_pk", str);
                Long lGc = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService().Gc();
                if (lGc != null) {
                    jLongValue = lGc.longValue();
                } else {
                    jLongValue = 0;
                }
                eventProperties.put("pk_left_time", String.valueOf(jLongValue));
            }
        });
        c21152917jQ.LIZ(new InterfaceC21153117jS() { // from class: X.17jq
            /* JADX WARN: Removed duplicated region for block: B:63:0x0152  */
            @Override // X.InterfaceC21153117jS
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.String r18, java.util.Collection r19, java.util.Map r20) {
                /*
                    Method dump skipped, instructions count: 387
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C21155517jq.LIZ(java.lang.String, java.util.Collection, java.util.Map):void");
            }
        });
        c21152917jQ.LIZ(new InterfaceC21153117jS() { // from class: X.17jR
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC21153117jS
            public final void LIZ(String eventName, Collection eventContext, Map eventProperties) {
                C21158117kG c21158117kGLJ;
                AbstractC21156117jw abstractC21156117jw;
                String str;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(eventProperties, "eventProperties");
                Intrinsics.checkNotNullParameter(eventContext, "eventContext");
                InterfaceC21157517kA interfaceC21157517kALIZ = C21154017jb.LIZ();
                if (interfaceC21157517kALIZ != null && (c21158117kGLJ = interfaceC21157517kALIZ.LJ()) != null && (abstractC21156117jw = (AbstractC21156117jw) c21158117kGLJ.LIZIZ) != null) {
                    CharSequence charSequence = (CharSequence) ((LinkedHashMap) eventProperties).get("is_discount_package");
                    if (charSequence == null || charSequence.length() == 0) {
                        if (abstractC21156117jw.LJII() > 0) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        eventProperties.put("is_discount_package", str);
                    }
                }
            }
        });
        c21152917jQ.LIZ(new InterfaceC21153117jS() { // from class: X.17jx
            @Override // X.InterfaceC21153117jS
            public final void LIZ(String eventName, Collection eventContext, Map eventProperties) {
                InterfaceC21156717k2 value;
                boolean z;
                Object obj;
                InterfaceC21157917kE<InterfaceC21156717k2> interfaceC21157917kELJI;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(eventProperties, "eventProperties");
                Intrinsics.checkNotNullParameter(eventContext, "eventContext");
                InterfaceC21157517kA interfaceC21157517kALIZ = C21154017jb.LIZ();
                if (interfaceC21157517kALIZ != null && (interfaceC21157917kELJI = interfaceC21157517kALIZ.LJI()) != null) {
                    value = interfaceC21157917kELJI.getValue();
                } else {
                    value = null;
                }
                boolean zLIZIZ = C21160617kf.LIZIZ(value);
                if (zLIZIZ && C21105217bj.LIZ().LIZ()) {
                    z = true;
                } else {
                    z = false;
                }
                String str = ProfileManager.VERSION;
                if (!zLIZIZ) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                eventProperties.put("is_fast_pay", obj);
                if (!z) {
                    str = "0";
                }
                eventProperties.put("open_fast_pay_opt", str);
            }
        });
        c21152917jQ.LIZ(new InterfaceC21153117jS() { // from class: X.17jr
            @Override // X.InterfaceC21153117jS
            public final void LIZ(String eventName, Collection eventContext, Map eventProperties) {
                String diamondDesc;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(eventProperties, "eventProperties");
                Intrinsics.checkNotNullParameter(eventContext, "eventContext");
                ArrayList arrayList = new ArrayList();
                for (Object obj : eventContext) {
                    if (obj instanceof AbstractC21156117jw) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    AbstractC21156117jw abstractC21156117jw = (AbstractC21156117jw) it.next();
                    eventProperties.put("money", String.valueOf(abstractC21156117jw.LJIIIIZZ()));
                    eventProperties.put("money_paid", String.valueOf(abstractC21156117jw.LJI()));
                    eventProperties.put("given_scores", String.valueOf(abstractC21156117jw.LJII()));
                    IPanelExtraInfo iPanelExtraInfo = abstractC21156117jw.LIZJ().getPanelExtraInfo().get(Long.valueOf(abstractC21156117jw.LJI()));
                    if (iPanelExtraInfo == null || (diamondDesc = iPanelExtraInfo.getDiamondDesc()) == null) {
                        diamondDesc = "";
                    }
                    String strLIZLLL = abstractC21156117jw.LIZLLL();
                    if (diamondDesc.length() == 0) {
                        diamondDesc = strLIZLLL;
                    }
                    eventProperties.put("deal_badge", diamondDesc);
                }
            }
        });
        c21152917jQ.LIZ(new InterfaceC21153117jS() { // from class: X.17kn
            @Override // X.InterfaceC21153117jS
            public final void LIZ(String eventName, Collection eventContext, Map eventProperties) {
                String str;
                String strValueOf;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(eventProperties, "eventProperties");
                Intrinsics.checkNotNullParameter(eventContext, "eventContext");
                InterfaceC21157517kA interfaceC21157517kALIZ = C21154017jb.LIZ();
                if (interfaceC21157517kALIZ == null || !interfaceC21157517kALIZ.LJI().getValue().LIZIZ()) {
                    return;
                }
                boolean zLIZ = C21158317kI.LIZ();
                if (zLIZ) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                eventProperties.put("if_deduction", str);
                ArrayList arrayList = new ArrayList();
                for (Object obj : eventContext) {
                    if (obj instanceof AbstractC21156117jw) {
                        arrayList.add(obj);
                    }
                }
                AbstractC21156117jw abstractC21156117jw = (AbstractC21156117jw) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                if (zLIZ && abstractC21156117jw != null) {
                    long jLJI = abstractC21156117jw.LJI();
                    InterfaceC921800ZzD service = C21161317km.a.getService(InterfaceC21186817ot.class);
                    Intrinsics.checkNotNull(service);
                    long jLIZIZ = ((InterfaceC21186817ot) service).LIZIZ(C21178417nX.LIZ());
                    if (jLIZIZ >= jLJI) {
                        strValueOf = String.valueOf(jLJI / 10);
                    } else {
                        strValueOf = String.valueOf(jLIZIZ / 10);
                    }
                    eventProperties.put("deduction_amt", strValueOf);
                }
            }
        });
    }

    @Override // X.InterfaceC21153217jT
    public final void LIZ(InterfaceC21153117jS provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        LIZIZ.add(provider);
    }

    public final void LIZIZ(String eventName, Collection eventContext, Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventContext, "eventContext");
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC21153117jS) it.next()).LIZ(eventName, eventContext, map);
        }
    }

    public final void LIZJ(String eventName, Collection eventContext, Map eventProperties) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventProperties, "eventProperties");
        Intrinsics.checkNotNullParameter(eventContext, "eventContext");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZIZ(eventName, eventContext, linkedHashMap);
        linkedHashMap.putAll(eventProperties);
        C1148780ftJ.LIZLLL(eventName, linkedHashMap, IRoom.class, C274780Aj3.class);
    }
}
