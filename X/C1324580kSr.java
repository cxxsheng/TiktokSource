package X;

import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.SpreadBuilder;

/* renamed from: X.0kSr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324580kSr {
    public static final List<Integer> LIZ;
    public static final List<Integer> LIZIZ;
    public static final List<Integer> LIZJ;
    public static final List<Integer> LIZLLL;

    static {
        Integer[] numArr;
        Integer[] numArr2;
        Integer[] numArr3;
        SpreadBuilder spreadBuilder = new SpreadBuilder(17);
        spreadBuilder.add(13);
        spreadBuilder.add(0);
        spreadBuilder.add(5);
        IExternalService.Companion companion = IExternalService.Companion;
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().optCollectService()) {
            numArr = new Integer[]{22};
        } else {
            numArr = new Integer[]{6, 15};
        }
        spreadBuilder.addSpread(numArr);
        spreadBuilder.add(6);
        spreadBuilder.add(15);
        spreadBuilder.add(21);
        spreadBuilder.add(3);
        spreadBuilder.add(1);
        spreadBuilder.add(2);
        spreadBuilder.add(23);
        spreadBuilder.add(4);
        spreadBuilder.add(8);
        spreadBuilder.add(7);
        spreadBuilder.add(9);
        spreadBuilder.add(10);
        spreadBuilder.add(11);
        LIZ = CollectionsKt__CollectionsKt.listOf(spreadBuilder.toArray(new Integer[spreadBuilder.size()]));
        SpreadBuilder spreadBuilder2 = new SpreadBuilder(16);
        spreadBuilder2.add(13);
        spreadBuilder2.add(0);
        spreadBuilder2.add(5);
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().optCollectService()) {
            numArr2 = new Integer[]{22};
        } else {
            numArr2 = new Integer[]{6, 15};
        }
        spreadBuilder2.addSpread(numArr2);
        spreadBuilder2.add(21);
        spreadBuilder2.add(3);
        spreadBuilder2.add(1);
        spreadBuilder2.add(2);
        spreadBuilder2.add(23);
        spreadBuilder2.add(18);
        spreadBuilder2.add(4);
        spreadBuilder2.add(8);
        spreadBuilder2.add(7);
        spreadBuilder2.add(9);
        spreadBuilder2.add(10);
        spreadBuilder2.add(11);
        LIZIZ = CollectionsKt__CollectionsKt.listOf(spreadBuilder2.toArray(new Integer[spreadBuilder2.size()]));
        LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{13, 0});
        SpreadBuilder spreadBuilder3 = new SpreadBuilder(12);
        spreadBuilder3.add(13);
        spreadBuilder3.add(0);
        spreadBuilder3.add(5);
        if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().optCollectService()) {
            numArr3 = new Integer[]{22};
        } else {
            numArr3 = new Integer[]{6, 15};
        }
        spreadBuilder3.addSpread(numArr3);
        spreadBuilder3.add(21);
        spreadBuilder3.add(3);
        spreadBuilder3.add(1);
        spreadBuilder3.add(4);
        spreadBuilder3.add(8);
        spreadBuilder3.add(7);
        spreadBuilder3.add(9);
        spreadBuilder3.add(10);
        LIZLLL = CollectionsKt__CollectionsKt.listOf(spreadBuilder3.toArray(new Integer[spreadBuilder3.size()]));
    }
}
