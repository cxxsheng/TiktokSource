package X;

import X.InterfaceC972330bIi;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bIk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972350bIk<DATA extends InterfaceC972330bIi, ReqParams> {
    public final String LIZ;
    public final InterfaceC972370bIm<DATA, ReqParams> LIZIZ;
    public final Function1<C973600bKl, ReqParams> LIZJ;
    public final List<RefreshScene> LIZLLL;
    public final List<RefreshType> LJ;
    public final Function1<Boolean, Unit> LJFF;
    public final boolean LJI;

    public /* synthetic */ C972350bIk(String str, InterfaceC972370bIm interfaceC972370bIm, Function1 function1, List list, List list2, Function1 function12, int i) {
        this(str, interfaceC972370bIm, function1, (List<? extends RefreshScene>) ((i & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list), (List<? extends RefreshType>) ((i & 16) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2), (Function1<? super Boolean, Unit>) ((i & 32) != 0 ? null : function12), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C972350bIk(String tag, InterfaceC972370bIm<DATA, ReqParams> action, Function1<? super C973600bKl, ? extends ReqParams> reqParamsGenerator, List<? extends RefreshScene> supportScenes, List<? extends RefreshType> supportTypes, Function1<? super Boolean, Unit> function1, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reqParamsGenerator, "reqParamsGenerator");
        Intrinsics.checkNotNullParameter(supportScenes, "supportScenes");
        Intrinsics.checkNotNullParameter(supportTypes, "supportTypes");
        this.LIZ = tag;
        this.LIZIZ = action;
        this.LIZJ = reqParamsGenerator;
        this.LIZLLL = supportScenes;
        this.LJ = supportTypes;
        this.LJFF = function1;
        this.LJI = z;
    }
}
