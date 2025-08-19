package X;

import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.Enum;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rdo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C704690Rdo<KEY extends Enum<KEY>> implements InterfaceC704260Rd7<KEY> {
    public final Map<C0RA8<KEY>, C704770Rdw> LIZ;
    public final Map<C0RA8<KEY>, ICaptureSessionContext> LIZIZ;
    public final Map<C0RA8<KEY>, Map<Class<InterfaceC704930ReC>, InterfaceC704930ReC>> LIZJ;

    public ICaptureSessionContext LJFF(C0RA8<KEY> key, List<? extends InterfaceC704930ReC> strategies, ICaptureSessionContext origin) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(strategies, "strategies");
        Intrinsics.checkNotNullParameter(origin, "origin");
        return origin;
    }

    @Override // X.InterfaceC704260Rd7
    public final ICaptureSessionContext LIZJ(C0RA8<KEY> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZLLL(key);
    }

    public C704690Rdo(Map<C0RA8<KEY>, C704770Rdw> contextCreators) {
        Intrinsics.checkNotNullParameter(contextCreators, "contextCreators");
        this.LIZ = contextCreators;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashMap();
    }

    public final ICaptureSessionContext LIZLLL(C0RA8<KEY> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZIZ;
        Object obj = linkedHashMap.get(key);
        if (obj == null) {
            obj = (ICaptureSessionContext) LJ(key).LIZ.invoke();
            linkedHashMap.put(key, obj);
        }
        return (ICaptureSessionContext) obj;
    }

    public final C704770Rdw LJ(C0RA8<KEY> c0ra8) {
        C704770Rdw c704770Rdw = this.LIZ.get(c0ra8);
        if (c704770Rdw != null) {
            return c704770Rdw;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("context of session [");
        sb.append(c0ra8);
        sb.append("] not found");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    @Override // X.InterfaceC704260Rd7
    public final ICaptureSessionContext LIZIZ(C0RA8<KEY> c0ra8, C0RA8<KEY> to) {
        Intrinsics.checkNotNullParameter(to, "to");
        ICaptureSessionContext iCaptureSessionContextLJFF = LJFF(to, CollectionsKt___CollectionsKt.toList(LJI(to, null).values()), LIZLLL(to));
        if (c0ra8 != null) {
            ICaptureSessionContext iCaptureSessionContextLIZ = LJ(c0ra8).LIZIZ.LIZ(to, iCaptureSessionContextLJFF, LIZLLL(c0ra8));
            if (iCaptureSessionContextLIZ != null) {
                iCaptureSessionContextLJFF = iCaptureSessionContextLIZ;
            }
        }
        this.LIZIZ.put(to, iCaptureSessionContextLJFF);
        return iCaptureSessionContextLJFF;
    }

    @Override // X.InterfaceC704260Rd7
    public final <STRATEGY extends Enum<?> & InterfaceC704930ReC> boolean LIZ(C0RA8<KEY> key, List<? extends STRATEGY> strategyList) {
        ICaptureSessionContext iCaptureSessionContextLIZLLL;
        ICaptureSessionContext iCaptureSessionContextInvoke;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(strategyList, "strategyList");
        Function1<ICaptureSessionContext, ICaptureSessionContext> function1LIZJ = LJ(key).LIZIZ.LIZJ(strategyList);
        if (function1LIZJ == null || iCaptureSessionContextLIZLLL == (iCaptureSessionContextInvoke = function1LIZJ.invoke((iCaptureSessionContextLIZLLL = LIZLLL(key))))) {
            return false;
        }
        if (strategyList.isEmpty()) {
            this.LIZIZ.put(key, iCaptureSessionContextInvoke);
        } else {
            this.LIZIZ.put(key, LJFF(key, CollectionsKt___CollectionsKt.toList(LJI(key, strategyList).values()), iCaptureSessionContextInvoke));
        }
        return true;
    }

    public final Map<Class<InterfaceC704930ReC>, InterfaceC704930ReC> LJI(C0RA8<KEY> key, List<? extends InterfaceC704930ReC> list) {
        Intrinsics.checkNotNullParameter(key, "key");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZJ;
        Object objLIZIZ = linkedHashMap.get(key);
        if (objLIZIZ == null) {
            objLIZIZ = LJ(key).LIZIZ.LIZIZ();
            linkedHashMap.put(key, objLIZIZ);
        }
        Map<Class<InterfaceC704930ReC>, InterfaceC704930ReC> map = (Map) objLIZIZ;
        if (list != null) {
            HashMap map2 = new HashMap(map);
            if (!list.isEmpty()) {
                ListIterator<? extends InterfaceC704930ReC> listIterator = list.listIterator(list.size());
                while (listIterator.hasPrevious()) {
                    InterfaceC704930ReC interfaceC704930ReCPrevious = listIterator.previous();
                    map2.put(interfaceC704930ReCPrevious.getClass(), interfaceC704930ReCPrevious);
                }
            }
            this.LIZJ.put(key, map2);
            return map2;
        }
        return map;
    }
}
