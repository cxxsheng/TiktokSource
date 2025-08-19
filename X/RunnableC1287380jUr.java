package X;

import com.ss.android.ugc.aweme.base.TerminalMonitor;
import java.io.Serializable;
import org.json.JSONException;

/* renamed from: X.0jUr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final /* synthetic */ class RunnableC1287380jUr implements Runnable, Serializable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ RunnableC1287380jUr(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        TerminalMonitor.lambda$monitorCommonLog$75309636$1(this.a, this.b, this.c);
    }
}
