package X;

import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16qt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20944416qt {
    public final InterfaceC20901816k1 LIZ;
    public final C20946616rF<ILinkerMessage> LIZIZ;
    public final C20946616rF<C20945516r4> LIZJ;
    public final C20946616rF<C20945516r4> LIZLLL;
    public final C20946616rF<C20945116r0> LJ;
    public final C20946616rF<C20945116r0> LJFF;

    public C20944416qt(InterfaceC20946416rD strategyContext, InterfaceC20901816k1 linkInstanceService) {
        List listListOf;
        Intrinsics.checkNotNullParameter(strategyContext, "strategyContext");
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        this.LIZ = linkInstanceService;
        if (C20954616sX.LIZ) {
            listListOf = CollectionsKt__CollectionsKt.listOf(new C20943416qj(strategyContext, linkInstanceService), new C20942016qV(strategyContext, linkInstanceService));
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf(new C20943416qj(strategyContext, linkInstanceService), new C20942716qc(strategyContext, linkInstanceService), new C20942016qV(strategyContext, linkInstanceService), new C20942116qW(strategyContext, linkInstanceService), new C20943116qg(strategyContext, linkInstanceService));
        }
        this.LIZIZ = new C20946616rF<>(listListOf);
        this.LIZJ = new C20946616rF<>(CollectionsKt__CollectionsKt.listOf(new C20943316qi(strategyContext, linkInstanceService), new C20942216qX(strategyContext, linkInstanceService), new C20943916qo(strategyContext, linkInstanceService), new C20942516qa(strategyContext, linkInstanceService)));
        this.LIZLLL = new C20946616rF<>(CollectionsKt__CollectionsKt.listOf(new C20943316qi(strategyContext, linkInstanceService), new C20942216qX(strategyContext, linkInstanceService), new C20942316qY(strategyContext, linkInstanceService)));
        this.LJ = new C20946616rF<>(CollectionsKt__CollectionsKt.listOf(new C20943616ql(strategyContext, linkInstanceService), new C20943516qk(strategyContext, linkInstanceService), new C20942816qd(strategyContext, linkInstanceService)));
        this.LJFF = new C20946616rF<>(CollectionsKt__CollectionsKt.listOf(new C20943616ql(strategyContext, linkInstanceService), new C20943516qk(strategyContext, linkInstanceService), new C20943816qn(strategyContext, linkInstanceService)));
    }
}
