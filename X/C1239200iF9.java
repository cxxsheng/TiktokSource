package X;

import com.ss.android.legoimpl.BusinessToolsTask;
import com.ss.android.sdk.app.AbTestSdkInitTask;
import com.ss.android.sdk.app.FetchPreciseTask;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask;
import com.ss.android.ugc.aweme.legoImp.task.FrescoTask;
import com.ss.android.ugc.aweme.legoImp.task.IndexServiceRouterTask;
import com.ss.android.ugc.aweme.legoImp.task.InitPushOnApplicationTask;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.MiraHookTask;
import com.ss.android.ugc.aweme.legoImp.task.mainProcessTask.PlayerKitInitTask;
import com.ss.android.ugc.aweme.legoImp.task.main_push.InitPushTask;

/* renamed from: X.0iF9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1239200iF9 {
    public static FrescoTask LIZ;
    public static BusinessToolsTask LIZIZ;
    public static AbTestSdkInitTask LIZJ;
    public static FetchPreciseTask LIZLLL;
    public static IndexServiceRouterTask LJ;
    public static InitPushOnApplicationTask LJFF;
    public static InitPushTask LJI;
    public static MiraHookTask LJII;
    public static PlayerKitInitTask LJIIIIZZ;
    public static LegoTask LJIIIZ;

    public static LegoRunStateTask LIZ() {
        if (LIZ == null) {
            LIZ = new FrescoTask();
        }
        return LIZ;
    }

    public static LegoTask LIZIZ() {
        if (LJFF == null) {
            LJFF = new InitPushOnApplicationTask();
        }
        return LJFF;
    }
}
