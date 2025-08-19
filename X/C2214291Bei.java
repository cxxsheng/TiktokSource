package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle;
import com.oplus.pantanal.seedling.util.Logger;
import com.oplus.pantanal.seedling.util.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Bei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214291Bei implements ISeedlingCardLifecycle {
    public final ConcurrentHashMap<String, CopyOnWriteArrayList<SeedlingCard>> a = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, CopyOnWriteArrayList<SeedlingCard>> b = new ConcurrentHashMap<>();

    public static void LIZJ(SeedlingCard seedlingCard, String str) {
        String traceCtxStr = seedlingCard.getExtraData().optString("SecondTermTraceContext");
        Intrinsics.checkNotNullExpressionValue(traceCtxStr, "traceCtxStr");
        C2214311Bek.LIZ(traceCtxStr, str);
    }

    public final void LIZIZ(SeedlingCard seedlingCard) {
        String serviceId = seedlingCard.getServiceId();
        CopyOnWriteArrayList<SeedlingCard> copyOnWriteArrayList = this.a.get(serviceId);
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = new StringBuilder("unObserveSeedlingCard size=");
        sb.append(copyOnWriteArrayList == null ? null : Integer.valueOf(copyOnWriteArrayList.size()));
        sb.append(",seedlingCard:");
        sb.append(seedlingCard);
        logger.i("SEEDLING_SUPPORT_SDK(3000004)_SeedlingCardCache", sb.toString());
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(seedlingCard);
            this.a.put(serviceId, copyOnWriteArrayList);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unObserveSeedlingCard cardList size=");
            sb2.append(copyOnWriteArrayList.size());
            sb2.append(',');
            sb2.append(copyOnWriteArrayList);
            logger.i("SEEDLING_SUPPORT_SDK(3000004)_SeedlingCardCache", StringBuilderCache.release(sb2));
        }
        CopyOnWriteArrayList<SeedlingCard> copyOnWriteArrayList2 = this.b.get(seedlingCard.getClientName$seedling_support_liteRelease());
        if (copyOnWriteArrayList2 != null) {
            copyOnWriteArrayList2.remove(seedlingCard);
        }
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public final void onDestroy(Context context, SeedlingCard card) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy card=");
        sb.append(card);
        sb.append(",instanceId=");
        sb.append(card.getServiceInstanceId());
        logger.i("SEEDLING_SUPPORT_SDK(3000004)_SeedlingCardCache", StringBuilderCache.release(sb));
        LIZIZ(card);
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public final void onHide(Context context, SeedlingCard card) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHide card=");
        sb.append(card);
        sb.append(",instanceId=");
        sb.append(card.getServiceInstanceId());
        logger.i("SEEDLING_SUPPORT_SDK(3000004)_SeedlingCardCache", StringBuilderCache.release(sb));
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public final void onHostChange(Context context, SeedlingCard card, JSONObject data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(data, "data");
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHostChange card=");
        sb.append(card);
        sb.append(",instanceId=");
        sb.append(card.getServiceInstanceId());
        logger.i("SEEDLING_SUPPORT_SDK(3000004)_SeedlingCardCache", StringBuilderCache.release(sb));
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public final void onSizeChanged(Context context, SeedlingCard card, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSizeChange card=");
        sb.append(card);
        sb.append(",instanceId=");
        sb.append(card.getServiceInstanceId());
        logger.i("SEEDLING_SUPPORT_SDK(3000004)_SeedlingCardCache", StringBuilderCache.release(sb));
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public final void onUnSubscribed(Context context, SeedlingCard card) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnSubscribed card=");
        sb.append(card);
        sb.append(",instanceId=");
        sb.append(card.getServiceInstanceId());
        logger.i("SEEDLING_SUPPORT_SDK(3000004)_SeedlingCardCache", StringBuilderCache.release(sb));
        LIZJ(card, "920008");
    }

    public final HashMap<String, List<SeedlingCard>> LIZ() {
        ConcurrentHashMap<String, CopyOnWriteArrayList<SeedlingCard>> sourceMap = this.a;
        Lazy lazy = e.LIZ;
        Intrinsics.checkNotNullParameter(sourceMap, "sourceMap");
        HashMap<String, List<SeedlingCard>> map = new HashMap<>();
        for (String str : sourceMap.keySet()) {
            CopyOnWriteArrayList<SeedlingCard> copyOnWriteArrayList = sourceMap.get(str);
            ArrayList arrayList = new ArrayList();
            if (copyOnWriteArrayList != null) {
                arrayList.addAll(copyOnWriteArrayList);
            }
            map.put(str, arrayList);
        }
        Iterator<Map.Entry<String, CopyOnWriteArrayList<SeedlingCard>>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<SeedlingCard> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                SeedlingCard next = it2.next();
                List<SeedlingCard> arrayList2 = map.get(next.getServiceId());
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    map.put(next.getServiceId(), arrayList2);
                }
                if (!arrayList2.contains(next)) {
                    arrayList2.add(next);
                }
            }
        }
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeedlingCardMap size=");
        sb.append(this.a.size());
        sb.append(',');
        sb.append(this.a);
        sb.append("  CardObserveMap size= ");
        sb.append(this.b.size());
        sb.append(',');
        sb.append(this.b);
        sb.append("  resultMap size= ");
        sb.append(map.size());
        sb.append(',');
        sb.append(map);
        logger.i("SEEDLING_SUPPORT_SDK(3000004)_SeedlingCardCache", StringBuilderCache.release(sb));
        return map;
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public final void onShow(Context context, SeedlingCard card) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShow card=");
        sb.append(card);
        sb.append(",instanceId=");
        sb.append(card.getServiceInstanceId());
        logger.i("SEEDLING_SUPPORT_SDK(3000004)_SeedlingCardCache", StringBuilderCache.release(sb));
        LIZJ(card, "920010");
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public final void onSubscribed(Context context, SeedlingCard card) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSubscribed card=");
        sb.append(card);
        sb.append(",instanceId=");
        sb.append(card.getServiceInstanceId());
        logger.i("SEEDLING_SUPPORT_SDK(3000004)_SeedlingCardCache", StringBuilderCache.release(sb));
        LIZJ(card, "920003");
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public final void onCardCreate(Context context, SeedlingCard card) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardCreate card=");
        sb.append(card);
        sb.append(",instanceId=");
        sb.append(card.getServiceInstanceId());
        logger.i("SEEDLING_SUPPORT_SDK(3000004)_SeedlingCardCache", StringBuilderCache.release(sb));
        String serviceId = card.getServiceId();
        CopyOnWriteArrayList<SeedlingCard> copyOnWriteArrayList = this.a.get(serviceId);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("observeSeedlingCard size=");
        sb2.append(copyOnWriteArrayList.size());
        sb2.append(",seedlingCard:");
        sb2.append(card);
        logger.i("SEEDLING_SUPPORT_SDK(3000004)_SeedlingCardCache", StringBuilderCache.release(sb2));
        if (!copyOnWriteArrayList.contains(card)) {
            copyOnWriteArrayList.add(card);
        }
        this.a.put(serviceId, copyOnWriteArrayList);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("observeSeedlingCard cardList size=");
        sb3.append(copyOnWriteArrayList.size());
        sb3.append(',');
        sb3.append(copyOnWriteArrayList);
        logger.i("SEEDLING_SUPPORT_SDK(3000004)_SeedlingCardCache", StringBuilderCache.release(sb3));
        LIZJ(card, "920004");
    }

    @Override // com.oplus.pantanal.seedling.lifecycle.ISeedlingCardLifecycle
    public final void onUpdateData(Context context, SeedlingCard card, Bundle data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(data, "data");
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateData card=");
        sb.append(card);
        sb.append(",instanceId=");
        sb.append(card.getServiceInstanceId());
        logger.i("SEEDLING_SUPPORT_SDK(3000004)_SeedlingCardCache", StringBuilderCache.release(sb));
        LIZJ(card, "920005");
    }
}
