package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1F8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2306141F8n extends AbstractC2306191F8s {
    public static final Keva LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("hybrid_settings", 1);
    public JSONObject LIZLLL;
    public long LJ;
    public final AtomicBoolean LJFF;
    public final AtomicBoolean LJI;

    @Override // X.AbstractC2306191F8s
    public final void LIZJ() {
        String strLJIIIIZZ = LJIIIIZZ(false);
        if (strLJIIIIZZ == null) {
            InterfaceC2306171F8q interfaceC2306171F8q = this.LIZ;
            if (interfaceC2306171F8q != null) {
                interfaceC2306171F8q.LIZIZ(null);
                return;
            }
            return;
        }
        InterfaceC2306171F8q interfaceC2306171F8q2 = this.LIZ;
        if (interfaceC2306171F8q2 == null) {
            return;
        }
        interfaceC2306171F8q2.LIZIZ(new C2306131F8m(this.LIZLLL, strLJIIIIZZ));
    }

    public final String LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append('_');
        sb.append("LastFetchedTime");
        return StringBuilderCache.release(sb);
    }

    public final long LJI() {
        Keva keva = LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append("_version");
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    @Override // X.AbstractC2306191F8s
    public final JSONObject LIZ() {
        if (!this.LJFF.get() && !this.LJI.get() && this.LJ != LJI()) {
            C2306241F8x.LJIILIIL.LIZ(new Runnable() { // from class: X.1F8p
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2306141F8n c2306141F8n = this.a;
                    Keva keva = C2306141F8n.LJII;
                    c2306141F8n.LJIIIIZZ(true);
                }
            });
        }
        return this.LIZLLL;
    }

    public C2306141F8n(String str) {
        super(str);
        this.LIZLLL = new JSONObject();
        this.LJFF = new AtomicBoolean(false);
        this.LJI = new AtomicBoolean(false);
    }

    @Override // X.AbstractC2306191F8s
    public final void LIZLLL(C2306131F8m c2306131F8m) {
        InterfaceC2306171F8q interfaceC2306171F8q = this.LIZ;
        if (interfaceC2306171F8q != null) {
            interfaceC2306171F8q.LIZ(c2306131F8m);
        }
        this.LIZLLL = c2306131F8m.LIZ;
        LJII(this.LJ, c2306131F8m.LIZIZ);
    }

    @Override // X.AbstractC2306191F8s
    public final void LJ(Object obj) {
        if (obj instanceof Long) {
            LJII.storeLong(LJFF(), ((Number) obj).longValue());
            return;
        }
        if (obj instanceof Boolean) {
            LJII.storeBoolean(LJFF(), ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Integer) {
            LJII.storeInt(LJFF(), ((Number) obj).intValue());
        } else if (obj instanceof Double) {
            LJII.storeDouble(LJFF(), ((Number) obj).doubleValue());
        } else {
            LJII.storeString(LJFF(), obj.toString());
        }
    }

    public final String LJIIIIZZ(boolean z) {
        JSONObject jSONObject;
        InterfaceC2306171F8q interfaceC2306171F8q;
        long jLJI = LJI();
        String str = null;
        if (this.LJ != jLJI) {
            if (this.LJFF.compareAndSet(false, true)) {
                if (this.LJI.get()) {
                    return null;
                }
                try {
                    String stringJustDisk = LJII.getStringJustDisk(this.LIZIZ, "");
                    try {
                        if (stringJustDisk == null) {
                            Intrinsics.throwNpe();
                        }
                        jSONObject = new JSONObject(stringJustDisk);
                        if (z && (interfaceC2306171F8q = this.LIZ) != null) {
                            interfaceC2306171F8q.LIZ(new C2306131F8m(jSONObject, stringJustDisk));
                        }
                        str = stringJustDisk;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ly.hy.set1.SettingsKevaData", "ucon2", "java/lang/Throwable", ProfileManager.VERSION);
                        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                        C595820NIj.LIZ(LogLevel.E, "update content failed when parsing string to json", "HybridSettings");
                        jLJI = this.LJ;
                        jSONObject = this.LIZLLL;
                    }
                    this.LIZLLL = jSONObject;
                    this.LJ = jLJI;
                    return str;
                } finally {
                    this.LJFF.set(false);
                }
            }
        }
        return null;
    }

    public final void LJII(final long j, final String str) {
        if (this.LJ <= j && !this.LJI.get()) {
            C2306241F8x.LJIILIIL.LIZ(new Runnable() { // from class: X.1F8o
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2306141F8n c2306141F8n = this.a;
                    if (c2306141F8n.LJ <= j && c2306141F8n.LJI.compareAndSet(false, true)) {
                        if (this.a.LJFF.get()) {
                            this.a.LJI.set(false);
                            C2306141F8n c2306141F8n2 = this.a;
                            c2306141F8n2.LJII(c2306141F8n2.LJI(), str);
                            return;
                        }
                        Keva keva = C2306141F8n.LJII;
                        keva.storeStringJustDisk(this.a.LIZIZ, str);
                        C2306141F8n c2306141F8n3 = this.a;
                        long jLJI = c2306141F8n3.LJI() + 1;
                        c2306141F8n3.LJ = jLJI;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c2306141F8n3.LIZIZ);
                        sb.append("_version");
                        keva.storeLong(StringBuilderCache.release(sb), jLJI);
                        this.a.LJI.set(false);
                    }
                }
            });
        }
    }

    @Override // X.AbstractC2306191F8s
    public final Object LIZIZ(Class cls, Object obj) {
        try {
            if (cls.isAssignableFrom(Long.TYPE)) {
                Keva keva = LJII;
                String strLJFF = LJFF();
                if (obj != null) {
                    return Long.valueOf(keva.getLong(strLJFF, ((Long) obj).longValue()));
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
            }
            if (cls.isAssignableFrom(Boolean.TYPE)) {
                Keva keva2 = LJII;
                String strLJFF2 = LJFF();
                if (obj != null) {
                    return Boolean.valueOf(keva2.getBoolean(strLJFF2, ((Boolean) obj).booleanValue()));
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
            }
            if (cls.isAssignableFrom(Integer.TYPE)) {
                Keva keva3 = LJII;
                String strLJFF3 = LJFF();
                if (obj != null) {
                    return Integer.valueOf(keva3.getInt(strLJFF3, ((Integer) obj).intValue()));
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            if (cls.isAssignableFrom(Double.TYPE)) {
                Keva keva4 = LJII;
                String strLJFF4 = LJFF();
                if (obj != null) {
                    return Double.valueOf(keva4.getDouble(strLJFF4, ((Double) obj).doubleValue()));
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Double");
            }
            Keva keva5 = LJII;
            String strLJFF5 = LJFF();
            if (obj != null) {
                return keva5.getString(strLJFF5, (String) obj);
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.hy.set1.SettingsKevaData", "gex", "java/lang/Throwable", ProfileManager.VERSION);
            return obj;
        }
    }
}
