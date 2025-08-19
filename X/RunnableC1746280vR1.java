package X;

/* renamed from: X.0vR1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final /* synthetic */ class RunnableC1746280vR1 implements Runnable {
    public final /* synthetic */ InterfaceC1746300vR3 a;
    public final /* synthetic */ String b;

    public /* synthetic */ RunnableC1746280vR1(InterfaceC1746300vR3 interfaceC1746300vR3, String str) {
        this.a = interfaceC1746300vR3;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1746300vR3 interfaceC1746300vR3 = this.a;
        String str = this.b;
        if (interfaceC1746300vR3 != null) {
            interfaceC1746300vR3.LIZ(str);
        }
    }
}
