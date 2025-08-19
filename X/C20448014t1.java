package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.ConversationSettingInfoQueryResult;
import com.bytedance.im.core.dependency.dao.IIMConversationSettingDao;
import com.bytedance.im.core.internal.db.base.IIMDBProxy;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.AbsDaoProvider;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.14t1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20448014t1 extends AbsDaoProvider implements IIMConversationSettingDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSettingDao
    public final /* synthetic */ ConversationSettingInfoQueryResult LLLIIII(List list, boolean z) {
        return IIMConversationSettingDao.CC.$default$getSettingInfoMapForConversationList(this, list, z);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSettingDao
    public final /* synthetic */ TableSchema getTableSchema() {
        return IIMConversationSettingDao.CC.$default$getTableSchema(this);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSettingDao
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("create table if not exists conversation_setting (");
        for (IIMConversationSettingDao.DBConversationSettingColumn dBConversationSettingColumn : IIMConversationSettingDao.DBConversationSettingColumn.values()) {
            sb.append(dBConversationSettingColumn.key);
            sb.append(" ");
            sb.append(dBConversationSettingColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string.substring(0, string.length() - 1));
        sb2.append(");");
        return StringBuilderCache.release(sb2);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSettingDao
    public final boolean hasLocalMuteConversations() {
        boolean z = false;
        ICursor iCursorRawQuery = null;
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery(O.C("SELECT ", IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key, " FROM conversation_setting WHERE ", IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.key, " = 1 LIMIT 1"), null);
                if (iCursorRawQuery != null) {
                    if (iCursorRawQuery.getCount() > 0) {
                        z = true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc15", "halocmutcon16", "java/lang/Exception", ProfileManager.VERSION);
                loge("hasLocalMuteConversations ", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return z;
        } finally {
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        }
    }

    public C20448014t1(IIMSdkClientInternal iIMSdkClientInternal) {
        super(iIMSdkClientInternal);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSettingDao
    public final boolean delete(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
        sb.append("=?");
        return iMDBProxy.delete("conversation_setting", StringBuilderCache.release(sb), new String[]{str});
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSettingDao
    public final ConversationSettingInfo get(String str) throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor = null;
        conversationSettingInfoS3 = null;
        conversationSettingInfoS3 = null;
        conversationSettingInfoS3 = null;
        ConversationSettingInfo conversationSettingInfoS3 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select * from conversation_setting where ");
            sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
            sb.append("=?");
            iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
            if (iCursorRawQuery != null) {
                try {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            conversationSettingInfoS3 = s3(iCursorRawQuery);
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc15", "g", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMConversationSettingDao getByMessage ", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
                        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                        getReportManager().reportDBCost("getConversationSettingInfo", jCurrentTimeMillis);
                        return conversationSettingInfoS3;
                    }
                } catch (Throwable th) {
                    th = th;
                    iCursor = iCursorRawQuery;
                    getIMDbHelperMultiInstanceExt().close(iCursor);
                    throw th;
                }
            }
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            getIMDbHelperMultiInstanceExt().close(iCursor);
            throw th;
        }
        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        getReportManager().reportDBCost("getConversationSettingInfo", jCurrentTimeMillis);
        return conversationSettingInfoS3;
    }

    public final ConversationSettingInfo s3(ICursor iCursor) {
        ConversationSettingInfo conversationSettingInfo = new ConversationSettingInfo();
        conversationSettingInfo.setConversationId(iCursor.getString(iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key)));
        conversationSettingInfo.setVersion(iCursor.getLong(iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_VERSION.key)));
        conversationSettingInfo.setStickTop(iCursor.getInt(iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_STICK_TOP.key)));
        conversationSettingInfo.setMute(iCursor.getInt(iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.key)));
        if (getOptions().serializeExtOpt) {
            conversationSettingInfo.setExtStrOpt(iCursor.getString(iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_EXT.key)));
        } else {
            conversationSettingInfo.setExtStr(iCursor.getString(iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_EXT.key)));
        }
        conversationSettingInfo.setFavor(iCursor.getInt(iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_FAVORITE.key)));
        return conversationSettingInfo;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSettingDao
    public final Map<String, ConversationSettingInfo> getSettingInfoMap(List<String> list) {
        if (list.size() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        int i = getOptions().optimizeConvListPullConfig.batchQueryEnableAndQueryLimit;
        String str = "select * from conversation_setting where " + IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key + " in (";
        StringBuilder sb = new StringBuilder(str);
        ICursor iCursorRawQuery = null;
        int i2 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (i2 != i - 1 && i3 != list.size() - 1) {
                i2++;
                sb.append("'");
                sb.append(list.get(i3));
                sb.append("',");
            } else {
                sb.append("'");
                sb.append(list.get(i3));
                sb.append("')");
                try {
                    try {
                        iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                        t3(iCursorRawQuery, map);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc15", "gsetima", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMConversationSettingDao getSettingInfoMap ", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
                    }
                    getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                    sb = new StringBuilder(str);
                    i2 = 0;
                } catch (Throwable th) {
                    getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                    throw th;
                }
            }
        }
        return map;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSettingDao
    public final boolean insertOrUpdate(ConversationSettingInfo conversationSettingInfo) {
        boolean z = false;
        if (conversationSettingInfo == null || TextUtils.isEmpty(conversationSettingInfo.getConversationId())) {
            return false;
        }
        ISQLiteStatement iSQLiteStatementCompileStatement = null;
        try {
            try {
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                sb.append(" replace into conversation_setting(");
                for (IIMConversationSettingDao.DBConversationSettingColumn dBConversationSettingColumn : IIMConversationSettingDao.DBConversationSettingColumn.values()) {
                    sb.append(dBConversationSettingColumn.key);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb2.append("?,");
                }
                String string = sb.toString();
                String string2 = sb2.toString();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(string.substring(0, string.length() - 1));
                sb3.append(") values (");
                sb3.append(string2.substring(0, string2.length() - 1));
                sb3.append(");");
                iSQLiteStatementCompileStatement = getIMDBProxy().compileStatement(StringBuilderCache.release(sb3));
                r3(iSQLiteStatementCompileStatement, conversationSettingInfo);
                if (iSQLiteStatementCompileStatement.executeUpdateDelete() > 0) {
                    z = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc15", "insoru", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMConversationSettingDao insertOrUpdate", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMDBProxy().monitorDBException(iSQLiteStatementCompileStatement, e);
            }
            return z;
        } finally {
            getIMDbHelperMultiInstanceExt().close(iSQLiteStatementCompileStatement);
        }
    }

    public final void t3(ICursor iCursor, Map<String, ConversationSettingInfo> map) {
        if (iCursor == null) {
            return;
        }
        int columnIndex = iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
        int columnIndex2 = iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_VERSION.key);
        int columnIndex3 = iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_STICK_TOP.key);
        int columnIndex4 = iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.key);
        int columnIndex5 = iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_EXT.key);
        int columnIndex6 = iCursor.getColumnIndex(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_FAVORITE.key);
        while (iCursor.moveToNext()) {
            ConversationSettingInfo conversationSettingInfo = new ConversationSettingInfo();
            String string = iCursor.getString(columnIndex);
            conversationSettingInfo.setConversationId(string);
            conversationSettingInfo.setVersion(iCursor.getLong(columnIndex2));
            conversationSettingInfo.setStickTop(iCursor.getInt(columnIndex3));
            conversationSettingInfo.setMute(iCursor.getInt(columnIndex4));
            if (getOptions().serializeExtOpt) {
                conversationSettingInfo.setExtStrOpt(iCursor.getString(columnIndex5));
            } else {
                conversationSettingInfo.setExtStr(iCursor.getString(columnIndex5));
            }
            conversationSettingInfo.setFavor(iCursor.getInt(columnIndex6));
            ((HashMap) map).put(string, conversationSettingInfo);
        }
    }

    public final void r3(ISQLiteStatement iSQLiteStatement, ConversationSettingInfo conversationSettingInfo) {
        if (iSQLiteStatement != null && conversationSettingInfo != null) {
            iSQLiteStatement.clearBindings();
            iSQLiteStatement.bindString(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.ordinal() + 1, getCommonUtil().getSafeString(conversationSettingInfo.getConversationId()));
            iSQLiteStatement.bindLong(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_VERSION.ordinal() + 1, conversationSettingInfo.getVersion());
            iSQLiteStatement.bindLong(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_STICK_TOP.ordinal() + 1, conversationSettingInfo.getStickTop());
            iSQLiteStatement.bindLong(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.ordinal() + 1, conversationSettingInfo.getMute());
            if (getOptions().serializeExtOpt) {
                iSQLiteStatement.bindString(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_EXT.ordinal() + 1, getCommonUtil().getSafeString(conversationSettingInfo.getExtStrOpt()));
            } else {
                iSQLiteStatement.bindString(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_EXT.ordinal() + 1, getCommonUtil().getSafeString(conversationSettingInfo.getExtStr()));
            }
            iSQLiteStatement.bindLong(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_FAVORITE.ordinal() + 1, conversationSettingInfo.getFavor());
        }
    }
}
