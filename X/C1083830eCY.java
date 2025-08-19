package X;

import android.content.Context;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.SocialActionsContentPanel;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.SocialActionsIMEditPanel;
import com.ss.android.ugc.aweme.share.socialpanel.viewmodel.SocialActionsPanelVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eCY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1083830eCY {
    public final Context LIZ;
    public final C1084050eCu LIZIZ;
    public final SocialActionsPanelVM LIZJ;
    public final InterfaceC1083820eCX LIZLLL;
    public final InterfaceC1083840eCZ LJ;

    public C1083830eCY(Context context, C1084050eCu config, SocialActionsPanelVM viewModel, SocialActionsContentPanel contentPanel, SocialActionsIMEditPanel socialActionsIMEditPanel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(contentPanel, "contentPanel");
        this.LIZ = context;
        this.LIZIZ = config;
        this.LIZJ = viewModel;
        this.LIZLLL = contentPanel;
        this.LJ = socialActionsIMEditPanel;
    }
}
