package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.legoImp.task.ChannelUploadTask;

/* renamed from: X.0I4C, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I4C {
    public static void LIZ(Activity activity) {
        Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
        taskTransaction.addTask((LegoTask) new ChannelUploadTask());
        taskTransaction.commit();
        C0IJF.LJIIL().LJIIIIZZ(activity, "up_load_post_time", C0IJF.LJIIL().LIZJ(activity, "up_load_post_time") + 1);
    }
}
