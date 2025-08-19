package X;

import com.bd.im.model.group.sharedalbum.AlbumState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.group.api.model.common.GroupOwnerABConstantsKt;
import com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupChatFeatureConf;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LpU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559050LpU {
    public static final C559050LpU LIZ = new C559050LpU();

    public final AlbumState LIZIZ(Aweme aweme) {
        List<Integer> list = C575280MaZ.LIZ;
        return LIZLLL(C575280MaZ.LIZJ(aweme, true));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(java.lang.String r2) {
        /*
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r0 = r0.LJII(r2)
            if (r0 == 0) goto L3b
            com.bytedance.im.core.model.Member r0 = r0.getMember()
            if (r0 == 0) goto L3b
            int r0 = r0.getRole()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L18:
            java.util.List r0 = LJ(r2)
            if (r0 == 0) goto L39
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r1)
            r2 = 1
            if (r0 != r2) goto L39
        L25:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkMemberHasAlbumPermission: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C556850Llw.LIZIZ(r0)
            return r2
        L39:
            r2 = 0
            goto L25
        L3b:
            r1 = 0
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C559050LpU.LIZJ(java.lang.String):boolean");
    }

    public static boolean LJFF(Message message) {
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        if (!(contentObj instanceof BaseContent)) {
            contentObj = null;
        }
        boolean z = !C580980Mjl.LIZ(message, (BaseContent) contentObj);
        if (CommonExtKt.LJJJLL(message) || z) {
            return true;
        }
        return false;
    }

    public final boolean LJI(Message message) {
        String str;
        if (message == null || !LIZ(message.getConversationId())) {
            return false;
        }
        Map<String, String> ext = message.getExt();
        if (ext != null) {
            str = ext.get("a:msg_friend_album_status");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, ProfileManager.VERSION) || LJFF(message) || CollectServiceImpl.LIZ.LJIIIIZZ(Long.valueOf(message.getConversationShortId()))) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(String str) {
        if (!C399130Fe8.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkAlbumBaseOpen conv_id: ");
            sb.append(str);
            sb.append(" settings enable: false");
            C556850Llw.LIZIZ(StringBuilderCache.release(sb));
            return false;
        }
        boolean zBooleanValue = ((Boolean) GroupOwnerABConstantsKt.LIZJ(C1723450uqC.LIZ().LJII(str), GroupOwnerABConstantsKt.LIZLLL)).booleanValue();
        boolean zLIZIZ = C552440Lep.LIZIZ(C1723450uqC.LIZ().LJII(str));
        if (!zBooleanValue && !zLIZIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkAlbumBaseOpen conv_id: ");
            sb2.append(str);
            sb2.append(" hitExp: false hasSharedAlbum: false");
            C556850Llw.LIZIZ(StringBuilderCache.release(sb2));
            return false;
        }
        return true;
    }

    public static List LJ(String str) {
        String str2;
        Map<String, String> ext;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        List listListOf = null;
        if (conversationLJII == null) {
            C556850Llw.LIZ("getSharedAlbumMemberPermissionRoleList conv is null", null);
            return null;
        }
        List<Integer> listLIZ = C552440Lep.LIZ(conversationLJII);
        if (listLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSharedAlbumMemberPermissionRoleList from conv : ");
            sb.append(listLIZ);
            C556850Llw.LIZIZ(StringBuilderCache.release(sb));
            return listLIZ;
        }
        GroupChatFeatureConf groupChatFeatureConfLIZJ = C1833720xi3.LIZJ(ConversationExtKt.LJJLIIJ(conversationLJII), "71");
        if (groupChatFeatureConfLIZJ != null && (ext = groupChatFeatureConfLIZJ.getExt()) != null) {
            str2 = ext.get("default_album_edit_value");
        } else {
            str2 = null;
        }
        if (str2 != null && str2.length() != 0) {
            List list = (List) GsonUtil.LJIIIIZZ(str2, new C405460FoL().getType());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getSharedAlbumMemberPermissionRoleList from config : ");
            sb2.append(list);
            C556850Llw.LIZIZ(StringBuilderCache.release(sb2));
            return list;
        }
        if (ConversationExtKt.LLILZ(conversationLJII)) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(GroupRole.OWNER.getValue()), Integer.valueOf(GroupRole.MANAGER.getValue())});
        } else if (ConversationExtKt.LLJJ(conversationLJII)) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(GroupRole.OWNER.getValue()), Integer.valueOf(GroupRole.MANAGER.getValue()), Integer.valueOf(GroupRole.ORDINARY.getValue())});
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getSharedAlbumMemberPermissionRoleList from default : ");
        sb3.append(listListOf);
        C556850Llw.LIZIZ(StringBuilderCache.release(sb3));
        return listListOf;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ef, code lost:
    
        if (r3 != false) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bd.im.model.group.sharedalbum.AlbumState LIZLLL(com.bytedance.im.core.model.Message r10) {
        /*
            r9 = this;
            if (r10 != 0) goto L5
            com.bd.im.model.group.sharedalbum.AlbumState r0 = com.bd.im.model.group.sharedalbum.AlbumState.NO_PERMISSION
            return r0
        L5:
            java.lang.String r0 = r10.getConversationId()
            boolean r0 = LIZ(r0)
            if (r0 != 0) goto L12
            com.bd.im.model.group.sharedalbum.AlbumState r0 = com.bd.im.model.group.sharedalbum.AlbumState.NO_PERMISSION
            return r0
        L12:
            boolean r0 = LJFF(r10)
            if (r0 == 0) goto L20
            java.lang.String r0 = "message needCracking"
            X.C556850Llw.LIZIZ(r0)
            com.bd.im.model.group.sharedalbum.AlbumState r0 = com.bd.im.model.group.sharedalbum.AlbumState.NO_PERMISSION
            return r0
        L20:
            com.ss.android.ugc.aweme.im.abtest.MessageTypeData[] r0 = com.ss.android.ugc.aweme.im.group.impl.business.album.config.settings.SharedAlbumMsgWhiteListSetting.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.group.impl.business.album.config.settings.SharedAlbumMsgWhiteListSetting.LIZIZ
            java.lang.Object r8 = r0.getValue()
            com.ss.android.ugc.aweme.im.abtest.MessageTypeData[] r8 = (com.ss.android.ugc.aweme.im.abtest.MessageTypeData[]) r8
            int r7 = r8.length
            r3 = 0
            r6 = 0
        L2d:
            r5 = 1
            r0 = 0
            if (r6 >= r7) goto Lfc
            r4 = r8[r6]
            java.lang.Integer r1 = r4.getMessageType()
            int r2 = r10.getMsgType()
            if (r1 == 0) goto L7c
            int r1 = r1.intValue()
            if (r1 != r2) goto L7c
            java.util.List r1 = r4.getAweType()
            if (r1 == 0) goto L63
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L63
            java.util.List r2 = r4.getAweType()
            if (r2 == 0) goto Lfc
            int r1 = X.C1731290v2q.LIZJ(r10)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r1 = r2.contains(r1)
            if (r1 != r5) goto Lfc
        L63:
            boolean r1 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJJIZL(r10)
            if (r1 == 0) goto Lfc
            boolean r1 = com.bytedance.im.core.utils.MsgExtKt.LIZIZ(r10)
            if (r1 != 0) goto Lfc
            java.lang.String r1 = r10.getConversationId()
            boolean r1 = LIZJ(r1)
            if (r1 != 0) goto L7f
            com.bd.im.model.group.sharedalbum.AlbumState r0 = com.bd.im.model.group.sharedalbum.AlbumState.NO_PERMISSION
            return r0
        L7c:
            int r6 = r6 + 1
            goto L2d
        L7f:
            java.util.Map r2 = r10.getExt()
            if (r2 == 0) goto Lf4
            java.lang.String r1 = "a:msg_friend_album_status"
            java.lang.Object r2 = r2.get(r1)
        L8b:
            java.lang.String r1 = "1"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 == 0) goto Lf9
            X.14qf r2 = X.C1723450uqC.LIZ()
            java.lang.String r1 = r10.getConversationId()
            com.bytedance.im.core.model.Conversation r2 = r2.LJII(r1)
            if (r2 == 0) goto Lf6
            X.0xqJ r1 = X.C1838840xqJ.LIZIZ
            X.0y6W r1 = r1.LIZJ()
            boolean r1 = r1.LJIIJ(r2)
            if (r1 != 0) goto Lf6
            boolean r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLILLIZIL(r2)
            if (r1 != 0) goto Lf1
            java.lang.String r2 = X.C0FQE.LIZ()
            java.util.Map r1 = r10.getExt()
            if (r1 == 0) goto Lc3
            java.lang.String r0 = "a:msg_friend_album_creator"
            java.lang.Object r0 = r1.get(r0)
        Lc3:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto Ldb
            java.lang.String r2 = X.C0FQE.LIZ()
            long r0 = r10.getSender()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto Ldc
        Ldb:
            r3 = 1
        Ldc:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkMemberHasRemovePermissionByMessage ordinary "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C556850Llw.LIZIZ(r0)
            if (r3 == 0) goto Lf6
        Lf1:
            com.bd.im.model.group.sharedalbum.AlbumState r0 = com.bd.im.model.group.sharedalbum.AlbumState.IN_ALBUM
            return r0
        Lf4:
            r2 = r0
            goto L8b
        Lf6:
            com.bd.im.model.group.sharedalbum.AlbumState r0 = com.bd.im.model.group.sharedalbum.AlbumState.NO_PERMISSION
            return r0
        Lf9:
            com.bd.im.model.group.sharedalbum.AlbumState r0 = com.bd.im.model.group.sharedalbum.AlbumState.NOT_IN_ALBUM
            return r0
        Lfc:
            java.lang.String r0 = "message has no permission"
            X.C556850Llw.LIZIZ(r0)
            com.bd.im.model.group.sharedalbum.AlbumState r0 = com.bd.im.model.group.sharedalbum.AlbumState.NO_PERMISSION
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C559050LpU.LIZLLL(com.bytedance.im.core.model.Message):com.bd.im.model.group.sharedalbum.AlbumState");
    }
}
