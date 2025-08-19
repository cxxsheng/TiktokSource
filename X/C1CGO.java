package X;

import android.content.Context;
import com.ss.android.ugc.aweme.miniapp_api.services.CleanTriggerLevel;
import com.ss.android.ugc.aweme.miniapp_api.services.CleanTriggerType;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import java.io.File;

/* renamed from: X.1CGO, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CGO extends C1CGB {
    public final String LJFF;

    @Override // X.C1CGB
    public final File LJ() {
        return new File(this.LJFF);
    }

    @Override // X.C1CGB, X.InterfaceC2221041Bpb
    public final long LIZ() {
        if (this.LIZJ.equals("DEEPCLEAN")) {
            return MiniAppServiceProxy.inst().getService().getMiniAppCleanableStorageSize(this.LIZ, CleanTriggerType.MANUAL, CleanTriggerLevel.DEEP_CLEAN);
        }
        if (this.LIZJ.equals("CACHE")) {
            return MiniAppServiceProxy.inst().getService().getMiniAppCleanableStorageSize(this.LIZ, CleanTriggerType.MANUAL, CleanTriggerLevel.NORMAL);
        }
        return super.LIZ();
    }

    @Override // X.C1CGB, X.InterfaceC2221041Bpb
    public final boolean LIZJ() {
        if (this.LIZJ.equals("DEEPCLEAN")) {
            MiniAppServiceProxy.inst().getService().cleanMiniAppStorage(this.LIZ, CleanTriggerType.MANUAL, CleanTriggerLevel.DEEP_CLEAN);
            return true;
        }
        if (!this.LIZJ.equals("CACHE")) {
            return true;
        }
        MiniAppServiceProxy.inst().getService().cleanMiniAppStorage(this.LIZ, CleanTriggerType.MANUAL, CleanTriggerLevel.NORMAL);
        return true;
    }

    public C1CGO(Context context, String str, String str2) {
        super(context, "miniapp", "bdp", str2);
        this.LJFF = str;
    }
}
