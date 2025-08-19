package X;

import android.os.SystemClock;
import android.util.LruCache;
import com.bytedance.ruler.baseecom.interfaces.Func;
import com.bytedance.ruler.baseecom.interfaces.IExprContext;
import com.bytedance.ruler.baseecom.models.ExprException;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.TypeCastException;

/* renamed from: X.0iXL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1250480iXL extends Func {
    public final LruCache<C780760UdD, Boolean> LIZIZ;

    public abstract boolean LIZ(String str, String str2, boolean z);

    public AbstractC1250480iXL(String str) {
        super(str);
        this.LIZIZ = new LruCache<>(100);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ruler.baseecom.interfaces.Func
    public final Object execute(IExprContext iExprContext, List<? extends Object> list) throws ExprException {
        SystemClock.elapsedRealtimeNanos();
        if (list != null && list.size() == 3 && (list.get(0) instanceof Collection) && (list.get(1) instanceof Collection) && (list.get(2) instanceof Boolean)) {
            Object obj = list.get(0);
            if (obj != null) {
                final Collection<String> collection = (Collection) obj;
                Object obj2 = list.get(1);
                if (obj2 != null) {
                    final Collection collection2 = (Collection) obj2;
                    if (!collection.isEmpty() && !collection2.isEmpty()) {
                        Object obj3 = list.get(2);
                        if (obj3 != null) {
                            final boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                            Object obj4 = new Object(collection, collection2, zBooleanValue) { // from class: X.0UdD
                                public final Collection<?> LIZ;
                                public final Collection<?> LIZIZ;
                                public final boolean LIZJ;

                                public final Object[] LIZ() {
                                    return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
                                }

                                public final boolean equals(Object obj5) {
                                    if (this == obj5) {
                                        return true;
                                    }
                                    if (obj5 instanceof C780760UdD) {
                                        return CheckNpe.checkEqual(((C780760UdD) obj5).LIZ(), LIZ());
                                    }
                                    return false;
                                }

                                public final int hashCode() {
                                    return Objects.hash(LIZ());
                                }

                                public final String toString() {
                                    return CheckNpe.toStringFormat("ParamInfo:%s,%s,%s", LIZ());
                                }

                                {
                                    this.LIZ = collection;
                                    this.LIZIZ = collection2;
                                    this.LIZJ = zBooleanValue;
                                }
                            };
                            Boolean bool = (Boolean) this.LIZIZ.get(obj4);
                            if (bool != null) {
                                boolean zBooleanValue2 = bool.booleanValue();
                                SystemClock.elapsedRealtimeNanos();
                                return Boolean.valueOf(zBooleanValue2);
                            }
                            for (String str : collection) {
                                Iterator it = collection2.iterator();
                                while (it.hasNext()) {
                                    if (LIZ(str, (String) it.next(), zBooleanValue)) {
                                        LruCache<C780760UdD, Boolean> lruCache = this.LIZIZ;
                                        Boolean bool2 = Boolean.TRUE;
                                        lruCache.put(obj4, bool2);
                                        SystemClock.elapsedRealtimeNanos();
                                        return bool2;
                                    }
                                }
                            }
                            LruCache<C780760UdD, Boolean> lruCache2 = this.LIZIZ;
                            Boolean bool3 = Boolean.FALSE;
                            lruCache2.put(obj4, bool3);
                            SystemClock.elapsedRealtimeNanos();
                            return bool3;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                    return Boolean.FALSE;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Collection<kotlin.String>");
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Collection<kotlin.String>");
        }
        throw new ExprException(105, "params error");
    }
}
