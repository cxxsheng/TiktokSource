package X;

import com.bytedance.kmp.live.commonui.feed.FlexListDataCenter;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.data.OperationFlexDataUseCase;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ExB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C385460ExB<P, R> {
    public final AbstractC385410Ex6<P, R> LIZ;
    public final List<InterfaceC385710Exa<R>> LIZIZ;
    public P LIZJ;
    public final C385520ExH LIZLLL;
    public final FlexListDataCenter<P, R> LJ;
    public final C385650ExU<P, R> LJFF;
    public final int LJI;

    public C385460ExB(OperationFlexDataUseCase baseModel, List itemTypeConfigs) {
        Intrinsics.checkNotNullParameter(baseModel, "baseModel");
        Intrinsics.checkNotNullParameter(itemTypeConfigs, "itemTypeConfigs");
        this.LIZ = baseModel;
        this.LIZIZ = itemTypeConfigs;
        this.LIZLLL = new C385520ExH();
        this.LJ = new FlexListDataCenter<>();
        this.LJFF = new C385650ExU<>();
        this.LJI = 5;
    }
}
