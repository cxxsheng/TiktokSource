package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BAw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204831BAw {
    public final /* synthetic */ C2204841BAx LIZ;
    public final /* synthetic */ C1BB6<InterfaceC2204591B9y> LIZIZ;
    public final /* synthetic */ C21294018Et LIZJ;
    public final C2Scene LIZLLL;
    public final HashMap<String, C1BA0> LJ;
    public C1BA0 LJFF;
    public boolean LJI;
    public boolean LJII;
    public Function1<? super Aweme, ? extends UrlModel> LJIIIIZZ;
    public final HashMap<String, Integer[]> LJIIIZ;

    public C2204831BAw(C2Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = new C2204841BAx();
        this.LIZIZ = new C1BB6<>();
        this.LIZJ = new C21294018Et();
        this.LIZLLL = scene;
        this.LJ = new HashMap<>();
        this.LJFF = C1BA2.LIZ(C1BA2.LIZIZ());
        this.LJI = true;
        this.LJIIIZ = new HashMap<>();
    }

    public final void LIZIZ(String cardType, C1BA0 rule) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(rule, "rule");
        this.LJ.put(cardType, rule);
    }

    public final void LIZ(String[] cardTypes, Function1<? super Aweme, ? extends C2226908hE> transformer) {
        Intrinsics.checkNotNullParameter(cardTypes, "cardTypes");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        C21294018Et c21294018Et = this.LIZJ;
        c21294018Et.getClass();
        if (cardTypes.length == 0) {
            c21294018Et.LIZ = transformer;
            return;
        }
        for (String str : cardTypes) {
            c21294018Et.LIZIZ.put(str, transformer);
        }
    }
}
