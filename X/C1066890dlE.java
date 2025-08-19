package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dlE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066890dlE extends SharePanelModel {
    public final C1067900dmr r;

    public C1066890dlE() {
        this(null, 7);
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

    public C1066890dlE(C1067900dmr c1067900dmr, int i) {
        int i2;
        C1066880dlD subPresenter;
        if ((i & 1) != 0) {
            i2 = R.layout.__res_0x7f0d338b;
        } else {
            i2 = 0;
        }
        if ((i & 2) != 0) {
            subPresenter = new C1066880dlD();
        } else {
            subPresenter = null;
        }
        c1067900dmr = (i & 4) != 0 ? null : c1067900dmr;
        Intrinsics.checkNotNullParameter(subPresenter, "subPresenter");
        super(i2, subPresenter, false, 4);
        this.r = c1067900dmr;
        List<QUIModule> list = this.k;
        subPresenter.getClass();
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        subPresenter.a = list;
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
}
