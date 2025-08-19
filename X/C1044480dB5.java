package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentIntentionInfo;
import com.ss.android.ugc.aweme.comment.model.CommentIntentionLeaveTriggerEnum;
import com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.settings.CommentControlUtil;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPublishTips;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dB5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044480dB5 {
    public final Context LIZ;
    public final C1044760dBX LIZIZ;
    public final C1043750d9u LIZJ;
    public CommentIntentionStruct LIZLLL;

    public final List<ICommentItem> LJ() {
        return this.LIZIZ.im();
    }

    public final boolean LIZJ() {
        List<ICommentItem> listIm = this.LIZIZ.im();
        if (!(listIm instanceof Collection) || !listIm.isEmpty()) {
            Iterator<T> it = listIm.iterator();
            while (it.hasNext()) {
                if (((ICommentItem) it.next()).getViewType() == 502) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean LIZ(Comment comment) {
        if (comment != null && comment.getCommentType() != 224 && comment.getCommentType() != 227 && comment.getCommentType() != 225 && comment.getCommentType() != 226) {
            Context context = this.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ((FragmentActivity) context);
            if ((c1045850dDILIZIZ == null || !c1045850dDILIZIZ.f || (comment.getCommentType() != 304 && comment.getCommentType() != 305 && comment.getCommentType() != 306)) && comment.getCommentType() != 501 && comment.getCommentType() != 0) {
                VideoCommentPageParam value = this.LIZJ.b.getValue();
                if (value != null && value.isLandscape()) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void LJI(String str) {
        int size = LJ().size();
        for (int i = 0; i < size; i++) {
            if (TextUtils.equals(str, C1043910dAA.LIZ(LJ().get(i)))) {
                if (LIZLLL(2, str)) {
                    this.LIZIZ.JI(502);
                    C1044470dB4.LIZ(this.LIZLLL, CommentIntentionLeaveTriggerEnum.UserClose.getValue());
                    LJFF("cancel_like", str);
                    this.LIZLLL = null;
                    return;
                }
                return;
            }
        }
    }

    public final void LJII(String str) {
        String cid;
        String replyId;
        String replyToReplyId;
        String replyToReplyId2;
        String replyId2;
        String replayCid;
        ICommentItem iCommentItemLIZ = C1044780dBZ.LIZ(str, LJ());
        if (iCommentItemLIZ == null || !(iCommentItemLIZ instanceof InterfaceC1040120d43)) {
            return;
        }
        InterfaceC1040120d43 interfaceC1040120d43 = (InterfaceC1040120d43) iCommentItemLIZ;
        if (LIZ(interfaceC1040120d43.getComment())) {
            CommentIntentionStruct commentIntentionStruct = this.LIZLLL;
            if (commentIntentionStruct != null) {
                cid = commentIntentionStruct.getCid();
            } else {
                cid = null;
            }
            if (!Intrinsics.areEqual(cid, str)) {
                CommentIntentionStruct commentIntentionStruct2 = this.LIZLLL;
                if (commentIntentionStruct2 != null) {
                    replayCid = commentIntentionStruct2.getReplayCid();
                } else {
                    replayCid = null;
                }
                if (!Intrinsics.areEqual(replayCid, str)) {
                    return;
                }
            }
            if (LIZJ()) {
                this.LIZIZ.JI(502);
                Comment comment = interfaceC1040120d43.getComment();
                if (comment != null) {
                    replyId = comment.getReplyId();
                } else {
                    replyId = null;
                }
                if (!Intrinsics.areEqual(replyId, "0")) {
                    Comment comment2 = interfaceC1040120d43.getComment();
                    if (comment2 != null) {
                        replyId2 = comment2.getReplyId();
                    } else {
                        replyId2 = null;
                    }
                    LJFF("delete_reply", replyId2);
                } else {
                    Comment comment3 = interfaceC1040120d43.getComment();
                    if (comment3 != null) {
                        replyToReplyId = comment3.getReplyToReplyId();
                    } else {
                        replyToReplyId = null;
                    }
                    if (!Intrinsics.areEqual(replyToReplyId, "0")) {
                        Comment comment4 = interfaceC1040120d43.getComment();
                        if (comment4 != null) {
                            replyToReplyId2 = comment4.getReplyToReplyId();
                        } else {
                            replyToReplyId2 = null;
                        }
                        LJFF("delete_reply", replyToReplyId2);
                    } else {
                        LJFF("delete_comment", str);
                    }
                }
                C1044470dB4.LIZ(this.LIZLLL, CommentIntentionLeaveTriggerEnum.UserClose.getValue());
                this.LIZLLL = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.ss.android.ugc.aweme.comment.model.CommentDiggResponse r11) {
        /*
            r10 = this;
            java.util.List r0 = r10.LJ()
            int r6 = r0.size()
            r5 = 0
        L9:
            if (r5 >= r6) goto Le1
            java.util.List r0 = r10.LJ()
            java.lang.Object r4 = r0.get(r5)
            com.ss.android.ugc.aweme.comment.api.ICommentItem r4 = (com.ss.android.ugc.aweme.comment.api.ICommentItem) r4
            boolean r0 = r4 instanceof X.InterfaceC1040120d43
            if (r0 == 0) goto L6a
            r2 = 0
            if (r11 == 0) goto L9f
            java.lang.String r1 = r11.getCid()
        L20:
            java.lang.String r0 = X.C1043910dAA.LIZ(r4)
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L6a
            r7 = r4
            X.0d43 r7 = (X.InterfaceC1040120d43) r7
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r7.getComment()
            r9 = 1
            if (r0 == 0) goto L9d
            boolean r0 = r0.isUserDigged()
            if (r0 != r9) goto L9d
            r0 = 1
        L3b:
            r8 = 2
            if (r0 == 0) goto L5e
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r7.getComment()
            boolean r0 = r10.LIZ(r0)
            if (r0 == 0) goto L5e
            if (r4 == 0) goto La1
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.comment.model.CommentItemViewState
            if (r0 == 0) goto La1
            r3 = r4
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r3 = (com.ss.android.ugc.aweme.comment.model.CommentItemViewState) r3
            int r1 = r3.LIZJ()
            r0 = 3
            if (r1 == r0) goto L5e
            int r0 = r3.LIZJ()
            if (r0 != r9) goto La1
        L5e:
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r7.getComment()
            if (r0 == 0) goto L6d
            boolean r0 = r0.isUserDigged()
            if (r0 != r9) goto L6d
        L6a:
            int r5 = r5 + 1
            goto L9
        L6d:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            java.lang.String r0 = X.C1043910dAA.LIZ(r4)
            boolean r0 = r10.LIZLLL(r1, r0)
            if (r0 == 0) goto L6a
            X.0dBX r1 = r10.LIZIZ
            r0 = 502(0x1f6, float:7.03E-43)
            r1.JI(r0)
            com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct r1 = r10.LIZLLL
            com.ss.android.ugc.aweme.comment.model.CommentIntentionLeaveTriggerEnum r0 = com.ss.android.ugc.aweme.comment.model.CommentIntentionLeaveTriggerEnum.UserClose
            int r0 = r0.getValue()
            X.C1044470dB4.LIZ(r1, r0)
            if (r11 == 0) goto L9b
            java.lang.String r1 = r11.getCid()
        L93:
            java.lang.String r0 = "cancel_like"
            r10.LJFF(r0, r1)
            r10.LIZLLL = r2
            return
        L9b:
            r1 = r2
            goto L93
        L9d:
            r0 = 0
            goto L3b
        L9f:
            r1 = r2
            goto L20
        La1:
            if (r11 == 0) goto L5e
            com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct r0 = r11.LJJLIIIJLLLLLLLZ()
            if (r0 == 0) goto L5e
            boolean r0 = r10.LIZJ()
            if (r0 != 0) goto L5e
            if (r11 == 0) goto Le2
            com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct r3 = r11.LJJLIIIJLLLLLLLZ()
        Lb5:
            java.lang.String r1 = "like_comment"
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r7.getComment()
            r10.LIZIZ(r5, r3, r1, r0)
            com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct r0 = r10.LIZLLL
            if (r0 == 0) goto Le1
            r0.setStatus(r8)
            com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct r1 = r10.LIZLLL
            if (r1 == 0) goto Ld0
            java.lang.String r0 = X.C1043910dAA.LIZ(r4)
            r1.setCid(r0)
        Ld0:
            com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct r1 = r10.LIZLLL
            if (r1 == 0) goto Le1
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r7.getComment()
            if (r0 == 0) goto Lde
            java.lang.String r2 = r0.getReplyId()
        Lde:
            r1.setReplayCid(r2)
        Le1:
            return
        Le2:
            r3 = r2
            goto Lb5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1044480dB5.LJIIIIZZ(com.ss.android.ugc.aweme.comment.model.CommentDiggResponse):void");
    }

    public final boolean LIZLLL(Integer num, String str) {
        Integer numValueOf;
        CommentIntentionStruct commentIntentionStruct = this.LIZLLL;
        String cid = null;
        if (commentIntentionStruct != null) {
            numValueOf = Integer.valueOf(commentIntentionStruct.getStatus());
        } else {
            numValueOf = null;
        }
        if (Intrinsics.areEqual(numValueOf, num)) {
            CommentIntentionStruct commentIntentionStruct2 = this.LIZLLL;
            if (commentIntentionStruct2 != null) {
                cid = commentIntentionStruct2.getCid();
            }
            if (Intrinsics.areEqual(cid, str) && LIZJ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJFF(String str, String str2) {
        String authorUid;
        VideoCommentPageParam value = this.LIZJ.b.getValue();
        if (value != null) {
            authorUid = value.getAuthorUid();
        } else {
            authorUid = null;
        }
        boolean zEquals = TextUtils.equals(authorUid, AccountProxyService.userService().getCurUserId());
        C1044440dB1.LIZ(this.LIZLLL, this.LIZJ.b.getValue(), Integer.valueOf(zEquals ? 1 : 0), str, str2);
    }

    public C1044480dB5(FragmentActivity mContext, Fragment fragment, C1044760dBX commentListUIModule) {
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(commentListUIModule, "commentListUIModule");
        this.LIZ = mContext;
        this.LIZIZ = commentListUIModule;
        if (fragment != null) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(mContext);
        }
        this.LIZJ = c1043750d9uLIZIZ;
    }

    public final void LIZIZ(int i, CommentIntentionStruct commentIntentionStruct, String str, Comment comment) {
        String bizType;
        ICommentItem iCommentItem;
        CommentRoot<?> commentRootLLLZ;
        CommentRoot<?> commentRootLLLZ2 = null;
        if (commentIntentionStruct != null) {
            bizType = commentIntentionStruct.getBizType();
        } else {
            bizType = null;
        }
        if (Intrinsics.areEqual(bizType, "pic_challenge")) {
            BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = this.LIZIZ.LJJIIJ();
            if (baseCommentAdapterLJJIIJ != null) {
                commentRootLLLZ = baseCommentAdapterLJJIIJ.LLLZ();
            } else {
                commentRootLLLZ = null;
            }
            if (CommentControlUtil.LIZ(commentRootLLLZ)) {
                BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ2 = this.LIZIZ.LJJIIJ();
                if (baseCommentAdapterLJJIIJ2 != null) {
                    commentRootLLLZ2 = baseCommentAdapterLJJIIJ2.LLLZ();
                }
                if (!CommentControlUtil.LJ(commentRootLLLZ2)) {
                    return;
                }
            } else {
                return;
            }
        }
        int size = i + 1;
        int size2 = LJ().size();
        while (true) {
            if (size >= size2) {
                break;
            }
            if (LJ().get(size).getViewType() == 1) {
                if (size != -1) {
                    if (LJ().get(size - 1).getViewType() != 501 && LJ().get(LJ().size() - 1).getViewType() != 501) {
                        if (size == -1) {
                            break;
                        }
                    } else {
                        return;
                    }
                } else {
                    break;
                }
            } else {
                size++;
            }
        }
        size = LJ().size();
        if (CommentFeatureSettingsForPublishTips.LIZ() && (iCommentItem = (ICommentItem) CollectionsKt___CollectionsKt.getOrNull(LJ(), size)) != null && C1045560dCp.LIZJ(iCommentItem)) {
            return;
        }
        this.LIZIZ.YV0(size, new CommentIntentionInfo(commentIntentionStruct, str, comment));
        this.LIZLLL = commentIntentionStruct;
    }
}
