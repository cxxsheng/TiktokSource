package X;

import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u9o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697170u9o implements InterfaceC1697150u9m {
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();

    @Override // X.InterfaceC1697150u9m
    public final void LIZIZ(Map<String, String> map) {
    }

    @Override // X.InterfaceC1697150u9m
    public final EnterData LIZJ() {
        return null;
    }

    @Override // X.InterfaceC1697150u9m
    public final void LIZLLL(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // X.InterfaceC1697150u9m
    public final void LJ(Map<String, String> map) {
    }

    @Override // X.InterfaceC1697150u9m
    public final String LJII() {
        return "";
    }

    @Override // X.InterfaceC1697200u9r
    public final InterfaceC1697150u9m LJIIIIZZ() {
        return null;
    }

    @Override // X.InterfaceC1697150u9m
    public final String LJIIIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return "";
    }

    @Override // X.InterfaceC1697150u9m
    public final Map<String, String> LJIIJ() {
        return null;
    }

    @Override // X.InterfaceC1697150u9m
    public final void LJIIJJI(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // X.InterfaceC1697150u9m
    public final Map<String, String> LJIILIIL() {
        return null;
    }

    @Override // X.InterfaceC1697150u9m
    public final void LJIILJJIL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // X.InterfaceC1697150u9m
    public final void LJIILL(HashMap errorMap, C1697180u9p mobConfig) {
        Intrinsics.checkNotNullParameter(errorMap, "errorMap");
        Intrinsics.checkNotNullParameter(mobConfig, "mobConfig");
    }

    @Override // X.InterfaceC1697150u9m
    public final boolean LJIILLIIL() {
        return false;
    }

    @Override // X.InterfaceC1697150u9m
    public final String LJIIZILJ() {
        return "";
    }

    @Override // X.InterfaceC1697150u9m
    public final InterfaceC1697150u9m LJIJ() {
        return null;
    }

    @Override // X.InterfaceC1697200u9r
    public final void LJIJJ(InterfaceC1697150u9m interfaceC1697150u9m) {
    }

    @Override // X.InterfaceC1697150u9m
    public final void LJIJJLI(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // X.InterfaceC1697150u9m
    public final Map<String, String> LJIL() {
        return null;
    }

    @Override // X.InterfaceC1697150u9m
    public final void LJJ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // X.InterfaceC1697150u9m
    public final String getExtraParams(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return "";
    }

    @Override // X.InterfaceC1697150u9m
    public final String key() {
        return "__GLOBAL_KEY";
    }

    @Override // X.InterfaceC1697150u9m
    public final void onBind() {
    }

    @Override // X.InterfaceC1697150u9m
    public final void onUnBind() {
    }

    @Override // X.InterfaceC1697150u9m
    public final InterfaceC1697150u9m LJI(String str) {
        return new C1697170u9o();
    }

    @Override // X.InterfaceC1697150u9m
    public final void LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.remove(key);
    }

    @Override // X.InterfaceC1697150u9m
    public final InterfaceC1697150u9m LJFF(InterfaceC1697150u9m newContext) {
        Intrinsics.checkNotNullParameter(newContext, "newContext");
        return new C1697170u9o();
    }

    @Override // X.InterfaceC1697150u9m
    public final String getParams(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.get(key);
    }

    @Override // X.InterfaceC1697150u9m
    public final Map<String, String> LJIIL(boolean z, boolean z2) {
        return this.LIZ;
    }

    @Override // X.InterfaceC1697150u9m
    public final void LJIJI(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap<String, String> concurrentHashMap = this.LIZ;
        if (str == null) {
            str = "";
        }
        concurrentHashMap.put(key, str);
    }
}
