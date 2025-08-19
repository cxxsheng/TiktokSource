package X;

import android.app.Activity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.CommentApi;
import com.ss.android.ugc.aweme.comment.api.CommentRealApi;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedDataCenter;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedDataFetcher;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.ALambdaS106S1200000_24;
import kotlin.jvm.internal.ALambdaS51S0100100_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dK1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050020dK1 implements InterfaceC1050680dL5 {
    public final Comment LIZ;
    public final C1051840dMx LIZIZ;
    public final CommentEmbedDataCenter LIZJ;
    public final InterfaceC1050040dK3 LIZLLL;
    public final RecyclerView LJ;

    @Override // X.InterfaceC1050680dL5
    public final InterfaceC1064850dhw LIZ() {
        return null;
    }

    @Override // X.InterfaceC1050680dL5
    public final InterfaceC1050660dL3 LIZIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(tag, "delete")) {
            return new InterfaceC1050660dL3() { // from class: X.0dJz
                @Override // X.InterfaceC1050660dL3
                public final void LIZ(int i, CommentActionParams actionParams) {
                    String aid;
                    String authorUid;
                    String uid;
                    String str2;
                    int awemeType;
                    long jLongValue;
                    Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                    C1050020dK1 c1050020dK1 = this.LIZ;
                    Comment comment = c1050020dK1.LIZ;
                    Aweme aweme = c1050020dK1.LIZIZ.LIZJ;
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    String authorUid2 = null;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    String strLIZIZ = C1050790dLG.LIZIZ(c1050020dK1.LIZIZ);
                    String cid = comment.getCid();
                    if (aweme != null) {
                        authorUid = aweme.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    User user = comment.getUser();
                    if (user != null) {
                        uid = user.getUid();
                    } else {
                        uid = null;
                    }
                    String strLJIJ = C1044620dBJ.LJIJ(comment);
                    String strLJIIIZ = C1044620dBJ.LJIIIZ(comment);
                    if (aweme != null) {
                        authorUid2 = aweme.getAuthorUid();
                    }
                    if (C10W6.LJJ(authorUid2)) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    if (aweme != null) {
                        awemeType = aweme.getAwemeType();
                    } else {
                        awemeType = -2;
                    }
                    commentServiceLLLL.LLFZ(new C1054700dRZ("", aid, strLIZIZ, cid, authorUid, uid, strLJIJ, strLJIIIZ, -1, -1, str2, "comments_from_me", "0", comment, 0, 0, awemeType, null, null, null, C1044620dBJ.LJIIZILJ(comment), Integer.valueOf(C1044620dBJ.LJ(comment)), 0, 0, 0, 0, 0, null, null, null, 0, null, C1050790dLG.LIZLLL(c1050020dK1.LIZIZ).getCommentTrackNode(), -3227648, 1));
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (!NetworkUtils.isNetworkAvailable(currentActivity)) {
                        DmtToast.makeNeutralToast(currentActivity, R.string.__res_0x7f11b48d).show();
                        return;
                    }
                    final String cid2 = comment.getCid();
                    if (cid2 == null) {
                        return;
                    }
                    final int iLIZ = C16EP.LIZ(C1050790dLG.LIZJ(c1050020dK1.LIZIZ));
                    Long groupId = comment.getGroupId();
                    if (groupId != null) {
                        jLongValue = groupId.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CommentEmbedDelete: start delete groupId:");
                    sb.append(jLongValue);
                    sb.append(" cid");
                    sb.append(cid2);
                    C1053000dOp.LJI(StringBuilderCache.release(sb));
                    CommentEmbedDataCenter commentEmbedDataCenter = c1050020dK1.LIZJ;
                    final CommentRoot commentRoot = C1050790dLG.LIZ(c1050020dK1.LIZIZ.LIZJ, String.valueOf(jLongValue));
                    commentEmbedDataCenter.getClass();
                    Intrinsics.checkNotNullParameter(commentRoot, "commentRoot");
                    CommentEmbedDataFetcher commentEmbedDataFetcher = new CommentEmbedDataFetcher(new Callable() { // from class: X.0dJs
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            String strLJIIL;
                            InterfaceC1049890dJo interfaceC1049890dJo;
                            Integer channelID;
                            String str3 = cid2;
                            int iIntValue = iLIZ;
                            CommentRoot<C1051360dMB> commentRoot2 = commentRoot;
                            IRetrofit iRetrofit = CommentApi.LIZ;
                            if (commentRoot2 != null && (interfaceC1049890dJo = commentRoot2.LJ) != null && (channelID = interfaceC1049890dJo.getChannelID()) != null) {
                                iIntValue = channelID.intValue();
                            }
                            try {
                                CommentRealApi commentRealApi = (CommentRealApi) CommentApi.LIZ.create(CommentRealApi.class);
                                String strLJIIJJI = C1052020dNF.LJIIJJI(commentRoot2);
                                String strLJI = C1052020dNF.LJI(commentRoot2);
                                if (commentRoot2 != null) {
                                    strLJIIL = C1052020dNF.LJIIL(commentRoot2);
                                } else {
                                    strLJIIL = "";
                                }
                                return commentRealApi.deleteComment(str3, iIntValue, strLJIIJJI, strLJI, strLJIIL).get();
                            } catch (ExecutionException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.api.CommentApi", "deleteComment", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                                throw CommentApi.LIZIZ.propagateCompatibleException(e);
                            }
                        }
                    }, null);
                    commentEmbedDataFetcher.LIZJ(new ALambdaS106S1200000_24(cid2, (String) commentEmbedDataCenter, (CommentEmbedDataCenter) commentRoot, (CommentRoot<C1051360dMB>) 1));
                    commentEmbedDataFetcher.LIZJ(new ALambdaS51S0100100_24(c1050020dK1, jLongValue, 2));
                    ((ArrayList) commentEmbedDataFetcher.LJI).add(new ALambdaS908S0100000_24(c1050020dK1, 238));
                    C788170UpA.LIZ(commentEmbedDataFetcher, c1050020dK1.LIZIZ.LIZ);
                    commentEmbedDataFetcher.LIZLLL();
                }
            };
        }
        if (Intrinsics.areEqual(tag, "report")) {
            return new InterfaceC1050660dL3() { // from class: X.0dK0
                @Override // X.InterfaceC1050660dL3
                public final void LIZ(int i, CommentActionParams actionParams) {
                    String authorUid;
                    Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                    C1050020dK1 c1050020dK1 = this.LIZ;
                    Comment comment = c1050020dK1.LIZ;
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity != null) {
                        Aweme aweme = c1050020dK1.LIZIZ.LIZJ;
                        if (aweme != null) {
                            authorUid = aweme.getAuthorUid();
                        } else {
                            authorUid = null;
                        }
                        Aweme aweme2 = c1050020dK1.LIZIZ.LIZJ;
                        if (aweme2 != null) {
                            aweme2.isAwemeFromXiGua();
                        }
                        C1047090dFI.LIZ(currentActivity, comment, authorUid, false, "");
                    }
                }
            };
        }
        return null;
    }

    public C1050020dK1(Comment comment, C1051840dMx commentEmbedParam, CommentEmbedDataCenter commentEmbedDataCenter) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(commentEmbedParam, "commentEmbedParam");
        Intrinsics.checkNotNullParameter(commentEmbedDataCenter, "commentEmbedDataCenter");
        this.LIZ = comment;
        this.LIZIZ = commentEmbedParam;
        this.LIZJ = commentEmbedDataCenter;
        this.LIZLLL = commentEmbedParam.LJ;
        this.LJ = commentEmbedParam.LIZIZ;
    }
}
