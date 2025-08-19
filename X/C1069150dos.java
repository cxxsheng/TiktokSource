package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharefeed.dialog.sharepanelmodel.ModelWithSocialPresenter;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dos, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069150dos extends SharePanelModel {
    /* JADX WARN: Illegal instructions before constructor call */
    public C1069150dos(ModelWithSocialPresenter presenter, boolean z, int i) {
        int i2;
        if ((i & 1) != 0) {
            i2 = R.layout.__res_0x7f0d33d4;
        } else {
            i2 = 0;
        }
        presenter = (i & 2) != 0 ? new ModelWithSocialPresenter(true) : presenter;
        z = (i & 4) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        super(i2, presenter, z);
    }
}
