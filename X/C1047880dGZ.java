package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentPublishParameters;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dGZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047880dGZ {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJ(Comment comment) {
        String string;
        Long groupId;
        Object obj = "0";
        if (CommentFeatureSettingsForCommentMerge.LIZ()) {
            if (CommentListMergeManager.LJFF(comment)) {
                if (comment != null && (groupId = comment.getGroupId()) != null) {
                    obj = groupId;
                }
                return obj.toString();
            }
            if (comment == null) {
                return null;
            }
            return comment.getReplyId();
        }
        if (comment != null) {
            string = Integer.valueOf(comment.getServiceId()).toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "1201")) {
            Long groupId2 = comment.getGroupId();
            if (groupId2 != null) {
                obj = groupId2;
            }
            return obj.toString();
        }
        if (comment == null) {
            return null;
        }
        return comment.getReplyId();
    }

    public static String LIZIZ(Comment comment, CommentRoot commentRoot) {
        String str;
        String string = null;
        if (commentRoot != null) {
            str = commentRoot.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "177")) {
            Comment commentLIZLLL = LIZLLL(comment, commentRoot);
            if (commentLIZLLL != null) {
                if (Intrinsics.areEqual(String.valueOf(commentLIZLLL.getServiceId()), "0")) {
                    return "0";
                }
            } else {
                if (comment != null) {
                    string = Integer.valueOf(comment.getServiceId()).toString();
                }
                if (Intrinsics.areEqual(string, "0")) {
                    return "0";
                }
            }
            return ProfileManager.VERSION;
        }
        if (CommentFeatureSettingsForCommentMerge.LIZ()) {
            if (CommentListMergeManager.LJ(comment)) {
                return ProfileManager.VERSION;
            }
            return C1052020dNF.LJI(commentRoot);
        }
        return C1052020dNF.LJI(commentRoot);
    }

    public static Comment LIZLLL(Comment comment, CommentRoot commentRoot) {
        String string;
        String replyId;
        C1045200dCF c1045200dCFLJFF;
        Long groupId;
        if (comment != null) {
            string = Integer.valueOf(comment.getServiceId()).toString();
        } else {
            string = null;
        }
        if (!Intrinsics.areEqual(string, "1201") ? comment == null || (replyId = comment.getReplyId()) == null : (groupId = comment.getGroupId()) == null || (replyId = groupId.toString()) == null || !(!Intrinsics.areEqual(replyId, comment.getCid()))) {
            return null;
        }
        AbstractC1045160dCB abstractC1045160dCBLIZIZ = C1045260dCL.LIZIZ(commentRoot);
        if (abstractC1045160dCBLIZIZ == null || (c1045200dCFLJFF = abstractC1045160dCBLIZIZ.LJFF(replyId)) == null) {
            return null;
        }
        return c1045200dCFLJFF.LIZ;
    }

    public static String LJII(Comment comment, CommentRoot commentRoot) {
        String str;
        String string;
        String string2;
        if (commentRoot != null) {
            str = commentRoot.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "177")) {
            Comment commentLIZLLL = LIZLLL(comment, commentRoot);
            if (commentLIZLLL == null || (string2 = Integer.valueOf(commentLIZLLL.getServiceId()).toString()) == null) {
                if (comment == null || (string = Integer.valueOf(comment.getServiceId()).toString()) == null) {
                    return C1052020dNF.LJIIJJI(commentRoot);
                }
                return string;
            }
            return string2;
        }
        if (CommentFeatureSettingsForCommentMerge.LIZ()) {
            InterfaceC1035860cxB interfaceC1035860cxBLIZIZ = CommentListMergeManager.LIZIZ(comment);
            if (interfaceC1035860cxBLIZIZ != null) {
                interfaceC1035860cxBLIZIZ.LJ();
                return "1201";
            }
            return C1052020dNF.LJIIJJI(commentRoot);
        }
        return C1052020dNF.LJIIJJI(commentRoot);
    }

    public static String LIZJ(CommentRoot commentRoot, Comment comment) {
        String str;
        Object objLJII;
        String cid;
        String string;
        Object groupId;
        String string2 = null;
        if (commentRoot != null) {
            str = commentRoot.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "177")) {
            if (comment != null) {
                string = Integer.valueOf(comment.getServiceId()).toString();
            } else {
                string = null;
            }
            if (!Intrinsics.areEqual(string, "0")) {
                if (comment != null) {
                    string2 = Integer.valueOf(comment.getServiceId()).toString();
                }
                if (!Intrinsics.areEqual(string2, "1201")) {
                    return C1052020dNF.LJII(commentRoot);
                }
            }
            Comment commentLIZLLL = LIZLLL(comment, commentRoot);
            if ((commentLIZLLL == null || (groupId = commentLIZLLL.getGroupId()) == null) && (groupId = comment.getGroupId()) == null) {
                groupId = C1052020dNF.LJII(commentRoot);
            }
            return groupId.toString();
        }
        if (CommentFeatureSettingsForCommentMerge.LIZ()) {
            boolean zLIZLLL = CommentListMergeManager.LIZLLL(comment);
            boolean zLJFF = CommentListMergeManager.LJFF(comment);
            if (zLIZLLL) {
                if (comment != null && (cid = comment.getCid()) != null) {
                    return cid;
                }
                return C1052020dNF.LJII(commentRoot);
            }
            if (zLJFF) {
                if (comment == null || (objLJII = comment.getGroupId()) == null) {
                    objLJII = C1052020dNF.LJII(commentRoot);
                }
                return objLJII.toString();
            }
            return C1052020dNF.LJII(commentRoot);
        }
        return C1052020dNF.LJII(commentRoot);
    }

    public static String LJFF(CommentPublishParameters params, Comment comment) {
        String str;
        String replyId;
        Integer numValueOf;
        String replyId2;
        String string;
        Intrinsics.checkNotNullParameter(params, "params");
        CommentRoot<?> commentRoot = params.w;
        if (commentRoot != null) {
            str = commentRoot.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "177")) {
            Comment commentLIZLLL = LIZLLL(comment, params.w);
            if (commentLIZLLL == null) {
                if (comment != null) {
                    string = Integer.valueOf(comment.getServiceId()).toString();
                } else {
                    string = null;
                }
                if (!Intrinsics.areEqual(string, "1201")) {
                    numValueOf = null;
                }
            } else {
                numValueOf = Integer.valueOf(commentLIZLLL.getServiceId());
            }
            if (Intrinsics.areEqual(String.valueOf(numValueOf), "1201")) {
                if (comment == null) {
                    return null;
                }
                String replyId3 = comment.getReplyId();
                if (replyId3 != null && replyId3.length() != 0) {
                    if (comment != null) {
                        replyId2 = comment.getReplyId();
                    } else {
                        replyId2 = null;
                    }
                    if (!Intrinsics.areEqual(replyId2, "0")) {
                        if (comment == null) {
                            return null;
                        }
                        return comment.getReplyId();
                    }
                }
                if (comment == null) {
                    return null;
                }
                return comment.getCid();
            }
            return params.b;
        }
        if (CommentFeatureSettingsForCommentMerge.LIZ()) {
            if (!CommentListMergeManager.LIZLLL(comment)) {
                if (CommentListMergeManager.LJFF(comment)) {
                    if (comment == null) {
                        return null;
                    }
                    String replyId4 = comment.getReplyId();
                    if (replyId4 != null && replyId4.length() != 0) {
                        if (comment != null) {
                            replyId = comment.getReplyId();
                        } else {
                            replyId = null;
                        }
                        if (!Intrinsics.areEqual(replyId, "0")) {
                            if (comment == null) {
                                return null;
                            }
                            return comment.getReplyId();
                        }
                    }
                    if (comment == null) {
                        return null;
                    }
                    return comment.getCid();
                }
                return params.b;
            }
        } else {
            return params.b;
        }
        return "0";
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0, "0") != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJI(com.ss.android.ugc.aweme.comment.param.CommentPublishParameters r5, com.ss.android.ugc.aweme.comment.model.Comment r6) {
        /*
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r5.w
            r1 = 0
            if (r0 == 0) goto L9c
            java.lang.String r2 = r0.LIZIZ
        Lc:
            java.lang.String r0 = "177"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            java.lang.String r2 = "0"
            if (r0 == 0) goto L67
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r5.w
            com.ss.android.ugc.aweme.comment.model.Comment r4 = LIZLLL(r6, r0)
            java.lang.String r3 = "1201"
            if (r4 != 0) goto L5e
            if (r6 == 0) goto L5c
            int r0 = r6.getServiceId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = r0.toString()
        L2e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L59
            r0 = r1
        L35:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L9f
            if (r6 == 0) goto L59
            java.lang.String r0 = r6.getReplyId()
            if (r0 == 0) goto L59
            int r0 = r0.length()
            if (r0 == 0) goto L59
            if (r6 == 0) goto L5a
            java.lang.String r0 = r6.getReplyId()
        L53:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L9f
        L59:
            return r2
        L5a:
            r0 = r1
            goto L53
        L5c:
            r0 = r1
            goto L2e
        L5e:
            int r0 = r4.getServiceId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L35
        L67:
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge.LIZ()
            if (r0 == 0) goto Lc7
            boolean r0 = com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager.LIZLLL(r6)
            if (r0 != 0) goto L59
            boolean r0 = com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager.LJFF(r6)
            if (r0 == 0) goto Lbf
            if (r6 == 0) goto L59
            java.lang.String r0 = r6.getReplyId()
            if (r0 == 0) goto L59
            int r0 = r0.length()
            if (r0 == 0) goto L59
            if (r6 == 0) goto L9a
            java.lang.String r0 = r6.getReplyId()
        L8d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L59
            if (r6 == 0) goto Lc6
            java.lang.String r1 = r6.getCid()
            return r1
        L9a:
            r0 = r1
            goto L8d
        L9c:
            r2 = r1
            goto Lc
        L9f:
            if (r4 == 0) goto Lba
            int r0 = r4.getServiceId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        La9:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto Lbc
            if (r6 == 0) goto Lc6
            java.lang.String r1 = r6.getCid()
            return r1
        Lba:
            r0 = r1
            goto La9
        Lbc:
            java.lang.String r1 = r5.d
            return r1
        Lbf:
            if (r6 == 0) goto Lc6
            java.lang.String r1 = r6.getCid()
            return r1
        Lc6:
            return r1
        Lc7:
            java.lang.String r1 = r5.d
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1047880dGZ.LJI(com.ss.android.ugc.aweme.comment.param.CommentPublishParameters, com.ss.android.ugc.aweme.comment.model.Comment):java.lang.String");
    }

    public static String LIZ(Comment comment, CommentRoot commentRoot, String str) {
        String str2;
        String string;
        if (commentRoot != null) {
            str2 = commentRoot.LIZIZ;
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, "177")) {
            Comment commentLIZLLL = LIZLLL(comment, commentRoot);
            if (commentLIZLLL != null) {
                if (!Intrinsics.areEqual(String.valueOf(commentLIZLLL.getServiceId()), "0")) {
                    return null;
                }
                return commentLIZLLL.getAwemeId();
            }
            if (comment != null) {
                string = Integer.valueOf(comment.getServiceId()).toString();
            } else {
                string = null;
            }
            if (!Intrinsics.areEqual(string, "0")) {
                return null;
            }
            return comment.getAwemeId();
        }
        return str;
    }
}
