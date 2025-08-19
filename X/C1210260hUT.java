package X;

import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.share.CommonSharePanel;
import com.ss.android.ugc.aweme.sharer.panelmodel.PanelBuilder$buildPanel$1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hUT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1210260hUT extends CommonSharePanel {
    public final QUIManager LJII;
    public PanelBuilder$buildPanel$1 LJIIIIZZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1210260hUT(CommonSharePanel.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LJII = new QUIManager();
    }
}
