package X;

import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.db.DbMonitorTask;

/* renamed from: X.14py, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20429114py {
    void J(String str, DbExePriority dbExePriority, DbMonitorTask dbMonitorTask, ITaskCallback iTaskCallback, boolean z);

    Object LLIIII(String str, DbExePriority dbExePriority, Object obj, DbMonitorTask dbMonitorTask);

    void LLILIL(String str, DbExePriority dbExePriority, DbMonitorTask dbMonitorTask);

    void LLLF(String str, DbExePriority dbExePriority, DbMonitorTask dbMonitorTask);

    boolean LLLFZ();

    void LLLZI(String str, DbExePriority dbExePriority, DbMonitorTask dbMonitorTask);

    void O0(String str, DbExePriority dbExePriority, DbMonitorTask dbMonitorTask, ITaskCallback iTaskCallback, boolean z);

    Object P(String str, DbExePriority dbExePriority, Object obj, DbMonitorTask dbMonitorTask);

    boolean Q2();

    void release();

    void shutdown();

    void u(String str, DbExePriority dbExePriority, DbMonitorTask dbMonitorTask);
}
