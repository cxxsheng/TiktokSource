package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.CommentDividerItem;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dDc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046050dDc {
    public static final boolean LJ(CommentRoot<?> commentRoot, String str) {
        if (commentRoot != null && C1052020dNF.LIZIZ(commentRoot) != null && !C1045080dC3.LIZ(AppMonitor.INSTANCE.getCurrentActivity()) && C1069420dpJ.LIZ(C1052020dNF.LIZIZ(commentRoot), str) != null) {
            return true;
        }
        return false;
    }

    public static final void LIZIZ(List<ICommentItem> list, C1043750d9u commentListVM, VideoCommentPageParam videoCommentPageParam) {
        CommentStruct adCommentStruct;
        Intrinsics.checkNotNullParameter(commentListVM, "commentListVM");
        if (list != null && commentListVM.f2841J && videoCommentPageParam != null && (adCommentStruct = videoCommentPageParam.getAdCommentStruct()) != null) {
            if (!CollectionUtils.isEmpty(list)) {
                if (!(list.get(0) instanceof CommentStruct)) {
                    list.add(0, new CommentItemViewState(adCommentStruct));
                }
            } else {
                list.add(new CommentItemViewState(adCommentStruct));
            }
            C1318760kJT c1318760kJT = commentListVM.D;
            if (c1318760kJT != null) {
                c1318760kJT.bl1(adCommentStruct, "comment_ad_struct");
            }
        }
    }

    public static final void LIZ(List<ICommentItem> list, CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam) {
        String eventType = null;
        if (commentRoot != null && C1052020dNF.LIZIZ(commentRoot) != null && list != null) {
            if (C1047100dFJ.LIZ(commentRoot) && videoCommentPageParam != null && videoCommentPageParam.getAdCommentStruct() != null) {
                return;
            }
            Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
            if (videoCommentPageParam != null) {
                eventType = videoCommentPageParam.getEventType();
            }
            CommentStruct commentStructLIZ = C1069420dpJ.LIZ(awemeLIZIZ, eventType);
            if (commentStructLIZ != null) {
                if (C1042320d7b.LIZ() && (!list.isEmpty())) {
                    list.add(0, new CommentDividerItem());
                }
                list.add(0, new CommentItemViewState(10, commentStructLIZ));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0096, code lost:
    
        if (r1.length() != 0) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.comment.model.CommentVideoDescStruct LIZLLL(androidx.fragment.app.FragmentActivity r5, com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r6, com.ss.android.ugc.aweme.comment.root.CommentRoot r7) {
        /*
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.comment.model.CommentVideoDescStruct r3 = new com.ss.android.ugc.aweme.comment.model.CommentVideoDescStruct
            r3.<init>()
            r0 = 221(0xdd, float:3.1E-43)
            r3.setCommentType(r0)
            r2 = 0
            if (r7 == 0) goto L5d
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = X.C1052020dNF.LIZIZ(r7)
            if (r4 == 0) goto L5d
            java.lang.String r0 = r4.getAid()
            r3.setAwemeId(r0)
            if (r6 == 0) goto L25
            java.lang.String r2 = r6.getEventType()
        L25:
            java.lang.String r0 = r4.getDesc()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L7e
            boolean r0 = X.C21629519e6.LJJJZ(r4)
            if (r0 == 0) goto L5e
            com.ss.android.ugc.aweme.familiar.service.BrandService r1 = com.ss.android.ugc.aweme.familiar.service.BrandService.INSTANCE
            r0 = 2131835023(0x7f11388f, float:1.9303173E38)
            java.lang.String r1 = r1.getString(r0)
        L3e:
            if (r1 != 0) goto L42
            java.lang.String r1 = ""
        L42:
            r3.setText(r1)
            java.util.List r0 = r4.getTextExtra()
            r3.setTextExtra(r0)
            long r0 = r4.getCreateTime()
            r3.setCreateTime(r0)
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.getAuthor()
            r3.setUser(r0)
            r3.setAweme(r4)
        L5d:
            return r3
        L5e:
            boolean r0 = X.C21629519e6.LJIJI(r4)
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.familiar.service.BrandService r2 = com.ss.android.ugc.aweme.familiar.service.BrandService.INSTANCE
            r2.getClass()
            java.util.Map<java.lang.String, java.lang.String> r1 = com.ss.android.ugc.aweme.familiar.service.BrandService.LIZIZ
            r0 = 2131824292(0x7f110ea4, float:1.9281408E38)
            java.lang.String r1 = r2.getString(r0, r1)
            goto L3e
        L73:
            r0 = 2131824291(0x7f110ea3, float:1.9281406E38)
            java.lang.String r1 = r5.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            goto L3e
        L7e:
            boolean r0 = X.C21629519e6.LJJJIL(r4)
            if (r0 == 0) goto L98
            X.19Rb r1 = X.C21580819Rb.LIZIZ
            boolean r0 = r1.LJFF(r4, r2)
            if (r0 == 0) goto L98
            java.lang.String r1 = r1.LJI(r4)
            if (r1 == 0) goto L98
            int r0 = r1.length()
            if (r0 != 0) goto L42
        L98:
            java.lang.String r1 = r4.getDesc()
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1046050dDc.LIZLLL(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam, com.ss.android.ugc.aweme.comment.root.CommentRoot):com.ss.android.ugc.aweme.comment.model.CommentVideoDescStruct");
    }

    public static final boolean LJFF(CommentOrientationViewModel orientationViewModel, VideoCommentPageParam videoCommentPageParam, CommentRoot<?> commentRoot) {
        Aweme awemeLIZIZ;
        Intrinsics.checkNotNullParameter(orientationViewModel, "orientationViewModel");
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        InterfaceC1065500diz interfaceC1065500dizLJFF = c19452010wl.LJFF();
        InterfaceC1065500diz interfaceC1065500dizLJFF2 = c19452010wl.LJFF();
        Aweme awemeLIZIZ2 = null;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        if (interfaceC1065500dizLJFF2.LJ(awemeLIZIZ)) {
            if (interfaceC1065500dizLJFF.LJIILIIL()) {
                return false;
            }
            if (interfaceC1065500dizLJFF.LJIILJJIL()) {
                return true;
            }
        }
        if (orientationViewModel.dl1()) {
            return false;
        }
        CommentDependService.Companion.getClass();
        CommentDependService commentDependServiceCreateCommentDependServicebyMonsterPlugin = CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false);
        if (commentRoot != null) {
            awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot);
        }
        if (!commentDependServiceCreateCommentDependServicebyMonsterPlugin.isShowBarrage(videoCommentPageParam, awemeLIZIZ2)) {
            if (videoCommentPageParam == null) {
                return false;
            }
            if ((!C1047100dFJ.LJFF(videoCommentPageParam, commentRoot) || videoCommentPageParam.isSlidesDetail()) && (!videoCommentPageParam.isFromPreload() || !Intrinsics.areEqual(videoCommentPageParam.getOriginEventTypeFromPreload(), "personal_homepage") || commentRoot == null || !commentRoot.LJ())) {
                return false;
            }
        } else {
            if (videoCommentPageParam != null) {
            }
            return true;
        }
        if (videoCommentPageParam.isSlidesDetail()) {
            return false;
        }
        if (videoCommentPageParam != null && videoCommentPageParam.isHideVideoDesc()) {
            return false;
        }
        return true;
    }

    public static final void LIZJ(List<ICommentItem> list, CommentOrientationViewModel orientationViewModel, VideoCommentPageParam videoCommentPageParam, CommentRoot<?> commentRoot, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(orientationViewModel, "orientationViewModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (list == null) {
            return;
        }
        int i = 0;
        if ((!(!list.isEmpty()) || list.get(0).getViewType() != 221) && LJFF(orientationViewModel, videoCommentPageParam, commentRoot)) {
            CommentItemViewState commentItemViewState = new CommentItemViewState(LIZLLL(activity, videoCommentPageParam, commentRoot));
            int size = list.size();
            while (true) {
                if (i >= size) {
                    break;
                }
                ICommentItem iCommentItem = list.get(i);
                if (list.get(i).getViewType() != 10 && list.get(i).getViewType() != 12 && iCommentItem.getViewType() != 220) {
                    if (i != -1) {
                        list.add(i, commentItemViewState);
                        return;
                    }
                } else {
                    i++;
                }
            }
            list.add(commentItemViewState);
        }
    }
}
