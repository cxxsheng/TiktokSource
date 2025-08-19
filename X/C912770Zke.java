package X;

import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.impl.service.FeatureManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Zke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912770Zke extends AbstractC918200ZtP implements InterfaceC912790Zkg {
    public static final C912770Zke b;
    public static final HashMap<String, CopyOnWriteArraySet<String>> c;

    @Override // X.InterfaceC912620ZkP
    public final <T> T getFeature(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return null;
    }

    static {
        C912770Zke c912770Zke = new C912770Zke();
        b = c912770Zke;
        c = new HashMap<>();
        FeatureManager.LIZ.LJFF(c912770Zke);
    }

    @Override // X.AbstractC918200ZtP
    public final void LIZLLL(String event, String name) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(name, "name");
        HashMap<String, CopyOnWriteArraySet<String>> map = c;
        if (!map.containsKey(event)) {
            map.put(event, new CopyOnWriteArraySet<>());
        }
        CopyOnWriteArraySet<String> copyOnWriteArraySet = map.get(event);
        if (copyOnWriteArraySet != null) {
            copyOnWriteArraySet.add(name);
        }
    }

    @Override // X.InterfaceC912790Zkg
    public void onEvent(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        CopyOnWriteArraySet<String> copyOnWriteArraySet = c.get(eventName);
        if (copyOnWriteArraySet != null) {
            Iterator<String> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                String next = it.next();
                FeatureManager featureManager = FeatureManager.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(eventName);
                sb.append('#');
                sb.append(next);
                featureManager.LJIILL(StringBuilderCache.release(sb), params.get(next), FeatureType.MONITOR);
            }
        }
        FeatureManager.LIZ.getClass();
        Map<String, InterfaceC912780Zkf> map = FeatureManager.LJIIJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (StringsKt__StringsKt.split$default((CharSequence) entry.getKey(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).contains(eventName)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            ((InterfaceC912780Zkf) ((Map.Entry) it2.next()).getValue()).LIZJ(null, eventName);
        }
        if (Intrinsics.areEqual(eventName, "livesdk_live_leave")) {
            FeatureManager.LIZ.LJIILL("live_watch_count", 0, FeatureType.DYNAMIC);
        }
    }
}
