package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.IHeaderViewDependency;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.api.CmtVhUiUpdateEvent;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentAllReplyItem;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.model.NormalCommentItem;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dBY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044770dBY {
    public static final boolean LIZ = C154900bo.LIZ;

    public static RecyclerView LJFF(InterfaceC1044810dBc interfaceC1044810dBc, CommentViewDelegate commentViewDelegate) {
        RecyclerView recyclerView;
        if (interfaceC1044810dBc == null || (recyclerView = interfaceC1044810dBc.getRecyclerView()) == null) {
            if (commentViewDelegate != null) {
                return commentViewDelegate.c;
            }
            return null;
        }
        return recyclerView;
    }

    public static void LJIILL(InterfaceC1044810dBc interfaceC1044810dBc, CommentViewDelegate commentViewDelegate) {
        if (LIZ) {
            if (interfaceC1044810dBc != null) {
                interfaceC1044810dBc.showLoading();
            }
        } else {
            if (commentViewDelegate == null) {
                return;
            }
            commentViewDelegate.showLoading();
        }
    }

    public static CommentListVMData LIZJ(InterfaceC1044930dBo interfaceC1044930dBo, CommentViewDelegate commentViewDelegate) {
        CommentListRecyclerViewModel commentListRecyclerViewModel;
        CommentListVMData commentListVMDataFx;
        if (interfaceC1044930dBo == null || (commentListVMDataFx = interfaceC1044930dBo.Fx()) == null) {
            if (commentViewDelegate != null && (commentListRecyclerViewModel = commentViewDelegate.d) != null) {
                return commentListRecyclerViewModel.g;
            }
            return null;
        }
        return commentListVMDataFx;
    }

    public static InterfaceC1043310d9C LIZLLL(LifecycleOwner lifecycleOwner, CommentViewDelegate commentViewDelegate) {
        if (LIZ) {
            InterfaceC1043310d9C.F2.getClass();
            return C1043210d92.LIZ(lifecycleOwner);
        }
        if (commentViewDelegate != null) {
            return commentViewDelegate.d;
        }
        return null;
    }

    public static RecyclerView LJ(LifecycleOwner lifecycleOwner, CommentViewDelegate commentViewDelegate) {
        if (LIZ) {
            InterfaceC1044810dBc.J2.getClass();
            InterfaceC1044810dBc interfaceC1044810dBcLIZ = C1041120d5f.LIZ(lifecycleOwner);
            if (interfaceC1044810dBcLIZ != null) {
                return interfaceC1044810dBcLIZ.getRecyclerView();
            }
            return null;
        }
        if (commentViewDelegate != null) {
            return commentViewDelegate.c;
        }
        return null;
    }

    public static void LJI(InterfaceC1044810dBc interfaceC1044810dBc, CommentViewDelegate commentViewDelegate) {
        C1044760dBX c1044760dBX;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ;
        if (LIZ) {
            if (interfaceC1044810dBc != null) {
                interfaceC1044810dBc.LLZIL();
            }
        } else {
            if (commentViewDelegate == null || (c1044760dBX = commentViewDelegate.k) == null || (baseCommentAdapterLJJIIJ = c1044760dBX.LJJIIJ()) == null) {
                return;
            }
            baseCommentAdapterLJJIIJ.LLLLJI();
        }
    }

    public static void LJIILIIL(InterfaceC1044810dBc interfaceC1044810dBc, CommentViewDelegate commentViewDelegate, List list) {
        if (LIZ) {
            if (interfaceC1044810dBc != null) {
                interfaceC1044810dBc.Xt0(list);
            }
        } else {
            if (commentViewDelegate == null) {
                return;
            }
            commentViewDelegate.LJIIL(list);
        }
    }

    public static void LJIILJJIL(InterfaceC1044810dBc interfaceC1044810dBc, CommentViewDelegate commentViewDelegate, Exception exc) {
        if (LIZ) {
            if (interfaceC1044810dBc != null) {
                interfaceC1044810dBc.showLoadError(exc);
            }
        } else {
            if (commentViewDelegate == null) {
                return;
            }
            commentViewDelegate.showLoadError(exc);
        }
    }

    public static void LJIIIZ(InterfaceC1044810dBc interfaceC1044810dBc, CommentViewDelegate commentViewDelegate, Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        if (LIZ) {
            if (interfaceC1044810dBc != null) {
                interfaceC1044810dBc.v9(comment);
            }
        } else {
            if (commentViewDelegate == null) {
                return;
            }
            commentViewDelegate.LJIIIZ(comment);
        }
    }

    public static void LJIIJ(LifecycleOwner lifecycleOwner, CommentViewDelegate commentViewDelegate, int i) {
        C1044760dBX c1044760dBX;
        if (LIZ) {
            InterfaceC1044810dBc.J2.getClass();
            InterfaceC1044810dBc interfaceC1044810dBcLIZ = C1041120d5f.LIZ(lifecycleOwner);
            if (interfaceC1044810dBcLIZ != null) {
                interfaceC1044810dBcLIZ.JI(i);
                return;
            }
            return;
        }
        if (commentViewDelegate == null || (c1044760dBX = commentViewDelegate.k) == null) {
            return;
        }
        c1044760dBX.JI(i);
    }

    public static void LJIIL(InterfaceC1044810dBc interfaceC1044810dBc, CommentViewDelegate commentViewDelegate, boolean z) {
        C1044760dBX c1044760dBX;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ;
        if (LIZ) {
            if (interfaceC1044810dBc != null) {
                interfaceC1044810dBc.LJJJJJL(z);
            }
        } else {
            if (commentViewDelegate == null || (c1044760dBX = commentViewDelegate.k) == null || (baseCommentAdapterLJJIIJ = c1044760dBX.LJJIIJ()) == null) {
                return;
            }
            baseCommentAdapterLJJIIJ.setShowFooter(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(X.InterfaceC1044450dB2 r5, com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate r6, com.ss.android.ugc.aweme.comment.model.Comment r7) {
        /*
            boolean r0 = X.C1044770dBY.LIZ
            r4 = 0
            r2 = 0
            if (r0 == 0) goto L17
            if (r5 == 0) goto L16
            boolean r0 = r5.HP(r7)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L10:
            if (r0 == 0) goto L16
            boolean r4 = r0.booleanValue()
        L16:
            return r4
        L17:
            if (r6 == 0) goto L16
            X.0dB5 r3 = r6.f9016m
            if (r3 == 0) goto L16
            if (r7 == 0) goto L4f
            java.lang.String r1 = r7.getCid()
        L23:
            com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct r0 = r3.LIZLLL
            if (r0 == 0) goto L2b
            java.lang.String r2 = r0.getCid()
        L2b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto L4d
            com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct r0 = r3.LIZLLL
            r2 = 1
            if (r0 == 0) goto L41
            int r0 = r0.getStatus()
            if (r0 != r2) goto L41
        L3c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            goto L10
        L41:
            com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct r0 = r3.LIZLLL
            if (r0 == 0) goto L4d
            int r1 = r0.getStatus()
            r0 = 2
            if (r1 != r0) goto L4d
            goto L3c
        L4d:
            r2 = 0
            goto L3c
        L4f:
            r1 = r2
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1044770dBY.LIZ(X.0dB2, com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate, com.ss.android.ugc.aweme.comment.model.Comment):boolean");
    }

    public static void LIZIZ(InterfaceC1044810dBc interfaceC1044810dBc, CommentViewDelegate commentViewDelegate, VideoCommentPageParam videoCommentPageParam) {
        C1044760dBX c1044760dBX;
        View cmtHeaderView;
        String str;
        IHeaderViewDependency headerDependency;
        if (LIZ) {
            if (interfaceC1044810dBc != null) {
                interfaceC1044810dBc.ir0(videoCommentPageParam);
                return;
            }
            return;
        }
        if (commentViewDelegate == null || (c1044760dBX = commentViewDelegate.k) == null) {
            return;
        }
        RecyclerView recyclerView = null;
        if (videoCommentPageParam != null && (headerDependency = videoCommentPageParam.getHeaderDependency()) != null) {
            cmtHeaderView = headerDependency.getCmtHeaderView(null);
        } else {
            cmtHeaderView = null;
        }
        int i = -1;
        if (cmtHeaderView != null) {
            if (C1044780dBZ.LJIIIZ(c1044760dBX.im())) {
                Iterator<ICommentItem> it = c1044760dBX.im().iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (it.next().getViewType() == 308) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = c1044760dBX.LJJIIJ();
                if (baseCommentAdapterLJJIIJ == null) {
                    return;
                }
                baseCommentAdapterLJJIIJ.notifyItemChanged(i, CmtVhUiUpdateEvent.UPDATE_HEADER);
                return;
            }
            c1044760dBX.fP0(0, false);
            NormalCommentItem normalCommentItem = new NormalCommentItem();
            normalCommentItem.LIZ(308);
            C1043910dAA.LIZLLL(normalCommentItem, "308");
            c1044760dBX.YV0(0, normalCommentItem);
            if (!videoCommentPageParam.getHideAllReplyHeader()) {
                CommentAllReplyItem commentAllReplyItem = new CommentAllReplyItem();
                commentAllReplyItem.LIZJ(302);
                Context context = c1044760dBX.f;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ((FragmentActivity) context);
                if (c1045850dDILIZIZ != null && c1045850dDILIZIZ.f) {
                    str = null;
                } else {
                    str = "全部评论";
                }
                commentAllReplyItem.LIZIZ(str);
                C1043910dAA.LIZLLL(commentAllReplyItem, "302");
                c1044760dBX.YV0(1, commentAllReplyItem);
            }
            RecyclerView recyclerView2 = c1044760dBX.h;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.scrollToPosition(0);
            c1044760dBX.fP0(120, true);
            return;
        }
        Iterator<ICommentItem> it2 = c1044760dBX.im().iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            if (it2.next().getViewType() == 308) {
                if (i3 == -1) {
                    return;
                }
                Iterator<ICommentItem> it3 = c1044760dBX.im().iterator();
                int i4 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    if (it3.next().getViewType() == 302) {
                        i = i4;
                        break;
                    }
                    i4++;
                }
                RecyclerView recyclerView3 = c1044760dBX.h;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                } else {
                    recyclerView = recyclerView3;
                }
                recyclerView.scrollToPosition(i + 1);
                c1044760dBX.fP0(0, false);
                c1044760dBX.LJJIIZI(308);
                c1044760dBX.LJJIIZI(302);
                c1044760dBX.fP0(120, true);
                return;
            }
            i3++;
        }
    }

    public static void LJIIIIZZ(InterfaceC1044810dBc interfaceC1044810dBc, CommentViewDelegate commentViewDelegate, List list, boolean z) {
        if (LIZ) {
            if (interfaceC1044810dBc != null) {
                interfaceC1044810dBc.onRefreshResult(list, z);
            }
        } else {
            if (commentViewDelegate == null) {
                return;
            }
            commentViewDelegate.onRefreshResult(list, z);
        }
    }

    public static CommentReplyButtonStruct LJII(InterfaceC1043310d9C interfaceC1043310d9C, CommentViewDelegate commentViewDelegate, String str, List list) {
        C1044760dBX c1044760dBX;
        if (LIZ) {
            if (interfaceC1043310d9C != null) {
                return interfaceC1043310d9C.Sk1(str, list);
            }
            return null;
        }
        if (commentViewDelegate != null && (c1044760dBX = commentViewDelegate.k) != null && str.length() != 0 && list != null && !list.isEmpty()) {
            return ((CommentListRecyclerViewModel) c1044760dBX.a).ml1(str);
        }
        return null;
    }

    public static void LJIIJJI(InterfaceC1044830dBe interfaceC1044830dBe, C1047180dFR c1047180dFR, boolean z, Comment comment, int i) {
        if (LIZ) {
            if (interfaceC1044830dBe != null) {
                interfaceC1044830dBe.a50(i, comment, z);
            }
        } else {
            if (c1047180dFR == null) {
                return;
            }
            c1047180dFR.LJII(i, comment, z);
        }
    }
}
