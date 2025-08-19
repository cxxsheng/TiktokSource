package X;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedDataCenter;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedDiggBuryHandler;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedPostManager;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.experiment.CommentBugfixSettingsForImageEdit;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dKN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050240dKN {
    public final C1051840dMx LIZ;
    public final InterfaceC1050280dKR LIZIZ;
    public final CommentEmbedDataCenter LIZJ;
    public final C644350P9a LIZLLL;

    public final void LIZ(Comment comment) {
        Integer numValueOf;
        if (comment == null) {
            return;
        }
        C1047160dFP c1047160dFP = C1047160dFP.LIZ;
        List<CommentImageStruct> imageList = comment.getImageList();
        if (imageList != null) {
            numValueOf = Integer.valueOf(imageList.size());
        } else {
            numValueOf = null;
        }
        c1047160dFP.commentRetrySendMob(numValueOf);
        this.LIZIZ.t(comment);
    }

    public C1050240dKN(C1051840dMx commentEmbedParam, CommentEmbedPostManager commentPoster, CommentEmbedDataCenter commentEmbedDataCenter) {
        Intrinsics.checkNotNullParameter(commentEmbedParam, "commentEmbedParam");
        Intrinsics.checkNotNullParameter(commentPoster, "commentPoster");
        Intrinsics.checkNotNullParameter(commentEmbedDataCenter, "commentEmbedDataCenter");
        this.LIZ = commentEmbedParam;
        this.LIZIZ = commentPoster;
        this.LIZJ = commentEmbedDataCenter;
        this.LIZLLL = new C644350P9a(CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC1039690d3M() { // from class: X.0dKP
            @Override // X.InterfaceC1039690d3M
            public final void LJJIFFI(Comment comment, CommentMobParameters commentMobParameters, View view) {
            }

            @Override // X.InterfaceC1039690d3M
            public final void LJJI(Comment comment, CommentMobParameters commentMobParameters) {
                User user;
                InterfaceC1050280dKR interfaceC1050280dKR = this.a.LIZIZ;
                if (comment != null) {
                    user = comment.getUser();
                } else {
                    user = null;
                }
                interfaceC1050280dKR.LIZJ(comment, user, commentMobParameters);
            }
        }, new InterfaceC1039720d3P() { // from class: X.0dKQ
            @Override // X.InterfaceC1039720d3P
            public final void LJIJJ(Comment comment, CommentMobParameters commentMobParameters) {
                User user;
                InterfaceC1050280dKR interfaceC1050280dKR = this.a.LIZIZ;
                if (comment != null) {
                    user = comment.getUser();
                } else {
                    user = null;
                }
                interfaceC1050280dKR.LIZJ(comment, user, commentMobParameters);
            }
        }, new InterfaceC1038170d0u() { // from class: X.0dKM
            @Override // X.InterfaceC1038170d0u
            public final void LJIL(C1040310d4M c1040310d4M) {
                C1050240dKN c1050240dKN = this.a;
                c1050240dKN.getClass();
                Comment comment = c1040310d4M.LIZ;
                if (comment != null) {
                    CommentEmbedDiggBuryHandler commentEmbedDiggBuryHandler = new CommentEmbedDiggBuryHandler(comment, c1050240dKN.LIZ);
                    int i = c1040310d4M.LIZLLL;
                    if (i != 1 && i != 2) {
                        if (i != 3 && i != 4) {
                            return;
                        }
                        commentEmbedDiggBuryHandler.LJ();
                        return;
                    }
                    commentEmbedDiggBuryHandler.LJFF();
                }
            }

            @Override // X.InterfaceC1038170d0u
            public final void LIZLLL(Comment comment, int i, C1040310d4M c1040310d4M) {
                C1050240dKN c1050240dKN = this.a;
                c1050240dKN.getClass();
                if (comment != null) {
                    new CommentEmbedDiggBuryHandler(comment, c1050240dKN.LIZ).LJFF();
                }
            }
        }, new InterfaceC1036670cyU() { // from class: X.0dKT
            @Override // X.InterfaceC1036670cyU
            public final void LJ(C1036730cya param) {
                Intrinsics.checkNotNullParameter(param, "param");
                C1050240dKN c1050240dKN = this.a;
                Comment comment = param.LIZ;
                c1050240dKN.getClass();
                if (comment != null) {
                    comment.setServiceId(1201);
                    ALambdaS549S0200000_24 aLambdaS549S0200000_24 = new ALambdaS549S0200000_24(c1050240dKN, comment, 30);
                    C1047160dFP c1047160dFP = C1047160dFP.LIZ;
                    AppMonitor appMonitor = AppMonitor.INSTANCE;
                    if (!c1047160dFP.isDuringPostingAndRetryOrToast(comment, appMonitor.getCurrentActivity(), aLambdaS549S0200000_24)) {
                        Activity currentActivity = appMonitor.getCurrentActivity();
                        Intrinsics.checkNotNull(currentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        CommentActionParams commentActionParams = new CommentActionParams((FragmentActivity) currentActivity);
                        commentActionParams.LJI = C1050820dLJ.LIZ(c1050240dKN.LIZ.LIZJ);
                        commentActionParams.LJIIIIZZ = comment;
                        commentActionParams.LJIIL = C1050790dLG.LIZLLL(c1050240dKN.LIZ);
                        commentActionParams.LJIIJJI = false;
                        commentActionParams.LJIIIZ = C1050790dLG.LIZLLL(c1050240dKN.LIZ).getEventType();
                        commentActionParams.LJIILIIL = false;
                        new C1050770dLE(0).LIZ(commentActionParams, new C1050020dK1(comment, c1050240dKN.LIZ, c1050240dKN.LIZJ));
                    }
                }
            }
        }, new InterfaceC1039750d3S() { // from class: X.0dKO
            @Override // X.InterfaceC1039750d3S
            public final void LJJII(int i, Comment comment) {
                C1050240dKN c1050240dKN = this.a;
                c1050240dKN.getClass();
                if (comment != null) {
                    new CommentEmbedDiggBuryHandler(comment, c1050240dKN.LIZ).LJ();
                }
            }
        }, new InterfaceC1039770d3U() { // from class: X.0dKS
            @Override // X.InterfaceC1039770d3U
            public final void LJIJJLI(Comment comment) {
                this.a.LIZ(comment);
            }
        }, new InterfaceC1039700d3N() { // from class: X.0dMw
            @Override // X.InterfaceC1039700d3N
            public final void LJJIII(View view, Comment comment, int i, ImageView imageView) {
                int size;
                List<CommentImageStruct> imageList;
                CommentImageStruct commentImageStruct;
                FragmentActivity fragmentActivity;
                String strValueOf;
                List<CommentImageStruct> imageList2;
                Intrinsics.checkNotNullParameter(view, "view");
                C1050240dKN c1050240dKN = this.a;
                c1050240dKN.getClass();
                Fragment fragment = null;
                if (comment != null) {
                    List<CommentImageStruct> imageList3 = comment.getImageList();
                    int iHashCode = 0;
                    if (imageList3 != null && !imageList3.isEmpty()) {
                        C1047160dFP c1047160dFP = C1047160dFP.LIZ;
                        AppMonitor appMonitor = AppMonitor.INSTANCE;
                        if (!c1047160dFP.isDuringPostingAndRetryOrToast(comment, appMonitor.getCurrentActivity(), new ALambdaS549S0200000_24(c1050240dKN, comment, 31))) {
                            if (comment != null && (imageList2 = comment.getImageList()) != null) {
                                size = imageList2.size();
                            } else {
                                size = 0;
                            }
                            if (i < size) {
                                FragmentActivity activity = c1050240dKN.LIZ.LIZ.getActivity();
                                if (activity != null) {
                                    ActivityOptionsCompat.LIZIZ(R.anim.__res_0x7f010066, 0, activity);
                                }
                                if (comment != null && (imageList = comment.getImageList()) != null && (commentImageStruct = imageList.get(i)) != null) {
                                    Activity currentActivity = appMonitor.getCurrentActivity();
                                    if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                                        Comment comment2 = new Comment();
                                        comment2.setImageList(CollectionsKt__CollectionsJVMKt.listOf(commentImageStruct));
                                        CommentService.LIZ.getClass();
                                        C1051940dN7 c1051940dN7LLJJJIL = CommentServiceImpl.LLLL().LLJJJIL();
                                        C1051980dNB c1051980dNB = new C1051980dNB(C1050790dLG.LIZIZ(c1050240dKN.LIZ), CollectionsKt__CollectionsJVMKt.listOf(comment2), null, null, 12);
                                        if (CommentBugfixSettingsForImageEdit.LIZ()) {
                                            FragmentActivity activity2 = c1050240dKN.LIZ.LIZ.getActivity();
                                            if (activity2 != null) {
                                                iHashCode = activity2.hashCode();
                                            }
                                            strValueOf = String.valueOf(iHashCode);
                                        } else {
                                            strValueOf = String.valueOf(c1050240dKN.LIZ.LIZ.hashCode());
                                        }
                                        c1051940dN7LLJJJIL.LIZLLL(c1051980dNB, new C1051960dN9("IMAGE", true, 0, 0, false, false, strValueOf, null, null, false, null, 8056));
                                        for (Fragment parentFragment = c1050240dKN.LIZ.LIZ; parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
                                            if (parentFragment instanceof DialogFragment) {
                                                fragment = parentFragment;
                                            }
                                        }
                                        if (fragment != null) {
                                            c1051940dN7LLJJJIL.LIZJ(new C1051970dNA(fragmentActivity, Integer.valueOf(R.id.d_s_res_0x7f0a205e), Boolean.FALSE, fragment.getChildFragmentManager(), null, null, false, ReportExperiment.MASK_REPORT));
                                        } else {
                                            c1051940dN7LLJJJIL.LIZJ(new C1051970dNA(fragmentActivity, null, null, null, null, null, false, 254));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }));
    }
}
