package X;

import com.ss.android.ugc.aweme.recuser.core.item.bean.RecUserUser;
import com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.104S, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C104S {
    public final C192285104i LIZ;
    public final Class<? extends AbsRecUserItemView<RecUserUser>> LIZIZ;
    public final C104R LIZJ;
    public final List<AbsRecUserItemView<?>> LIZLLL;
    public boolean LJ;

    public C104S(C192285104i recUserContext, Class<? extends AbsRecUserItemView<RecUserUser>> itemViewClass) {
        Intrinsics.checkNotNullParameter(recUserContext, "recUserContext");
        Intrinsics.checkNotNullParameter(itemViewClass, "itemViewClass");
        this.LIZ = recUserContext;
        this.LIZIZ = itemViewClass;
        this.LIZJ = RelationService.INSTANCE.getRelationListPerformanceImproveManager();
        this.LIZLLL = new ArrayList();
    }
}
