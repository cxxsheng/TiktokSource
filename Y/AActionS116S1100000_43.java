package Y;

import X.C21097217aR;
import X.C21223317um;
import X.InterfaceC21097617aV;
import com.bytedance.android.live.profit.dress.IDressModelWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AActionS116S1100000_43 implements Action {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // io.reactivex.functions.Action
    public final void run() throws Throwable {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public static final void run$1(AActionS116S1100000_43 aActionS116S1100000_43) {
        InterfaceC21097617aV interfaceC21097617aV = (InterfaceC21097617aV) aActionS116S1100000_43.l1;
        String str = aActionS116S1100000_43.s0;
        C21223317um.LJ("DressKevaUtils", "store on complete", null);
        interfaceC21097617aV.LIZ(str);
        C21097217aR.LIZJ = str;
    }

    public static final void run$0(AActionS116S1100000_43 aActionS116S1100000_43) throws Throwable {
        boolean z;
        Pair pair;
        List<IDressModelWrapper> list = (List) aActionS116S1100000_43.l1;
        String str = aActionS116S1100000_43.s0;
        IDressModelWrapper iDressModelWrapper = (IDressModelWrapper) CollectionsKt___CollectionsKt.firstOrNull(list);
        if (iDressModelWrapper != null && iDressModelWrapper.getPbBytes() != null) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("write ");
        sb.append(list.size());
        sb.append(" models to storage. isPb=");
        sb.append(z);
        sb.append(", version=");
        sb.append(str);
        C21223317um.LJ("DressKevaUtils", StringBuilderCache.release(sb), null);
        Boolean boolValueOf = Boolean.valueOf(z);
        InterfaceC21097617aV interfaceC21097617aV = C21097217aR.LIZ;
        InterfaceC21097617aV interfaceC21097617aV2 = C21097217aR.LIZIZ;
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            interfaceC21097617aV = interfaceC21097617aV2;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (IDressModelWrapper iDressModelWrapper2 : list) {
            if (z) {
                pair = TuplesKt.to(iDressModelWrapper2.getDecoded().getDressId(), iDressModelWrapper2.getPbBytes());
            } else {
                pair = TuplesKt.to(iDressModelWrapper2.getDecoded().getDressId(), iDressModelWrapper2.getJsonString());
            }
            arrayList.add(pair);
        }
        Completable completableLJFF = interfaceC21097617aV.LJFF(MapsKt__MapsKt.toMap(CollectionsKt___CollectionsKt.asSequence(arrayList)));
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        completableLJFF.observeOn(schedulerIo).subscribe(new AActionS116S1100000_43(interfaceC21097617aV, str, 1));
    }

    public AActionS116S1100000_43(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
