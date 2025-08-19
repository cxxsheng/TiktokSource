package X;

import Y.ASListenerS8S0200000_24;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.cmtmanager.businessviewmodel.CmtManagerFetchDataHelper;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.refactor.CommentListPanelUiModule;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListActionListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListBuryListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListDiggListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListLongPressAndShareListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnImageAndAvatarClickListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnLongPressToTriggerSearchListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnReplyButtonClickListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnReplyCollapseListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnRetryListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentManagerOnDeleteListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dFV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047220dFV extends CommentListPanelUiModule<C1039230d2c> implements InterfaceC1512505pI {
    public CmtManagerFetchDataHelper k;
    public final CmtModel l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2850m;

    @Override // com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.refactor.CommentListPanelUiModule, X.InterfaceC1039160d2V
    public final RecyclerView getRecyclerView() {
        return this.i;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        CmtManagerFetchDataHelper cmtManagerFetchDataHelper = this.k;
        if (cmtManagerFetchDataHelper != null) {
            cmtManagerFetchDataHelper.loadMore();
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJIL() {
        CommentRoot<?> value = LJJIIJ().a.getValue();
        if (value != null) {
            InterfaceC1044830dBe interfaceC1044830dBeLJJIJ = LJJIJ();
            if (interfaceC1044830dBeLJJIJ != null) {
                interfaceC1044830dBeLJJIJ.K10(value, LJJIIJ().b.getValue(), this, null, this.f, LJJIIJ().H);
            }
            InterfaceC1043310d9C interfaceC1043310d9CLJJIIZI = LJJIIZI();
            if (interfaceC1043310d9CLJJIIZI != null) {
                interfaceC1043310d9CLJJIIZI.A1(value);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        String aid;
        MutableLiveData<Integer> mutableLiveData;
        FpsRecyclerView fpsRecyclerView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        if (rootView instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) rootView;
            this.i = recyclerView;
            if (recyclerView instanceof FpsRecyclerView) {
                fpsRecyclerView = (FpsRecyclerView) recyclerView;
            } else {
                fpsRecyclerView = null;
            }
            if (fpsRecyclerView != null) {
                fpsRecyclerView.setLabel("comment_list");
            }
            FpsMonitorFactory.Companion.create("comment_list").startRecyclerView(this.i);
            WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(this.e);
            recyclerView.setLayoutManager(wrapLinearLayoutManager);
            recyclerView.addOnScrollListener(new ASListenerS8S0200000_24(this, wrapLinearLayoutManager, 10));
        }
        this.k = new CmtManagerFetchDataHelper(this.e, this.f, this.l);
        ArrayList arrayList = new ArrayList();
        CommentListActionListener commentListActionListener = new CommentListActionListener(this.e, this.f);
        arrayList.add(commentListActionListener);
        commentListActionListener.g = this.j;
        arrayList.add(new C1037990d0c(this.e, this.f));
        C1046790dEo c1046790dEo = new C1046790dEo(this.e, this.f);
        arrayList.add(c1046790dEo);
        arrayList.add(new C1047450dFs(this.j));
        arrayList.add(new C1047350dFi(this.e, this.f));
        arrayList.add(new CommentListOnReplyButtonClickListener(this.e, this.f));
        arrayList.add(new CommentListOnReplyCollapseListener(this.e, this.f));
        arrayList.add(new CommentListOnRetryListener(this.e, this.f, this.j));
        arrayList.add(new CommentListOnLongPressToTriggerSearchListener(this.e, this.f));
        arrayList.add(new C1043630d9i(this.e, this.f));
        arrayList.add(new CommentListBuryListener(this.e, this.f));
        CommentListDiggListener commentListDiggListener = new CommentListDiggListener(this.e, this.f);
        arrayList.add(commentListDiggListener);
        arrayList.add(new CommentManagerOnDeleteListener(this.e, this.f));
        arrayList.add(new CommentListLongPressAndShareListener(this.e, this.f, this.j));
        arrayList.add(new CommentListOnImageAndAvatarClickListener(this.e, this.f, commentListDiggListener, c1046790dEo, this.j));
        LJJIIJ().H = new C644350P9a(arrayList);
        LJJIIJ().b.setValue(this.l.h);
        A1(C1050820dLJ.LIZ(this.l.c));
        C1046170dDo c1046170dDo = this.l.a;
        if (c1046170dDo != null && (mutableLiveData = c1046170dDo.LIZJ) != null) {
            mutableLiveData.postValue(8);
        }
        MutableLiveData<String> mutableLiveData2 = LJJIIJ().c;
        Aweme aweme = this.l.c;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        mutableLiveData2.postValue(aid);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1047220dFV(FragmentActivity ac, InterfaceC1046730dEi cmtListListener, C1039230d2c vm) {
        super(ac, null, vm);
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(cmtListListener, "cmtListListener");
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.l = C0BMF.LIZ(this.e);
        this.j = cmtListListener;
    }
}
