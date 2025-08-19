package X;

import android.view.View;
import com.bytedance.android.ec.window.base.search.recyclerview.vo.WindowSearchResultItemType;
import com.bytedance.android.window.shop.search.module.WindowSearchProductCardModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NUW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NUW extends C04FK {
    public static final /* synthetic */ int c = 0;

    @Override // X.C04FK
    public final void h2(C04FM vo) {
        Intrinsics.checkNotNullParameter(vo, "vo");
        QUIManager qUIManager = this.a;
        if (qUIManager != null) {
            qUIManager.bind(WindowSearchProductCardModule.class, ((C0NUM) vo).LIZIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NUW(QUIManager uiManager, View view, WindowSearchResultItemType type) {
        super(uiManager, view, type);
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(type, "type");
    }
}
