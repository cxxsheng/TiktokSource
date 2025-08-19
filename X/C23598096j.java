package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.teen.base.quick.container.TeenModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.096j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23598096j {
    public static final /* synthetic */ int LIZ = 0;

    public static QUIManager LIZ(Fragment fragment, TeenModule rootModule) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(rootModule, "rootModule");
        QUIManager qUIManager = new QUIManager();
        Context context = fragment.getContext();
        if (context == null) {
            return null;
        }
        View view = fragment.getView();
        if (view != null) {
            view.setTag(R.id.z6o, fragment);
        }
        rootModule.a = view;
        qUIManager.init(rootModule, context, fragment);
        qUIManager.bind(rootModule.getClass(), null);
        return qUIManager;
    }
}
