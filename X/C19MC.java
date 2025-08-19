package X;

import android.view.View;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19MC, reason: invalid class name */
/* loaded from: classes40.dex */
public class C19MC {
    public final AsyncQuery a;
    public final QContext b;
    public final View c;
    public final C19MI d;

    public void LIZ() {
    }

    public void LIZIZ() {
    }

    public void LIZJ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void LIZLLL() {
    }

    public void LJ(QModel qModel) {
        throw null;
    }

    public C19MC(AsyncQuery query, QContext qContext, View view, C19MF provider) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.a = query;
        this.b = qContext;
        this.c = view;
        this.d = provider;
    }
}
