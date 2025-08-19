package X;

import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ZaJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906360ZaJ implements InterfaceC20886316hW, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC20886316hW
    public final boolean C() {
        C906330ZaG currentClient = ((InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class)).getCurrentClient();
        if (currentClient != null && currentClient.C()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20886316hW
    public final String Dn0() {
        JSONObject jSONObjectLJFF;
        C906330ZaG currentClient = ((InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class)).getCurrentClient();
        if (currentClient != null && (jSONObjectLJFF = currentClient.LJFF()) != null) {
            return jSONObjectLJFF.optString("url:");
        }
        return null;
    }

    @Override // X.InterfaceC20886316hW
    public final C906450ZaS bw0() {
        C906330ZaG currentClient = ((InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class)).getCurrentClient();
        if (currentClient != null) {
            return currentClient.LIZIZ().LIZ();
        }
        return null;
    }

    @Override // X.InterfaceC20886316hW
    public final String getCurrentResolution() {
        C906330ZaG currentClient = ((InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class)).getCurrentClient();
        if (currentClient != null) {
            return currentClient.LIZJ();
        }
        return null;
    }

    @Override // X.InterfaceC20886316hW
    public final boolean getHasFirstFrame() {
        C906330ZaG currentClient = ((InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class)).getCurrentClient();
        if (currentClient != null && currentClient.LJ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20886316hW
    public final void releaseEffect() {
        C906330ZaG currentClient = ((InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class)).getCurrentClient();
        if (currentClient != null) {
            currentClient.LJI();
        }
    }

    @Override // X.InterfaceC20886316hW
    public final boolean getPlayPrepared() {
        MutableLiveData<Boolean> mutableLiveDataLIZ;
        C906330ZaG currentClient = ((InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class)).getCurrentClient();
        if (currentClient != null && (mutableLiveDataLIZ = currentClient.LIZLLL().LIZ()) != null) {
            return Intrinsics.areEqual(mutableLiveDataLIZ.getValue(), Boolean.TRUE);
        }
        return false;
    }

    @Override // X.InterfaceC20886316hW
    public final boolean isPlaying() {
        MutableLiveData<Boolean> mutableLiveDataLIZIZ;
        C906330ZaG currentClient = ((InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class)).getCurrentClient();
        if (currentClient != null && (mutableLiveDataLIZIZ = currentClient.LIZLLL().LIZIZ()) != null) {
            return Intrinsics.areEqual(mutableLiveDataLIZIZ.getValue(), Boolean.TRUE);
        }
        return false;
    }

    @Override // X.InterfaceC20886316hW
    public final void kJ(String str) {
        C906330ZaG currentClient = ((InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class)).getCurrentClient();
        if (currentClient != null) {
            currentClient.LJIIIZ(str);
        }
    }

    @Override // X.InterfaceC20886316hW
    public final void qg1(String resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        C906330ZaG currentClient = ((InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class)).getCurrentClient();
        if (currentClient != null) {
            currentClient.LJIIJJI(resolution);
        }
    }
}
