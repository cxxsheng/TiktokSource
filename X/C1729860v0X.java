package X;

import android.content.ContentValues;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentConf;
import com.ss.android.ugc.aweme.im.sdk.resource.GetActionBarInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.resource.GetDynamicStrategyResponse;
import com.ss.android.ugc.aweme.im.sdk.storage.column.DBConversationConfColumn;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v0X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729860v0X {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJ() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create table if not exists ");
        sb2.append("IM_CONVERSATION_CONF");
        sb2.append(" (");
        sb.append(StringBuilderCache.release(sb2));
        for (DBConversationConfColumn dBConversationConfColumn : DBConversationConfColumn.values()) {
            sb.append(dBConversationConfColumn.getKey());
            sb.append(" ");
            sb.append(dBConversationConfColumn.getType());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.append(" primary key (");
        sb.append(DBConversationConfColumn.COLUMN_CONVERSATION_ID.getKey());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(DBConversationConfColumn.COLUMN_TYPE.getKey());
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

    public static GetActionBarInfoResponse LIZ(InterfaceC1729870v0Y interfaceC1729870v0Y) {
        Integer columnIndex = interfaceC1729870v0Y.getColumnIndex(DBConversationConfColumn.COLUMN_TYPE.getKey());
        Integer columnIndex2 = interfaceC1729870v0Y.getColumnIndex(DBConversationConfColumn.COLUMN_UPDATE_TIME.getKey());
        Integer columnIndex3 = interfaceC1729870v0Y.getColumnIndex(DBConversationConfColumn.COLUMN_LIST.getKey());
        if (columnIndex != null && columnIndex2 != null && columnIndex3 != null) {
            GetActionBarInfoResponse getActionBarInfoResponse = (GetActionBarInfoResponse) GsonUtil.LJII(GetActionBarInfoResponse.class, interfaceC1729870v0Y.getString(columnIndex3.intValue()));
            if (getActionBarInfoResponse != null) {
                getActionBarInfoResponse.setLastUpdateTime(interfaceC1729870v0Y.getLong(columnIndex2.intValue()));
            }
            return getActionBarInfoResponse;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("typeIndex=");
        sb.append(columnIndex);
        sb.append(",updateTimeIndex=");
        sb.append(columnIndex2);
        sb.append(",listIndex=");
        sb.append(columnIndex3);
        C559630LqQ.LJI(new NullPointerException(StringBuilderCache.release(sb)), false, false, 14);
        return null;
    }

    public static GetDynamicStrategyResponse LIZIZ(InterfaceC1729870v0Y interfaceC1729870v0Y) {
        Integer columnIndex = interfaceC1729870v0Y.getColumnIndex(DBConversationConfColumn.COLUMN_TYPE.getKey());
        Integer columnIndex2 = interfaceC1729870v0Y.getColumnIndex(DBConversationConfColumn.COLUMN_UPDATE_TIME.getKey());
        Integer columnIndex3 = interfaceC1729870v0Y.getColumnIndex(DBConversationConfColumn.COLUMN_LIST.getKey());
        if (columnIndex != null && columnIndex2 != null && columnIndex3 != null) {
            GetDynamicStrategyResponse getDynamicStrategyResponse = (GetDynamicStrategyResponse) GsonUtil.LJII(GetDynamicStrategyResponse.class, interfaceC1729870v0Y.getString(columnIndex3.intValue()));
            if (getDynamicStrategyResponse != null) {
                getDynamicStrategyResponse.setLastUpdateTime(interfaceC1729870v0Y.getLong(columnIndex2.intValue()));
            }
            return getDynamicStrategyResponse;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("typeIndex=");
        sb.append(columnIndex);
        sb.append(",updateTimeIndex=");
        sb.append(columnIndex2);
        sb.append(",listIndex=");
        sb.append(columnIndex3);
        C559630LqQ.LJI(new NullPointerException(StringBuilderCache.release(sb)), false, false, 14);
        return null;
    }

    public static ServiceComponentConf LIZJ(InterfaceC1729870v0Y interfaceC1729870v0Y) {
        Integer columnIndex = interfaceC1729870v0Y.getColumnIndex(DBConversationConfColumn.COLUMN_TYPE.getKey());
        Integer columnIndex2 = interfaceC1729870v0Y.getColumnIndex(DBConversationConfColumn.COLUMN_UPDATE_TIME.getKey());
        Integer columnIndex3 = interfaceC1729870v0Y.getColumnIndex(DBConversationConfColumn.COLUMN_LIST.getKey());
        if (columnIndex != null && columnIndex2 != null && columnIndex3 != null) {
            ServiceComponentConf serviceComponentConf = (ServiceComponentConf) GsonUtil.LJII(ServiceComponentConf.class, interfaceC1729870v0Y.getString(columnIndex3.intValue()));
            if (serviceComponentConf != null) {
                serviceComponentConf.LJII(interfaceC1729870v0Y.getLong(columnIndex2.intValue()));
            }
            return serviceComponentConf;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("typeIndex=");
        sb.append(columnIndex);
        sb.append(",updateTimeIndex=");
        sb.append(columnIndex2);
        sb.append(",listIndex=");
        sb.append(columnIndex3);
        C559630LqQ.LJI(new NullPointerException(StringBuilderCache.release(sb)), false, false, 14);
        return null;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x007e: IF  (r5 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:28:? (LINE:33947774), block:B:19:0x007e */
    public static GetDynamicStrategyResponse LJFF(int i, String convId) {
        InterfaceC1729870v0Y interfaceC1729870v0YLIZ;
        Intrinsics.checkNotNullParameter(convId, "convId");
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from ");
                sb.append("IM_CONVERSATION_CONF");
                sb.append(" where ");
                sb.append(DBConversationConfColumn.COLUMN_CONVERSATION_ID.getKey());
                sb.append(" = '");
                sb.append(convId);
                sb.append("' and ");
                sb.append(DBConversationConfColumn.COLUMN_TYPE.getKey());
                sb.append(" = ");
                sb.append(i);
                interfaceC1729870v0YLIZ = C1754270vdu.LIZJ().LIZ(StringBuilderCache.release(sb));
            } finally {
            }
        } catch (Exception e) {
            e = e;
            interfaceC1729870v0YLIZ = null;
        } catch (Throwable th) {
            throw th;
        }
        if (interfaceC1729870v0YLIZ != null) {
            try {
                if (Intrinsics.areEqual(interfaceC1729870v0YLIZ.moveToNext(), Boolean.TRUE)) {
                    GetDynamicStrategyResponse getDynamicStrategyResponseLIZIZ = LIZIZ(interfaceC1729870v0YLIZ);
                    interfaceC1729870v0YLIZ.close();
                    return getDynamicStrategyResponseLIZIZ;
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.da.con40", "getDynamicAcb", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 12);
                if (interfaceC1729870v0YLIZ != null) {
                    interfaceC1729870v0YLIZ.close();
                }
                return null;
            }
            interfaceC1729870v0YLIZ.close();
        }
        return null;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x007e: IF  (r5 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:28:? (LINE:33947774), block:B:19:0x007e */
    public static GetActionBarInfoResponse LJI(int i, String convId) {
        InterfaceC1729870v0Y interfaceC1729870v0YLIZ;
        Intrinsics.checkNotNullParameter(convId, "convId");
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from ");
                sb.append("IM_CONVERSATION_CONF");
                sb.append(" where ");
                sb.append(DBConversationConfColumn.COLUMN_CONVERSATION_ID.getKey());
                sb.append(" = '");
                sb.append(convId);
                sb.append("' and ");
                sb.append(DBConversationConfColumn.COLUMN_TYPE.getKey());
                sb.append(" = ");
                sb.append(i);
                interfaceC1729870v0YLIZ = C1754270vdu.LIZJ().LIZ(StringBuilderCache.release(sb));
            } finally {
            }
        } catch (Exception e) {
            e = e;
            interfaceC1729870v0YLIZ = null;
        } catch (Throwable th) {
            throw th;
        }
        if (interfaceC1729870v0YLIZ != null) {
            try {
                if (Intrinsics.areEqual(interfaceC1729870v0YLIZ.moveToNext(), Boolean.TRUE)) {
                    GetActionBarInfoResponse getActionBarInfoResponseLIZ = LIZ(interfaceC1729870v0YLIZ);
                    interfaceC1729870v0YLIZ.close();
                    return getActionBarInfoResponseLIZ;
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.da.con40", "gseracb", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 12);
                if (interfaceC1729870v0YLIZ != null) {
                    interfaceC1729870v0YLIZ.close();
                }
                return null;
            }
            interfaceC1729870v0YLIZ.close();
        }
        return null;
    }

    public static void LJII(ServiceComponentConf serviceComponentConf, String conversationId, int i) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (serviceComponentConf == null) {
            return;
        }
        C1754270vdu.LIZJ().LIZJ("IM_CONVERSATION_CONF", LIZLLL(i, conversationId, GsonUtil.LJIIL(serviceComponentConf), serviceComponentConf.LJ()));
    }

    public static void LJIIIIZZ(GetActionBarInfoResponse getActionBarInfoResponse, String conversationId, int i) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (getActionBarInfoResponse == null) {
            return;
        }
        C1754270vdu.LIZJ().LIZJ("IM_CONVERSATION_CONF", LIZLLL(i, conversationId, GsonUtil.LJIIL(getActionBarInfoResponse), getActionBarInfoResponse.getLastUpdateTime()));
    }

    public static void LJIIIZ(GetDynamicStrategyResponse getDynamicStrategyResponse, String conversationId, int i) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (getDynamicStrategyResponse == null) {
            return;
        }
        C1754270vdu.LIZJ().LIZJ("IM_CONVERSATION_CONF", LIZLLL(i, conversationId, GsonUtil.LJIIL(getDynamicStrategyResponse), getDynamicStrategyResponse.getLastUpdateTime()));
    }

    public static ContentValues LIZLLL(int i, String str, String str2, Long l) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBConversationConfColumn.COLUMN_CONVERSATION_ID.getKey(), str);
        contentValues.put(DBConversationConfColumn.COLUMN_TYPE.getKey(), Integer.valueOf(i));
        contentValues.put(DBConversationConfColumn.COLUMN_UPDATE_TIME.getKey(), l);
        contentValues.put(DBConversationConfColumn.COLUMN_LIST.getKey(), str2);
        contentValues.put(DBConversationConfColumn.COLUMN_EXTRA.getKey(), "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expiredTime store  ");
        sb.append(0L);
        sb.append(" type is ");
        sb.append(i);
        IMLog.i("ImResCacheDao", StringBuilderCache.release(sb));
        return contentValues;
    }
}
