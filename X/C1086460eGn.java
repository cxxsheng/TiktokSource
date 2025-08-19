package X;

import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharePlatformApi.SupportLine;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0eGn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1086460eGn implements InterfaceC1086620eH3 {
    public static final C1086460eGn LIZ = new C1086460eGn();
    public static final List<String> LIZIZ;
    public static final boolean LIZJ;
    public static final List<Object> LIZLLL;

    @Override // X.InterfaceC1086620eH3
    public final boolean LIZ() {
        return LIZJ;
    }

    @Override // X.InterfaceC1086620eH3
    public final List<Object> LIZIZ() {
        return LIZLLL;
    }

    @Override // X.InterfaceC1086620eH3
    public final List<String> getChannelList() {
        return LIZIZ;
    }

    static {
        SceneType sceneType = SceneType.all;
        LIZIZ = new ArrayList();
        LIZJ = true;
        LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(SupportLine.action);
    }

    @Override // X.InterfaceC1086620eH3
    public final boolean LIZJ(SharePackage sharePackage, InterfaceC1085420eF7 model) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(model, "model");
        if (!(model instanceof C1085290eEu)) {
            return false;
        }
        C1085290eEu c1085290eEu = (C1085290eEu) model;
        List<String> actionAbility = c1085290eEu.LIZIZ.getActionAbility();
        if (actionAbility == null || actionAbility.isEmpty()) {
            return false;
        }
        List<String> list = LIZIZ;
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
        List listAsMutableList = TypeIntrinsics.asMutableList(list);
        List<String> actionAbility2 = c1085290eEu.LIZIZ.getActionAbility();
        Intrinsics.checkNotNull(actionAbility2);
        listAsMutableList.addAll(actionAbility2);
        return true;
    }
}
