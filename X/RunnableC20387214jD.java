package X;

import com.bytedance.im.core.internal.task.ITaskCallback;

/* renamed from: X.14jD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class RunnableC20387214jD implements Runnable {
    public final /* synthetic */ ITaskCallback a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC20387214jD(ITaskCallback iTaskCallback, Object obj) {
        this.a = iTaskCallback;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LLIIJI(this.b);
    }
}
