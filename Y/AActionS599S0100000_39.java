package Y;

import X.C05MV;
import X.C19613611hj;
import X.C19636611lR;
import X.InterfaceC19635711lI;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.android.gamecp.business.comment.CommentReplyListView;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.business.comment.edit.CommentEditViewModel;
import com.bytedance.android.gamecp.business.download.DownloadView;
import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailNetRequestImpl;
import com.bytedance.android.gamecp.business.instantplay.InstantPlayContext;
import com.bytedance.android.gamecp.business.instantplay.utils.GameInstantLynxPageHelper;
import com.bytedance.android.gamecp.business.props.PropAccountListDialog;
import com.bytedance.android.gamecp.common.ui.LoadingStatusView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveImService;
import com.bytedance.android.gamecp.live_impl.timer.GameCardShowTimer;
import com.ss.android.ugc.aweme.R;
import io.reactivex.functions.Action;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class AActionS599S0100000_39 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
        }
    }

    public static final void run$0(AActionS599S0100000_39 aActionS599S0100000_39) {
        ((GamePromoteCommentViewModel) aActionS599S0100000_39.l0).M = false;
    }

    public static final void run$1(AActionS599S0100000_39 aActionS599S0100000_39) {
        ((GamePromoteCommentViewModel) aActionS599S0100000_39.l0).M = false;
    }

    public static final void run$2(AActionS599S0100000_39 aActionS599S0100000_39) {
        ((GamePromoteCommentViewModel) aActionS599S0100000_39.l0).M = false;
    }

    public static final void run$3(AActionS599S0100000_39 aActionS599S0100000_39) {
        ((CommentEditViewModel) aActionS599S0100000_39.l0).l = false;
    }

    public static final void run$4(AActionS599S0100000_39 aActionS599S0100000_39) {
        ((CommentReplyListView) aActionS599S0100000_39.l0).q = false;
    }

    public static final void run$9(AActionS599S0100000_39 aActionS599S0100000_39) {
        ((GameCardShowTimer) aActionS599S0100000_39.l0).LIZIZ = false;
    }

    public static final void run$6(AActionS599S0100000_39 aActionS599S0100000_39) {
        InterfaceC19635711lI<R> interfaceC19635711lI;
        GameDetailNetRequestImpl gameDetailNetRequestImpl = (GameDetailNetRequestImpl) aActionS599S0100000_39.l0;
        if (!Intrinsics.areEqual(gameDetailNetRequestImpl.LIZIZ, C19636611lR.LIZ) && (interfaceC19635711lI = gameDetailNetRequestImpl.LIZLLL) != 0) {
            interfaceC19635711lI.LIZ(gameDetailNetRequestImpl.LIZ);
        }
    }

    public static final void run$8(AActionS599S0100000_39 aActionS599S0100000_39) {
        View viewFindViewById = ((PropAccountListDialog) aActionS599S0100000_39.l0).findViewById(R.id.dmt);
        if (viewFindViewById != null) {
            UtilityKotlinExtentionsKt.LJIIJ(viewFindViewById);
        }
        LoadingStatusView loadingStatusView = ((PropAccountListDialog) aActionS599S0100000_39.l0).mLoadingView;
        if (loadingStatusView != null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(loadingStatusView);
        }
    }

    public static final void run$5(AActionS599S0100000_39 aActionS599S0100000_39) {
        int i;
        ((DownloadView) aActionS599S0100000_39.l0).setRequesting(false);
        long jUptimeMillis = SystemClock.uptimeMillis();
        DownloadView downloadView = (DownloadView) aActionS599S0100000_39.l0;
        long j = jUptimeMillis - downloadView.V;
        if (downloadView.getRequestDownloadInfoSuccess()) {
            i = 1041;
        } else {
            i = 1042;
        }
        downloadView.e2(i, Long.valueOf(j));
    }

    public static final void run$7(AActionS599S0100000_39 aActionS599S0100000_39) {
        C05MV c05mv;
        C19613611hj.LIZIZ("TeamPlayContext", "onCleared");
        ((InstantPlayContext) aActionS599S0100000_39.l0).c.dispose();
        InstantPlayContext instantPlayContext = (InstantPlayContext) aActionS599S0100000_39.l0;
        instantPlayContext.getClass();
        ILiveImService imService = HostProxy.getHostService().getLiveService().getImService();
        if (imService != null) {
            imService.removeMessageListener(instantPlayContext.b, instantPlayContext);
        }
        WeakReference<C05MV> weakReference = C05MV.g;
        if (weakReference != null && (c05mv = weakReference.get()) != null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(c05mv);
        }
        WeakReference<C05MV> weakReference2 = C05MV.g;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        GameInstantLynxPageHelper.LIZ().clear();
        ((InstantPlayContext) aActionS599S0100000_39.l0).Zk1();
    }

    public AActionS599S0100000_39(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
