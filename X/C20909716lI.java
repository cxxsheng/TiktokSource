package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBreakthroughConfig;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.16lI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20909716lI {
    public final InterfaceC1487320ohL LIZ;
    public final InterfaceC20901816k1 LIZIZ;
    public final C20909516lG LIZJ;
    public boolean LIZLLL;

    public final Map<String, String> LIZ() {
        Map<String, String> mapLIZ = this.LIZJ.LIZ();
        mapLIZ.put("battle_mode", "individual_pk");
        return mapLIZ;
    }

    public C20909716lI(InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1487320ohL interfaceC1487320ohL) {
        this.LIZ = interfaceC1487320ohL;
        this.LIZIZ = interfaceC20901816k1;
        this.LIZJ = new C20909516lG(interfaceC20901816k1, interfaceC1487320ohL);
    }

    public final void LIZIZ(Function1 function1, boolean z) {
        C20903816kL c20903816kLN;
        if (z && !this.LIZLLL) {
            this.LIZLLL = true;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(LIZ());
            linkedHashMap.putAll(this.LIZJ.LIZIZ());
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
            if (interfaceC20901816k1 != null && (c20903816kLN = interfaceC20901816k1.N()) != null) {
                c20903816kLN.LJIIL(c20936016pX);
            }
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            if (function1 != null) {
                function1.invoke(c1148580fsz);
            }
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_end", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    public final void LIZJ(Function1 function1, boolean z) {
        int size;
        InterfaceC20908616l7 interfaceC20908616l7Q;
        String str;
        String string;
        InterfaceC20912116lg interfaceC20912116lgU1;
        IBattleConfigSetting iBattleConfigSettingXr0;
        IBreakthroughConfig breakthroughConfig;
        List<IBreakthroughConfig.IStage> stages;
        IBreakthroughConfig.IStage iStage;
        InterfaceC20912116lg interfaceC20912116lgU12;
        IBattleConfigSetting iBattleConfigSettingXr02;
        IBreakthroughConfig breakthroughConfig2;
        List<IBreakthroughConfig.IStage> stages2;
        if (!z) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LIZ());
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null && (interfaceC20912116lgU12 = interfaceC20901816k1.U1()) != null && (iBattleConfigSettingXr02 = interfaceC20912116lgU12.Xr0()) != null && (breakthroughConfig2 = iBattleConfigSettingXr02.getBreakthroughConfig()) != null && (stages2 = breakthroughConfig2.getStages()) != null) {
            size = stages2.size();
        } else {
            size = 0;
        }
        if (size > 0) {
            InterfaceC20901816k1 interfaceC20901816k12 = this.LIZIZ;
            if (interfaceC20901816k12 == null || (interfaceC20912116lgU1 = interfaceC20901816k12.U1()) == null || (iBattleConfigSettingXr0 = interfaceC20912116lgU1.Xr0()) == null || (breakthroughConfig = iBattleConfigSettingXr0.getBreakthroughConfig()) == null || (stages = breakthroughConfig.getStages()) == null || (iStage = stages.get(size - 1)) == null || (string = Long.valueOf(iStage.getTargetScore()).toString()) == null) {
                string = "0";
            }
            linkedHashMap.put("pve_target_value", string);
        }
        InterfaceC20901816k1 interfaceC20901816k13 = this.LIZIZ;
        if (interfaceC20901816k13 != null && (interfaceC20908616l7Q = interfaceC20901816k13.Q()) != null) {
            if (interfaceC20908616l7Q.PE()) {
                str = "inviter";
            } else {
                str = "invitee";
            }
            linkedHashMap.put("anchor_type", str);
            interfaceC20908616l7Q.OF(false);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        if (function1 != null) {
            function1.invoke(c1148580fsz);
        }
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_start", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
