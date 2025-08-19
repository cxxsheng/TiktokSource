package X;

import Y.AObjectS521S0100000_43;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.api.service.IDegradeTask;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16sK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20953316sK extends C20914716m6 implements IDegradeTask {
    public final InterfaceC20896516jA a;
    public final InterfaceC1487320ohL b;
    public final InterfaceC20901816k1 c;
    public final InterfaceC20897816jN d;
    public boolean e;
    public boolean f;
    public boolean g;
    public String h = "";
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 5));

    @Override // com.bytedance.android.live.revlink.api.service.IDegradeTask
    public final void onRecover() {
    }

    public final InterfaceC20862716di LJIILL() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LJJZZIII();
        }
        return null;
    }

    @Override // com.bytedance.android.live.revlink.api.service.IDegradeTask
    public final void onClear() {
        C20991216yR c20991216yRLJLJLJ;
        InterfaceC20862716di interfaceC20862716diLJIILL = LJIILL();
        if (interfaceC20862716diLJIILL != null && (c20991216yRLJLJLJ = interfaceC20862716diLJIILL.LJLJLJ()) != null) {
            c20991216yRLJLJLJ.LJLILLLLZI(this);
        }
        this.e = false;
    }

    public final void LJIL() {
        C20991216yR c20991216yRLJLJLJ;
        boolean z;
        InterfaceC20862716di interfaceC20862716diLJIILL = LJIILL();
        if (interfaceC20862716diLJIILL != null && (c20991216yRLJLJLJ = interfaceC20862716diLJIILL.LJLJLJ()) != null && c20991216yRLJLJLJ.isEngineOn()) {
            c20991216yRLJLJLJ.LJJZZIII(false);
            c20991216yRLJLJLJ.LLJLLL(false);
            String rtcExtInfo = c20991216yRLJLJLJ.getRtcExtInfo();
            if (rtcExtInfo.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.i.getValue().getClass();
                String strLJ = C20997716zU.LJ(rtcExtInfo);
                if (!Intrinsics.areEqual(strLJ, rtcExtInfo)) {
                    c20991216yRLJLJLJ.LJIJJ(strLJ, "degrade");
                }
            }
            String liveCoreExtInfo = c20991216yRLJLJLJ.getLiveCoreExtInfo();
            if (liveCoreExtInfo.length() > 0) {
                String strLIZLLL = ((C20997716zU) this.i.getValue()).LIZLLL(liveCoreExtInfo);
                if (!Intrinsics.areEqual(strLIZLLL, liveCoreExtInfo)) {
                    c20991216yRLJLJLJ.LJIJJLI(strLIZLLL, "degrade");
                }
            }
        }
    }

    @Override // com.bytedance.android.live.revlink.api.service.IDegradeTask
    public final void onDegrade() throws JSONException {
        InterfaceC20862716di interfaceC20862716diLJIILL;
        C20991216yR c20991216yRLJLJLJ;
        InterfaceC20862716di interfaceC20862716diLJIILL2;
        C20991216yR c20991216yRLJLJLJ2;
        String string;
        C20897916jO c20897916jOYF0;
        InterfaceC20862716di interfaceC20862716diLJIILL3;
        C20991216yR c20991216yRLJLJLJ3;
        C20993716yq c20993716yq = null;
        if (!this.e && (interfaceC20862716diLJIILL3 = LJIILL()) != null && (c20991216yRLJLJLJ3 = interfaceC20862716diLJIILL3.LJLJLJ()) != null) {
            this.e = true;
            c20991216yRLJLJLJ3.LLIZ(this);
        }
        C17H1 c17h1LIZJ = C21000516zw.LIZ.LIZJ();
        Intrinsics.checkNotNullParameter(c17h1LIZJ, "<this>");
        if (c17h1LIZJ.getEnable() && c17h1LIZJ.getDegradeEnable() && c17h1LIZJ.getMixDegradeEnable() && (interfaceC20862716diLJIILL = LJIILL()) != null && (c20991216yRLJLJLJ = interfaceC20862716diLJIILL.LJLJLJ()) != null && c20991216yRLJLJLJ.LJJLL() && (interfaceC20862716diLJIILL2 = LJIILL()) != null && (c20991216yRLJLJLJ2 = interfaceC20862716diLJIILL2.LJLJLJ()) != null) {
            C0P7C.LLLJ.getClass();
            C0P7C c0p7c = C643810P6y.LIZIZ;
            if (c0p7c != null) {
                c20993716yq = new C20993716yq(c0p7c);
            }
            c20991216yRLJLJLJ2.LJL(c20993716yq);
            C670470QBm chorusService = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getChorusService();
            if (chorusService != null && chorusService.LJ()) {
                InterfaceC20897816jN interfaceC20897816jN = this.d;
                if (interfaceC20897816jN == null || (c20897916jOYF0 = interfaceC20897816jN.YF0()) == null || (string = Long.valueOf(c20897916jOYF0.LIZ()).toString()) == null) {
                    string = "";
                }
                chorusService.LIZIZ(string);
            }
        }
        LJIL();
        LJIIZILJ(true);
        LJIJ(true);
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void onUserJoined(String interactId) {
        InterfaceC20862716di interfaceC20862716diLJIILL;
        C20991216yR c20991216yRLJLJLJ;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        if (C20884316hC.LIZ() && (interfaceC20862716diLJIILL = LJIILL()) != null && (c20991216yRLJLJLJ = interfaceC20862716diLJIILL.LJLJLJ()) != null) {
            c20991216yRLJLJLJ.LJZ(interactId, false);
        }
    }

    public final void LJIJ(boolean z) {
        NextLiveData<Boolean> nextLiveDataMi1;
        C17G4 roomContext;
        if (!C21000516zw.LIZ.LIZJ().getImDegradeEnable()) {
            return;
        }
        InterfaceC1487320ohL interfaceC1487320ohL = this.b;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && !roomContext.Qv()) {
            return;
        }
        InterfaceC20896516jA interfaceC20896516jA = this.a;
        if (interfaceC20896516jA != null && (nextLiveDataMi1 = interfaceC20896516jA.mi1()) != null && Intrinsics.areEqual(nextLiveDataMi1.getValue(), Boolean.TRUE)) {
            return;
        }
        if (z) {
            if (!this.g) {
                ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).broadcastPerfDowngrade(false);
                this.g = true;
                return;
            }
            return;
        }
        if (!this.g) {
            return;
        }
        ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).broadcastPerfDowngrade(true);
        this.g = false;
    }

    @Override // com.bytedance.android.live.revlink.api.service.IDegradeTask
    public final void onSceneEnter(String scene) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (Intrinsics.areEqual(this.h, scene)) {
            return;
        }
        int iHashCode = scene.hashCode();
        if (iHashCode != -1942410259) {
            if (iHashCode != 3579) {
                if (iHashCode != 3165170) {
                    if (iHashCode == 1544803905 && scene.equals("default") && (Intrinsics.areEqual(this.h, "game") || Intrinsics.areEqual(this.h, "pk") || Intrinsics.areEqual(this.h, "multi_linker"))) {
                        LJIIZILJ(false);
                        LJIJ(false);
                    }
                } else if (scene.equals("game")) {
                    LJIL();
                    LJIIZILJ(true);
                    LJIJ(true);
                }
            } else {
                scene.equals("pk");
            }
        } else {
            scene.equals("multi_linker");
        }
        this.h = scene;
    }

    public final void LJIIZILJ(boolean z) throws JSONException {
        C17G4 roomContext;
        InterfaceC20946216rB interfaceC20946216rBNI;
        C630860Oi1 c630860Oi1LJII;
        InterfaceC907550ZcE interfaceC907550ZcELJIJ;
        InterfaceC631670OjK videoEffectManager;
        C17G4 roomContext2;
        InterfaceC20946216rB interfaceC20946216rBNI2;
        C630860Oi1 c630860Oi1LJII2;
        InterfaceC631670OjK videoEffectManager2;
        C17G4 roomContext3;
        InterfaceC20946216rB interfaceC20946216rBNI3;
        C630860Oi1 c630860Oi1LJII3;
        InterfaceC907550ZcE interfaceC907550ZcELJIJ2;
        InterfaceC631670OjK videoEffectManager3;
        C17G4 roomContext4;
        InterfaceC20946216rB interfaceC20946216rBNI4;
        C630860Oi1 c630860Oi1LJII4;
        InterfaceC631670OjK videoEffectManager4;
        NextLiveData<Boolean> nextLiveDataMi1;
        C17G4 roomContext5;
        if (!C21000516zw.LIZ.LIZJ().getEffectDegradeEnable()) {
            return;
        }
        InterfaceC1487320ohL interfaceC1487320ohL = this.b;
        if (interfaceC1487320ohL != null && (roomContext5 = interfaceC1487320ohL.getRoomContext()) != null && !roomContext5.Qv()) {
            return;
        }
        InterfaceC20896516jA interfaceC20896516jA = this.a;
        if (interfaceC20896516jA != null && (nextLiveDataMi1 = interfaceC20896516jA.mi1()) != null && Intrinsics.areEqual(nextLiveDataMi1.getValue(), Boolean.TRUE)) {
            return;
        }
        if (z) {
            if (!this.f) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("face_extra_model_name", "tt_face_extra_multiguest");
                jSONObject.put("matting_model_name", "tt_matting_multiguest");
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                InterfaceC1487320ohL interfaceC1487320ohL2 = this.b;
                if (interfaceC1487320ohL2 != null && (roomContext4 = interfaceC1487320ohL2.getRoomContext()) != null && (interfaceC20946216rBNI4 = roomContext4.NI()) != null && (c630860Oi1LJII4 = interfaceC20946216rBNI4.LJII()) != null && (videoEffectManager4 = c630860Oi1LJII4.getVideoEffectManager()) != null) {
                    videoEffectManager4.setRenderCacheString("GradedOptConfig", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                InterfaceC1487320ohL interfaceC1487320ohL3 = this.b;
                if (interfaceC1487320ohL3 != null && (roomContext3 = interfaceC1487320ohL3.getRoomContext()) != null && (interfaceC20946216rBNI3 = roomContext3.NI()) != null && (c630860Oi1LJII3 = interfaceC20946216rBNI3.LJII()) != null && (interfaceC907550ZcELJIJ2 = c630860Oi1LJII3.LJIJ()) != null && (videoEffectManager3 = interfaceC907550ZcELJIJ2.getVideoEffectManager()) != null) {
                    videoEffectManager3.setRenderCacheString("GradedOptConfig", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                this.f = true;
                return;
            }
            return;
        }
        if (!this.f) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("face_extra_model_name", "");
        jSONObject2.put("matting_model_name", "");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        InterfaceC1487320ohL interfaceC1487320ohL4 = this.b;
        if (interfaceC1487320ohL4 != null && (roomContext2 = interfaceC1487320ohL4.getRoomContext()) != null && (interfaceC20946216rBNI2 = roomContext2.NI()) != null && (c630860Oi1LJII2 = interfaceC20946216rBNI2.LJII()) != null && (videoEffectManager2 = c630860Oi1LJII2.getVideoEffectManager()) != null) {
            videoEffectManager2.setRenderCacheString("GradedOptConfig", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        }
        InterfaceC1487320ohL interfaceC1487320ohL5 = this.b;
        if (interfaceC1487320ohL5 != null && (roomContext = interfaceC1487320ohL5.getRoomContext()) != null && (interfaceC20946216rBNI = roomContext.NI()) != null && (c630860Oi1LJII = interfaceC20946216rBNI.LJII()) != null && (interfaceC907550ZcELJIJ = c630860Oi1LJII.LJIJ()) != null && (videoEffectManager = interfaceC907550ZcELJIJ.getVideoEffectManager()) != null) {
            videoEffectManager.setRenderCacheString("GradedOptConfig", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        }
        this.f = false;
    }

    public C20953316sK(InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1, InterfaceC20897816jN interfaceC20897816jN) {
        InterfaceC20862716di interfaceC20862716diLJIILL;
        C20991216yR c20991216yRLJLJLJ;
        this.a = interfaceC20896516jA;
        this.b = interfaceC1487320ohL;
        this.c = interfaceC20901816k1;
        this.d = interfaceC20897816jN;
        if (!this.e && (interfaceC20862716diLJIILL = LJIILL()) != null && (c20991216yRLJLJLJ = interfaceC20862716diLJIILL.LJLJLJ()) != null) {
            this.e = true;
            c20991216yRLJLJLJ.LLIZ(this);
        }
    }
}
