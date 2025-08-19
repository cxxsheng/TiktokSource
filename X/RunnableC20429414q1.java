package X;

import com.bytedance.im.core.internal.task.db.DbExeNonBlockHandler;

/* renamed from: X.14q1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class RunnableC20429414q1 implements Runnable {
    public final /* synthetic */ DbExeNonBlockHandler a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC20429414q1(DbExeNonBlockHandler dbExeNonBlockHandler, Object obj) {
        this.a = dbExeNonBlockHandler;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DbExeNonBlockHandler dbExeNonBlockHandler = this.a;
        dbExeNonBlockHandler.c.LLIIJI(this.b);
    }
}
