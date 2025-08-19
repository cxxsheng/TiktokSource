package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;

/* renamed from: X.0FS7, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FS7 {
    public static final boolean LIZ() {
        boolean z;
        boolean z2;
        try {
            IMContactAdaptDataLayer.LIZ.getClass();
            z = true;
            try {
                if (!IMContactAdaptDataLayer.LJIIJ()) {
                    IMKevaConfig.Companion.getClass();
                    if (!C1750190vXK.LIZ().getUcMigrateForceBuildFtsFlag()) {
                        z = false;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("forceBuildFts生效，ucMigrateForceBuildFts set false, uid=");
                        sb.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
                        C0FS6.LJFF(StringBuilderCache.release(sb));
                    }
                    C1750190vXK.LIZ().setUcMigrateForceBuildFtsFlag(false);
                } else {
                    IMKevaConfig.Companion.getClass();
                    if (!C1750190vXK.LIZ().getUcMigrateForceBuildFtsFlag()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ucMigrateForceBuildFts set flag true, uid=");
                        sb2.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
                        C0FS6.LJFF(StringBuilderCache.release(sb2));
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    try {
                        C1750190vXK.LIZ().setUcMigrateForceBuildFtsFlag(true);
                        z = z2;
                    } catch (Throwable th) {
                        th = th;
                        z = z2;
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sea.con29.FTSContactDaoKt", "ucMigrateForceBuildFts", "java/lang/Throwable", ProfileManager.VERSION);
                        C559630LqQ.LJI(th, false, false, 14);
                        return z;
                    }
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("forceBuildFts=");
                sb3.append(z);
                sb3.append(", uid=");
                sb3.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
                C0FS6.LIZJ(StringBuilderCache.release(sb3));
                return z;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
    }
}
