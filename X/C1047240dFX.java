package X;

import Y.AObjectS162S0100000_24;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.cmtmanager.businessviewmodel.CmtManagerFetchDataHelper;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.comment.ui.commentlist.AbstractCommentPanel;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "尽量不要添加逻辑，后续逻辑迁移到CmtManagerPanelComponent，有修改请同步")
/* renamed from: X.0dFX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047240dFX extends AbstractCommentPanel implements InterfaceC1512505pI, InterfaceC772810UDc {
    public final FragmentActivity f;
    public final Fragment g;
    public RecyclerView h;
    public CmtManagerFetchDataHelper i;
    public final CmtModel j;
    public InterfaceC1046730dEi k;
    public boolean l;

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        CmtManagerFetchDataHelper cmtManagerFetchDataHelper = this.i;
        if (cmtManagerFetchDataHelper != null) {
            cmtManagerFetchDataHelper.loadMore();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1047240dFX(FragmentActivity activity, Fragment fragment) {
        super(activity, fragment);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f = activity;
        this.g = fragment;
        this.b.b.observe(fragment == 0 ? activity : fragment, new AObjectS162S0100000_24(this, 44));
        this.j = C0BMF.LIZ(activity);
    }
}
