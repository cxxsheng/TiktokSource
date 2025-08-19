package com.bytedance.android.live.revlink.link.biz.audiencecomponent;

import X.AbstractC20930516oe;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C20900316jm;
import X.C20936016pX;
import X.C20958016t5;
import X.InterfaceC20867216eR;
import X.InterfaceC20912116lg;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiAudienceOtherComponent$attach$2 extends FunctionReferenceImpl implements Function1<AbstractC20930516oe, Unit> {
    public MultiAudienceOtherComponent$attach$2(Object obj) {
        super(1, obj, MultiAudienceOtherComponent.class, "onPkStateChange", "onPkStateChange(Lcom/bytedance/android/live/revlink/impl/mergepk/pkbase/statemachine/PkBaseStateMachine$State;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC20930516oe abstractC20930516oe) {
        invoke2(abstractC20930516oe);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC20930516oe abstractC20930516oe) {
        long jLongValue;
        MutableLiveData mutableLiveDataIa0;
        Long l;
        MultiAudienceOtherComponent multiAudienceOtherComponent = (MultiAudienceOtherComponent) this.receiver;
        multiAudienceOtherComponent.getClass();
        if (abstractC20930516oe != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (abstractC20930516oe instanceof C20958016t5) {
                linkedHashMap.put("pk_status", ProfileManager.VERSION);
                InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(multiAudienceOtherComponent);
                if (interfaceC20912116lgLJJL != null && (mutableLiveDataIa0 = interfaceC20912116lgLJJL.Ia0()) != null && (l = (Long) mutableLiveDataIa0.getValue()) != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = -1;
                }
                linkedHashMap.put("pkleft_time", String.valueOf(jLongValue));
            } else {
                linkedHashMap.put("pk_status", "0");
            }
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_transfer_pk_context", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }
}
