package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Zfv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909840Zfv<STATE, EVENT, SIDE_EFFECT> {
    public static final /* synthetic */ int LIZJ = 0;
    public final C909850Zfw<STATE, EVENT, SIDE_EFFECT> LIZ;
    public final AtomicReference<STATE> LIZIZ;

    public C909840Zfv(C909850Zfw c909850Zfw) {
        this.LIZ = c909850Zfw;
        this.LIZIZ = new AtomicReference<>(c909850Zfw.LIZ);
    }

    public final C909870Zfy<STATE, EVENT, SIDE_EFFECT> LIZ(STATE state) {
        Map<C909990ZgA<STATE, STATE>, C909870Zfy<STATE, EVENT, SIDE_EFFECT>> map = this.LIZ.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<C909990ZgA<STATE, STATE>, C909870Zfy<STATE, EVENT, SIDE_EFFECT>> entry : map.entrySet()) {
            if (entry.getKey().LIZ(state)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getValue());
        }
        C909870Zfy<STATE, EVENT, SIDE_EFFECT> c909870Zfy = (C909870Zfy) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (c909870Zfy != null) {
            return c909870Zfy;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Missing definition for state ");
        sb.append(Reflection.getOrCreateKotlinClass(state.getClass()).getSimpleName());
        sb.append('!');
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public final AbstractC909830Zfu<STATE, EVENT, SIDE_EFFECT> LIZIZ(STATE state, EVENT event) {
        for (Map.Entry<C909990ZgA<EVENT, EVENT>, Function2<STATE, EVENT, C909530ZfQ<STATE, SIDE_EFFECT>>> entry : LIZ(state).LIZJ.entrySet()) {
            C909990ZgA<EVENT, EVENT> key = entry.getKey();
            Function2<STATE, EVENT, C909530ZfQ<STATE, SIDE_EFFECT>> value = entry.getValue();
            if (key.LIZ(event)) {
                C909530ZfQ<STATE, SIDE_EFFECT> c909530ZfQInvoke = value.invoke(state, event);
                return new C909820Zft(state, event, c909530ZfQInvoke.LIZ, c909530ZfQInvoke.LIZIZ);
            }
        }
        return new C909810Zfs(state, event);
    }

    public static AbstractC909830Zfu LIZJ(C909840Zfv c909840Zfv, Object event) {
        AbstractC909830Zfu<STATE, EVENT, SIDE_EFFECT> abstractC909830ZfuLIZIZ;
        c909840Zfv.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        synchronized (c909840Zfv) {
            STATE state = c909840Zfv.LIZIZ.get();
            Intrinsics.checkNotNull(state);
            abstractC909830ZfuLIZIZ = c909840Zfv.LIZIZ(state, event);
            if (abstractC909830ZfuLIZIZ instanceof C909820Zft) {
                c909840Zfv.LIZIZ.set(((C909820Zft) abstractC909830ZfuLIZIZ).LIZJ);
            }
        }
        try {
            Iterator<T> it = c909840Zfv.LIZ.LIZJ.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(abstractC909830ZfuLIZIZ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.l.km.sta100.sta22", "nootra6", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (abstractC909830ZfuLIZIZ instanceof C909820Zft) {
            C909820Zft c909820Zft = (C909820Zft) abstractC909830ZfuLIZIZ;
            STATE state2 = c909820Zft.LIZ;
            try {
                Iterator it2 = ((ArrayList) c909840Zfv.LIZ(state2).LIZIZ).iterator();
                while (it2.hasNext()) {
                    ((Function2) it2.next()).invoke(state2, event);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.l.km.sta100.sta22", "nooexi", "java/lang/Throwable", ProfileManager.VERSION);
            }
            STATE state3 = c909820Zft.LIZJ;
            try {
                Iterator it3 = ((ArrayList) c909840Zfv.LIZ(state3).LIZ).iterator();
                while (it3.hasNext()) {
                    ((Function2) it3.next()).invoke(state3, event);
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.l.km.sta100.sta22", "nooen", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return abstractC909830ZfuLIZIZ;
    }
}
