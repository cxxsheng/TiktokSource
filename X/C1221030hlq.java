package X;

import android.content.SharedPreferences;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0hlq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1221030hlq {
    public final C784230Uio LIZ;
    public DuxPopover LIZIZ;

    public C1221030hlq() {
        C784230Uio c784230Uio = C784240Uip.LIZ;
        this.LIZ = C784240Uip.LIZ;
    }

    public final boolean LIZ() {
        boolean z;
        boolean z2;
        if (C013E.LIZ) {
            if (KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "VisualSearchGuideHelper", 0).getInt("SP_KEY_COUNT_NEW", 0) < 1) {
                return true;
            }
            return false;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "VisualSearchGuideHelper", 0);
        long j = sharedPreferences.getLong("SP_KEY_TIMESTAMP", 0L);
        if (sharedPreferences.getInt("SP_KEY_COUNT", 0) < this.LIZ.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (System.currentTimeMillis() - j > this.LIZ.LIZIZ() * 1000) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            return true;
        }
        return false;
    }
}
