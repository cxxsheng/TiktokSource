package X;

import android.view.View;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NTb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC598600NTb extends AbstractC598620NTd<StoreV2ProductItemVO> {
    public final QUIManager a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC598600NTb(View itemView, QUIManager uiManager) {
        super(itemView);
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = uiManager;
    }
}
