package com.bytedance.android.live.revlink.link.biz.component;

import X.AbstractC20930516oe;
import X.C1639270seQ;
import X.C20523015Cf;
import X.C20892816iZ;
import X.C20900316jm;
import X.C20959516tK;
import X.C21223317um;
import X.InterfaceC20910516lQ;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext.PkBaseResult;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiLastResultComponent$attach$1 extends FunctionReferenceImpl implements Function1<AbstractC20930516oe, Unit> {
    public MultiLastResultComponent$attach$1(Object obj) {
        super(1, obj, MultiLastResultComponent.class, "onPKStateChange", "onPKStateChange(Lcom/bytedance/android/live/revlink/impl/mergepk/pkbase/statemachine/PkBaseStateMachine$State;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC20930516oe abstractC20930516oe) {
        invoke2(abstractC20930516oe);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC20930516oe abstractC20930516oe) {
        InterfaceC20910516lQ battleSettings;
        String strLIZ;
        MultiLastResultComponent multiLastResultComponent = (MultiLastResultComponent) this.receiver;
        multiLastResultComponent.getClass();
        if (abstractC20930516oe != null) {
            if (abstractC20930516oe.LIZIZ()) {
                Map<String, PkBaseResult> value = multiLastResultComponent.LIZ().f6076t.getValue();
                InterfaceC20910516lQ battleSettings2 = multiLastResultComponent.LIZ().getBattleSettings();
                if (((battleSettings2 != null && battleSettings2.getBattleId() == 0) || ((battleSettings = multiLastResultComponent.LIZ().getBattleSettings()) != null && C20892816iZ.LIZJ(battleSettings))) && value != null) {
                    List<IAnchorLinkUser> list = C20900316jm.LJJIIZ(multiLastResultComponent).LJ;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = ((CopyOnWriteArrayList) list).iterator();
                    while (it.hasNext()) {
                        IBaseUser user = ((IPkLinkUserInfo) it.next()).getUser();
                        if (user == null || (strLIZ = C1639270seQ.LIZ(user)) == null) {
                            strLIZ = "";
                        }
                        arrayList.add(strLIZ);
                    }
                    Map<String, Integer> map = multiLastResultComponent.e;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                        Object key = entry.getKey();
                        int iIntValue = ((Number) entry.getValue()).intValue();
                        if (iIntValue != 3 && iIntValue != 4 && arrayList.contains(key)) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    if (value.size() == linkedHashMap.size() && (!value.isEmpty())) {
                        C21223317um.LIZJ(4, C20523015Cf.LIZ(multiLastResultComponent), "show last result from pkStateObserver", null);
                        multiLastResultComponent.LIZ().v.setValue(Boolean.TRUE);
                        return;
                    }
                }
            }
            C21223317um.LIZJ(4, "ttlive_anchor_link_multi_pk", "hide last result from pkStateObserver", null);
            multiLastResultComponent.LIZ().v.setValue(Boolean.FALSE);
            if (abstractC20930516oe instanceof C20959516tK) {
                ((LinkedHashMap) multiLastResultComponent.e).clear();
                multiLastResultComponent.e.putAll(multiLastResultComponent.b.h.n);
                ((ArrayList) multiLastResultComponent.f).clear();
                ((ArrayList) multiLastResultComponent.f).addAll(C20900316jm.LJJIIZ(multiLastResultComponent).LJ);
            }
        }
    }
}
