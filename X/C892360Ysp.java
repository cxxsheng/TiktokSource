package X;

import com.bytedance.ies.bullet.core.device.UIUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.dynamic.core.ui.GenericViewHierarchy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ysp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C892360Ysp implements InterfaceC893320YuN {
    public final DynamicDocument a;

    public C892360Ysp(DynamicDocument document) {
        Intrinsics.checkNotNullParameter(document, "document");
        this.a = document;
    }

    @Override // X.InterfaceC893320YuN
    public InterfaceC889010YnQ LIZ(DynamicCardContext cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        return new GenericViewHierarchy(cardContext);
    }

    @Override // X.InterfaceC893320YuN
    public int LIZIZ(DynamicCardContext cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        return UnitUtils.px2dp(UIUtils.INSTANCE.getScreenWidth(cardContext.a));
    }

    @Override // X.InterfaceC893320YuN
    public Pair<Integer, Integer> LIZJ(DynamicCardContext cardContext, C893960YvP cardData) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        return new Pair<>(-1, -2);
    }
}
