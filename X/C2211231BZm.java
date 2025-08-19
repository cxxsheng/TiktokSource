package X;

import com.bytedance.android.livesdk.dynamicstrategy.impl.express.exception.SimpleExpressException;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BZm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2211231BZm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C2213541BdV c2213541BdV, List list) {
        InterfaceC2211171BZg interfaceC2211171BZg;
        C2213541BdV c2213541BdV2 = c2213541BdV.LIZJ;
        if (c2213541BdV2 != null) {
            LIZ(c2213541BdV2, list);
        }
        C2213541BdV c2213541BdV3 = c2213541BdV.LIZLLL;
        if (c2213541BdV3 != null) {
            LIZ(c2213541BdV3, list);
        }
        switch (C2213521BdT.LIZ[c2213541BdV.LIZ.ordinal()]) {
            case 1:
                Object obj = c2213541BdV.LIZIZ;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                final String str = (String) obj;
                interfaceC2211171BZg = new InterfaceC2211171BZg(str) { // from class: X.1BZi
                    public final String LIZ;

                    {
                        Intrinsics.checkNotNullParameter(str, "name");
                        this.LIZ = str;
                    }

                    @Override // X.InterfaceC2211171BZg
                    public final void LIZ(C2211221BZl environment, Map<String, ? extends Object> context) {
                        Intrinsics.checkNotNullParameter(environment, "environment");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Object obj2 = context.get(this.LIZ);
                        if (obj2 != null) {
                            ((LinkedList) environment.LIZ).push(obj2);
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("express execute failed, param[");
                        sb.append(this.LIZ);
                        sb.append("] is null");
                        throw new SimpleExpressException(StringBuilderCache.release(sb), null);
                    }
                };
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                final Object obj2 = c2213541BdV.LIZIZ;
                interfaceC2211171BZg = new InterfaceC2211171BZg(obj2) { // from class: X.1BZh
                    public final Object LIZ;

                    {
                        Intrinsics.checkNotNullParameter(obj2, "value");
                        this.LIZ = obj2;
                    }

                    @Override // X.InterfaceC2211171BZg
                    public final void LIZ(C2211221BZl environment, Map<String, ? extends Object> context) {
                        Intrinsics.checkNotNullParameter(environment, "environment");
                        Intrinsics.checkNotNullParameter(context, "context");
                        ((LinkedList) environment.LIZ).push(this.LIZ);
                    }
                };
                break;
            case 7:
                interfaceC2211171BZg = new InterfaceC2211171BZg() { // from class: X.1BZj
                    public final boolean LIZIZ(C2211221BZl c2211221BZl) {
                        if (!c2211221BZl.LIZ.isEmpty()) {
                            Object objPop = ((LinkedList) c2211221BZl.LIZ).pop();
                            if (objPop instanceof Boolean) {
                                return ((Boolean) objPop).booleanValue();
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("express execute failed, and operation value is ");
                            sb.append(objPop);
                            throw new SimpleExpressException(StringBuilderCache.release(sb), null);
                        }
                        throw new SimpleExpressException("express execute failed, and operation value is null", null);
                    }

                    @Override // X.InterfaceC2211171BZg
                    public final void LIZ(C2211221BZl environment, Map<String, ? extends Object> context) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(environment, "environment");
                        Intrinsics.checkNotNullParameter(context, "context");
                        boolean zLIZIZ = LIZIZ(environment);
                        boolean zLIZIZ2 = LIZIZ(environment);
                        Deque<Object> deque = environment.LIZ;
                        if (zLIZIZ2 && zLIZIZ) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ((LinkedList) deque).push(Boolean.valueOf(z));
                    }
                };
                break;
            case 8:
                interfaceC2211171BZg = new InterfaceC2211171BZg() { // from class: X.1BZk
                    public final boolean LIZIZ(C2211221BZl c2211221BZl) {
                        if (!c2211221BZl.LIZ.isEmpty()) {
                            Object objPop = ((LinkedList) c2211221BZl.LIZ).pop();
                            if (objPop instanceof Boolean) {
                                return ((Boolean) objPop).booleanValue();
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("express execute failed, or operation value is ");
                            sb.append(objPop);
                            throw new SimpleExpressException(StringBuilderCache.release(sb), null);
                        }
                        throw new SimpleExpressException("express execute failed, or operation value is null", null);
                    }

                    @Override // X.InterfaceC2211171BZg
                    public final void LIZ(C2211221BZl environment, Map<String, ? extends Object> context) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(environment, "environment");
                        Intrinsics.checkNotNullParameter(context, "context");
                        boolean zLIZIZ = LIZIZ(environment);
                        boolean zLIZIZ2 = LIZIZ(environment);
                        Deque<Object> deque = environment.LIZ;
                        if (!zLIZIZ2 && !zLIZIZ) {
                            z = false;
                        } else {
                            z = true;
                        }
                        ((LinkedList) deque).push(Boolean.valueOf(z));
                    }
                };
                break;
            case 9:
                Object obj3 = c2213541BdV.LIZIZ;
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                final String str2 = (String) obj3;
                interfaceC2211171BZg = new InterfaceC2211171BZg(str2) { // from class: X.1BZp
                    public final String LIZ;

                    {
                        Intrinsics.checkNotNullParameter(str2, "operator");
                        this.LIZ = str2;
                    }

                    public final Object LIZIZ(C2211221BZl c2211221BZl) {
                        if (!c2211221BZl.LIZ.isEmpty()) {
                            Object objPop = ((LinkedList) c2211221BZl.LIZ).pop();
                            if (objPop != null) {
                                return objPop;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("express execute failed, ");
                            sb.append(this.LIZ);
                            sb.append(" operation value is ");
                            sb.append(objPop);
                            throw new SimpleExpressException(StringBuilderCache.release(sb), null);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("express execute failed, ");
                        sb2.append(this.LIZ);
                        sb2.append(" operation value is null");
                        throw new SimpleExpressException(StringBuilderCache.release(sb2), null);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:46:0x0094  */
                    @Override // X.InterfaceC2211171BZg
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(X.C2211221BZl r10, java.util.Map<java.lang.String, ? extends java.lang.Object> r11) {
                        /*
                            Method dump skipped, instructions count: 346
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2211261BZp.LIZ(X.1BZl, java.util.Map):void");
                    }
                };
                break;
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create operation failed, unknown type ");
                sb.append(c2213541BdV.LIZ);
                throw new SimpleExpressException(StringBuilderCache.release(sb), null);
        }
        ((ArrayList) list).add(interfaceC2211171BZg);
    }
}
