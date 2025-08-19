package X;

import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Do7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2271081Do7<Source, Target> implements InterfaceC2271101Do9<Source, Target> {
    public final HashMap<Source, Target> LIZ;

    public abstract Target LIZJ(Source source);

    @Override // X.InterfaceC2271101Do9
    public final void clear() {
        this.LIZ.clear();
    }

    public AbstractC2271081Do7() {
        LinkedHashSet<InterfaceC2271101Do9<?, ?>> linkedHashSet = C2271111DoA.LIZ;
        C2271111DoA.LIZ.add(this);
        this.LIZ = new LinkedHashMap();
    }

    public Target LIZ(Source source) {
        HashMap<Source, Target> map = this.LIZ;
        Target target = map.get(source);
        if (target == null) {
            Target targetLIZJ = LIZJ(source);
            map.put(source, targetLIZJ);
            return targetLIZJ;
        }
        return target;
    }

    public final synchronized Target LIZIZ(Source source) {
        Target targetLIZ;
        targetLIZ = this.LIZ.get(source);
        if (targetLIZ == null) {
            targetLIZ = LIZ(source);
        }
        this.LIZ.remove(source);
        Intrinsics.checkNotNull(targetLIZ);
        return targetLIZ;
    }

    public final Source LIZLLL(Target target) {
        HashMap<Source, Target> map = this.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Source, Target> entry : map.entrySet()) {
            if (entry.getValue() == target) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setEntrySet = linkedHashMap.entrySet();
        if (!setEntrySet.isEmpty()) {
            Iterator it = setEntrySet.iterator();
            if (it.hasNext()) {
                return (Source) ((Map.Entry) it.next()).getKey();
            }
        }
        ECBaseExceptionMonitor eCBaseExceptionMonitor = ECBaseExceptionMonitor.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("not track ");
        sb.append(target);
        eCBaseExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
        return null;
    }
}
