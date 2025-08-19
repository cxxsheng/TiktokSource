package X;

import com.ss.android.ugc.aweme.hamlet.impl.api.InternalErrorCode;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.12Q1, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12Q1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C12Q4<C12Q5> a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public C12Q1(C12Q4<C12Q5> c12q4, String str, String str2, String str3) {
        this.a = c12q4;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C12Q4<C12Q5> c12q4 = this.a;
        if (c12q4 != null) {
            c12q4.LIZ(new C12Q5(this.b, InternalErrorCode.SUCCESS));
        }
        C12QZ.LJI(this.c, this.d);
    }
}
