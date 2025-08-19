package com.bytedance.android.ecom.arch.slice.template;

import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprErrorInfo;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes53.dex */
public final class JsonTemplate {
    public static final Companion Companion = new Companion();
    public final Object LIZ;
    public final SlcExprContext LIZIZ;

    public static final class Companion {
        @JvmStatic
        public static boolean LIZIZ(String str) {
            if (str.length() > 0 && str.charAt(0) == ':') {
                return true;
            }
            return false;
        }

        @JvmStatic
        public static boolean LIZLLL(Object obj) {
            boolean zIsEmpty;
            if (obj != null) {
                if (obj instanceof Map) {
                    zIsEmpty = ((Map) obj).isEmpty();
                } else {
                    if (!(obj instanceof List)) {
                        return true;
                    }
                    zIsEmpty = ((Collection) obj).isEmpty();
                }
                return true ^ zIsEmpty;
            }
            return false;
        }

        @JvmStatic
        public static String LJ(String str) {
            if (str != null) {
                String strSubstring = str.substring(1);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                return strSubstring;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        @Deprecated(message = "后续JsonTemplate会被设置为internal", replaceWith = @ReplaceWith(expression = "SliceRender.buildDataCtx", imports = {}))
        @JvmStatic
        public final Map<String, Object> buildDataCtx(Map<String, ? extends Object> map, String str) {
            KProperty[] kPropertyArr = SliceRender.LIZ;
            return MapsKt__MapsKt.hashMapOf(TuplesKt.to(str, map));
        }

        @JvmStatic
        public static boolean LIZJ(int i, Object obj) {
            if (obj == null || i >= 2) {
                return false;
            }
            if (obj instanceof Map) {
                Set<Map.Entry> setEntrySet = ((Map) obj).entrySet();
                Iterator it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Object key = ((Map.Entry) it.next()).getKey();
                    if (key instanceof String) {
                        JsonTemplate.Companion.getClass();
                        if (LIZIZ((String) key)) {
                            return true;
                        }
                    }
                }
                for (Map.Entry entry : setEntrySet) {
                    Companion companion = JsonTemplate.Companion;
                    Object value = entry.getValue();
                    companion.getClass();
                    if (LIZJ(i + 1, value)) {
                        return true;
                    }
                }
                return false;
            }
            if (obj instanceof List) {
                for (Object obj2 : (Iterable) obj) {
                    JsonTemplate.Companion.getClass();
                    if (LIZJ(i + 1, obj2)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public JsonTemplate(Object obj, SlcExprContext slcExprContext) {
        this.LIZ = obj;
        this.LIZIZ = slcExprContext;
    }

    public final Map<String, Object> execute(Map<String, ? extends Object> map, int i, Function1<? super SlcExprErrorInfo, Unit> function1) {
        Object objLIZ = LIZ(this.LIZ, map, i, 0, function1);
        if (!(objLIZ instanceof Map)) {
            objLIZ = null;
        }
        return (Map) objLIZ;
    }

    public final Object LIZ(Object obj, Map<String, ? extends Object> map, int i, int i2, Function1<? super SlcExprErrorInfo, Unit> function1) {
        if (1 <= i && i2 >= i) {
            return obj;
        }
        if (obj instanceof Map) {
            HashMap map2 = new HashMap();
            if (obj != null) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    final String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    Companion.getClass();
                    if (Companion.LIZIZ(str)) {
                        if ((value instanceof String) && ((CharSequence) value).length() != 0) {
                            Object objEvaluate = this.LIZIZ.evaluate((String) value, map, function1);
                            if (Companion.LIZLLL(objEvaluate)) {
                                map2.put(Companion.LJ(str), objEvaluate);
                            }
                        } else {
                            SlcDebug.assertNotPossible(null, new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.template.JsonTemplate$executeTemplate$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ String invoke() {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(str);
                                    sb.append(" 的expr 不是string");
                                    return StringBuilderCache.release(sb);
                                }
                            });
                        }
                    } else {
                        Object objLIZ = LIZ(value, map, i, i2 + 1, function1);
                        if (Companion.LIZLLL(objLIZ)) {
                            map2.put(str, objLIZ);
                        }
                    }
                }
                return map2;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
        }
        if (obj instanceof List) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(LIZ(it.next(), map, i, i2 + 1, function1));
            }
            return arrayList;
        }
        return obj;
    }
}
