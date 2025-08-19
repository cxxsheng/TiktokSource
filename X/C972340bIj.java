package X;

import X.InterfaceC972330bIi;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bIj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972340bIj<DATA extends InterfaceC972330bIi, ReqParams> {
    public final String LIZ;
    public final InterfaceC972360bIl<DATA, ReqParams> LIZIZ;
    public final Function1<C973600bKl, ReqParams> LIZJ;
    public final List<RefreshScene> LIZLLL;
    public final List<RefreshType> LJ;
    public final Function1<Boolean, Unit> LJFF;

    public C972340bIj(String tag, InterfaceC972360bIl action, Function1 reqParamsGenerator, List supportScenes, List supportTypes) {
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
        this.LJFF = null;
    }
}
