package X;

import android.app.Dialog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.service.DialogMonitorServiceImpl;
import com.ss.android.ugc.aweme.lego.LegoTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CzJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252541CzJ implements IDialogMonitorService {
    public static final C2252541CzJ LIZIZ = new C2252541CzJ();
    public final /* synthetic */ IDialogMonitorService LIZ;

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final InterfaceC856030XbK LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final void LIZJ(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.LIZ.LIZJ(dialog);
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final void LIZLLL(Dialog dialog, String registryTaskId) {
        Intrinsics.checkNotNullParameter(registryTaskId, "registryTaskId");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.LIZ.LIZLLL(dialog, registryTaskId);
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final void LJ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ.LJ(eventType);
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final void LJFF() {
        this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final LegoTask LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final void LJII() {
        this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final void LJIIIIZZ(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.LIZ.LJIIIIZZ(dialog);
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final void LJIIIZ() {
        this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final Object LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.dialog_monitor.IDialogMonitorService
    public final void LJIIJJI(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.LIZ.LJIIJJI(dialog);
    }

    public C2252541CzJ() {
        IDialogMonitorService iDialogMonitorServiceLJIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDialogMonitorService.class, false);
        if (serviceFromMap != null) {
            iDialogMonitorServiceLJIIL = (IDialogMonitorService) serviceFromMap;
        } else {
            iDialogMonitorServiceLJIIL = DialogMonitorServiceImpl.LJIIL();
        }
        this.LIZ = iDialogMonitorServiceLJIIL;
    }
}
