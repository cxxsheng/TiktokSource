package com.bytedance.android.ec.core.vmsdk;

import X.C1517530pU4;
import X.InterfaceC1533710puA;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class VmSdkConfig {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final Function3<JSModuleManager, C1517530pU4, String, Unit> LJFF;
    public final InterfaceC1533710puA LJI;
    public final InterfaceC1533710puA LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VmSdkConfig)) {
            return false;
        }
        VmSdkConfig vmSdkConfig = (VmSdkConfig) obj;
        return Intrinsics.areEqual(this.LIZ, vmSdkConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, vmSdkConfig.LIZIZ) && this.LIZJ == vmSdkConfig.LIZJ && this.LIZLLL == vmSdkConfig.LIZLLL && Intrinsics.areEqual(this.LJ, vmSdkConfig.LJ) && Intrinsics.areEqual(this.LJFF, vmSdkConfig.LJFF) && Intrinsics.areEqual(this.LJI, vmSdkConfig.LJI) && Intrinsics.areEqual(this.LJII, vmSdkConfig.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, vmSdkConfig.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Function3<JSModuleManager, C1517530pU4, String, Unit> function3 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (function3 == null ? 0 : function3.hashCode())) * 31;
        InterfaceC1533710puA interfaceC1533710puA = this.LJI;
        int iHashCode4 = (iHashCode3 + (interfaceC1533710puA == null ? 0 : interfaceC1533710puA.hashCode())) * 31;
        InterfaceC1533710puA interfaceC1533710puA2 = this.LJII;
        return ((iHashCode4 + (interfaceC1533710puA2 != null ? interfaceC1533710puA2.hashCode() : 0)) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VmSdkConfig(scriptPath=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", enableEcJsb=");
        sb.append(this.LIZJ);
        sb.append(", enableXBridge=");
        sb.append(this.LIZLLL);
        sb.append(", initPath=");
        sb.append(this.LJ);
        sb.append(", initJsModuleManager=");
        sb.append(this.LJFF);
        sb.append(", initListener=");
        sb.append(this.LJI);
        sb.append(", serviceListener=");
        sb.append(this.LJII);
        sb.append(", bizName=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ VmSdkConfig(String str, String str2, boolean z, String str3, Function3 function3, int i) {
        String str4;
        Function3 function32 = function3;
        String strLJIIIIZZ = str3;
        boolean z2 = (i & 4) != 0 ? true : z;
        boolean z3 = (i & 8) != 0;
        strLJIIIIZZ = (i & 16) != 0 ? VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().LJIIIIZZ() : strLJIIIIZZ;
        function32 = (i & 32) != 0 ? null : function32;
        if ((i & 256) != 0) {
            str4 = "shopping";
        } else {
            str4 = null;
        }
        this(str, str2, z2, z3, strLJIIIIZZ, function32, null, null, str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VmSdkConfig(String scriptPath, String name, boolean z, boolean z2, String str, Function3<? super JSModuleManager, ? super C1517530pU4, ? super String, Unit> function3, InterfaceC1533710puA interfaceC1533710puA, InterfaceC1533710puA interfaceC1533710puA2, String bizName) {
        Intrinsics.checkNotNullParameter(scriptPath, "scriptPath");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bizName, "bizName");
        this.LIZ = scriptPath;
        this.LIZIZ = name;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = str;
        this.LJFF = function3;
        this.LJI = interfaceC1533710puA;
        this.LJII = interfaceC1533710puA2;
        this.LJIIIIZZ = bizName;
    }
}
