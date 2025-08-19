package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807320Vex {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LJFF() {
        return Keva.getRepo("account_credential_pop");
    }

    public static boolean LJII(String str) {
        if (str == null || str.length() <= 2) {
            return false;
        }
        return true;
    }

    public static long LIZJ(String taskId) {
        String uid;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ == null || (uid = userLIZJ.getUid()) == null) {
            uid = "";
        }
        Keva kevaLJFF = LJFF();
        if (kevaLJFF == null) {
            return -1L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_first_time_");
        sb.append(uid);
        sb.append('_');
        sb.append(taskId);
        return kevaLJFF.getLong(StringBuilderCache.release(sb), -1L);
    }

    public static int LJ(String taskId) {
        String uid;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ == null || (uid = userLIZJ.getUid()) == null) {
            uid = "";
        }
        Keva kevaLJFF = LJFF();
        if (kevaLJFF == null) {
            return 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_red_dot_show_count_");
        sb.append(uid);
        sb.append('_');
        sb.append(taskId);
        return kevaLJFF.getInt(StringBuilderCache.release(sb), 0);
    }

    public static int LJI(String taskId) {
        String uid;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ == null || (uid = userLIZJ.getUid()) == null) {
            uid = "";
        }
        Keva kevaLJFF = LJFF();
        if (kevaLJFF == null) {
            return 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_shown_cnt_");
        sb.append(uid);
        sb.append(taskId);
        return kevaLJFF.getInt(StringBuilderCache.release(sb), 0);
    }

    public static int LIZIZ(String nameSpace) {
        String uid;
        Intrinsics.checkNotNullParameter(nameSpace, "nameSpace");
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ == null || (uid = userLIZJ.getUid()) == null) {
            uid = "";
        }
        if (LJII(uid)) {
            Keva kevaLJFF = LJFF();
            if (kevaLJFF == null) {
                return 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_after_login_");
            sb.append(uid);
            sb.append('_');
            sb.append(nameSpace);
            return kevaLJFF.getInt(StringBuilderCache.release(sb), 0);
        }
        return UserPublishActiveness.INVALID_VALUE;
    }

    public static void LJIIIIZZ(String uid, C807370Vf2 popRule) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(popRule, "popRule");
        if (LJII(uid)) {
            try {
                Keva kevaLJFF = LJFF();
                if (kevaLJFF != null) {
                    kevaLJFF.storeString(O.C("pop_task_json", uid), GsonUtil.getGson().toJson(popRule));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.credential.AccountCredentialKeva", "saveCachePopTaskJson", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LIZ(String taskId, String nodeId) {
        String uid;
        Keva kevaLJFF;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ == null || (uid = userLIZJ.getUid()) == null) {
            uid = "";
        }
        if (LJII(uid) && (kevaLJFF = LJFF()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_red_dot_disappear_flag_");
            sb.append(uid);
            sb.append('_');
            sb.append(taskId);
            sb.append('_');
            sb.append(nodeId);
            kevaLJFF.erase(StringBuilderCache.release(sb));
        }
    }

    public static boolean LIZLLL(String taskId, String nodeId) {
        String uid;
        Keva kevaLJFF;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ == null || (uid = userLIZJ.getUid()) == null) {
            uid = "";
        }
        if (!LJII(uid) || (kevaLJFF = LJFF()) == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_red_dot_disappear_flag_");
        sb.append(uid);
        sb.append('_');
        sb.append(taskId);
        sb.append('_');
        sb.append(nodeId);
        return kevaLJFF.getBoolean(StringBuilderCache.release(sb), false);
    }

    public static void LJIIIZ(Integer num, String taskId) {
        String uid;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ == null || (uid = userLIZJ.getUid()) == null) {
            uid = "";
        }
        if (LJII(uid)) {
            if (num == null) {
                Keva kevaLJFF = LJFF();
                if (kevaLJFF != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("key_shown_cnt_");
                    sb.append(uid);
                    sb.append(taskId);
                    kevaLJFF.erase(StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            Keva kevaLJFF2 = LJFF();
            if (kevaLJFF2 == null) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key_shown_cnt_");
            sb2.append(uid);
            sb2.append(taskId);
            kevaLJFF2.storeInt(StringBuilderCache.release(sb2), num.intValue());
        }
    }
}
