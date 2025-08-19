package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.sharefeed.dialog.sharepanelmodel.LandscapeTitlePresenter;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e8L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081220e8L extends SharePanelModel {
    public final boolean r;
    public final String s;

    public C1081220e8L() {
        this(false, 3);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel
    public final SharePanelModel LJI(int i, ShareChannelModel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return this;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel
    public final SharePanelModel LJII(int i, SharePanelModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1081220e8L(boolean z, int i) {
        String str;
        z = (i & 1) != 0 ? false : z;
        if ((i & 2) != 0) {
            str = "";
        } else {
            str = null;
        }
        this(z, str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1081220e8L(boolean z, String title) {
        int i;
        Intrinsics.checkNotNullParameter(title, "title");
        if (IMProxy.get().getExperimentService().LJJLIIIJJI()) {
            i = R.layout.__res_0x7f0d339c;
        } else {
            i = R.layout.__res_0x7f0d339b;
        }
        super(i, new LandscapeTitlePresenter(), false, 4);
        this.r = z;
        this.s = title;
    }
}
