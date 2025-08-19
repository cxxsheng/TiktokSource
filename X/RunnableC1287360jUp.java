package X;

import com.ss.android.ugc.aweme.base.TerminalMonitor;
import java.io.Serializable;

/* renamed from: X.0jUp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final /* synthetic */ class RunnableC1287360jUp implements Runnable, Serializable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;

    public /* synthetic */ RunnableC1287360jUp(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TerminalMonitor.lambda$monitorOnCount$d1f89b49$1(this.a, this.b);
    }
}
