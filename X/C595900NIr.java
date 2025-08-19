package X;

import com.bytedance.android.ec.window.base.utils.quick.WindowGenericUniqueModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NIr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595900NIr {
    public static final void LIZIZ(QUIManager qUIManager) {
        Intrinsics.checkNotNullParameter(qUIManager, "<this>");
        qUIManager.unbind(WindowGenericUniqueModule.class);
    }

    public static final void LIZ(QModel qModel, QUIManager qUIManager) {
        Intrinsics.checkNotNullParameter(qUIManager, "<this>");
        qUIManager.bind(WindowGenericUniqueModule.class, qModel);
    }
}
