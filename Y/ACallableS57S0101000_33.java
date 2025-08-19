package Y;

import X.InterfaceC1658660t9h;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aggregation.repository.StoryFeedPagedRepo;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS133S0101000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class ACallableS57S0101000_33 implements Callable {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS57S0101000_33 aCallableS57S0101000_33) {
        return ArraysKt___ArraysKt.getOrNull(((StoryFeedPagedRepo) aCallableS57S0101000_33.l0).LJIIIIZZ, aCallableS57S0101000_33.i1);
    }

    public static final Object call$1(ACallableS57S0101000_33 aCallableS57S0101000_33) {
        boolean z;
        StoryFeedPagedRepo storyFeedPagedRepo = (StoryFeedPagedRepo) aCallableS57S0101000_33.l0;
        final int i = aCallableS57S0101000_33.i1;
        StoryStruct storyStruct = (StoryStruct) ArraysKt___ArraysKt.getOrNull(storyFeedPagedRepo.LJIIIIZZ, i);
        FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
        InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI = familiarFeedService.getFamiliarStoryService().LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fillElementAtIndex ");
        sb.append(i);
        sb.append(" cache: ");
        if (storyStruct != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        interfaceC1658660t9hLJIJJLI.log("StoryRepository", StringBuilderCache.release(sb));
        if (storyStruct != null) {
            Observable observableFromCallable = Observable.fromCallable(new ACallableS406S0100000_19(storyStruct, 15));
            Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
            return observableFromCallable;
        }
        if (storyFeedPagedRepo.LJIIZILJ.get()) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI2 = familiarFeedService.getFamiliarStoryService().LJIJJLI();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fill task running, wait ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(storyFeedPagedRepo.LJIILLIIL);
            interfaceC1658660t9hLJIJJLI2.log("StoryRepository", StringBuilderCache.release(sb2));
            if (storyFeedPagedRepo.LJIILLIIL.contains(TuplesKt.to(Integer.valueOf(i), Long.valueOf(jCurrentTimeMillis)))) {
                jCurrentTimeMillis++;
            }
            storyFeedPagedRepo.LJIILLIIL.offer(TuplesKt.to(Integer.valueOf(i), Long.valueOf(jCurrentTimeMillis)));
            PublishSubject<Pair<Integer, Long>> publishSubject = storyFeedPagedRepo.LJIJ;
            final Function1<Pair<? extends Integer, ? extends Long>, Boolean> function1 = new Function1<Pair<? extends Integer, ? extends Long>, Boolean>() { // from class: com.ss.android.ugc.aweme.aggregation.repository.StoryFeedPagedRepo$fillElementAtIndex$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends Integer, ? extends Long> pair) {
                    boolean z2;
                    Pair<? extends Integer, ? extends Long> it = pair;
                    Intrinsics.checkNotNullParameter(it, "it");
                    InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI3 = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("fillElement it.first ");
                    sb3.append(it.getFirst().intValue());
                    sb3.append(" it.second ");
                    sb3.append(it.getSecond().longValue());
                    sb3.append(" index ");
                    sb3.append(i);
                    sb3.append(" id ");
                    sb3.append(jCurrentTimeMillis);
                    interfaceC1658660t9hLJIJJLI3.log("StoryRepository", StringBuilderCache.release(sb3));
                    if (it.getFirst().intValue() == i && it.getSecond().longValue() == jCurrentTimeMillis) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    return Boolean.valueOf(z2);
                }
            };
            ObservableSource observableSourceFlatMap = publishSubject.filter(new Predicate(function1) { // from class: X.0tYv
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).take(1L).observeOn(Schedulers.io()).flatMap(new AFunctionS465S0100000_33(new ALambdaS133S0101000_33(storyFeedPagedRepo, i, 7), 8));
            Intrinsics.checkNotNull(observableSourceFlatMap);
            return observableSourceFlatMap;
        }
        return storyFeedPagedRepo.LJIILL(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x02d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$0(Y.ACallableS57S0101000_33 r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS57S0101000_33.call$0(Y.ACallableS57S0101000_33):java.lang.Object");
    }

    public ACallableS57S0101000_33(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
