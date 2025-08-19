package X;

import bolts.Task;
import com.bytedance.ies.abmock.ConfigSyncRequestManager;
import com.bytedance.ies.abmock.sync.IConfigSyncCallback;

/* renamed from: X.02fJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C686202fJ {
    public static boolean LIZ;
    public static final C686302fK LIZIZ = new IConfigSyncCallback() { // from class: X.02fK
        @Override // com.bytedance.ies.abmock.sync.IConfigSyncCallback
        public final void onConfigSync() {
            C686202fJ.LIZ();
            Task.callInBackground(new CallableC686402fL());
        }
    };

    public static void LIZ() {
        if (LIZ) {
            return;
        }
        synchronized (C686202fJ.class) {
            if (!LIZ) {
                LIZ = true;
                ConfigSyncRequestManager.INSTANCE.registerConfigSyncCallback(LIZIZ);
            }
        }
    }
}
