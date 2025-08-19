package X;

import android.view.View;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082060e9h extends AbstractC1081900e9R {
    public static final /* synthetic */ int d = 0;

    @Override // X.AbstractC1081900e9R
    public final Pair<View, List<View>> i2() {
        return null;
    }

    @Override // X.AbstractC1081900e9R
    public final void h2(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        this.c = contact;
        super.h2(contact);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1082060e9h(View itemView, SharePanelViewModel viewModel) {
        super(itemView, viewModel, false);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }
}
