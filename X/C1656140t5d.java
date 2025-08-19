package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t5d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656140t5d implements QModel {
    public final Fragment a;
    public final C763260Tq5 b;
    public final QUIManager c;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C1656140t5d(Fragment fragment, C763260Tq5 config, QUIManager uiManager) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        this.a = fragment;
        this.b = config;
        this.c = uiManager;
    }
}
