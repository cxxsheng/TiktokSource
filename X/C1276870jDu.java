package X;

import android.os.Build;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.SniperInitTask;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.SniperReportTask;

/* renamed from: X.0jDu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276870jDu {
    public static volatile C1276870jDu LIZIZ;
    public C1276890jDw LIZ = new C1276890jDw();

    public static C1276870jDu LIZ() {
        if (LIZIZ == null) {
            synchronized (C1276870jDu.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C1276870jDu();
                }
            }
        }
        return LIZIZ;
    }

    public C1276870jDu() {
        int i = Build.VERSION.SDK_INT;
        if (i < 29 && i >= 28) {
            C690902g4.LIZ();
        }
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add((LegoTask) new SniperInitTask());
        transaction.add((LegoTask) SniperReportTask.a);
        transaction.commit();
    }
}
