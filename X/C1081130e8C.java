package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.sharefeed.dialog.core.ScrollPresenter;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e8C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081130e8C extends SharePanelModel {
    public final C1067900dmr r;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1081130e8C() {
        Object[] objArr = 0 == true ? 1 : 0;
        this(0, null, 0 == true ? 1 : 0, objArr, 15);
    }

    @Override // X.C1069070dok
    public final boolean LIZLLL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel
    public final SharePanelModel LJII(int i, SharePanelModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel
    public final SharePanelModel LJI(int i, ShareChannelModel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (this.h.get(-1) == null) {
            this.h.put(-1, new ArrayList<>());
        }
        this.h.get(-1).add(channel);
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1081130e8C(int i, ScrollPresenter subPresenter, C1067900dmr c1067900dmr, boolean z) {
        super(i, subPresenter, z);
        Intrinsics.checkNotNullParameter(subPresenter, "subPresenter");
        this.r = c1067900dmr;
        List<QUIModule> list = this.k;
        subPresenter.getClass();
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        subPresenter.b = list;
    }

    public /* synthetic */ C1081130e8C(int i, ScrollPresenter scrollPresenter, C1067900dmr c1067900dmr, boolean z, int i2) {
        this((i2 & 1) != 0 ? R.layout.__res_0x7f0d15cc : i, (i2 & 2) != 0 ? new ScrollPresenter(null) : scrollPresenter, (i2 & 4) != 0 ? null : c1067900dmr, (i2 & 8) != 0 ? false : z);
    }
}
