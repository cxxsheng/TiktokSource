package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.AbstractC20930516oe;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C20882916gy;
import X.C20892016iR;
import X.C20900316jm;
import X.C20930716og;
import X.C20936016pX;
import X.C20958016t5;
import X.C20959416tJ;
import X.C20959516tK;
import X.InterfaceC20867216eR;
import X.InterfaceC20882216gr;
import X.InterfaceC20912116lg;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.pk.service.IPkAudienceLoadService;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleAudiencePKComponent$attach$2 extends FunctionReferenceImpl implements Function1<AbstractC20930516oe, Unit> {
    public DoubleAudiencePKComponent$attach$2(Object obj) {
        super(1, obj, DoubleAudiencePKComponent.class, "onPKStateChange", "onPKStateChange(Lcom/bytedance/android/live/revlink/impl/mergepk/pkbase/statemachine/PkBaseStateMachine$State;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC20930516oe abstractC20930516oe) {
        invoke2(abstractC20930516oe);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC20930516oe abstractC20930516oe) {
        InterfaceC20882216gr interfaceC20882216grLLLLLLLLL;
        long jLongValue;
        MutableLiveData mutableLiveDataIa0;
        Long l;
        IVoteSetting voteSetting;
        DoubleAudiencePKComponent doubleAudiencePKComponent = (DoubleAudiencePKComponent) this.receiver;
        if (abstractC20930516oe == null) {
            doubleAudiencePKComponent.getClass();
            return;
        }
        C20882916gy c20882916gy = doubleAudiencePKComponent.c;
        boolean z = abstractC20930516oe instanceof C20958016t5;
        IPkAudienceLoadService.LoadType loadType = null;
        if (z) {
            InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(doubleAudiencePKComponent);
            if (interfaceC20912116lgLJJL != null) {
                voteSetting = interfaceC20912116lgLJJL.getVoteSetting();
            } else {
                voteSetting = null;
            }
            c20882916gy.LIZ = voteSetting;
            InterfaceC20912116lg interfaceC20912116lgLJJL2 = C20900316jm.LJJL(doubleAudiencePKComponent);
            if (interfaceC20912116lgLJJL2 != null) {
                interfaceC20912116lgLJJL2.oz0();
            }
        } else if (abstractC20930516oe instanceof C20959416tJ) {
            c20882916gy.getClass();
        }
        if (doubleAudiencePKComponent.i) {
            if (z) {
                doubleAudiencePKComponent.f.clear();
                doubleAudiencePKComponent.k = false;
                doubleAudiencePKComponent.g = false;
            } else if (doubleAudiencePKComponent.j && doubleAudiencePKComponent.g && ((abstractC20930516oe instanceof C20959416tJ) || (abstractC20930516oe instanceof C20959516tK))) {
                doubleAudiencePKComponent.LIZ(1000L, "finish_or_penal");
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            linkedHashMap.put("pk_status", ProfileManager.VERSION);
            InterfaceC20912116lg interfaceC20912116lgLJJL3 = C20900316jm.LJJL(doubleAudiencePKComponent);
            if (interfaceC20912116lgLJJL3 != null && (mutableLiveDataIa0 = interfaceC20912116lgLJJL3.Ia0()) != null && (l = (Long) mutableLiveDataIa0.getValue()) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
            }
            linkedHashMap.put("pkleft_time", String.valueOf(jLongValue));
        } else if ((abstractC20930516oe instanceof C20959416tJ) || (abstractC20930516oe instanceof C20959516tK)) {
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
            if (abstractC20930516oe instanceof C20930716og) {
                return;
            }
            C20892016iR c20892016iRLJIIZILJ = C20900316jm.LJIIZILJ(doubleAudiencePKComponent);
            if (c20892016iRLJIIZILJ != null) {
                loadType = c20892016iRLJIIZILJ.LIZJ;
            }
            if (loadType == IPkAudienceLoadService.LoadType.MessageLoad || (interfaceC20882216grLLLLLLLLL = doubleAudiencePKComponent.getContext().LLLLLLLLL()) == null) {
                return;
            }
            interfaceC20882216grLLLLLLLLL.lC();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
