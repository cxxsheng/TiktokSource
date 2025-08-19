package X;

import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ui.select.utils.ChallengeSelectAppLogger;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallengeList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kg8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332810kg8 implements InterfaceC1332700kfx {
    public final /* synthetic */ C1332800kg7 a;

    @Override // X.InterfaceC1332700kfx
    public final DmtEditText VB() {
        return this.a.LJI;
    }

    @Override // X.InterfaceC1332700kfx
    public final void Uq() {
        DmtToast.makeNeutralToast(this.a.LIZJ, R.string.__res_0x7f1110c9, 0).show();
    }

    @Override // X.InterfaceC1332700kfx
    public final void uY() {
        DmtToast.makeNeutralToast(this.a.LIZJ, R.string.__res_0x7f1110cc, 0).show();
    }

    @Override // X.InterfaceC1332700kfx
    public final void Ck0() {
        C1332900kgH c1332900kgH = this.a.LJIIJ;
        c1332900kgH.b = null;
        c1332900kgH.c = null;
        c1332900kgH.notifyDataSetChanged();
        DJ(false);
    }

    public C1332810kg8(C1332800kg7 c1332800kg7) {
        this.a = c1332800kg7;
    }

    @Override // X.InterfaceC1332700kfx
    public final void nb0(SearchSugChallengeList searchList) {
        Intrinsics.checkNotNullParameter(searchList, "searchList");
        C1332900kgH c1332900kgH = this.a.LJIIJ;
        c1332900kgH.b = searchList;
        c1332900kgH.c = searchList.getItems();
        c1332900kgH.notifyDataSetChanged();
        DJ(false);
        ChallengeSelectAppLogger.LJI(searchList);
    }

    @Override // X.InterfaceC1332700kfx
    public final void DJ(boolean z) {
        if (z) {
            UIUtils.setViewVisibility(this.a.LIZLLL, 0);
            this.a.LJ.LIZIZ();
        } else {
            this.a.LJ.LIZJ();
            UIUtils.setViewVisibility(this.a.LIZLLL, 8);
        }
    }

    @Override // X.InterfaceC1332700kfx
    public final void gg0(boolean z) {
        if (z) {
            UIUtils.setViewVisibility(this.a.LIZLLL, 0);
            this.a.LJ.LIZIZ();
        } else {
            this.a.LJ.LIZJ();
            UIUtils.setViewVisibility(this.a.LIZLLL, 8);
        }
    }
}
