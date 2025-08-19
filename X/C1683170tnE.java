package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTBasePlayerPresenter;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS82S0201000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0tnE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1683170tnE<VH extends RecyclerView.ViewHolder, P extends LVTBasePlayerPresenter<VH>> {
    public final P LIZ;
    public final QUIManager LIZIZ;
    public VH LIZJ;

    public final void LIZJ() throws JSONException {
        this.LIZIZ.unbind(DVideoContainerModule.class);
    }

    public final VH LIZIZ() {
        VH vh = this.LIZJ;
        if (vh != null) {
            return vh;
        }
        Intrinsics.throwUninitializedPropertyAccessException("holder");
        return null;
    }

    public final void LIZ(QModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZIZ.bind(DVideoContainerModule.class, model);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1683170tnE(Context context, int i, View view, LVTBasePlayerPresenter presenter, ViewGroup.LayoutParams layoutParams, List list, List list2, DPlayerScene sceneTag, int i2) {
        i = (i2 & 2) != 0 ? -1 : i;
        view = (i2 & 4) != 0 ? null : view;
        layoutParams = (i2 & 16) != 0 ? null : layoutParams;
        list = (i2 & 32) != 0 ? null : list;
        list2 = (i2 & 64) != 0 ? null : list2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        this.LIZ = presenter;
        this.LIZIZ = new QUIManager();
        presenter.c = this;
        DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(sceneTag);
        builderDSL.LJFF(new ALambdaS82S0201000_33(i, layoutParams, view, 13));
        builderDSL.LJIIIIZZ(AFLambdaS391S0000000_33.get$arr$(168));
        builderDSL.LIZ(new ALambdaS917S0100000_33(this, (C1683170tnE<RecyclerView.ViewHolder, LVTBasePlayerPresenter<Object>>) 369));
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                builderDSL.LIZ(new ALambdaS917S0100000_33((QIPresenter) it.next(), 370));
            }
        }
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                builderDSL.LIZIZ(new ALambdaS917S0100000_33((QUIModule) it2.next(), 371));
            }
        }
        DClientConfig dClientConfigLIZJ = builderDSL.LIZJ();
        this.LIZIZ.init(new DVideoContainerModule(dClientConfigLIZJ, dClientConfigLIZJ.LJ, dClientConfigLIZJ.LJFF), context);
    }
}
