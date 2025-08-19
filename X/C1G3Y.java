package X;

import android.os.SystemClock;
import com.bytedance.android.ec.window.base.common.taskgraph.context.NodeType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS130S1200000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: X.1G3Y, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G3Y extends C1G3V {
    public final String LIZ = "windowLaunch";
    public final C1G3X LIZIZ;
    public final C2330191G3a LIZJ;

    public C1G3Y() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('\"');
        sb.append("windowLaunch");
        sb.append('\"');
        this.LIZIZ = new C1G3X(StringBuilderCache.release(sb));
        this.LIZJ = new C2330191G3a();
    }

    public static String LIZJ(C1G3Y c1g3y) {
        Object next;
        long jLongValue;
        Map mutableMap;
        String string;
        String str;
        NodeType ignoreLevel = NodeType.COLLECTOR;
        c1g3y.getClass();
        Intrinsics.checkNotNullParameter(ignoreLevel, "ignoreLevel");
        C2330191G3a c2330191G3a = c1g3y.LIZJ;
        if (c2330191G3a.LIZ.isEmpty()) {
            mutableMap = MapsKt__MapsKt.emptyMap();
        } else {
            Iterator<T> it = c2330191G3a.LIZ.entrySet().iterator();
            if (!it.hasNext()) {
                next = null;
            } else {
                next = it.next();
                if (it.hasNext()) {
                    long jLongValue2 = ((Number) ((Map.Entry) next).getValue()).longValue();
                    do {
                        Object next2 = it.next();
                        long jLongValue3 = ((Number) ((Map.Entry) next2).getValue()).longValue();
                        if (jLongValue2 > jLongValue3) {
                            next = next2;
                            jLongValue2 = jLongValue3;
                        }
                    } while (it.hasNext());
                }
            }
            Map.Entry entry = (Map.Entry) next;
            if (entry != null) {
                jLongValue = ((Number) entry.getValue()).longValue();
            } else {
                jLongValue = 0;
            }
            mutableMap = MapsKt__MapsKt.toMutableMap(c2330191G3a.LIZ);
            for (Map.Entry entry2 : mutableMap.entrySet()) {
                mutableMap.put(entry2.getKey(), Long.valueOf(((Number) entry2.getValue()).longValue() - jLongValue));
            }
        }
        Function1<? super C1G3F<?, ?>, String> aLambdaS130S1200000_50 = new ALambdaS130S1200000_50("\\n", (String) mutableMap, (Map<C1G3F<?, ?>, Long>) c1g3y, (C1G3Y) 2);
        C1G3X c1g3x = c1g3y.LIZIZ;
        synchronized (c1g3x) {
            StringBuilder sb = new StringBuilder();
            sb.append("digraph ");
            sb.append(c1g3x.LIZ);
            sb.append(" {");
            StringsKt.appendln(sb);
            sb.append("rankdir = LR");
            StringsKt.appendln(sb);
            List<C1G3Z> nodePairs = c1g3x.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(nodePairs, "nodePairs");
            List<C1G3Z> listLIZLLL = c1g3x.LIZLLL(ignoreLevel, nodePairs);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (C1G3Z c1g3z : listLIZLLL) {
                linkedHashSet.add(c1g3z.LIZ);
                linkedHashSet.add(c1g3z.LIZIZ);
            }
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                C1G3F c1g3f = (C1G3F) it2.next();
                if (!C1G3X.LIZIZ(c1g3f.LIZJ(), ignoreLevel)) {
                    sb.append("\"");
                    sb.append((String) aLambdaS130S1200000_50.invoke(c1g3f));
                    sb.append("\"");
                    int i = C1G3S.LIZ[c1g3f.LIZJ().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i == 5) {
                                        str = ":body[style=filled color=lightpink]";
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else {
                                    str = ":body[style=filled color=yellow]";
                                }
                            } else {
                                str = ":body[style=filled color=lightgray]";
                            }
                        } else {
                            str = ":body[shape=box style=filled color=lightblue]";
                        }
                    } else {
                        str = ":body[shape=box style=filled color=darkgoldenrod]";
                    }
                    sb.append(str);
                    StringsKt.appendln(sb);
                }
            }
            for (C1G3Z c1g3z2 : listLIZLLL) {
                sb.append(c1g3x.LIZJ(c1g3z2.LIZ, c1g3z2.LIZIZ, ignoreLevel, aLambdaS130S1200000_50));
                StringsKt.appendln(sb);
            }
            sb.append("}");
            StringsKt.appendln(sb);
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        return string;
    }

    @Override // X.C1G3V
    public final void LIZ(C1G3F<?, ?> cur, C1G3F<?, ?> next) {
        Intrinsics.checkNotNullParameter(cur, "cur");
        Intrinsics.checkNotNullParameter(next, "next");
        C2330191G3a c2330191G3a = this.LIZJ;
        c2330191G3a.getClass();
        Long l = c2330191G3a.LIZ.get(next);
        if (l != null) {
            c2330191G3a.LIZIZ.put(next, Long.valueOf(SystemClock.elapsedRealtime() - l.longValue()));
        }
    }

    @Override // X.C1G3V
    public final void LIZIZ(C1G3F<?, ?> cur, C1G3F<?, ?> next) {
        Intrinsics.checkNotNullParameter(cur, "cur");
        Intrinsics.checkNotNullParameter(next, "next");
        C2330191G3a c2330191G3a = this.LIZJ;
        c2330191G3a.getClass();
        if (c2330191G3a.LIZ.get(next) == null) {
            c2330191G3a.LIZ.put(next, Long.valueOf(SystemClock.elapsedRealtime()));
        }
        C1G3X c1g3x = this.LIZIZ;
        synchronized (c1g3x) {
            c1g3x.LIZIZ.add(new C1G3Z(cur, next));
        }
    }
}
