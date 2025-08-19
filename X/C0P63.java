package X;

import android.content.Context;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.revenue.service.livecore.IConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P63, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P63 extends C643400P5j implements InterfaceC20944716qw, C0P69 {
    public final C641020OyP b;

    @Override // X.C643400P5j
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C641020OyP LIZIZ() {
        return this.b;
    }

    @Override // X.InterfaceC20944716qw
    public String G5() {
        return LIZ().LJ;
    }

    @Override // X.C0P69
    public String LLJILJILJ() {
        return LIZ().LJJZZI;
    }

    @Override // X.InterfaceC20944716qw
    public boolean Q5() {
        return LIZ().LJJJ;
    }

    @Override // X.InterfaceC20944716qw
    public int Z5() {
        return LIZ().LJJIIZI;
    }

    @Override // X.InterfaceC20944716qw
    public int a6() {
        return LIZ().LJJ;
    }

    @Override // X.InterfaceC20944716qw
    public boolean e6() {
        return LIZ().LJLIIIL;
    }

    @Override // X.InterfaceC20944716qw
    public boolean g6() {
        return LIZ().LJJLIIJ;
    }

    @Override // X.InterfaceC20944716qw
    public String getAppChannel() {
        return LIZ().LJI;
    }

    @Override // X.InterfaceC20944716qw
    public String getAppVersion() {
        return LIZ().LJIIIIZZ;
    }

    @Override // X.InterfaceC20944716qw
    public String getLinkerSessionId() {
        return LIZ().LJJJJZ;
    }

    @Override // X.InterfaceC20944716qw
    public int getSeiVersion() {
        return LIZ().LJJJJZI;
    }

    @Override // X.InterfaceC20944716qw
    public int i6() {
        return LIZ().LJJLIIIJJI;
    }

    @Override // X.InterfaceC20944716qw
    public int j6() {
        return LIZ().LJJIIJZLJL;
    }

    @Override // X.InterfaceC20944716qw
    public String m6() {
        return LIZ().LJJJLIIL;
    }

    @Override // X.InterfaceC20944716qw
    public boolean p6() {
        return LIZ().LJJIJIL;
    }

    @Override // X.InterfaceC20944716qw
    public String L5() {
        String str = LIZ().LJIIIZ;
        Intrinsics.checkNotNullExpressionValue(str, "getAppMinVersion(...)");
        return str;
    }

    @Override // X.InterfaceC20944716qw
    public boolean LJJLL() {
        return LIZ().LIZIZ();
    }

    @Override // X.InterfaceC20944716qw
    public C0P7F N5() {
        Config.Env env = LIZ().LJJIL;
        if (env != null) {
            return new C0P5X(env);
        }
        return null;
    }

    @Override // X.InterfaceC20944716qw
    public C0P7B P5() {
        Config.InteractMode interactMode = LIZ().LJIILJJIL;
        if (interactMode != null) {
            return C643320P5b.LIZ(interactMode);
        }
        return null;
    }

    @Override // X.InterfaceC20944716qw
    public String getAppId() {
        String str = LIZ().LJII;
        Intrinsics.checkNotNullExpressionValue(str, "getAppId(...)");
        return str;
    }

    @Override // X.InterfaceC20944716qw
    public String getBackgroundColor() {
        String str = LIZ().LJJJLZIJ;
        Intrinsics.checkNotNullExpressionValue(str, "getBackgroundColor(...)");
        return str;
    }

    @Override // X.InterfaceC20944716qw
    public Context getContext() {
        Context context = LIZ().LIZIZ;
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // X.InterfaceC20944716qw
    public C0P7C getMixStreamType() {
        Config.MixStreamType mixStreamType = LIZ().LJJIJIIJI;
        if (mixStreamType != null) {
            return C0P6C.LIZ(mixStreamType);
        }
        return null;
    }

    @Override // X.InterfaceC20944716qw
    public String getRtcExtInfo() {
        String str = LIZ().LIZLLL;
        Intrinsics.checkNotNullExpressionValue(str, "getRtcExtInfo(...)");
        return str;
    }

    @Override // X.InterfaceC20944716qw
    public C0P7D getType() {
        Config.Type type = LIZ().LJIIJ;
        if (type != null) {
            return new C0P64(type);
        }
        return null;
    }

    @Override // X.InterfaceC20944716qw
    public AbstractC643770P6u l6() {
        InterfaceC641520OzD interfaceC641520OzD = LIZ().LJJJLL;
        if (interfaceC641520OzD != null) {
            return new C0P6A(interfaceC641520OzD);
        }
        return null;
    }

    @Override // X.InterfaceC20944716qw
    public C0P7A n6() {
        Config.Character character = LIZ().LJIIJJI;
        if (character != null) {
            return C0P66.LIZ(character);
        }
        return null;
    }

    @Override // X.InterfaceC20944716qw
    public String r6() {
        String str = LIZ().LJJLIIIJ;
        Intrinsics.checkNotNullExpressionValue(str, "getRtcABTestConfig(...)");
        return str;
    }

    @Override // X.InterfaceC20944716qw
    public C0P7E K5() {
        C640880OyB c640880OyB = LIZ().LJIILIIL;
        if (c640880OyB != null) {
            C643730P6q c643730P6q = C643730P6q.b;
            return C643740P6r.LIZ(c640880OyB);
        }
        return null;
    }

    @Override // X.InterfaceC20944716qw
    public void H5(boolean z) {
        LIZ().LJJLIIJ = z;
    }

    @Override // X.InterfaceC20944716qw
    public void I5(int i) {
        LIZ().LJJJJZI = i;
    }

    @Override // X.C0P69
    public void LJJIJIL(String str) {
        LIZ().LJJZZI = str;
    }

    @Override // X.InterfaceC20944716qw
    public void M5(int i) {
        LIZ().LJJLIIIJJI = i;
    }

    @Override // X.InterfaceC20944716qw
    public void S5(boolean z) {
        LIZ().LJLIIIL = z;
    }

    @Override // X.InterfaceC20944716qw
    public void X5(boolean z) {
        LIZ().LJJIJIL = z;
    }

    @Override // X.InterfaceC20944716qw
    public void b6(String str) {
        LIZ().LJI = str;
    }

    @Override // X.InterfaceC20944716qw
    public void c6(boolean z) {
        LIZ().LJJJ = z;
    }

    @Override // X.InterfaceC20944716qw
    public void d6(String str) {
        LIZ().LJJJLIIL = str;
    }

    @Override // X.InterfaceC20944716qw
    public void k6(int i) {
        LIZ().LJJIIJZLJL = i;
    }

    @Override // X.InterfaceC20944716qw
    public void o6(int i) {
        LIZ().LJJIIZI = i;
    }

    @Override // X.InterfaceC20944716qw
    public void s6(int i) {
        LIZ().LJJ = i;
    }

    @Override // X.InterfaceC20944716qw
    public void setAppVersion(String str) {
        LIZ().LJIIIIZZ = str;
    }

    @Override // X.InterfaceC20944716qw
    public void setLinkerSessionId(String str) {
        LIZ().LJJJJZ = str;
    }

    @Override // X.InterfaceC20944716qw
    public void setProjectKey(String str) {
        LIZ().LJ = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0P63(final C641020OyP real) {
        new IConfig(real) { // from class: X.0P5j
            public final Config a;

            public Config LIZIZ() {
                return this.a;
            }

            public boolean J5() {
                return LIZIZ().LJJJJLI;
            }

            @Override // com.bytedance.android.livesdk.revenue.service.livecore.IConfig
            public boolean LJIILIIL() {
                return LIZIZ().LJJIZ;
            }

            public boolean U5() {
                return LIZIZ().LJJIIZ;
            }

            @Override // com.bytedance.android.livesdk.revenue.service.livecore.IConfig
            public void LJIILL(boolean z) {
                LIZIZ().LJJJJLI = z;
            }

            @Override // com.bytedance.android.livesdk.revenue.service.livecore.IConfig
            public void LJIJI(boolean z) {
                LIZIZ().LJJIIZ = z;
            }

            public void LLIIIILZ(boolean z) {
                LIZIZ().LJJIZ = z;
            }

            {
                Intrinsics.checkNotNullParameter(real, "real");
                this.a = real;
            }
        };
        Intrinsics.checkNotNullParameter(real, "real");
        this.b = real;
    }

    @Override // X.InterfaceC20944716qw
    public void R5(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ().LJJLIIIJ = value;
    }

    @Override // X.InterfaceC20944716qw
    public void f6(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ().LJIIIZ = value;
    }

    @Override // X.InterfaceC20944716qw
    public void setAppId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ().LJII = value;
    }

    @Override // X.InterfaceC20944716qw
    public void setBackgroundColor(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ().LJJJLZIJ = value;
    }

    @Override // X.InterfaceC20944716qw
    public void setContext(Context value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ().LIZIZ = value;
    }

    @Override // X.InterfaceC20944716qw
    public void setRtcExtInfo(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ().LIZLLL = value;
    }

    @Override // X.InterfaceC20944716qw
    public void O5(C0P7D c0p7d) {
        Object objLIZIZ;
        C641020OyP c641020OyPLIZ = LIZ();
        Config.Type type = null;
        if (c0p7d != null) {
            objLIZIZ = c0p7d.LIZIZ();
        } else {
            objLIZIZ = null;
        }
        if (objLIZIZ instanceof Config.Type) {
            type = (Config.Type) objLIZIZ;
        }
        c641020OyPLIZ.LJIIJ = type;
    }

    @Override // X.InterfaceC20944716qw
    public void T5(C0P7C c0p7c) {
        Object objLIZIZ;
        C641020OyP c641020OyPLIZ = LIZ();
        Config.MixStreamType mixStreamType = null;
        if (c0p7c != null) {
            objLIZIZ = c0p7c.LIZIZ();
        } else {
            objLIZIZ = null;
        }
        if (objLIZIZ instanceof Config.MixStreamType) {
            mixStreamType = (Config.MixStreamType) objLIZIZ;
        }
        c641020OyPLIZ.LJJIJIIJI = mixStreamType;
    }

    @Override // X.InterfaceC20944716qw
    public void V5(C0P7B c0p7b) {
        Object objLIZIZ;
        C641020OyP c641020OyPLIZ = LIZ();
        Config.InteractMode interactMode = null;
        if (c0p7b != null) {
            objLIZIZ = c0p7b.LIZIZ();
        } else {
            objLIZIZ = null;
        }
        if (objLIZIZ instanceof Config.InteractMode) {
            interactMode = (Config.InteractMode) objLIZIZ;
        }
        c641020OyPLIZ.LJIILJJIL = interactMode;
    }

    @Override // X.InterfaceC20944716qw
    public void W5(C0P7E c0p7e) {
        Object objLIZIZ;
        C641020OyP c641020OyPLIZ = LIZ();
        C640880OyB c640880OyB = null;
        if (c0p7e != null) {
            objLIZIZ = c0p7e.LIZIZ();
        } else {
            objLIZIZ = null;
        }
        if (objLIZIZ instanceof C640880OyB) {
            c640880OyB = (C640880OyB) objLIZIZ;
        }
        c641020OyPLIZ.LJIIJ(c640880OyB);
    }

    @Override // X.InterfaceC20944716qw
    public void h6(C0P7F c0p7f) {
        Object objLIZIZ;
        C641020OyP c641020OyPLIZ = LIZ();
        Config.Env env = null;
        if (c0p7f != null) {
            objLIZIZ = c0p7f.LIZIZ();
        } else {
            objLIZIZ = null;
        }
        if (objLIZIZ instanceof Config.Env) {
            env = (Config.Env) objLIZIZ;
        }
        c641020OyPLIZ.LJJIL = env;
    }

    @Override // X.InterfaceC20944716qw
    public void q6(C0P7A c0p7a) {
        Object objLIZIZ;
        C641020OyP c641020OyPLIZ = LIZ();
        Config.Character character = null;
        if (c0p7a != null) {
            objLIZIZ = c0p7a.LIZIZ();
        } else {
            objLIZIZ = null;
        }
        if (objLIZIZ instanceof Config.Character) {
            character = (Config.Character) objLIZIZ;
        }
        c641020OyPLIZ.LJIIJJI = character;
    }

    @Override // X.InterfaceC20944716qw
    public void t6(AbstractC643770P6u abstractC643770P6u) {
        Object objLIZIZ;
        C641020OyP c641020OyPLIZ = LIZ();
        InterfaceC641520OzD interfaceC641520OzD = null;
        if (abstractC643770P6u != null) {
            objLIZIZ = abstractC643770P6u.LIZIZ();
        } else {
            objLIZIZ = null;
        }
        if (objLIZIZ instanceof InterfaceC641520OzD) {
            interfaceC641520OzD = (InterfaceC641520OzD) objLIZIZ;
        }
        c641020OyPLIZ.LJJJLL = interfaceC641520OzD;
    }
}
