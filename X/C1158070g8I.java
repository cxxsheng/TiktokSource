package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALogHelper;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g8I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158070g8I implements InterfaceC20481514yQ {
    public final CopyOnWriteArrayList<InterfaceC1158080g8J> LIZ = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC20481514yQ
    public final void LIZ(InterfaceC1158080g8J interfaceC1158080g8J) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unRegisterPendantShower() called; ");
        sb.append(interfaceC1158080g8J.getClass().getName());
        LuckyDogLogger.i("LuckyPendantExclusionService", StringBuilderCache.release(sb));
        if (this.LIZ.contains(interfaceC1158080g8J)) {
            this.LIZ.remove(interfaceC1158080g8J);
        }
    }

    @Override // X.InterfaceC20481514yQ
    public final void LIZIZ(InterfaceC1158080g8J interfaceC1158080g8J) {
        Gson gson = C1155680g4R.LIZ;
        C1155680g4R.LIZJ("LuckyDogTimerComponent", "registerPendantShower onCall", MapsKt__MapsKt.mapOf(TuplesKt.to("listener", interfaceC1158080g8J.getClass().getName()), TuplesKt.to("task_key", interfaceC1158080g8J.getTaskKey())), null);
        if (!this.LIZ.contains(interfaceC1158080g8J)) {
            this.LIZ.add(interfaceC1158080g8J);
        }
    }

    @Override // X.InterfaceC20481514yQ
    public final void LIZJ(String str, C1222370ho0 c1222370ho0) {
        Gson gson = C1155680g4R.LIZ;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, str);
        pairArr[1] = TuplesKt.to(MiPushMessage.KEY_EXTRA, c1222370ho0);
        CopyOnWriteArrayList<InterfaceC1158080g8J> copyOnWriteArrayList = this.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
        Iterator<InterfaceC1158080g8J> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getClass().getName());
        }
        pairArr[2] = TuplesKt.to("listenerList", arrayList);
        C1155680g4R.LIZJ("LuckyDogTimerComponent", "updatePendantShowerIfNeeded onCall, 开始倒序遍历监听器", MapsKt__MapsKt.mapOf(pairArr), null);
        InterfaceC1158080g8J interfaceC1158080g8J = null;
        for (InterfaceC1158080g8J interfaceC1158080g8J2 : CollectionsKt___CollectionsKt.reversed(this.LIZ)) {
            if (interfaceC1158080g8J == null && interfaceC1158080g8J2.LJIILLIIL(str)) {
                Gson gson2 = C1155680g4R.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("active: ");
                sb.append(interfaceC1158080g8J2.getClass().getName());
                String strLIZIZ = C1155680g4R.LIZIZ(StringBuilderCache.release(sb), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("task_key", interfaceC1158080g8J2.getTaskKey())), null);
                LuckyDogALogHelper.LJI.getClass();
                LuckyDogALogHelper.LIZ(3, "LuckyDogTimerComponent", strLIZIZ, null);
                interfaceC1158080g8J = interfaceC1158080g8J2;
            }
        }
        Iterator<InterfaceC1158080g8J> it2 = this.LIZ.iterator();
        while (it2.hasNext()) {
            InterfaceC1158080g8J next = it2.next();
            if (Intrinsics.areEqual(next, interfaceC1158080g8J)) {
                Gson gson3 = C1155680g4R.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("showPendant: ");
                sb2.append(next.getClass().getName());
                C1155680g4R.LIZJ("LuckyDogTimerComponent", StringBuilderCache.release(sb2), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("task_key", next.getTaskKey())), null);
                next.LIZIZ(str, c1222370ho0);
            } else {
                Gson gson4 = C1155680g4R.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("hide with no active: ");
                sb3.append(next.getClass().getName());
                String strLIZIZ2 = C1155680g4R.LIZIZ(StringBuilderCache.release(sb3), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("task_key", next.getTaskKey())), null);
                LuckyDogALogHelper.LJI.getClass();
                LuckyDogALogHelper.LIZ(3, "LuckyDogTimerComponent", strLIZIZ2, null);
                next.LJIIIZ(str, c1222370ho0);
            }
        }
    }
}
