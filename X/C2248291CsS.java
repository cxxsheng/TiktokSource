package X;

import android.content.ComponentCallbacks2;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpReplaceGetMainActivityMethodExp;
import com.ss.android.ugc.aweme.services.specialplus.PlusStatus;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* renamed from: X.1CsS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248291CsS implements InterfaceC1340580ksf {
    public static final C2248291CsS LIZ = new C2248291CsS();
    public static final String LIZIZ = "MainBottomTabViewProxy";

    @Override // X.InterfaceC1340580ksf
    public final void LIZIZ() {
        InterfaceC2248321CsV interfaceC2248321CsVLIZ = LIZ();
        if (interfaceC2248321CsVLIZ != null) {
            interfaceC2248321CsVLIZ.LIZIZ();
        }
    }

    @Override // X.InterfaceC1340580ksf
    public final void LJIIIIZZ() {
        InterfaceC2248321CsV interfaceC2248321CsVLIZ = LIZ();
        if (interfaceC2248321CsVLIZ != null) {
            interfaceC2248321CsVLIZ.LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC1340580ksf
    public final boolean LJIIJ() {
        InterfaceC2248321CsV interfaceC2248321CsVLIZ = LIZ();
        if (interfaceC2248321CsVLIZ != null) {
            return interfaceC2248321CsVLIZ.LJIIJ();
        }
        return false;
    }

    @Override // X.InterfaceC1340580ksf
    public final boolean Pd() {
        InterfaceC2248321CsV interfaceC2248321CsVLIZ = LIZ();
        if (interfaceC2248321CsVLIZ != null) {
            interfaceC2248321CsVLIZ.Pd();
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1340580ksf
    public final boolean Td() {
        InterfaceC2248321CsV interfaceC2248321CsVLIZ = LIZ();
        if (interfaceC2248321CsVLIZ != null) {
            return interfaceC2248321CsVLIZ.Td();
        }
        return false;
    }

    @Override // X.InterfaceC1340580ksf
    public final void Ud() {
        InterfaceC2248321CsV interfaceC2248321CsVLIZ = LIZ();
        if (interfaceC2248321CsVLIZ != null) {
            interfaceC2248321CsVLIZ.LJLLJ(false);
        }
    }

    @Override // X.InterfaceC1340580ksf
    public final boolean getSpecialPlusPopIsShowing() {
        InterfaceC2248321CsV interfaceC2248321CsVLIZ = LIZ();
        if (interfaceC2248321CsVLIZ != null) {
            return interfaceC2248321CsVLIZ.getSpecialPlusPopIsShowing();
        }
        return false;
    }

    @Override // X.InterfaceC1340580ksf
    public final PlusStatus getSpecialPlusV2Status() {
        PlusStatus specialPlusV2Status;
        InterfaceC2248321CsV interfaceC2248321CsVLIZ = LIZ();
        if (interfaceC2248321CsVLIZ == null || (specialPlusV2Status = interfaceC2248321CsVLIZ.getSpecialPlusV2Status()) == null) {
            return PlusStatus.NONE;
        }
        return specialPlusV2Status;
    }

    public static InterfaceC2248321CsV LIZ() {
        LifecycleOwner mainActivityLifecycleOwner;
        if (HpReplaceGetMainActivityMethodExp.LIZ()) {
            mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        } else {
            ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
            if (mainActivity instanceof LifecycleOwner) {
                mainActivityLifecycleOwner = (LifecycleOwner) mainActivity;
            }
            return null;
        }
        if (mainActivityLifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            return (InterfaceC2248321CsV) C788130Up6.LJFF(InterfaceC2248321CsV.class, mainActivityLifecycleOwner);
        }
        return null;
    }

    @Override // X.InterfaceC1340580ksf
    public final void Rd(String str, Long l) {
        InterfaceC2248321CsV interfaceC2248321CsVLIZ = LIZ();
        if (interfaceC2248321CsVLIZ != null) {
            interfaceC2248321CsVLIZ.Rd(str, l);
        }
    }

    @Override // X.InterfaceC1340580ksf
    public final void Sd(String str, Long l) {
        InterfaceC2248321CsV interfaceC2248321CsVLIZ = LIZ();
        if (interfaceC2248321CsVLIZ != null) {
            interfaceC2248321CsVLIZ.Sd(str, l);
        }
    }

    @Override // X.InterfaceC1340580ksf
    public final void LIZJ(int i, String str, boolean z) {
        InterfaceC2248321CsV interfaceC2248321CsVLIZ = LIZ();
        if (interfaceC2248321CsVLIZ != null) {
            interfaceC2248321CsVLIZ.LIZJ(i, str, z);
        }
    }

    public static final void LIZLLL(String str, C1022570cbk c1022570cbk, String str2) {
        String str3 = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('-');
        sb.append(c1022570cbk.LIZ);
        sb.append(": ");
        sb.append(str2);
        ALog.i(str3, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00db, code lost:
    
        if (r10.intValue() == r3) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00dd, code lost:
    
        LIZLLL(r7, r24, "same count , skip update");
        r2 = r24.LIZ;
        r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e8, code lost:
    
        if (r0 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ea, code lost:
    
        r0 = r0.getBadgeGuideComponentParams(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ee, code lost:
    
        if (r0 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00f0, code lost:
    
        r8 = r0.LIZJ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00f4, code lost:
    
        if ((r8 instanceof X.C2248311CsU) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00f6, code lost:
    
        r8 = (X.C2248311CsU) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00f8, code lost:
    
        if (r8 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0102, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r24.LIZ, r8.LIZ) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x010c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r24.LIZIZ, r8.LIZIZ) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x010e, code lost:
    
        r8.LIZJ = r3;
        LIZLLL(r7, r24, "update countForAppIcon to " + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0121, code lost:
    
        r26.invoke(new X.C2248251CsO(r3, r5, r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0129, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0156, code lost:
    
        if (r12.intValue() == r2) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0180  */
    @Override // X.InterfaceC1340580ksf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Vd(final X.C1022570cbk r24, boolean r25, final kotlin.jvm.functions.Function1 r26) {
        /*
            Method dump skipped, instructions count: 777
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2248291CsS.Vd(X.0cbk, boolean, kotlin.jvm.functions.Function1):void");
    }
}
