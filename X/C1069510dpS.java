package X;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.im.infra.utils.ImFrescoUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.CommentSharePackage;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.compatible.LegacyLoggerKt;
import com.ss.android.ugc.aweme.im.sdk.comment.CommentLongPressImModel;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper;
import com.ss.android.ugc.aweme.im.service.model.ChooseMode;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.IImShareServiceKt;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0dpS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069510dpS {
    public static void LIZIZ(TextView textView, CommentLongPressImModel qModel) {
        Intrinsics.checkNotNullParameter(qModel, "qModel");
        if (textView != null) {
            IMContact iMContact = qModel.f10671m;
            if (iMContact instanceof IMConversation) {
                IMProxy.get().getShareService().LJJJJZI((IMConversation) qModel.f10671m, textView, false, Boolean.FALSE);
            } else {
                textView.setText(C1729700v0H.LJIIL(iMContact));
            }
        }
    }

    public static void LIZ(CircleImageView circleImageView, CommentLongPressImModel qModelComment) {
        Intrinsics.checkNotNullParameter(qModelComment, "qModelComment");
        if (circleImageView != null) {
            C1749930vWu.LJII(circleImageView, qModelComment.f10671m);
            ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
            UrlModel displayAvatar = qModelComment.f10671m.getDisplayAvatar();
            imFrescoUtils.getClass();
            ImFrescoUtils.LIZ(circleImageView, displayAvatar, "ICommentSharePanelViewHolder");
            IMProxy.get().getShareService().LJJJLL(circleImageView, Boolean.TRUE, Boolean.FALSE);
            if (circleImageView != null) {
                ViewGroup.LayoutParams layoutParams = circleImageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                ViewGroup.LayoutParams layoutParams2 = circleImageView.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CommentSharePackage LIZLLL(CommentLongPressImModel qModelComment, View view, Map extraParams) {
        String str;
        Intrinsics.checkNotNullParameter(qModelComment, "qModelComment");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Context context = view.getContext();
        Comment comment = qModelComment.l;
        CommentRoot<?> commentRoot = qModelComment.k;
        if (comment == null || commentRoot == null) {
            return null;
        }
        CommentSharePackage commentSharePackageLIZ = C1064430dhG.LIZ(comment, commentRoot, qModelComment.j, qModelComment.n, null);
        String parentAid = commentRoot.LIZ;
        T t2 = commentRoot.LIZJ;
        if (t2 instanceof Aweme) {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
            VideoHighLightIds videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ((Aweme) t2);
            if (videoHighLightIdsLIZ != null) {
                parentAid = videoHighLightIdsLIZ.getParentAid();
            }
        }
        Bundle extras = commentSharePackageLIZ.getExtras();
        extras.putString("enter_method", "click_share_comment");
        extras.putBoolean("show_share_tip_when_comment_show", true);
        extras.putString("item_id_string", commentRoot.LIZ);
        extras.putString("item_id_string", parentAid);
        Intrinsics.checkNotNull(context);
        String strLJ = C1390260mAn.LJ(context, C1052020dNF.LIZIZ(commentRoot));
        if (strLJ != null) {
            extras.putString("im_share_notice_text", strLJ);
        }
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LLILII()) {
            HashMap map = new HashMap();
            String str2 = ProfileManager.VERSION;
            map.put("is_pic_inflow", ProfileManager.VERSION);
            Object obj = extraParams.get("inflow_icon_position");
            if (!(obj instanceof String)) {
                obj = null;
            }
            String str3 = "";
            if (obj == null) {
                obj = "";
            }
            map.put("inflow_icon_position", obj);
            User userLIZIZ = commentRoot.LIZIZ();
            if (userLIZIZ != null) {
                if (!PlatformAbility.LIZIZ.getAccount().LJIIIZ(userLIZIZ)) {
                    str2 = "0";
                }
                map.put("is_author", str2);
            }
            Object obj2 = extraParams.get("inner_pic_inflow");
            if ((obj2 instanceof String) && (str = (String) obj2) != null) {
                str3 = str;
            }
            if (StringUtilKt.isNotNullOrEmpty(str3)) {
                map.put("inner_pic_inflow", str3);
            }
            extras.putSerializable("mob_param_send_message", map);
            extras.putSerializable("mob_param_send_message_response", map);
        }
        if (C962650b36.LIZ()) {
            extras.putString("button_name", "捎句话");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_ai_comment", String.valueOf(comment.getAiCloneComment()));
        linkedHashMap.put("is_reply_ai_comment", String.valueOf(comment.getReplyAiCloneComment()));
        IImShareServiceKt.appendSendMsgParams(commentSharePackageLIZ, linkedHashMap);
        return commentSharePackageLIZ;
    }

    public static boolean LJI(InterfaceC1066580dkj interfaceC1066580dkj, CommentLongPressImModel qModelComment, View view, Map<String, Object> extraParams) {
        CommentSharePackage commentSharePackageLIZIZ;
        Intrinsics.checkNotNullParameter(qModelComment, "qModelComment");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Comment comment = qModelComment.l;
        CommentRoot<?> commentRoot = qModelComment.k;
        if (comment == null || commentRoot == null || (commentSharePackageLIZIZ = interfaceC1066580dkj.LIZIZ(qModelComment, view, extraParams)) == null) {
            return false;
        }
        C1744080vNT.LJI(view, commentSharePackageLIZIZ, LinkScene.OUT_SHARE);
        ArrayList arrayList = new ArrayList();
        arrayList.add(qModelComment.f10671m);
        UUID.randomUUID().toString();
        C1845760y1T.LJ(arrayList, null, commentSharePackageLIZIZ, null);
        return true;
    }

    public static void LIZJ(final InterfaceC1066580dkj interfaceC1066580dkj, final CommentLongPressImModel qModelComment, Context context, final C1069070dok model) {
        Map<String, Object> mobExtra;
        HashMap map;
        Collection collectionEmptySet;
        MutableLiveData<List<IMContact>> mutableLiveData;
        Intrinsics.checkNotNullParameter(qModelComment, "qModelComment");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Comment comment = qModelComment.l;
        CommentRoot<?> commentRoot = qModelComment.k;
        if (comment == null || commentRoot == null) {
            return;
        }
        CommentSharePackage commentSharePackageLIZ = C1064430dhG.LIZ(comment, commentRoot, qModelComment.j, qModelComment.n, null);
        Bundle extras = commentSharePackageLIZ.getExtras();
        extras.putString("aid", commentRoot.LIZ);
        extras.putString("item_id_string", commentRoot.LIZ);
        extras.putSerializable("video_cover", commentSharePackageLIZ.getExtras().getSerializable("aweme_cover_list"));
        String strLJ = C1390260mAn.LJ(context, C1052020dNF.LIZIZ(commentRoot));
        if (strLJ != null) {
            extras.putString("im_share_notice_text", strLJ);
        }
        extras.putString("enter_method", "click_share_comment");
        VideoCommentPageParam videoCommentPageParam = C1064410dhE.LIZ(model).LJIIL;
        if (videoCommentPageParam != null) {
            mobExtra = videoCommentPageParam.getMobExtra();
        } else {
            mobExtra = null;
        }
        if (mobExtra instanceof HashMap) {
            map = (HashMap) mobExtra;
        } else {
            map = null;
        }
        extras.putSerializable(MiPushMessage.KEY_EXTRA, map);
        ContactSelectHelper contactSelectHelper = ContactSelectHelper.LIZ;
        SocialIMViewModel socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(model, SocialIMViewModel.class, null);
        if (socialIMViewModel == null || (mutableLiveData = socialIMViewModel.e) == null || (collectionEmptySet = (List) mutableLiveData.getValue()) == null) {
            collectionEmptySet = SetsKt__SetsKt.emptySet();
        }
        contactSelectHelper.LIZJ(context, commentSharePackageLIZ, null, "share_comment_panel_more", "click_share_comment_more", null, null, null, new ChooseMode.Button("分享"), false, false, null, null, new LinkedHashSet<>(collectionEmptySet), true, false, null, false, new InterfaceC1840010xsC() { // from class: X.0dpT
            @Override // X.InterfaceC1840010xsC
            public final void onDialogDismiss() {
            }

            @Override // X.InterfaceC1840010xsC
            public final void onDialogShow() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
            /* JADX WARN: Type inference failed for: r6v3, types: [com.ss.android.ugc.aweme.im.service.model.IMContact] */
            @Override // X.InterfaceC1840010xsC
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(android.os.Bundle r14) {
                /*
                    r13 = this;
                    java.lang.String r0 = "data"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    java.lang.String r1 = "share_postscript_panel"
                    java.lang.String r0 = ""
                    java.lang.String r1 = r14.getString(r1, r0)
                    java.lang.String r0 = "1"
                    boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    java.lang.String r1 = "chat_list"
                    java.lang.String r0 = "platform"
                    java.lang.String r4 = "im_share_more_panel_contact"
                    r3 = 0
                    if (r2 == 0) goto L61
                    java.io.Serializable r3 = r14.getSerializable(r4)
                    boolean r2 = r3 instanceof java.util.List
                    if (r2 == 0) goto L60
                    java.util.List r3 = (java.util.List) r3
                    if (r3 == 0) goto L60
                    X.0dkj r6 = r1
                    com.ss.android.ugc.aweme.im.sdk.comment.CommentLongPressImModel r5 = r2
                    X.0dok r4 = r3
                    java.util.Iterator r3 = r3.iterator()
                L32:
                    boolean r2 = r3.hasNext()
                    if (r2 == 0) goto Lc2
                    java.lang.Object r9 = r3.next()
                    com.ss.android.ugc.aweme.im.service.model.IMContact r9 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r9
                    com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r8 = r5.k
                    com.ss.android.ugc.aweme.comment.model.Comment r7 = r5.l
                    java.lang.String r10 = r5.j
                    com.ss.android.ugc.aweme.comment.CommentActionParams r2 = X.C1064410dhE.LIZ(r4)
                    com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r2 = r2.LJIIL
                    if (r2 == 0) goto L52
                    java.util.Map r12 = r2.getExtra()
                    if (r12 != 0) goto L57
                L52:
                    java.util.LinkedHashMap r12 = new java.util.LinkedHashMap
                    r12.<init>()
                L57:
                    r12.put(r0, r1)
                    java.lang.String r11 = "click_share_comment_more"
                    r6.LIZ(r7, r8, r9, r10, r11, r12)
                    goto L32
                L60:
                    return
                L61:
                    java.lang.String r2 = "conversation_ids"
                    java.lang.String[] r2 = r14.getStringArray(r2)
                    if (r2 == 0) goto L6f
                    java.lang.Object r3 = kotlin.collections.ArraysKt.first(r2)
                    java.lang.String r3 = (java.lang.String) r3
                L6f:
                    java.io.Serializable r6 = r14.getSerializable(r4)
                    boolean r2 = r6 instanceof com.ss.android.ugc.aweme.im.service.model.IMContact
                    if (r2 == 0) goto L7b
                    com.ss.android.ugc.aweme.im.service.model.IMContact r6 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r6
                    if (r6 != 0) goto L85
                L7b:
                    if (r3 == 0) goto Lc6
                    com.ss.android.ugc.aweme.im.service.model.IMConversation r6 = new com.ss.android.ugc.aweme.im.service.model.IMConversation
                    r6.<init>()
                    r6.setConversationId(r3)
                L85:
                    boolean r2 = com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor.LIZ()
                    if (r2 != 0) goto Lc3
                    boolean r2 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r3)
                    if (r2 == 0) goto Lc3
                    boolean r2 = r6 instanceof com.ss.android.ugc.aweme.im.service.model.IMConversation
                    if (r2 == 0) goto Lc3
                    java.lang.String r8 = "click_share_comment_group"
                L97:
                    X.0dkj r3 = r1
                    com.ss.android.ugc.aweme.im.sdk.comment.CommentLongPressImModel r2 = r2
                    com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r5 = r2.k
                    com.ss.android.ugc.aweme.comment.model.Comment r4 = r2.l
                    java.lang.String r7 = r2.j
                    X.0dok r2 = r3
                    com.ss.android.ugc.aweme.comment.CommentActionParams r2 = X.C1064410dhE.LIZ(r2)
                    com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r2 = r2.LJIIL
                    if (r2 == 0) goto Lb1
                    java.util.Map r9 = r2.getExtra()
                    if (r9 != 0) goto Lb6
                Lb1:
                    java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
                    r9.<init>()
                Lb6:
                    boolean r2 = com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor.LIZ()
                    if (r2 == 0) goto Lbf
                    r9.put(r0, r1)
                Lbf:
                    r3.LIZ(r4, r5, r6, r7, r8, r9)
                Lc2:
                    return
                Lc3:
                    java.lang.String r8 = "click_share_comment_more"
                    goto L97
                Lc6:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1069520dpT.LIZJ(android.os.Bundle):void");
            }
        }, false, false);
    }

    public static void LJ(final CommentRoot commentRoot, final IMContact iMContact, final Comment comment, final String str, final Map extraParams, final String str2) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        if (commentRoot == null || iMContact == null || comment == null) {
            return;
        }
        Task.call(new Callable() { // from class: X.0y6R
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str3;
                String strLJJJLZIJ;
                String secUid;
                IMContact iMContact2 = iMContact;
                String uid = null;
                String str4 = "";
                if (iMContact2 instanceof IMUser) {
                    str3 = "private";
                    strLJJJLZIJ = "";
                } else if (!(iMContact2 instanceof IMConversation)) {
                    str3 = "";
                    strLJJJLZIJ = "";
                } else {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(((IMConversation) iMContact).getConversationId());
                    if (conversationLJII != null) {
                        strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
                    } else {
                        strLJJJLZIJ = null;
                    }
                    str3 = "group";
                }
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZIZ = iMContact.getSecUid();
                c0ff8.LIZ.LJ = "mobShareComment";
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
                if (iMUserLJJIFFI == null || (secUid = iMUserLJJIFFI.getUid()) == null) {
                    secUid = iMContact.getSecUid();
                }
                C1848860y6T c1848860y6T = new C1848860y6T();
                String str5 = str2;
                String str6 = str;
                CommentRoot<?> commentRoot2 = commentRoot;
                Comment comment2 = comment;
                Map<String, Object> map = extraParams;
                c1848860y6T.LJFF = "chat";
                c1848860y6T.LJI = str5;
                c1848860y6T.LJII = str3;
                if (strLJJJLZIJ == null) {
                    strLJJJLZIJ = "";
                }
                c1848860y6T.LJIIIIZZ = strLJJJLZIJ;
                if (str6 != null) {
                    str4 = str6;
                }
                c1848860y6T.LIZ = str4;
                c1848860y6T.LIZIZ = commentRoot2.LIZ;
                Object cid = comment2.getCid();
                if (cid == null) {
                    cid = 0;
                }
                c1848860y6T.LIZJ = cid.toString();
                User userLIZIZ = commentRoot2.LIZIZ();
                if (userLIZIZ != null) {
                    uid = userLIZIZ.getUid();
                }
                c1848860y6T.LJ = uid;
                c1848860y6T.LIZLLL = secUid;
                Intrinsics.checkNotNullParameter(map, "<set-?>");
                c1848860y6T.LJIIIZ = map;
                LegacyLoggerKt.LJIIL(c1848860y6T, new ALambdaS247S0300000_24(comment, (Comment) iMContact, (IMContact) commentRoot, (CommentRoot<?>) 44));
                return Unit.INSTANCE;
            }
        }, ImThreadManager.LJFF());
    }
}
