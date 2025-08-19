package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fJE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126410fJE implements InterfaceC1136760fZv {
    public final Context a;
    public final C1125260fHN b;

    @Override // X.InterfaceC1136760fZv
    public final Context context() {
        return this.a;
    }

    @Override // X.InterfaceC1126050fIe
    public final <T extends InterfaceC1125270fHO> T query(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.b.LIZ(clazz);
    }

    public C1126410fJE(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = new C1125260fHN();
    }

    public final <T extends InterfaceC1125270fHO> T LIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C1125260fHN c1125260fHN = this.b;
        c1125260fHN.getClass();
        try {
            InterfaceC1125270fHO interfaceC1125270fHO = c1125260fHN.LIZIZ.get(tag);
            if (interfaceC1125270fHO instanceof InterfaceC1125270fHO) {
                return (T) interfaceC1125270fHO;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gol11.abi6", "q", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final <T extends InterfaceC1125270fHO> void LIZIZ(Class<T> clazz, T ability) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        C1125260fHN c1125260fHN = this.b;
        c1125260fHN.getClass();
        c1125260fHN.LIZ.put(clazz, ability);
    }

    public final void LIZJ(String tag, AbstractC1130440fPj ability) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(ability, "ability");
        C1125260fHN c1125260fHN = this.b;
        c1125260fHN.getClass();
        c1125260fHN.LIZIZ.put(tag, ability);
    }
}
