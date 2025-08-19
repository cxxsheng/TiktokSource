package X;

import android.app.Application;
import com.bytedance.interaction.game.base.monitor.InteractiveMonitorReport;
import com.bytedance.interaction.game.ext.goldenFinger.predefine.builtin.BuiltInMetaManager;
import com.bytedance.interaction.game.ext.goldenFinger.predefine.meta.MetaManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pnB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529380pnB {
    public final Application LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final InteractiveMonitorReport LIZLLL;
    public final MetaManager LJ;
    public final BuiltInMetaManager LJFF;

    public C1529380pnB(Application application, String bid, boolean z) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.LIZ = application;
        this.LIZIZ = bid;
        this.LIZJ = z;
        this.LIZLLL = new InteractiveMonitorReport(bid);
        this.LJ = new MetaManager(this.LIZ, this.LIZIZ, this.LIZJ);
        this.LJFF = new BuiltInMetaManager(this.LIZ, this.LIZIZ, this.LIZJ);
    }
}
