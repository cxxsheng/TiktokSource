package X;

import android.content.ContentValues;
import com.bd.im.model.group.tag.UserTagLevel;
import com.bd.im.model.group.tag.UserTagModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagColumn;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vVH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748920vVH {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create table if not exists ");
        sb2.append("GROUP_MEMBER_TAG_INFO");
        sb2.append(" (");
        sb.append(StringBuilderCache.release(sb2));
        for (GroupMemberTagColumn groupMemberTagColumn : GroupMemberTagColumn.getEntries()) {
            sb.append(groupMemberTagColumn.getKey());
            sb.append(" ");
            sb.append(groupMemberTagColumn.getType());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.append(" primary key (");
        sb.append(GroupMemberTagColumn.COLUMN_CONVERSATION_ID.getKey());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(GroupMemberTagColumn.COLUMN_MEMBER_SEC_UID.getKey());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(GroupMemberTagColumn.COLUMN_TAG_KEY.getKey());
        sb.append("),");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb3 = StringBuilderCache.get();
        String strSubstring = string.substring(0, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb3.append(strSubstring);
        sb3.append(");");
        return StringBuilderCache.release(sb3);
    }

    public static Map LIZ(InterfaceC1729870v0Y interfaceC1729870v0Y) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Integer columnIndex = interfaceC1729870v0Y.getColumnIndex(GroupMemberTagColumn.COLUMN_CONVERSATION_ID.getKey());
        Integer columnIndex2 = interfaceC1729870v0Y.getColumnIndex(GroupMemberTagColumn.COLUMN_MEMBER_SEC_UID.getKey());
        Integer columnIndex3 = interfaceC1729870v0Y.getColumnIndex(GroupMemberTagColumn.COLUMN_TAG_KEY.getKey());
        Integer columnIndex4 = interfaceC1729870v0Y.getColumnIndex(GroupMemberTagColumn.COLUMN_TAG_LEVEL.getKey());
        while (Intrinsics.areEqual(interfaceC1729870v0Y.moveToNext(), Boolean.TRUE)) {
            Intrinsics.checkNotNull(columnIndex);
            interfaceC1729870v0Y.getString(columnIndex.intValue());
            Intrinsics.checkNotNull(columnIndex2);
            String string = interfaceC1729870v0Y.getString(columnIndex2.intValue());
            Intrinsics.checkNotNull(columnIndex3);
            String string2 = interfaceC1729870v0Y.getString(columnIndex3.intValue());
            Intrinsics.checkNotNull(columnIndex4);
            UserTagLevel userTagLevel = (UserTagLevel) C0K4F.LIZIZ(UserTagLevel.class, interfaceC1729870v0Y.getString(columnIndex4.intValue()));
            Map linkedHashMap2 = (Map) linkedHashMap.get(string);
            if (string2 != null) {
                if (linkedHashMap2 == null) {
                    linkedHashMap2 = new LinkedHashMap();
                    if (string == null) {
                        string = "";
                    }
                    linkedHashMap.put(string, linkedHashMap2);
                }
                UserTagModel userTagModel = new UserTagModel();
                userTagModel.setTagKey(string2);
                userTagModel.setUserTagLevel(userTagLevel);
                linkedHashMap2.put(string2, userTagModel);
            }
        }
        return linkedHashMap;
    }

    public static Map LIZIZ(String conversationId, List memberSecUid) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(memberSecUid, "memberSecUid");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map linkedHashMap = new LinkedHashMap();
        InterfaceC1729870v0Y interfaceC1729870v0YLIZ = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from  ");
                sb.append("GROUP_MEMBER_TAG_INFO");
                sb.append("  where  ");
                sb.append(GroupMemberTagColumn.COLUMN_CONVERSATION_ID.getKey());
                sb.append(" = '");
                sb.append(conversationId);
                sb.append("' and ");
                sb.append(GroupMemberTagColumn.COLUMN_MEMBER_SEC_UID.getKey());
                sb.append(" in ('");
                sb.append(C0MS0.LIZ("','", memberSecUid));
                sb.append("') ");
                interfaceC1729870v0YLIZ = C1754270vdu.LIZJ().LIZ(StringBuilderCache.release(sb));
                if (interfaceC1729870v0YLIZ != null) {
                    linkedHashMap = LIZ(interfaceC1729870v0YLIZ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.tag.GroupMemberTagDao2", "getConversationMemberUserTag", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 12);
                if (interfaceC1729870v0YLIZ != null) {
                }
            }
            if (interfaceC1729870v0YLIZ != null) {
                interfaceC1729870v0YLIZ.close();
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("type", "select");
            linkedHashMap2.put("select_count", String.valueOf(memberSecUid.size()));
            linkedHashMap2.putAll(ConversationExtKt.LJJJJLI(C1723450uqC.LIZ().LJII(conversationId)));
            C1848800y6N.LJJJ(jCurrentTimeMillis, "GROUP_MEMBER_TAG_INFO", linkedHashMap2);
            return linkedHashMap;
        } catch (Throwable th) {
            if (interfaceC1729870v0YLIZ != null) {
                interfaceC1729870v0YLIZ.close();
            }
            throw th;
        }
    }

    public static boolean LIZLLL(String conversationId, Map tagModelMap) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(tagModelMap, "tagModelMap");
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        for (Map.Entry entry : tagModelMap.entrySet()) {
            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                String str = (String) entry.getKey();
                UserTagModel userTagModel = (UserTagModel) entry2.getValue();
                ContentValues contentValues = new ContentValues();
                contentValues.put(GroupMemberTagColumn.COLUMN_CONVERSATION_ID.getKey(), conversationId);
                contentValues.put(GroupMemberTagColumn.COLUMN_MEMBER_SEC_UID.getKey(), str);
                contentValues.put(GroupMemberTagColumn.COLUMN_TAG_KEY.getKey(), userTagModel.getTagKey());
                contentValues.put(GroupMemberTagColumn.COLUMN_TAG_LEVEL.getKey(), C0K4F.LIZJ(userTagModel.getUserTagLevel()));
                long jLIZJ = C1754270vdu.LIZJ().LIZJ("GROUP_MEMBER_TAG_INFO", contentValues);
                if (z && jLIZJ > 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", "update");
        linkedHashMap.putAll(ConversationExtKt.LJJJJLI(C1723450uqC.LIZ().LJII(conversationId)));
        linkedHashMap.put("count", String.valueOf(tagModelMap.size()));
        C1848800y6N.LJJJ(jCurrentTimeMillis, "GROUP_MEMBER_TAG_INFO", linkedHashMap);
        return z;
    }
}
