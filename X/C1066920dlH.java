package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dlH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066920dlH extends SharePanelModel {
    @Override // X.C1069070dok
    public final boolean LIZLLL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel
    public final SharePanelModel LJII(int i, SharePanelModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this;
    }

    public C1066920dlH() {
        C1066910dlG c1066910dlG = new C1066910dlG();
        super(R.layout.__res_0x7f0d338b, c1066910dlG, false, 4);
        List<QUIModule> list = this.k;
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        c1066910dlG.a = list;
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
