package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NQJ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NQJ extends C0NOI {
    public static final C0NQO r = new Object() { // from class: X.0NQO
    };

    @Override // X.C0NOI
    public final void l2(Object obj, String itemId) {
        TextView textView;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        C0NQX c0nqx = C0NQL.b;
        if (!(obj instanceof C0NQL)) {
            if (!(obj instanceof C0NQU)) {
                obj = null;
            }
            C0NQU c0nqu = (C0NQU) obj;
            if (c0nqu == null) {
                obj = null;
            } else {
                c0nqx.getClass();
                C0NQL c0nql = new C0NQL();
                c0nql.a = c0nqu.LIZ();
                obj = c0nql;
            }
        }
        C0NQL c0nql2 = (C0NQL) obj;
        if (c0nql2 != null && c0nql2.a != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.y8n)) != null) {
            textView.setText(c0nql2.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NQJ(QUIManager uiManager, View itemView, ECStoreViewModel storeViewModel) {
        super(itemView, storeViewModel);
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
    }
}
