package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentIntentionInfo;
import com.ss.android.ugc.aweme.comment.model.CommentIntentionLeaveTriggerEnum;
import com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.settings.CommentControlUtil;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dB6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044490dB6 extends C1038350d1C<C1038870d22> implements InterfaceC1044450dB2 {
    public final Fragment g;
    public final FragmentActivity h;
    public final C1043750d9u i;
    public CommentIntentionStruct j;

    @Override // X.InterfaceC1044450dB2
    public final void B31() {
        this.j = null;
    }

    public final InterfaceC1043310d9C ql1() {
        C1043210d92 c1043210d92 = InterfaceC1043310d9C.F2;
        LifecycleOwner lifecycleOwner = this.g;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.h;
        }
        c1043210d92.getClass();
        return C1043210d92.LIZ(lifecycleOwner);
    }

    public final InterfaceC1044810dBc rl1() {
        C1041120d5f c1041120d5f = InterfaceC1044810dBc.J2;
        LifecycleOwner lifecycleOwner = this.g;
        if (lifecycleOwner == null) {
            lifecycleOwner = this.h;
        }
        c1041120d5f.getClass();
        return C1041120d5f.LIZ(lifecycleOwner);
    }

    public final List<ICommentItem> im() {
        List<ICommentItem> listIm;
        InterfaceC1043310d9C interfaceC1043310d9CQl1 = ql1();
        if (interfaceC1043310d9CQl1 == null || (listIm = interfaceC1043310d9CQl1.im()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listIm;
    }

    @Override // X.InterfaceC1044450dB2
    public final void yu0() {
        CommentIntentionStruct commentIntentionStruct = this.j;
        if (commentIntentionStruct != null) {
            C1044470dB4.LIZ(commentIntentionStruct, CommentIntentionLeaveTriggerEnum.UserIgnore.getValue());
            this.j = null;
        }
    }

    public final boolean ol1() {
        List<ICommentItem> listIm;
        InterfaceC1043310d9C interfaceC1043310d9CQl1 = ql1();
        if (interfaceC1043310d9CQl1 != null && (listIm = interfaceC1043310d9CQl1.im()) != null && (!(listIm instanceof Collection) || !listIm.isEmpty())) {
            Iterator<T> it = listIm.iterator();
            while (it.hasNext()) {
                if (((ICommentItem) it.next()).getViewType() == 502) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC1044450dB2
    public final boolean HP(Comment comment) {
        String cid;
        CommentIntentionStruct commentIntentionStruct;
        String cid2 = null;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        CommentIntentionStruct commentIntentionStruct2 = this.j;
        if (commentIntentionStruct2 != null) {
            cid2 = commentIntentionStruct2.getCid();
        }
        if (!Intrinsics.areEqual(cid, cid2)) {
            return false;
        }
        CommentIntentionStruct commentIntentionStruct3 = this.j;
        if ((commentIntentionStruct3 == null || commentIntentionStruct3.getStatus() != 1) && ((commentIntentionStruct = this.j) == null || commentIntentionStruct.getStatus() != 2)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1044450dB2
    public final void KH(String str) {
        int size = im().size();
        for (int i = 0; i < size; i++) {
            if (TextUtils.equals(str, C1043910dAA.LIZ(im().get(i)))) {
                if (pl1(2, str)) {
                    InterfaceC1044810dBc interfaceC1044810dBcRl1 = rl1();
                    if (interfaceC1044810dBcRl1 != null) {
                        interfaceC1044810dBcRl1.JI(502);
                    }
                    C1044470dB4.LIZ(this.j, CommentIntentionLeaveTriggerEnum.UserClose.getValue());
                    sl1("cancel_like", str);
                    this.j = null;
                    return;
                }
                return;
            }
        }
    }

    public final boolean ml1(Comment comment) {
        C1045850dDI c1045850dDILIZIZ;
        if (comment == null || comment.getCommentType() == 224 || comment.getCommentType() == 227 || comment.getCommentType() == 225 || comment.getCommentType() == 226 || (((c1045850dDILIZIZ = C1042830d8Q.LIZIZ(this.h)) != null && c1045850dDILIZIZ.f && (comment.getCommentType() == 304 || comment.getCommentType() == 305 || comment.getCommentType() == 306)) || comment.getCommentType() == 501 || comment.getCommentType() == 0)) {
            return false;
        }
        VideoCommentPageParam value = this.i.b.getValue();
        if (value != null && value.isLandscape()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a6  */
    @Override // X.InterfaceC1044450dB2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void wJ0(com.ss.android.ugc.aweme.comment.model.CommentDiggResponse r11) {
        /*
            r10 = this;
            java.util.List r0 = r10.im()
            int r6 = r0.size()
            r5 = 0
        L9:
            if (r5 >= r6) goto Le6
            java.util.List r0 = r10.im()
            java.lang.Object r4 = r0.get(r5)
            com.ss.android.ugc.aweme.comment.api.ICommentItem r4 = (com.ss.android.ugc.aweme.comment.api.ICommentItem) r4
            boolean r0 = r4 instanceof X.InterfaceC1040120d43
            if (r0 == 0) goto L6a
            r2 = 0
            if (r11 == 0) goto La3
            java.lang.String r1 = r11.getCid()
        L20:
            java.lang.String r0 = X.C1043910dAA.LIZ(r4)
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L6a
            r7 = r4
            X.0d43 r7 = (X.InterfaceC1040120d43) r7
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r7.getComment()
            r9 = 1
            if (r0 == 0) goto La1
            boolean r0 = r0.isUserDigged()
            if (r0 != r9) goto La1
            r0 = 1
        L3b:
            r8 = 2
            if (r0 == 0) goto L5e
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r7.getComment()
            boolean r0 = r10.ml1(r0)
            if (r0 == 0) goto L5e
            if (r4 == 0) goto La6
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.comment.model.CommentItemViewState
            if (r0 == 0) goto La6
            r3 = r4
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r3 = (com.ss.android.ugc.aweme.comment.model.CommentItemViewState) r3
            int r1 = r3.LIZJ()
            r0 = 3
            if (r1 == r0) goto L5e
            int r0 = r3.LIZJ()
            if (r0 != r9) goto La6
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
            boolean r0 = r10.pl1(r1, r0)
            if (r0 == 0) goto L6a
            X.0dBc r1 = r10.rl1()
            if (r1 == 0) goto L86
            r0 = 502(0x1f6, float:7.03E-43)
            r1.JI(r0)
        L86:
            com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct r1 = r10.j
            com.ss.android.ugc.aweme.comment.model.CommentIntentionLeaveTriggerEnum r0 = com.ss.android.ugc.aweme.comment.model.CommentIntentionLeaveTriggerEnum.UserClose
            int r0 = r0.getValue()
            X.C1044470dB4.LIZ(r1, r0)
            if (r11 == 0) goto L9f
            java.lang.String r1 = r11.getCid()
        L97:
            java.lang.String r0 = "cancel_like"
            r10.sl1(r0, r1)
            r10.j = r2
            return
        L9f:
            r1 = r2
            goto L97
        La1:
            r0 = 0
            goto L3b
        La3:
            r1 = r2
            goto L20
        La6:
            if (r11 == 0) goto L5e
            com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct r0 = r11.LJJLIIIJLLLLLLLZ()
            if (r0 == 0) goto L5e
            boolean r0 = r10.ol1()
            if (r0 != 0) goto L5e
            if (r11 == 0) goto Le7
            com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct r3 = r11.LJJLIIIJLLLLLLLZ()
        Lba:
            java.lang.String r1 = "like_comment"
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r7.getComment()
            r10.nl1(r5, r3, r1, r0)
            com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct r0 = r10.j
            if (r0 == 0) goto Le6
            r0.setStatus(r8)
            com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct r1 = r10.j
            if (r1 == 0) goto Ld5
            java.lang.String r0 = X.C1043910dAA.LIZ(r4)
            r1.setCid(r0)
        Ld5:
            com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct r1 = r10.j
            if (r1 == 0) goto Le6
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r7.getComment()
            if (r0 == 0) goto Le3
            java.lang.String r2 = r0.getReplyId()
        Le3:
            r1.setReplayCid(r2)
        Le6:
            return
        Le7:
            r3 = r2
            goto Lba
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1044490dB6.wJ0(com.ss.android.ugc.aweme.comment.model.CommentDiggResponse):void");
    }

    @Override // X.InterfaceC1044450dB2
    public final void x01(String str) {
        String cid;
        String replyId;
        String replyToReplyId;
        String replyToReplyId2;
        String replyId2;
        String replayCid;
        ICommentItem iCommentItemLIZ = C1044780dBZ.LIZ(str, im());
        if (iCommentItemLIZ == null || !(iCommentItemLIZ instanceof InterfaceC1040120d43)) {
            return;
        }
        InterfaceC1040120d43 interfaceC1040120d43 = (InterfaceC1040120d43) iCommentItemLIZ;
        if (ml1(interfaceC1040120d43.getComment())) {
            CommentIntentionStruct commentIntentionStruct = this.j;
            if (commentIntentionStruct != null) {
                cid = commentIntentionStruct.getCid();
            } else {
                cid = null;
            }
            if (!Intrinsics.areEqual(cid, str)) {
                CommentIntentionStruct commentIntentionStruct2 = this.j;
                if (commentIntentionStruct2 != null) {
                    replayCid = commentIntentionStruct2.getReplayCid();
                } else {
                    replayCid = null;
                }
                if (!Intrinsics.areEqual(replayCid, str)) {
                    return;
                }
            }
            if (ol1()) {
                InterfaceC1044810dBc interfaceC1044810dBcRl1 = rl1();
                if (interfaceC1044810dBcRl1 != null) {
                    interfaceC1044810dBcRl1.JI(502);
                }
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
                    sl1("delete_reply", replyId2);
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
                        sl1("delete_reply", replyToReplyId2);
                    } else {
                        sl1("delete_comment", str);
                    }
                }
                C1044470dB4.LIZ(this.j, CommentIntentionLeaveTriggerEnum.UserClose.getValue());
                this.j = null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1044490dB6(FragmentActivity activity, Fragment fragment) {
        C1043750d9u c1043750d9uLIZIZ;
        super(C1038870d22.LIZ);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.g = fragment;
        this.h = activity;
        if (fragment != 0) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.i = c1043750d9uLIZIZ;
        StateViewModel.jl1(InterfaceC1044450dB2.class, this, fragment != 0 ? fragment : activity);
    }

    public final boolean pl1(Integer num, String str) {
        Integer numValueOf;
        CommentIntentionStruct commentIntentionStruct = this.j;
        String cid = null;
        if (commentIntentionStruct != null) {
            numValueOf = Integer.valueOf(commentIntentionStruct.getStatus());
        } else {
            numValueOf = null;
        }
        if (Intrinsics.areEqual(numValueOf, num)) {
            CommentIntentionStruct commentIntentionStruct2 = this.j;
            if (commentIntentionStruct2 != null) {
                cid = commentIntentionStruct2.getCid();
            }
            if (Intrinsics.areEqual(cid, str) && ol1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void sl1(String str, String str2) {
        String authorUid;
        VideoCommentPageParam value = this.i.b.getValue();
        if (value != null) {
            authorUid = value.getAuthorUid();
        } else {
            authorUid = null;
        }
        boolean zEquals = TextUtils.equals(authorUid, AccountProxyService.userService().getCurUserId());
        C1044440dB1.LIZ(this.j, this.i.b.getValue(), Integer.valueOf(zEquals ? 1 : 0), str, str2);
    }

    @Override // X.InterfaceC1044450dB2
    public final void Ah0(int i, Comment comment, CommentResponse response) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(response, "response");
        if (C1044500dB7.LIZ(response, comment)) {
            return;
        }
        if (!ol1() && response.LJJLJ() != null && ml1(comment)) {
            if (Intrinsics.areEqual(comment.getReplyToReplyId(), "0") && Intrinsics.areEqual(comment.getReplyId(), "0")) {
                nl1(i, response.LJJLJ(), "post_comment", comment);
            } else {
                nl1(i, response.LJJLJ(), "reply_comment", comment);
            }
            CommentIntentionStruct commentIntentionStruct = this.j;
            if (commentIntentionStruct != null) {
                commentIntentionStruct.setStatus(1);
                CommentIntentionStruct commentIntentionStruct2 = this.j;
                if (commentIntentionStruct2 != null) {
                    commentIntentionStruct2.setCid(comment.getCid());
                }
                CommentIntentionStruct commentIntentionStruct3 = this.j;
                if (commentIntentionStruct3 != null) {
                    commentIntentionStruct3.setReplayCid(comment.getReplyId());
                }
            }
        }
        if (Intrinsics.areEqual(comment.getImageChallengeEnterMethod(), "cmt_popuplink")) {
            InterfaceC1044810dBc interfaceC1044810dBcRl1 = rl1();
            if (interfaceC1044810dBcRl1 != null) {
                interfaceC1044810dBcRl1.JI(502);
            }
            sl1("post_pic_cmt", comment.getCid());
            this.j = null;
        }
    }

    public final void nl1(int i, CommentIntentionStruct commentIntentionStruct, String str, Comment comment) {
        String bizType;
        List<ICommentItem> listIm;
        ICommentItem iCommentItem;
        CommentRoot<?> commentRootLJIIJJI;
        CommentRoot<?> commentRootLJIIJJI2 = null;
        if (commentIntentionStruct != null) {
            bizType = commentIntentionStruct.getBizType();
        } else {
            bizType = null;
        }
        if (Intrinsics.areEqual(bizType, "pic_challenge")) {
            InterfaceC1044810dBc interfaceC1044810dBcRl1 = rl1();
            if (interfaceC1044810dBcRl1 != null) {
                commentRootLJIIJJI = interfaceC1044810dBcRl1.LJIIJJI();
            } else {
                commentRootLJIIJJI = null;
            }
            if (CommentControlUtil.LIZ(commentRootLJIIJJI)) {
                InterfaceC1044810dBc interfaceC1044810dBcRl12 = rl1();
                if (interfaceC1044810dBcRl12 != null) {
                    commentRootLJIIJJI2 = interfaceC1044810dBcRl12.LJIIJJI();
                }
                if (!CommentControlUtil.LJ(commentRootLJIIJJI2)) {
                    return;
                }
            } else {
                return;
            }
        }
        int size = i + 1;
        int size2 = im().size();
        while (true) {
            if (size >= size2) {
                break;
            }
            if (im().get(size).getViewType() == 1) {
                if (size != -1) {
                    if (im().get(size - 1).getViewType() != 501 && im().get(im().size() - 1).getViewType() != 501) {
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
        size = im().size();
        InterfaceC1043310d9C interfaceC1043310d9CQl1 = ql1();
        if (interfaceC1043310d9CQl1 != null && (listIm = interfaceC1043310d9CQl1.im()) != null && (iCommentItem = (ICommentItem) CollectionsKt___CollectionsKt.getOrNull(listIm, size)) != null && C1045560dCp.LIZJ(iCommentItem)) {
            size++;
        }
        InterfaceC1043310d9C interfaceC1043310d9CQl12 = ql1();
        if (interfaceC1043310d9CQl12 != null) {
            interfaceC1043310d9CQl12.YV0(size, new CommentIntentionInfo(commentIntentionStruct, str, comment));
        }
        this.j = commentIntentionStruct;
    }
}
