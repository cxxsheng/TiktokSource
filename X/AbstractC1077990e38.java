package X;

import android.content.Context;
import android.view.View;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.btm.DiggPresenter;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e38, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1077990e38<Model> {
    public Query a;
    public View b;
    public Model c;
    public boolean d;
    public boolean e;

    public boolean LJJIIJ() {
        return this instanceof DiggPresenter;
    }

    public void LJJIIJZLJL() {
    }

    public void LJJIIZ() {
    }

    public void LJJIJ() {
    }

    public final Model LJJI() {
        Model model = this.c;
        if (model != null) {
            return model;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return (Model) Unit.INSTANCE;
    }

    public final View LJJIFFI() {
        View view = this.b;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("view");
        return null;
    }

    public final Context getContext() {
        Context context = LJJIFFI().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final void unbind() {
        if (!this.e) {
            return;
        }
        this.e = false;
        if (LJJIIJ()) {
            EventBusWrapper.unregister(this);
        }
        LJJIJ();
    }

    public final <T extends View> T LJJII(int i) {
        Query query = this.a;
        if (query == null) {
            Intrinsics.throwUninitializedPropertyAccessException("query");
            query = null;
        }
        return (T) query.find(i).view();
    }

    public final <T extends View> T LJJIII(int i) {
        Query query = this.a;
        if (query == null) {
            Intrinsics.throwUninitializedPropertyAccessException("query");
            query = null;
        }
        return (T) query.find(i).viewNullable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJ(View view, Object obj) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type Model of com.bytedance.ies.ugc.aweme.category.component.common.BasicPresenter");
        this.c = obj;
        if (!this.d) {
            this.d = true;
            this.b = view;
            this.a = new Query(view);
            LJJIIZ();
        }
        if (LJJIIJ()) {
            EventBusWrapper.register(this);
        }
        LJJIIJZLJL();
        this.e = true;
    }
}
