package X;

import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.ss.android.ugc.aweme.backflow.luckyfissonreflow.LuckyFissonReflowTrigger;

/* renamed from: X.11Dn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19507211Dn implements InterfaceC19821612aB {
    public static final C19507211Dn LIZ = new C19507211Dn();
    public static String LIZIZ = "";

    @Override // X.InterfaceC19821612aB
    public final String getId() {
        return "LuckyReflowDialogRegistryNew";
    }

    @Override // X.InterfaceC19821612aB
    public final int getPriority() {
        return 1;
    }

    @Override // X.InterfaceC19821612aB
    public final C11EK getBarrierCondition() {
        return Avoid.INSTANCE;
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC19823412aT getCondition() {
        return C19822912aO.LIZJ;
    }

    @Override // X.InterfaceC19821612aB
    public final Trigger getTrigger() {
        return LuckyFissonReflowTrigger.LIZ;
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return new C20805216Mt();
    }
}
