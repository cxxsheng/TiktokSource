package Y;

import X.AbstractC1023460cdB;
import X.C1006140cBF;
import X.C1046110dDi;
import X.C1049940dJt;
import X.C1049950dJu;
import X.C1052020dNF;
import X.C1053000dOp;
import X.C1053070dOw;
import X.C1053740dQ1;
import X.C1074380dxJ;
import X.C1215790hdO;
import X.C1215820hdR;
import X.C16EP;
import X.C1B0H;
import X.C2249061Cth;
import X.C562600LvD;
import X.InterfaceC1049890dJo;
import android.R;
import android.app.Activity;
import android.content.Context;
import androidx.core.util.Pair;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.api.CommentApi;
import com.ss.android.ugc.aweme.comment.api.CommentRealApi;
import com.ss.android.ugc.aweme.comment.commentlist.panel.CommentListFragmentPanel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.feed.api.FeedActionApi;
import com.ss.android.ugc.aweme.feed.presenter.DiggRequestParams;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class ACallableS119S0200000_24 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS119S0200000_24 aCallableS119S0200000_24) throws Exception {
        C1053070dOw.LIZIZ("CommentReplyListModel: early fetchList wait..");
        ((Task) aCallableS119S0200000_24.l0).waitForCompletion();
        String cid = null;
        if (((Task) aCallableS119S0200000_24.l0).isFaulted()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentReplyListModel: early fetchList error: cid = ");
            Comment comment = ((C1046110dDi) aCallableS119S0200000_24.l1).E;
            if (comment != null) {
                cid = comment.getCid();
            }
            sb.append(cid);
            C1053070dOw.LIZ(StringBuilderCache.release(sb));
            throw ((Task) aCallableS119S0200000_24.l0).getError();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CommentReplyListModel: early fetchList result: aid = ");
        sb2.append(((C1046110dDi) aCallableS119S0200000_24.l1).b);
        sb2.append(" insertCids = ");
        Comment comment2 = ((C1046110dDi) aCallableS119S0200000_24.l1).E;
        if (comment2 != null) {
            cid = comment2.getCid();
        }
        sb2.append(cid);
        C1053070dOw.LIZIZ(StringBuilderCache.release(sb2));
        C1046110dDi c1046110dDi = (C1046110dDi) aCallableS119S0200000_24.l1;
        CommentItemList commentItemList = (CommentItemList) ((Task) aCallableS119S0200000_24.l0).getResult();
        CommentFetchModel.LJJIIZ(c1046110dDi, commentItemList, 0, false, 6);
        return commentItemList;
    }

    public static final Object call$3(ACallableS119S0200000_24 aCallableS119S0200000_24) {
        C1053740dQ1 c1053740dQ1 = (C1053740dQ1) aCallableS119S0200000_24.l0;
        CommentListFragment commentListFragment = (CommentListFragment) aCallableS119S0200000_24.l1;
        if (c1053740dQ1.LIZIZ) {
            c1053740dQ1.LIZIZ = false;
            CommentListFragmentPanel commentListFragmentPanel = commentListFragment.g;
            if (commentListFragmentPanel != null) {
                commentListFragmentPanel.LIZIZ();
            }
        }
        try {
            CommentListFragmentPanel commentListFragmentPanel2 = ((CommentListFragment) aCallableS119S0200000_24.l1).g;
            if (commentListFragmentPanel2 != null) {
                commentListFragmentPanel2.LIZ();
                return null;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.lis.mon.VisibleToUserMonitor$startMonitor$1$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            C1053000dOp.LJ("onVisibleToUser: e=" + e);
            return null;
        }
    }

    public static final Object call$4(ACallableS119S0200000_24 aCallableS119S0200000_24) {
        AbstractC1023460cdB abstractC1023460cdB;
        Activity activity = (Activity) ((C1215820hdR) aCallableS119S0200000_24.l0).getActContext();
        if (activity != null) {
            abstractC1023460cdB = (AbstractC1023460cdB) activity.findViewById(R.id.content).getTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1345);
        } else {
            abstractC1023460cdB = null;
        }
        C562600LvD.LIZ = abstractC1023460cdB;
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        Context context = ((C1215820hdR) aCallableS119S0200000_24.l0).mContextRef.get();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        return Boolean.valueOf(c2249061Cth.LJI((Activity) context, ((C1B0H) aCallableS119S0200000_24.l1).LIZJ()));
    }

    public static final Object call$5(ACallableS119S0200000_24 aCallableS119S0200000_24) {
        AbstractC1023460cdB abstractC1023460cdB;
        Activity activity = (Activity) ((C1215790hdO) aCallableS119S0200000_24.l0).getActContext();
        if (activity != null) {
            abstractC1023460cdB = (AbstractC1023460cdB) activity.findViewById(R.id.content).getTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1345);
        } else {
            abstractC1023460cdB = null;
        }
        C562600LvD.LIZ = abstractC1023460cdB;
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        Context context = ((C1215790hdO) aCallableS119S0200000_24.l0).mContextRef.get();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        return Boolean.valueOf(c2249061Cth.LJI((Activity) context, ((C1B0H) aCallableS119S0200000_24.l1).LIZJ()));
    }

    public static final Object call$0(ACallableS119S0200000_24 aCallableS119S0200000_24) {
        String str;
        int iIntValue;
        InterfaceC1049890dJo interfaceC1049890dJo;
        Integer channelID;
        Object obj = ((Object[]) aCallableS119S0200000_24.l0)[0];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.param.CommentDeleteParameters");
        C1049950dJu c1049950dJu = (C1049950dJu) obj;
        C1049940dJt c1049940dJt = (C1049940dJt) aCallableS119S0200000_24.l1;
        String str2 = c1049950dJu.LIZ;
        String strLJIIL = "";
        if (str2 == null) {
            str = "";
        } else {
            str = str2;
        }
        c1049940dJt.b = str;
        int i = c1049950dJu.LIZJ;
        boolean z = c1049950dJu.LIZLLL;
        CommentRoot<?> commentRoot = c1049950dJu.LJ;
        boolean z2 = c1049950dJu.LJFF;
        if (z) {
            try {
                return ((CommentRealApi) CommentApi.LIZ.create(CommentRealApi.class)).multiDeleteComment(str2, i, z2).get();
            } catch (ExecutionException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.api.CommentApi", "multiDeleteComment", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                throw CommentApi.LIZIZ.propagateCompatibleException(e);
            }
        }
        IRetrofit iRetrofit = CommentApi.LIZ;
        if (commentRoot != null && (interfaceC1049890dJo = commentRoot.LJ) != null && (channelID = interfaceC1049890dJo.getChannelID()) != null) {
            iIntValue = channelID.intValue();
        } else {
            iIntValue = c1049950dJu.LIZJ;
        }
        try {
            CommentRealApi commentRealApi = (CommentRealApi) CommentApi.LIZ.create(CommentRealApi.class);
            String str3 = c1049950dJu.LIZ;
            String strLJIIJJI = c1049950dJu.LJI;
            if (strLJIIJJI == null) {
                strLJIIJJI = C1052020dNF.LJIIJJI(commentRoot);
            }
            String strLJI = c1049950dJu.LJII;
            if (strLJI == null) {
                strLJI = C1052020dNF.LJI(commentRoot);
            }
            if (commentRoot != null) {
                strLJIIL = C1052020dNF.LJIIL(commentRoot);
            }
            return commentRealApi.deleteComment(str3, iIntValue, strLJIIJJI, strLJI, strLJIIL).get();
        } catch (ExecutionException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com4.api.CommentApi", "deleteComment", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw CommentApi.LIZIZ.propagateCompatibleException(e2);
        }
    }

    public static final Object call$6(ACallableS119S0200000_24 aCallableS119S0200000_24) {
        String strLJIIJJI;
        C1074380dxJ c1074380dxJ = (C1074380dxJ) aCallableS119S0200000_24.l0;
        DiggRequestParams params = (DiggRequestParams) aCallableS119S0200000_24.l1;
        c1074380dxJ.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        if (C1006140cBF.LJIIJJI().length() == 0) {
            strLJIIJJI = C1006140cBF.LIZJ();
        } else {
            strLJIIJJI = C1006140cBF.LJIIJJI();
        }
        int i = params.LIZJ;
        c1074380dxJ.a = i;
        String str = params.LJ;
        if (str == null) {
            String str2 = params.LIZ;
            int iLIZ = C16EP.LIZ(params.LIZLLL);
            int i2 = params.LJFF;
            boolean z = params.LIZIZ;
            int i3 = params.LJI;
            String str3 = params.LJII;
            boolean z2 = params.LJIIIIZZ;
            Pair<String, Integer> pairLJ = FeedActionApi.LJ(str2, i, iLIZ, strLJIIJJI, i2, z ? 1 : 0, i3, str3, null, z2 ? 1 : 0, params.LJIIIZ, params.LIZLLL, params.LJIIJ, params.LJIIJJI, params.LJIIL, params.LJIILIIL, params.LJIILJJIL, params.LJIILL);
            Intrinsics.checkNotNull(pairLJ);
            return pairLJ;
        }
        String str4 = params.LIZ;
        int iLIZ2 = C16EP.LIZ(params.LIZLLL);
        int i4 = params.LJFF;
        boolean z3 = params.LIZIZ;
        int i5 = params.LJI;
        String str5 = params.LJII;
        boolean z4 = params.LJIIIIZZ;
        Pair<String, Integer> pairLJI = FeedActionApi.LJI(str4, str, i, iLIZ2, strLJIIJJI, i4, z3 ? 1 : 0, i5, str5, z4 ? 1 : 0, params.LJIIIZ, params.LIZLLL, params.LJIIJ, params.LJIIJJI, params.LJIIL, params.LJIILIIL, params.LJIILJJIL, params.LJIILL);
        Intrinsics.checkNotNull(pairLJI);
        return pairLJI;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0066 A[PHI: r1
      0x0066: PHI (r1v16 java.lang.Integer) = (r1v15 java.lang.Integer), (r1v20 java.lang.Integer) binds: [B:8:0x003b, B:14:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS119S0200000_24 r25) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS119S0200000_24.call$1(Y.ACallableS119S0200000_24):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS119S0200000_24(Object obj, Task<CommentItemList> task, C1046110dDi c1046110dDi) {
        this.$t = c1046110dDi;
        this.l0 = obj;
        this.l1 = task;
    }
}
