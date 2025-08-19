package X;

import android.content.ContentValues;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.ConversationCoreInfoQueryResult;
import com.bytedance.im.core.dependency.dao.IIMConversationCoreDao;
import com.bytedance.im.core.internal.db.base.IIMDBProxy;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationBaseInfo;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.AbsDaoProvider;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationDao;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.14t2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20448114t2 extends AbsDaoProvider implements IIMConversationCoreDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final /* synthetic */ ConversationCoreInfoQueryResult LJLLJ(List list, boolean z) {
        return IIMConversationCoreDao.CC.$default$getCoreInfoMapForConversationList(this, list, z);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final void buildIndex() {
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final /* synthetic */ TableSchema getTableSchema() {
        return IIMConversationCoreDao.CC.$default$getTableSchema(this);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("create table if not exists conversation_core (");
        for (IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn : IIMConversationCoreDao.DBConversationCoreColumn.values()) {
            sb.append(dBConversationCoreColumn.key);
            sb.append(" ");
            sb.append(dBConversationCoreColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string.substring(0, string.length() - 1));
        sb2.append(");");
        return StringBuilderCache.release(sb2);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final List<String> getCreatorInvalidConIds() throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder("select ");
            IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID;
            sb.append(dBConversationCoreColumn.key);
            sb.append(" from conversation_core where ");
            sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATOR_UID.key);
            sb.append("<0 and ");
            sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ICON.key);
            sb.append(" is not null ");
            iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
            if (iCursorRawQuery != null) {
                try {
                    try {
                        int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationCoreColumn.key);
                        ArrayList arrayList = new ArrayList();
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(iCursorRawQuery.getString(columnIndex));
                        }
                        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                        return arrayList;
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc8", "gcre2inv4con37ids", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMConversationCoreDao getCreatorInvalidConIds " + e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
                        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                        return null;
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
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final void updateCreatorUid() throws Throwable {
        Map<String, Long> conversationIds = ((IMConversationDao) this.b.getValue()).getConversationIds(IMEnum.ConversationType.GROUP_CHAT);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("groupConId: ");
        sb.append(conversationIds);
        logi(StringBuilderCache.release(sb));
        if (conversationIds == null) {
            return;
        }
        HashMap map = (HashMap) conversationIds;
        if (map.isEmpty()) {
            getSPUtils().setConCoreInfoCreatorUpdated(true);
            return;
        }
        List<String> creatorInvalidConIds = getCreatorInvalidConIds();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("invalidConIds: ");
        sb2.append(creatorInvalidConIds);
        logi(StringBuilderCache.release(sb2));
        if (creatorInvalidConIds == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) creatorInvalidConIds;
        if (arrayList.isEmpty()) {
            getSPUtils().setConCoreInfoCreatorUpdated(true);
            return;
        }
        ArrayList arrayList2 = null;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Long l = (Long) entry.getValue();
            if (arrayList.contains(str)) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(new ConversationBaseInfo(str, l.longValue(), IMEnum.ConversationType.GROUP_CHAT));
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("conBaseInfoList: ");
        sb3.append(arrayList2);
        logi(StringBuilderCache.release(sb3));
        getIMHandlerService().sendPullConversationInfoListRequest(0, arrayList2, new IRequestListener<List<Conversation>>() { // from class: X.14s3
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                C20448114t2 c20448114t2 = this.a;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("updateCreatorUid onFailure: ");
                sb4.append(iMError);
                c20448114t2.loge(StringBuilderCache.release(sb4));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(List<Conversation> list) {
                C20448114t2 c20448114t2 = this.a;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("result: ");
                sb4.append(list);
                c20448114t2.logi(StringBuilderCache.release(sb4));
                this.a.getSPUtils().setConCoreInfoCreatorUpdated(true);
            }
        });
    }

    public C20448114t2(IIMSdkClientInternal iIMSdkClientInternal) {
        super(iIMSdkClientInternal);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final ConversationCoreInfo get(String str) throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor = null;
        conversationCoreInfoT3 = null;
        conversationCoreInfoT3 = null;
        conversationCoreInfoT3 = null;
        ConversationCoreInfo conversationCoreInfoT3 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select * from conversation_core where ");
            sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
            sb.append("=?");
            iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
            if (iCursorRawQuery != null) {
                try {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            conversationCoreInfoT3 = t3(iCursorRawQuery);
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc8", "g", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMConversationCoreDao getByMessage ", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
                        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                        getReportManager().reportDBCost("getConversationCoreInfo", jCurrentTimeMillis);
                        return conversationCoreInfoT3;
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
        getReportManager().reportDBCost("getConversationCoreInfo", jCurrentTimeMillis);
        return conversationCoreInfoT3;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final List<ConversationCoreInfo> getAll(List<String> list) {
        List<ConversationCoreInfo> arrayList = new ArrayList<>();
        if (list.isEmpty()) {
            return arrayList;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT * FROM ");
                sb.append("conversation_core");
                sb.append(" WHERE ");
                sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
                sb.append(" IN (");
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    sb.append(it.next());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.deleteCharAt(sb.length() - 1);
                sb.append(")");
                iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                arrayList = u3(iCursorRawQuery);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc8", "gal", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMConversationCoreDao getByMessage ", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final String getConsultConversationId(String str) {
        String strW3;
        ICursor iCursorRawQuery = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select ");
                sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
                sb.append(", ");
                sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key);
                sb.append(" from ");
                sb.append("conversation_core");
                sb.append(" where ");
                sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_OWNER_ID.key);
                sb.append("=?");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{String.valueOf(getUid())});
                strW3 = w3(iCursorRawQuery, str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc8", "gcon24con3id", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConsultConversationId ", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
                getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                strW3 = "";
            }
            getReportManager().reportDBCost("getConsultConversationId", jCurrentTimeMillis);
            return strW3;
        } finally {
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final Map<String, ConversationCoreInfo> getCoreInfoMap(List<String> list) {
        if (list.size() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        int i = getOptions().optimizeConvListPullConfig.batchQueryEnableAndQueryLimit;
        String str = "select * from conversation_core where " + IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key + " in (";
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
                        v3(iCursorRawQuery, map);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc8", "gcorima", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMConversationCoreDao getCoreInfoMap ", e);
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

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final boolean insertOrUpdate(ConversationCoreInfo conversationCoreInfo) throws Throwable {
        ISQLiteStatement iSQLiteStatement;
        ISQLiteDatabase iSQLiteDatabaseStartTransaction;
        boolean z = false;
        if (conversationCoreInfo == null || TextUtils.isEmpty(conversationCoreInfo.getConversationId())) {
            return false;
        }
        ISQLiteDatabase iSQLiteDatabase = null;
        iSQLiteStatementCompileStatement = null;
        iSQLiteStatementCompileStatement = null;
        iSQLiteStatementCompileStatement = null;
        ISQLiteStatement iSQLiteStatementCompileStatement = null;
        iSQLiteDatabase = null;
        try {
            if (getOptions().optOfflineMsgPullCost) {
                iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMConversationCoreDao .insertOrUpdate");
                try {
                    if (getIMDBProxy().replace("conversation_core", null, s3(conversationCoreInfo)) > 0) {
                        z = true;
                    }
                    getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationCoreDao .insertOrUpdate", true);
                    getIMDbHelperMultiInstanceExt().close(iSQLiteStatementCompileStatement);
                    return z;
                } catch (Exception e) {
                    e = e;
                    iSQLiteStatement = null;
                    iSQLiteDatabase = iSQLiteDatabaseStartTransaction;
                    try {
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc8", "insoru", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMConversationCoreDao insertOrUpdate ", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
                        getIMDBProxy().endTransaction2(iSQLiteDatabase, "IMConversationCoreDao .insertOrUpdate", false);
                        getIMDbHelperMultiInstanceExt().close(iSQLiteStatement);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    iSQLiteStatement = null;
                    iSQLiteDatabase = iSQLiteDatabaseStartTransaction;
                }
            } else {
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                sb.append(" replace into conversation_core(");
                for (IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn : IIMConversationCoreDao.DBConversationCoreColumn.values()) {
                    sb.append(dBConversationCoreColumn.key);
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
                String strRelease = StringBuilderCache.release(sb3);
                iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMConversationCoreDao .insertOrUpdate");
                try {
                    iSQLiteStatementCompileStatement = getIMDBProxy().compileStatement(strRelease);
                    r3(iSQLiteStatementCompileStatement, conversationCoreInfo);
                    if (iSQLiteStatementCompileStatement != null) {
                        if (iSQLiteStatementCompileStatement.executeUpdateDelete() > 0) {
                            z = true;
                        }
                    }
                    getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationCoreDao .insertOrUpdate", true);
                    getIMDbHelperMultiInstanceExt().close(iSQLiteStatementCompileStatement);
                    return z;
                } catch (Exception e2) {
                    e = e2;
                    iSQLiteStatement = iSQLiteStatementCompileStatement;
                    iSQLiteDatabase = iSQLiteDatabaseStartTransaction;
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc8", "insoru", "java/lang/Exception", ProfileManager.VERSION);
                    loge("IMConversationCoreDao insertOrUpdate ", e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
                    getIMDBProxy().endTransaction2(iSQLiteDatabase, "IMConversationCoreDao .insertOrUpdate", false);
                    getIMDbHelperMultiInstanceExt().close(iSQLiteStatement);
                    return false;
                } catch (Throwable th3) {
                    th = th3;
                    iSQLiteStatement = iSQLiteStatementCompileStatement;
                    iSQLiteDatabase = iSQLiteDatabaseStartTransaction;
                }
            }
        } catch (Exception e3) {
            e = e3;
            iSQLiteStatement = null;
        } catch (Throwable th4) {
            th = th4;
            iSQLiteStatement = null;
        }
        getIMDBProxy().endTransaction2(iSQLiteDatabase, "IMConversationCoreDao .insertOrUpdate", false);
        getIMDbHelperMultiInstanceExt().close(iSQLiteStatement);
        throw th;
    }

    public final ContentValues s3(ConversationCoreInfo conversationCoreInfo) {
        if (conversationCoreInfo == null) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key, getCommonUtil().getSafeString(conversationCoreInfo.getConversationId()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_VERSION.key, Long.valueOf(conversationCoreInfo.getVersion()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NAME.key, getCommonUtil().getSafeString(conversationCoreInfo.getName()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_DESC.key, getCommonUtil().getSafeString(conversationCoreInfo.getDesc()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ICON.key, getCommonUtil().getSafeString(conversationCoreInfo.getIcon()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NOTICE.key, getCommonUtil().getSafeString(conversationCoreInfo.getNotice()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_OWNER_ID.key, Long.valueOf(conversationCoreInfo.getOwner()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SEC_OWNER.key, getCommonUtil().getSafeString(conversationCoreInfo.getSecOwner()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT.key, Integer.valueOf(conversationCoreInfo.getSilent()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_NORMAL_ONLY.key, Integer.valueOf(conversationCoreInfo.getSilentNormalOnly()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_MODE.key, Integer.valueOf(conversationCoreInfo.getMode()));
        if (getOptions().serializeExtOpt) {
            contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key, getCommonUtil().getSafeString(conversationCoreInfo.getExtStrOpt()));
        } else {
            contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key, getCommonUtil().getSafeString(conversationCoreInfo.getExtStr()));
        }
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATOR_UID.key, Long.valueOf(conversationCoreInfo.getCreatorUid()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATE_TIME.key, Long.valueOf(conversationCoreInfo.getCreateTime()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_SOURCE.key, Integer.valueOf(conversationCoreInfo.getSilentSource()));
        contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_UTIL_TIME.key, Long.valueOf(conversationCoreInfo.getSilentUtilTime()));
        return contentValues;
    }

    public final ConversationCoreInfo t3(ICursor iCursor) {
        ConversationCoreInfo conversationCoreInfo = new ConversationCoreInfo();
        conversationCoreInfo.setConversationId(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key)));
        conversationCoreInfo.setVersion(iCursor.getLong(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_VERSION.key)));
        conversationCoreInfo.setName(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NAME.key)));
        conversationCoreInfo.setIcon(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ICON.key)));
        conversationCoreInfo.setDesc(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_DESC.key)));
        conversationCoreInfo.setNotice(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NOTICE.key)));
        conversationCoreInfo.setOwner(iCursor.getLong(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_OWNER_ID.key)));
        conversationCoreInfo.setSecOwner(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SEC_OWNER.key)));
        conversationCoreInfo.setSilent(iCursor.getInt(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT.key)));
        conversationCoreInfo.setSilentNormalOnly(iCursor.getInt(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_NORMAL_ONLY.key)));
        conversationCoreInfo.setMode(iCursor.getInt(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_MODE.key)));
        if (getOptions().serializeExtOpt) {
            conversationCoreInfo.setExtStrOpt(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key)));
        } else {
            conversationCoreInfo.setExtStr(iCursor.getString(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key)));
        }
        conversationCoreInfo.setCreatorUid(iCursor.getLong(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATOR_UID.key)));
        conversationCoreInfo.setCreateTime(iCursor.getLong(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATE_TIME.key)));
        conversationCoreInfo.setSilentSource(iCursor.getInt(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_SOURCE.key)));
        conversationCoreInfo.setSilentUtilTime(iCursor.getLong(iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_UTIL_TIME.key)));
        return conversationCoreInfo;
    }

    public final List<ConversationCoreInfo> u3(ICursor iCursor) {
        if (iCursor == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int columnIndex = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
        int columnIndex2 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_VERSION.key);
        int columnIndex3 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NAME.key);
        int columnIndex4 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ICON.key);
        int columnIndex5 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_DESC.key);
        int columnIndex6 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NOTICE.key);
        int columnIndex7 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_OWNER_ID.key);
        int columnIndex8 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SEC_OWNER.key);
        int columnIndex9 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT.key);
        int columnIndex10 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_NORMAL_ONLY.key);
        int columnIndex11 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_MODE.key);
        int columnIndex12 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key);
        int columnIndex13 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATOR_UID.key);
        int columnIndex14 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATE_TIME.key);
        int columnIndex15 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_SOURCE.key);
        int columnIndex16 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_UTIL_TIME.key);
        while (iCursor.moveToNext()) {
            ConversationCoreInfo conversationCoreInfo = new ConversationCoreInfo();
            conversationCoreInfo.setConversationId(iCursor.getString(columnIndex));
            conversationCoreInfo.setVersion(iCursor.getLong(columnIndex2));
            conversationCoreInfo.setName(iCursor.getString(columnIndex3));
            conversationCoreInfo.setIcon(iCursor.getString(columnIndex4));
            conversationCoreInfo.setDesc(iCursor.getString(columnIndex5));
            conversationCoreInfo.setNotice(iCursor.getString(columnIndex6));
            conversationCoreInfo.setOwner(iCursor.getLong(columnIndex7));
            conversationCoreInfo.setSecOwner(iCursor.getString(columnIndex8));
            conversationCoreInfo.setSilent(iCursor.getInt(columnIndex9));
            conversationCoreInfo.setSilentNormalOnly(iCursor.getInt(columnIndex10));
            conversationCoreInfo.setMode(iCursor.getInt(columnIndex11));
            if (getOptions().serializeExtOpt) {
                conversationCoreInfo.setExtStrOpt(iCursor.getString(columnIndex12));
            } else {
                conversationCoreInfo.setExtStr(iCursor.getString(columnIndex12));
            }
            conversationCoreInfo.setCreatorUid(iCursor.getLong(columnIndex13));
            conversationCoreInfo.setCreateTime(iCursor.getLong(columnIndex14));
            conversationCoreInfo.setSilentSource(iCursor.getInt(columnIndex15));
            conversationCoreInfo.setSilentUtilTime(iCursor.getLong(columnIndex16));
            arrayList.add(conversationCoreInfo);
        }
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final boolean delete(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
        sb.append("=?");
        return iMDBProxy.delete("conversation_core", StringBuilderCache.release(sb), new String[]{str});
    }

    public final String w3(ICursor iCursor, String str) {
        if (iCursor == null) {
            return "";
        }
        int columnIndex = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
        int columnIndex2 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key);
        while (iCursor.moveToNext()) {
            Map<String, String> mapConvertMap = GsonUtil.convertMap(iCursor.getString(columnIndex2));
            if (mapConvertMap != null && str.equals(mapConvertMap.get("a:s_service_provider_uid"))) {
                return iCursor.getString(columnIndex);
            }
        }
        return "";
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final boolean LJJJJJL(String str, ConversationCoreInfo conversationCoreInfo) {
        if (TextUtils.isEmpty(str) || conversationCoreInfo == null) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        if (getOptions().serializeExtOpt) {
            contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key, conversationCoreInfo.getExtStrOpt());
        } else {
            contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key, conversationCoreInfo.getExtStr());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
        sb.append("=?");
        if (getIMDBProxy().update("conversation_core", contentValues, StringBuilderCache.release(sb), new String[]{str}) <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationCoreDao
    public final boolean updateName(String str, String str2) {
        boolean z = false;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateName:");
            sb.append(str);
            sb.append(", ");
            sb.append(str2);
            logi(StringBuilderCache.release(sb));
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NAME.key, str2);
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
                sb2.append("=?");
                if (iMDBProxy.update("conversation_core", contentValues, StringBuilderCache.release(sb2), new String[]{str}) > 0) {
                    z = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc8", "una", "java/lang/Exception", ProfileManager.VERSION);
                loge("updateName error", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("updateName:");
            sb3.append(z);
            logi(StringBuilderCache.release(sb3));
        }
        return z;
    }

    public final void r3(ISQLiteStatement iSQLiteStatement, ConversationCoreInfo conversationCoreInfo) {
        if (iSQLiteStatement != null && conversationCoreInfo != null) {
            iSQLiteStatement.clearBindings();
            iSQLiteStatement.bindString(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.ordinal() + 1, getCommonUtil().getSafeString(conversationCoreInfo.getConversationId()));
            iSQLiteStatement.bindLong(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_VERSION.ordinal() + 1, conversationCoreInfo.getVersion());
            iSQLiteStatement.bindString(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NAME.ordinal() + 1, getCommonUtil().getSafeString(conversationCoreInfo.getName()));
            iSQLiteStatement.bindString(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ICON.ordinal() + 1, getCommonUtil().getSafeString(conversationCoreInfo.getIcon()));
            iSQLiteStatement.bindString(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_DESC.ordinal() + 1, getCommonUtil().getSafeString(conversationCoreInfo.getDesc()));
            iSQLiteStatement.bindString(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NOTICE.ordinal() + 1, getCommonUtil().getSafeString(conversationCoreInfo.getNotice()));
            iSQLiteStatement.bindLong(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_OWNER_ID.ordinal() + 1, conversationCoreInfo.getOwner());
            iSQLiteStatement.bindString(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SEC_OWNER.ordinal() + 1, getCommonUtil().getSafeString(conversationCoreInfo.getSecOwner()));
            iSQLiteStatement.bindLong(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT.ordinal() + 1, conversationCoreInfo.getSilent());
            iSQLiteStatement.bindLong(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_NORMAL_ONLY.ordinal() + 1, conversationCoreInfo.getSilentNormalOnly());
            iSQLiteStatement.bindLong(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_MODE.ordinal() + 1, conversationCoreInfo.getMode());
            if (getOptions().serializeExtOpt) {
                iSQLiteStatement.bindString(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.ordinal() + 1, getCommonUtil().getSafeString(conversationCoreInfo.getExtStrOpt()));
            } else {
                iSQLiteStatement.bindString(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.ordinal() + 1, getCommonUtil().getSafeString(conversationCoreInfo.getExtStr()));
            }
            iSQLiteStatement.bindLong(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATOR_UID.ordinal() + 1, conversationCoreInfo.getCreatorUid());
            iSQLiteStatement.bindLong(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATE_TIME.ordinal() + 1, conversationCoreInfo.getCreateTime());
            iSQLiteStatement.bindLong(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_SOURCE.ordinal() + 1, conversationCoreInfo.getSilentSource());
            iSQLiteStatement.bindLong(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_UTIL_TIME.ordinal() + 1, conversationCoreInfo.getSilentUtilTime());
        }
    }

    public final void v3(ICursor iCursor, Map<String, ConversationCoreInfo> map) {
        if (iCursor == null) {
            return;
        }
        int columnIndex = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
        int columnIndex2 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_VERSION.key);
        int columnIndex3 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NAME.key);
        int columnIndex4 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ICON.key);
        int columnIndex5 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_DESC.key);
        int columnIndex6 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_NOTICE.key);
        int columnIndex7 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_OWNER_ID.key);
        int columnIndex8 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SEC_OWNER.key);
        int columnIndex9 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT.key);
        int columnIndex10 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_NORMAL_ONLY.key);
        int columnIndex11 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_MODE.key);
        int columnIndex12 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT.key);
        int columnIndex13 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATOR_UID.key);
        int columnIndex14 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_CREATE_TIME.key);
        int columnIndex15 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_SOURCE.key);
        int columnIndex16 = iCursor.getColumnIndex(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_SILENT_UTIL_TIME.key);
        while (iCursor.moveToNext()) {
            ConversationCoreInfo conversationCoreInfo = new ConversationCoreInfo();
            String string = iCursor.getString(columnIndex);
            conversationCoreInfo.setConversationId(string);
            conversationCoreInfo.setVersion(iCursor.getLong(columnIndex2));
            conversationCoreInfo.setName(iCursor.getString(columnIndex3));
            conversationCoreInfo.setIcon(iCursor.getString(columnIndex4));
            conversationCoreInfo.setDesc(iCursor.getString(columnIndex5));
            conversationCoreInfo.setNotice(iCursor.getString(columnIndex6));
            conversationCoreInfo.setOwner(iCursor.getLong(columnIndex7));
            conversationCoreInfo.setSecOwner(iCursor.getString(columnIndex8));
            conversationCoreInfo.setSilent(iCursor.getInt(columnIndex9));
            conversationCoreInfo.setSilentNormalOnly(iCursor.getInt(columnIndex10));
            conversationCoreInfo.setMode(iCursor.getInt(columnIndex11));
            if (getOptions().serializeExtOpt) {
                conversationCoreInfo.setExtStrOpt(iCursor.getString(columnIndex12));
            } else {
                conversationCoreInfo.setExtStr(iCursor.getString(columnIndex12));
            }
            conversationCoreInfo.setCreatorUid(iCursor.getLong(columnIndex13));
            conversationCoreInfo.setCreateTime(iCursor.getLong(columnIndex14));
            conversationCoreInfo.setSilentSource(iCursor.getInt(columnIndex15));
            conversationCoreInfo.setSilentUtilTime(iCursor.getLong(columnIndex16));
            ((HashMap) map).put(string, conversationCoreInfo);
        }
    }
}
