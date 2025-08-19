package X;

import X.InterfaceC1591640rPb;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeFeature;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import java.lang.Enum;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rt5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1609920rt5<T extends InterfaceC1591640rPb, F extends Enum<?>> implements InterfaceC1602720rhT<T> {
    public F LIZIZ;
    public final C1609900rt3 LIZJ;
    public final ConcurrentHashSet LIZLLL;
    public T LJ;

    public abstract T LIZJ(F f);

    public abstract DegradeFeature LIZLLL();

    public abstract F LJ();

    public void LJI() {
        this.LIZLLL.clear();
    }

    public void LJII() {
        F f = (F) LJ();
        this.LIZIZ = f;
        this.LJ = (T) LIZJ(f);
    }

    @Override // X.InterfaceC1602720rhT
    public final void LIZ(InterfaceC1602710rhS<T> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZLLL.remove(listener)) {
            DegradeFeature feature = LIZLLL();
            Intrinsics.checkNotNullParameter(feature, "feature");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("listener removed. feature: ");
            sb.append(feature.name());
            ALogger.i("InteractivityDegradeLogger", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1602720rhT
    public final void LIZIZ(InterfaceC1602710rhS<T> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZLLL.add(listener)) {
            T t2 = this.LJ;
            if (t2 == false) {
                t2 = (T) LIZJ(this.LIZIZ);
            }
            listener.LIZ(t2);
            DegradeFeature feature = LIZLLL();
            Intrinsics.checkNotNullParameter(feature, "feature");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("new listener added. feature: ");
            sb.append(feature.name());
            ALogger.i("InteractivityDegradeLogger", StringBuilderCache.release(sb));
        }
    }

    public final void LJFF(C1609910rt4 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        F newLevel = (F) LJ();
        if (!Intrinsics.areEqual(this.LIZIZ, newLevel)) {
            T t2 = (T) LIZJ(newLevel);
            DegradeFeature feature = LIZLLL();
            F oldLevel = this.LIZIZ;
            String oldConfig = String.valueOf(this.LJ);
            String newConfig = t2.toString();
            Intrinsics.checkNotNullParameter(feature, "feature");
            Intrinsics.checkNotNullParameter(oldLevel, "oldLevel");
            Intrinsics.checkNotNullParameter(oldConfig, "oldConfig");
            Intrinsics.checkNotNullParameter(newLevel, "newLevel");
            Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("feature level update. feature: ");
            sb.append(feature.name());
            sb.append(", oldLevel: ");
            sb.append(oldLevel.name());
            sb.append(", oldConfig: ");
            sb.append(oldConfig);
            sb.append(", new level: ");
            sb.append(newLevel.name());
            sb.append(", new config: ");
            sb.append(newConfig);
            ALogger.i("InteractivityDegradeLogger", StringBuilderCache.release(sb));
            boolean z = C1609880rt1.LIZ;
            DegradeFeature degradeFeature = LIZLLL();
            String oldFeatureLevelName = this.LIZIZ.name();
            String newFeatureLevelName = newLevel.name();
            Intrinsics.checkNotNullParameter(degradeFeature, "degradeFeature");
            Intrinsics.checkNotNullParameter(oldFeatureLevelName, "oldFeatureLevelName");
            Intrinsics.checkNotNullParameter(newFeatureLevelName, "newFeatureLevelName");
            if (C1609880rt1.LIZ) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("degrade_scene", request.LIZ.name());
                linkedHashMap.put("degrade_level", request.LIZIZ.logName());
                linkedHashMap.put("old_feature_level", oldFeatureLevelName);
                linkedHashMap.put("new_feature_level", newFeatureLevelName);
                linkedHashMap.put("degrade_feature", degradeFeature.name());
                MiddlewareLiveLogger.inst().sendLog("livesdk_live_interactivity_degrade_feature_level_changed", linkedHashMap, IRoom.class, C274780Aj3.class);
            }
            this.LIZIZ = newLevel;
            this.LJ = t2;
            Iterator it = CollectionsKt___CollectionsKt.toList(this.LIZLLL).iterator();
            while (it.hasNext()) {
                ((InterfaceC1602710rhS) it.next()).LIZ(t2);
            }
        }
    }

    public AbstractC1609920rt5(F curFeatureLevel, C1609900rt3 statusHolder) {
        Intrinsics.checkNotNullParameter(curFeatureLevel, "curFeatureLevel");
        Intrinsics.checkNotNullParameter(statusHolder, "statusHolder");
        this.LIZIZ = curFeatureLevel;
        this.LIZJ = statusHolder;
        this.LIZLLL = new ConcurrentHashSet();
    }
}
