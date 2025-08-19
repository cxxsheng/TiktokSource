package X;

import com.bytedance.framwork.core.monitor.MonitorUtils;
import java.io.Serializable;

/* renamed from: X.0jUk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final /* synthetic */ class RunnableC1287310jUk implements Runnable, Serializable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ float c;

    public /* synthetic */ RunnableC1287310jUk(String str, String str2, float f) {
        this.a = str;
        this.b = str2;
        this.c = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MonitorUtils.monitorOnTimer(this.a, this.b, this.c);
    }
}
