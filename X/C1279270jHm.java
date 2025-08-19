package X;

import android.content.Context;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.io.Reader;
import java.io.StringWriter;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jHm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279270jHm {
    public final InterfaceC1279280jHn LIZ;
    public final CopyOnWriteArraySet<InterfaceC1279300jHp> LIZIZ;
    public final LruCache<String, Object> LIZJ;
    public boolean LIZLLL;
    public final LinkedHashSet<C781750Ueo> LJ;
    public final ConcurrentHashMap<String, Object> LJFF;
    public final String LJI;

    public final void LIZLLL(Object obj) {
        Intrinsics.checkNotNullParameter(null, "handler");
        try {
            this.LIZLLL = true;
            System.currentTimeMillis();
            if (obj == null) {
                return;
            }
            LIZ(obj, this.LJI);
            throw null;
        } finally {
            this.LIZLLL = false;
            System.currentTimeMillis();
            this.LJ.clear();
        }
    }

    public final <T> T LIZ(T t2, String stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (t2 == null) {
            return null;
        }
        if (Intrinsics.areEqual(stage, this.LJI)) {
            Gson gson = C1279310jHq.LIZ;
            return (T) GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, t2), (Class) t2.getClass());
        }
        if (this.LJFF.containsKey(stage)) {
            return (T) this.LJFF.get(stage);
        }
        Gson gson2 = C1279310jHq.LIZ;
        T t3 = (T) GsonProtectorUtils.fromJson(gson2, GsonProtectorUtils.toJson(gson2, t2), (Class) t2.getClass());
        this.LJFF.put(stage, t3);
        return t3;
    }

    public final void LJ(final Object obj, final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Iterator<InterfaceC1279300jHp> it = this.LIZIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                InterfaceC1279300jHp next = it.next();
                this.LIZJ.get(key);
                next.onValueChanged();
            }
            if (this.LIZLLL) {
                System.currentTimeMillis();
                Object obj2 = new Object(key, obj) { // from class: X.0Ueo
                    public final String LIZ;
                    public final Object LIZIZ;

                    public final int hashCode() {
                        return this.LIZ.hashCode();
                    }

                    public final boolean equals(Object obj3) {
                        Class<?> cls;
                        if (this == obj3) {
                            return true;
                        }
                        if (obj3 != null) {
                            cls = obj3.getClass();
                        } else {
                            cls = null;
                        }
                        if (!Intrinsics.areEqual(C781750Ueo.class, cls)) {
                            return false;
                        }
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.session.WriteTask");
                        if (Intrinsics.areEqual(this.LIZ, ((C781750Ueo) obj3).LIZ)) {
                            return true;
                        }
                        return false;
                    }

                    {
                        Intrinsics.checkNotNullParameter(key, "key");
                        this.LIZ = key;
                        this.LIZIZ = obj;
                    }
                };
                if (this.LJ.contains(obj2)) {
                    this.LJ.remove(obj2);
                }
                this.LJ.add(obj2);
                return;
            }
            if (obj == null) {
                if (this.LIZJ.get(key) != null) {
                    this.LIZJ.remove(key);
                }
            } else {
                this.LIZJ.put(key, obj);
            }
            this.LIZ.LIZIZ(obj, key);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ses.dat18", "wr", "java/lang/Exception", ProfileManager.VERSION);
            C1279360jHv c1279360jHv = C1279360jHv.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("write ");
            sb.append(key);
            sb.append(' ');
            sb.append(obj);
            sb.append(" exception; ");
            sb.append(e);
            C1G59.LJI(c1279360jHv, StringBuilderCache.release(sb));
        }
    }

    public final Object LIZIZ(Class clazz, Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            Object obj2 = this.LIZJ.get(key);
            if (obj2 != null) {
                return obj2;
            }
            Object objLIZ = this.LIZ.LIZ(clazz, obj, key);
            if (objLIZ != null) {
                this.LIZJ.put(key, objLIZ);
            }
            return objLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ses.dat18", "rea", "java/lang/Exception", ProfileManager.VERSION);
            C1279360jHv c1279360jHv = C1279360jHv.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("read ");
            sb.append(key);
            sb.append(' ');
            sb.append(clazz);
            sb.append(" (");
            sb.append(obj);
            sb.append(") exception; ");
            sb.append(e);
            C1G59.LJI(c1279360jHv, StringBuilderCache.release(sb));
            return obj;
        }
    }

    public final Object LIZJ(String key, Object obj, Type type) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            Object obj2 = this.LIZJ.get(key);
            if (obj2 != null) {
                return obj2;
            }
            Object objLIZJ = this.LIZ.LIZJ(key, obj, type);
            if (objLIZJ != null) {
                this.LIZJ.put(key, objLIZJ);
            }
            return objLIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ses.dat18", "rea", "java/lang/Exception", ProfileManager.VERSION);
            C1279360jHv c1279360jHv = C1279360jHv.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("read ");
            sb.append(key);
            sb.append(' ');
            sb.append(type);
            sb.append(" (");
            sb.append(obj);
            sb.append(") exception; ");
            sb.append(e);
            C1G59.LJI(c1279360jHv, StringBuilderCache.release(sb));
            return obj;
        }
    }

    public C1279270jHm(Context context, String sessionId, String sessionModelKey, C1279260jHl c1279260jHl, C1279380jHx c1279380jHx) {
        InterfaceC1279240jHj interfaceC1279240jHj;
        C1279250jHk c1279250jHkLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sessionModelKey, "sessionModelKey");
        this.LIZIZ = new CopyOnWriteArraySet<>();
        this.LIZJ = new LruCache<>(50);
        this.LJ = new LinkedHashSet<>();
        if (c1279380jHx != null) {
            interfaceC1279240jHj = new InterfaceC1279240jHj() { // from class: X.0jHi
                public final Gson LIZ = new Gson();

                @Override // X.InterfaceC1279240jHj
                public final <T> T LIZ(Reader reader, Type type) {
                    Intrinsics.checkNotNullParameter(reader, "reader");
                    Intrinsics.checkNotNullParameter(type, "type");
                    return (T) GsonProtectorUtils.fromJson(this.LIZ, TextStreamsKt.readText(reader), type);
                }

                @Override // X.InterfaceC1279240jHj
                public final <T> T LIZIZ(Reader reader, Class<T> type) {
                    Intrinsics.checkNotNullParameter(reader, "reader");
                    Intrinsics.checkNotNullParameter(type, "type");
                    return (T) GsonProtectorUtils.fromJson(this.LIZ, TextStreamsKt.readText(reader), (Class) type);
                }

                @Override // X.InterfaceC1279240jHj
                public final <T> void LIZJ(T t2, Appendable writer) {
                    Intrinsics.checkNotNullParameter(writer, "writer");
                    ((StringWriter) writer).append((CharSequence) GsonProtectorUtils.toJson(this.LIZ, t2));
                }
            };
        } else {
            interfaceC1279240jHj = new InterfaceC1279240jHj() { // from class: X.0jHi
                public final Gson LIZ = new Gson();

                @Override // X.InterfaceC1279240jHj
                public final <T> T LIZ(Reader reader, Type type) {
                    Intrinsics.checkNotNullParameter(reader, "reader");
                    Intrinsics.checkNotNullParameter(type, "type");
                    return (T) GsonProtectorUtils.fromJson(this.LIZ, TextStreamsKt.readText(reader), type);
                }

                @Override // X.InterfaceC1279240jHj
                public final <T> T LIZIZ(Reader reader, Class<T> type) {
                    Intrinsics.checkNotNullParameter(reader, "reader");
                    Intrinsics.checkNotNullParameter(type, "type");
                    return (T) GsonProtectorUtils.fromJson(this.LIZ, TextStreamsKt.readText(reader), (Class) type);
                }

                @Override // X.InterfaceC1279240jHj
                public final <T> void LIZJ(T t2, Appendable writer) {
                    Intrinsics.checkNotNullParameter(writer, "writer");
                    ((StringWriter) writer).append((CharSequence) GsonProtectorUtils.toJson(this.LIZ, t2));
                }
            };
        }
        if (c1279260jHl != null) {
            c1279250jHkLIZ = c1279260jHl.LIZ(context, sessionId, sessionModelKey, interfaceC1279240jHj);
        } else {
            c1279250jHkLIZ = new C1279260jHl().LIZ(context, sessionId, sessionModelKey, interfaceC1279240jHj);
        }
        this.LIZ = c1279250jHkLIZ;
        this.LJFF = new ConcurrentHashMap<>();
        this.LJI = "_empty_";
    }
}
