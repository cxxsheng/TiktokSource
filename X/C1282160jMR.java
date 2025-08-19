package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;

/* renamed from: X.0jMR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282160jMR implements InterfaceC1282170jMS {
    public final C1281950jM6 LIZ;

    public C1282160jMR() {
        C1281970jM8 c1281970jM8 = new C1281970jM8();
        c1281970jM8.LIZIZ = true;
        c1281970jM8.LJ = true;
        c1281970jM8.LJI = true;
        C1281950jM6 c1281950jM6LIZIZ = C1282060jMH.LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), c1281970jM8);
        c1281950jM6LIZIZ.start();
        this.LIZ = c1281950jM6LIZIZ;
    }
}
