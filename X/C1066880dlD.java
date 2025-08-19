package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dlD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066880dlD extends QPresenter {
    public List<QUIModule> a = new ArrayList();

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        final int i;
        if (!(qModel instanceof SharePanelModel)) {
            return;
        }
        SharePanelModel sharePanelModel = (SharePanelModel) qModel;
        QModel qModel2 = (QModel) ((LinkedHashMap) sharePanelModel.j).get(this);
        if (!(qModel2 instanceof C1066890dlE)) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.j88);
        recyclerView.getLayoutParams().width = -2;
        C1065130diO c1065130diO = new C1065130diO(this.a, getQContext().context(), (C1069070dok) qModel);
        final int size = this.a.size();
        if (size >= 5) {
            size = 5;
        } else if (size == 0) {
            size = 1;
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getQContext().context(), size);
        if (this.a.size() >= 5) {
            i = 6;
        } else {
            i = 16;
        }
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(size, i) { // from class: X.07Gi
            public final int a;
            public final int b = 24;
            public final int c;

            {
                this.a = size;
                this.c = i;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (this.a <= 1) {
                    return;
                }
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                outRect.left = C689430QuI.LIZ(this.c);
                if (childAdapterPosition >= this.a) {
                    outRect.top = C689430QuI.LIZ(this.b);
                }
            }
        });
        Intrinsics.checkNotNull(recyclerView);
        C1067890dmq.LIZ(recyclerView, ((C1066890dlE) qModel2).r, getQContext().context());
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.setAdapter(c1065130diO);
        sharePanelModel.LJIIJJI().LIZ();
    }
}
