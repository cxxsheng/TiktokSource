package com.bytedance.android.live.impl.timer;

import X.C1631590sS2;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TaskManager {
    public static List<Long> LIZ = new ArrayList();
    public static Map<String, Long> LIZIZ = new LinkedHashMap();
    public static List<Long> LIZJ = new ArrayList();
    public static volatile boolean LIZLLL;

    public static void LIZ(final Function1 update) {
        Intrinsics.checkNotNullParameter(update, "update");
        List<Long> listDistinct = CollectionsKt___CollectionsKt.distinct(LIZ);
        LIZJ = listDistinct;
        if (!listDistinct.isEmpty() && !LIZLLL) {
            LIZLLL = true;
            Observable<Long> observableObserveOn = C1631590sS2.LIZLLL(15L, TimeUnit.SECONDS).observeOn(Schedulers.computation());
            final Function1<Long, Unit> function1 = new Function1<Long, Unit>() { // from class: com.bytedance.android.live.impl.timer.TaskManager$start$dis$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                    Long l2 = l;
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = TaskManager.LIZJ.iterator();
                    while (it.hasNext()) {
                        long jLongValue = ((Number) it.next()).longValue();
                        if (l2 != null && ((l2.longValue() + 1) * 15) % jLongValue == 0) {
                            Map<String, Long> map = TaskManager.LIZIZ;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<String, Long> entry : map.entrySet()) {
                                if (entry.getValue().longValue() == jLongValue) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            arrayList.addAll(CollectionsKt___CollectionsKt.toList(linkedHashMap.keySet()));
                        }
                    }
                    update.invoke(arrayList);
                    return Unit.INSTANCE;
                }
            };
            observableObserveOn.subscribe(new Consumer(function1) { // from class: X.024Y
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // io.reactivex.functions.Consumer
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
        }
    }
}
