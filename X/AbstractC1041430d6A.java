package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AwemeLoginGuideService;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.experiment.CommentDualAlignmentLoginActionExp;
import com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.commercialize.model.LinkData;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "耦合度治理，已废弃，见InteractiveViewModel")
/* renamed from: X.0d6A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1041430d6A {
    public final FragmentActivity LIZ;
    public final Fragment LIZIZ;
    public final InterfaceC1041450d6C LIZJ;

    public void LJIIIIZZ(C1041380d65 event, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public void LJIIIZ(C1041380d65 event, RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public void LJIIJ(C1041470d6E event, int i) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void LJIIJJI(C1041380d65 event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void LJIIL(C1041380d65 event, RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public abstract List<Integer> LJIILIIL();

    public final C1043750d9u LJ() {
        return this.LIZJ.LJIIL();
    }

    public final CommentRoot<?> LJFF() {
        return this.LIZJ.LJIIJJI();
    }

    public final VideoCommentPageParam LJI() {
        return this.LIZJ.LJIILJJIL();
    }

    public final boolean LJII(int i) {
        return LJIILIIL().contains(Integer.valueOf(i));
    }

    public final Integer LIZJ(AbstractC1041390d66 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<Integer> list = event.LJ;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (LJIILIIL().contains(Integer.valueOf(((Number) next).intValue()))) {
                obj = next;
                break;
            }
        }
        return (Integer) obj;
    }

    public final CommentItemViewState LIZLLL(Comment comment) {
        ICommentItem iCommentItemYk1;
        String cid;
        C1043750d9u c1043750d9uLJ = LJ();
        if (c1043750d9uLJ != null) {
            if (comment != null) {
                cid = comment.getCid();
            } else {
                cid = null;
            }
            iCommentItemYk1 = c1043750d9uLJ.Yk1(this.LIZJ.LJIILIIL(), cid);
        } else {
            iCommentItemYk1 = null;
        }
        if (!(iCommentItemYk1 instanceof CommentItemViewState)) {
            return null;
        }
        return (CommentItemViewState) iCommentItemYk1;
    }

    public C1041440d6B LIZ(C1040310d4M diggParam) {
        String string;
        String commentTag;
        boolean z;
        Long l;
        Intrinsics.checkNotNullParameter(diggParam, "diggParam");
        String previousPage = null;
        if (C1044620dBJ.LJJIIZI(diggParam.LIZ)) {
            LinkData linkDataLIZ = C408470FtC.LIZ(C1052020dNF.LIZIZ(LJFF()));
            if (linkDataLIZ == null || (l = linkDataLIZ.componentId) == null || (string = l.toString()) == null) {
                string = "0";
            }
        } else {
            string = null;
        }
        C1041440d6B c1041440d6B = new C1041440d6B();
        c1041440d6B.LIZLLL = diggParam.LIZ.getAwemeId();
        c1041440d6B.LJ = LJFF();
        c1041440d6B.LIZIZ = diggParam.LIZ.getCid();
        Comment comment = diggParam.LIZ;
        Intrinsics.checkNotNullParameter(comment, "comment");
        c1041440d6B.LIZJ = comment;
        c1041440d6B.LJFF = String.valueOf(diggParam.LIZLLL);
        VideoCommentPageParam videoCommentPageParamLJI = LJI();
        if (videoCommentPageParamLJI == null || (commentTag = videoCommentPageParamLJI.getCommentTag()) == null) {
            commentTag = "";
        }
        c1041440d6B.LIZ = commentTag;
        c1041440d6B.LJII = C1047100dFJ.LJII(LJFF()) ? 1 : 0;
        c1041440d6B.LJIIIIZZ = C1044620dBJ.LJIIJJI(diggParam.LIZ);
        VideoCommentPageParam videoCommentPageParamLJI2 = LJI();
        if (videoCommentPageParamLJI2 != null) {
            previousPage = videoCommentPageParamLJI2.getPreviousPage();
        }
        c1041440d6B.LJIIIZ = previousPage;
        c1041440d6B.LJIILIIL = C1044620dBJ.LJJIIZI(diggParam.LIZ);
        c1041440d6B.LJIILJJIL = string;
        if (CommentFeatureSettingsForCommentMerge.LIZ()) {
            Comment comment2 = diggParam.LIZ;
            InterfaceC1035860cxB interfaceC1035860cxBLIZIZ = CommentListMergeManager.LIZIZ(comment2);
            if (interfaceC1035860cxBLIZIZ != null) {
                c1041440d6B.LJIIL = ProfileManager.VERSION;
                c1041440d6B.LJIJ = ProfileManager.VERSION;
                Integer numQ2 = interfaceC1035860cxBLIZIZ.q2();
                if (numQ2 != null) {
                    c1041440d6B.LJI = numQ2.intValue();
                }
            }
            if (interfaceC1035860cxBLIZIZ != null && interfaceC1035860cxBLIZIZ.LIZJ(comment2)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                interfaceC1035860cxBLIZIZ.LJ();
                c1041440d6B.LJIILLIIL = "1201";
                c1041440d6B.LJIIJJI = "0";
            } else if (interfaceC1035860cxBLIZIZ != null && interfaceC1035860cxBLIZIZ.LIZ(comment2)) {
                interfaceC1035860cxBLIZIZ.LJ();
                c1041440d6B.LJIIJJI = "1201";
                Long groupId = comment2.getGroupId();
                if (groupId != null) {
                    c1041440d6B.LJIIZILJ = String.valueOf(groupId.longValue());
                    return c1041440d6B;
                }
            }
        }
        return c1041440d6B;
    }

    public boolean LIZIZ(final C1041470d6E event) {
        String groupId;
        String enterFrom;
        String enterFrom2;
        VideoCommentPageParam videoCommentPageParamLJI;
        String enterFrom3;
        Intrinsics.checkNotNullParameter(event, "event");
        C0VSS c0vss = new C0VSS();
        VideoCommentPageParam videoCommentPageParamLJI2 = LJI();
        String groupId2 = null;
        if (videoCommentPageParamLJI2 != null) {
            groupId = videoCommentPageParamLJI2.getGroupId();
        } else {
            groupId = null;
        }
        c0vss.LIZ.putString("group_id", groupId);
        VideoCommentPageParam videoCommentPageParamLJI3 = LJI();
        if (videoCommentPageParamLJI3 != null) {
            groupId2 = videoCommentPageParamLJI3.getGroupId();
        }
        c0vss.LIZ.putString("log_pb", C16EO.LJIJ(groupId2));
        Bundle bundle = c0vss.LIZ;
        String str = "";
        if (!AccountProxyService.userService().isLogin() && C08EC.LIZIZ()) {
            if (CommentDualAlignmentLoginActionExp.LIZ() && (videoCommentPageParamLJI = LJI()) != null && !videoCommentPageParamLJI.isLandscape()) {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                VideoCommentPageParam videoCommentPageParamLJI4 = LJI();
                if (videoCommentPageParamLJI4 != null && (enterFrom3 = videoCommentPageParamLJI4.getEnterFrom()) != null) {
                    str = enterFrom3;
                }
                AccountProxyService.showLogin(currentActivity, str, "like_comment", bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0d69
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        this.a.LJIILJJIL(event, true);
                    }
                });
                return false;
            }
            Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
            VideoCommentPageParam videoCommentPageParamLJI5 = LJI();
            if (videoCommentPageParamLJI5 != null && (enterFrom2 = videoCommentPageParamLJI5.getEnterFrom()) != null) {
                str = enterFrom2;
            }
            AccountProxyService.showLogin(currentActivity2, str, "like_comment", bundle);
            return false;
        }
        Activity currentActivity3 = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity3 != null) {
            AwemeLoginGuideService awemeLoginGuideService = C0VU2.LIZ;
            VideoCommentPageParam videoCommentPageParamLJI6 = LJI();
            if (videoCommentPageParamLJI6 != null && (enterFrom = videoCommentPageParamLJI6.getEnterFrom()) != null) {
                str = enterFrom;
            }
            if (C0VU2.LIZ(currentActivity3, bundle, str, "like_comment")) {
                return false;
            }
        }
        C1040310d4M c1040310d4M = event.LIZLLL;
        Comment comment = c1040310d4M.LIZ;
        if (!c1040310d4M.LJ && (C1068710doA.LIZ(LJFF(), LJI(), 5) || C1047160dFP.LIZ.isDuringPosting(comment) || comment.getCid() == null)) {
            return false;
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
            return true;
        }
        DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), R.string.network_unavailable).show();
        return false;
    }

    public final void LJIILJJIL(C1041470d6E event, boolean z) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (z && !LIZIZ(event)) {
            return;
        }
        for (AbstractC1041430d6A abstractC1041430d6A : this.LIZJ.getActions()) {
            Integer numLIZJ = abstractC1041430d6A.LIZJ(event);
            if (numLIZJ != null) {
                abstractC1041430d6A.LJIIJ(event, numLIZJ.intValue());
            }
        }
        C1041440d6B c1041440d6BLIZ = LIZ(event.LIZLLL);
        c1041440d6BLIZ.getClass();
        new C1041470d6E(new C1050350dKY(c1041440d6BLIZ), event.LJ, event.LIZLLL, event.LIZ).LIZJ();
    }

    public AbstractC1041430d6A(Fragment fragment, FragmentActivity activity, C1041400d67 dependency) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        this.LIZ = activity;
        this.LIZIZ = fragment;
        this.LIZJ = dependency;
    }
}
