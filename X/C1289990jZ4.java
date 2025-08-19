package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.experiment.OppoPreloadProcessSwitchTask;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;

@ABKey("oppo_preload_process_enable")
/* renamed from: X.0jZ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289990jZ4 {
    public static final /* synthetic */ int LIZ = 0;

    public static final void LIZ(C1290000jZ5 c1290000jZ5, Keva keva, int i) {
        keva.storeInt("enable_preload", i);
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        transaction.add((LegoTask) new OppoPreloadProcessSwitchTask(c1290000jZ5, z));
        transaction.commit();
    }
}
