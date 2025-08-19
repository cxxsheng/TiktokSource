package X;

import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.local_test.services.ISDTIntermediateUtils;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;

/* renamed from: X.0h2z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193220h2z implements InterfaceC1169700gR3 {
    public static final C1193220h2z LIZ = new C1193220h2z();
    public static volatile C1169710gR4 LIZIZ;
    public static volatile boolean LIZJ;

    public static void LIZLLL() {
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#ensureLynxInitialized");
        }
        try {
            BulletService.createIBulletServicebyMonsterPlugin(false).ensureInitialized(ILynxKitService.class);
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#ensureLynxInitialized");
            }
        }
    }

    @Override // X.InterfaceC1169700gR3
    public final void LIZ() {
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#decodeStandalone");
        }
        try {
            if (!LIZJ) {
                LIZJ = true;
                C1193220h2z c1193220h2z = LIZ;
                LIZLLL();
                c1193220h2z.LIZJ();
                LIZJ = false;
            }
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#decodeStandalone");
            }
        }
    }

    @Override // X.InterfaceC1169700gR3
    public final C1169710gR4 LIZIZ() {
        ISDTIntermediateUtils sDTIntermediateUtils;
        LocalTestApi localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
        if (localTestApi != null && (sDTIntermediateUtils = localTestApi.getSDTIntermediateUtils()) != null && sDTIntermediateUtils.getLocalTestUrl("general") != null) {
            return null;
        }
        return LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ef A[Catch: all -> 0x0100, TRY_LEAVE, TryCatch #0 {all -> 0x0100, blocks: (B:28:0x00e9, B:30:0x00ef, B:27:0x00d7, B:5:0x000d, B:7:0x0019, B:9:0x001f, B:11:0x002b, B:13:0x0035, B:15:0x004a, B:17:0x0052, B:18:0x0059, B:20:0x0078, B:22:0x007e, B:24:0x008c, B:25:0x00a2), top: B:40:0x000d, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1193220h2z.LIZJ():void");
    }
}
