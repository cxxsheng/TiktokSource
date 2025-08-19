package X;

import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.miniluna.wsservice.MiniLunaWsService;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1AjM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2191691AjM {
    public static void LIZ() {
        if (MiniLunaWsService.b == null) {
            synchronized (Reflection.getOrCreateKotlinClass(MiniLunaWsService.class)) {
                if (MiniLunaWsService.b == null) {
                    MiniLunaWsService.b = new MiniLunaWsService();
                }
            }
        }
        if (MiniLunaWsService.b == null) {
            EnsureManager.ensureNotReachHere("MiniLunaWsService INSTANCE_INTERNAL is null when return");
        }
    }
}
