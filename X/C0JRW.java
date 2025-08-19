package X;

import com.bytedance.bdp.appbase.base.abtest.BdpAbTestService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JRW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JRW {
    public static final C19868612hl LIZ;

    static {
        C19868612hl c19868612hl;
        try {
            Object objFromJson = new Gson().fromJson(String.valueOf(((BdpAbTestService) BdpManager.getInst().getService(BdpAbTestService.class)).getBdpSettings("bdp_entrance_distribute")), C19868612hl.class);
            Intrinsics.checkNotNull(objFromJson);
            c19868612hl = (C19868612hl) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.miniapp_distribute.ex.MiniAppDistributeExperiment", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c19868612hl = new C19868612hl();
        }
        LIZ = c19868612hl;
    }
}
