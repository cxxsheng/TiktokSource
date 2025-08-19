package X;

import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.task.db.DbMonitorTask;

/* renamed from: X.14nl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20415414nl {
    <T> void LIZ(String str, DbType dbType, DbExePriority dbExePriority, ITaskRunnable<T> iTaskRunnable);

    void LIZIZ(DbType dbType, DbExePriority dbExePriority, C20433314qe c20433314qe, C1754630veU c1754630veU);

    boolean LIZJ(DbType dbType, boolean z, boolean z2);

    <T> void LIZLLL(DbTaskParams<T> dbTaskParams);

    <T> T LJ(String str, DbType dbType, DbExePriority dbExePriority, T t2, ITaskRunnable<T> iTaskRunnable);

    DbMonitorTask LJFF(DbTaskParams dbTaskParams);

    void release();

    void shutdown();
}
