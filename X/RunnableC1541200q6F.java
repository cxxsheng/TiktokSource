package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.settings.RifleSettingManager;
import com.bytedance.ies.android.rifle.utils.RifleUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q6F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1541200q6F implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RifleSettingManager a;
    public final /* synthetic */ String b;

    public RunnableC1541200q6F(RifleSettingManager rifleSettingManager, String str) {
        this.a = rifleSettingManager;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RifleSettingManager rifleSettingManager = this.a;
        String str = this.b;
        synchronized (rifleSettingManager) {
            if (str != null) {
                if (str.length() > 0) {
                    try {
                        RifleUtils.LIZLLL.getClass();
                        Object objFromJson = RifleUtils.LIZIZ().fromJson(str, C1541170q6C.class);
                        Intrinsics.checkExpressionValueIsNotNull(objFromJson, "RifleUtils.gson.fromJson…ettingsModel::class.java)");
                        rifleSettingManager.LIZ = (C1541170q6C) objFromJson;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.set1.RifleSettingManager", "pa", "java/lang/Throwable", ProfileManager.VERSION);
                        C0KZV.LIZIZ("RifleSettingManager");
                    }
                }
            }
        }
    }
}
