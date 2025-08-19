package X;

import android.view.View;
import com.bytedance.android.ec.store.search.recyclerview.vo.SearchResultItemType;
import com.bytedance.android.shopping.store.search.module.ShopSearchProductCardModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NU9, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NU9 extends AbstractC10716040x {
    public static final /* synthetic */ int c = 0;

    @Override // X.AbstractC10716040x
    public final void h2(AbstractC10715040w vo) {
        Intrinsics.checkNotNullParameter(vo, "vo");
        QUIManager qUIManager = this.a;
        if (qUIManager != null) {
            qUIManager.bind(ShopSearchProductCardModule.class, ((C0NUH) vo).LIZIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NU9(QUIManager uiManager, View view, SearchResultItemType type) {
        super(uiManager, view, type);
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(type, "type");
    }
}
