package X;

import android.content.ContentValues;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMConversationKvDao;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.model.KvInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.AbsDaoProvider;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.14tE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20449314tE extends AbsDaoProvider implements IIMConversationKvDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final int LJIJI() {
        return 0;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final /* synthetic */ long LJJJJI(String str) {
        return IIMConversationKvDao.CC.$default$getConversationKvDiskSize(this, str);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final boolean deleteKey(List<String> list) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final /* synthetic */ TableSchema getTableSchema() {
        return IIMConversationKvDao.CC.$default$getTableSchema(this);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final String getIndexCreator() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create index id_index on conversation_kv(");
        sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("create table if not exists conversation_kv(");
        for (IIMConversationKvDao.DBConversationKvColumn dBConversationKvColumn : IIMConversationKvDao.DBConversationKvColumn.values()) {
            sb.append(dBConversationKvColumn.key);
            sb.append(" ");
            sb.append(dBConversationKvColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.append("primary key(");
        sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key);
        sb.append("));");
        return sb.toString();
    }

    public C20449314tE(IIMSdkClientInternal iIMSdkClientInternal) {
        super(iIMSdkClientInternal);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final Map<String, Map<String, String>> getAllConversationKV(List<String> list) {
        HashMap map = new HashMap();
        if (list != null && list.size() != 0) {
            ICursor iCursorRawQuery = null;
            try {
                StringBuilder sb = new StringBuilder("select * from conversation_kv where " + IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key + " in (");
                for (String str : list) {
                    sb.append("'");
                    sb.append(str);
                    sb.append("',");
                }
                sb.replace(sb.length() - 1, sb.length(), ")");
                iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        String string = iCursorRawQuery.getString(iCursorRawQuery.getColumnIndex(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key));
                        Map map2 = (Map) map.get(string);
                        if (map2 == null) {
                            map2 = new HashMap();
                            map.put(string, map2);
                        }
                        map2.put(iCursorRawQuery.getString(iCursorRawQuery.getColumnIndex(IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key)), iCursorRawQuery.getString(iCursorRawQuery.getColumnIndex(IIMConversationKvDao.DBConversationKvColumn.COLUMN_VALUE.key)));
                    }
                }
                return map;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc5", "galcon3kv", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationAllKV", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
                return map;
            } finally {
                getIMDBHelper().close(iCursorRawQuery);
            }
        }
        return map;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final Map<String, String> getConversationAllKV(String str) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str)) {
            return map;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from conversation_kv where ");
                sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key);
                sb.append("=?");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null) {
                    int columnIndex = iCursorRawQuery.getColumnIndex(IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key);
                    int columnIndex2 = iCursorRawQuery.getColumnIndex(IIMConversationKvDao.DBConversationKvColumn.COLUMN_VALUE.key);
                    while (iCursorRawQuery.moveToNext()) {
                        map.put(iCursorRawQuery.getString(columnIndex), iCursorRawQuery.getString(columnIndex2));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc5", "gcon3alkv", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationAllKV", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("getConversationSettingInfo", jCurrentTimeMillis);
            return map;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final boolean insertOrUpdateKV(Map<String, List<KvInfo>> map) {
        if (map == null || map.size() == 0) {
            return false;
        }
        ISQLiteDatabase iSQLiteDatabaseStartTransaction = null;
        try {
            try {
                iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("insertOrUpdateKV");
                StringBuilder sb = new StringBuilder();
                sb.append("INSERT OR REPLACE INTO ");
                sb.append("conversation_kv");
                sb.append(" (");
                sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_VALUE.key);
                sb.append(") VALUES ");
                for (Map.Entry<String, List<KvInfo>> entry : map.entrySet()) {
                    if (entry.getValue() != null) {
                        for (KvInfo kvInfo : entry.getValue()) {
                            sb.append("('");
                            sb.append(entry.getKey());
                            sb.append("','");
                            sb.append(kvInfo.key);
                            sb.append("','");
                            sb.append(kvInfo.value);
                            sb.append("'),");
                        }
                    }
                }
                sb.deleteCharAt(sb.length() - 1);
                sb.append(";");
                boolean zExecSQL = getIMDBProxy().execSQL(sb.toString());
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "insertOrUpdateKV", true);
                return zExecSQL;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc5", "insorukv", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMConversationKvDao ");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "insertOrUpdateKV", false);
                return false;
            }
        } catch (Throwable th) {
            getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "insertOrUpdateKV", false);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final List<String> batchGet(List<String> list, String str) throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor = null;
        if (list == null || list.size() <= 0) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("(");
            for (int i = 0; i < list.size(); i++) {
                sb.append("\"");
                sb.append(list.get(i));
                sb.append("\"");
                if (i < list.size() - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            sb.append(")");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("select value from conversation_kv where ");
            sb2.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key);
            sb2.append(" in ");
            sb2.append(sb.toString());
            sb2.append(" AND ");
            sb2.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key);
            sb2.append("=?");
            iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb2), new String[]{str});
            try {
                ArrayList arrayList = new ArrayList();
                if (iCursorRawQuery != null) {
                    int columnIndex = iCursorRawQuery.getColumnIndex(IIMConversationKvDao.DBConversationKvColumn.COLUMN_VALUE.key);
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList.add(iCursorRawQuery.getString(columnIndex));
                    }
                }
                getIMDBHelper().close(iCursorRawQuery);
                return arrayList;
            } catch (Exception e) {
                e = e;
                try {
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc5", "batg", "java/lang/Exception", ProfileManager.VERSION);
                    loge("batchGet", e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
                    getIMDBHelper().close(iCursorRawQuery);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    iCursor = iCursorRawQuery;
                    getIMDBHelper().close(iCursor);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                iCursor = iCursorRawQuery;
                getIMDBHelper().close(iCursor);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final boolean delete(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                boolean zExecSQL = getIMDBProxy().execSQL("delete from conversation_kv where " + IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key + "=\"" + str + "\" AND " + IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key + "=\"" + str2 + "\"");
                if (!zExecSQL) {
                    loge("delete failed:" + str + ", " + str2);
                }
                return zExecSQL;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc5", "del", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMConversationKvDao deleteKey" + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
                return false;
            }
        }
        loge("invalid:" + str + ", " + str2);
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final String get(String str, String str2) throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor = null;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select value from conversation_kv where ");
            sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key);
            sb.append("=? AND ");
            sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key);
            sb.append("=?");
            iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str, str2});
            if (iCursorRawQuery != null) {
                try {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            String string = iCursorRawQuery.getString(iCursorRawQuery.getColumnIndex(IIMConversationKvDao.DBConversationKvColumn.COLUMN_VALUE.key));
                            getIMDBHelper().close(iCursorRawQuery);
                            return string;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc5", "g", "java/lang/Exception", ProfileManager.VERSION);
                        loge(FetchV3Method.METHOD_GET, e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
                        getIMDBHelper().close(iCursorRawQuery);
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    iCursor = iCursorRawQuery;
                    getIMDBHelper().close(iCursor);
                    throw th;
                }
            }
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            getIMDBHelper().close(iCursor);
            throw th;
        }
        getIMDBHelper().close(iCursorRawQuery);
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final boolean insertOrUpdateKV(String str, List<KvInfo> list) {
        if (TextUtils.isEmpty(str) || C20449814tJ.LIZ(list)) {
            return false;
        }
        ISQLiteDatabase iSQLiteDatabaseStartTransaction = null;
        try {
            try {
                iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("insertOrUpdateKV");
                StringBuilder sb = new StringBuilder();
                sb.append("INSERT OR REPLACE INTO ");
                sb.append("conversation_kv");
                sb.append(" (");
                sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_VALUE.key);
                sb.append(") VALUES ");
                for (KvInfo kvInfo : list) {
                    sb.append("('");
                    sb.append(str);
                    sb.append("','");
                    sb.append(kvInfo.key);
                    sb.append("','");
                    sb.append(kvInfo.value);
                    sb.append("'),");
                }
                sb.deleteCharAt(sb.length() - 1);
                sb.append(";");
                boolean zExecSQL = getIMDBProxy().execSQL(sb.toString());
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "insertOrUpdateKV", true);
                return zExecSQL;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc5", "insorukv", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMConversationKvDao ");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "insertOrUpdateKV", false);
                return false;
            }
        } catch (Throwable th) {
            getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "insertOrUpdateKV", false);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final int insertOrUpdateKV(String str, Map<String, String> map) {
        int iInsertOrUpdateKV;
        int i = 0;
        if (map == null) {
            return 0;
        }
        if (TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertOrUpdate params map invalid, cid:");
            sb.append(str);
            sb.append(", map:");
            sb.append(map);
            loge(StringBuilderCache.release(sb));
            return 0;
        }
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (TextUtils.isEmpty(key)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("insertOrUpdate map invalid, cid:");
                    sb2.append(str);
                    sb2.append(", key: null");
                    loge(StringBuilderCache.release(sb2));
                } else {
                    if (TextUtils.isEmpty(value)) {
                        iInsertOrUpdateKV = delete(str, key);
                    } else {
                        iInsertOrUpdateKV = insertOrUpdateKV(str, key, value);
                    }
                    i += iInsertOrUpdateKV;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc5", "insorukv", "java/lang/Exception", ProfileManager.VERSION);
            loge("IMConversationKvDao ");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            getIMMonitor().monitorException2(getSdkContext(), e);
        }
        return i;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final boolean insertOrUpdate(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            return delete(str, str2);
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key, str);
            contentValues.put(IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key, str2);
            contentValues.put(IIMConversationKvDao.DBConversationKvColumn.COLUMN_VALUE.key, str3);
            long jReplace = getIMDBProxy().replace("conversation_kv", null, contentValues);
            if (jReplace < 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMConversationKvDao insertOrUpdate failed, cid:");
                sb.append(str);
                sb.append(", key:");
                sb.append(str2);
                sb.append(", value:");
                sb.append(str3);
                sb.append(", result:");
                sb.append(jReplace);
                loge(StringBuilderCache.release(sb));
            } else if (jReplace > 0) {
                return true;
            }
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMConversationKvDao insertOrUpdate params invalid, cid:");
        sb2.append(str);
        sb2.append(", key:");
        sb2.append(str2);
        loge(StringBuilderCache.release(sb2));
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final boolean insertOrUpdateKV(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            return delete(str, str2);
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key, str);
            contentValues.put(IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key, str2);
            contentValues.put(IIMConversationKvDao.DBConversationKvColumn.COLUMN_VALUE.key, str3);
            long jReplace = getIMDBProxy().replace("conversation_kv", null, contentValues);
            if (jReplace < 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insertOrUpdate failed, cid:");
                sb.append(str);
                sb.append(", key:");
                sb.append(str2);
                sb.append(", value:");
                sb.append(str3);
                sb.append(", result:");
                sb.append(jReplace);
                loge(StringBuilderCache.release(sb));
            } else if (jReplace > 0) {
                return true;
            }
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("insertOrUpdate params invalid, cid:");
        sb2.append(str);
        sb2.append(", key:");
        sb2.append(str2);
        loge(StringBuilderCache.release(sb2));
        return false;
    }
}
