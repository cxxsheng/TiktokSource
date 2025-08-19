package X;

import android.content.ContentValues;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMMentionDao;
import com.bytedance.im.core.internal.db.base.IIMDBProxy;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.AbsDaoProvider;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMMsgDao;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.14tC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20449114tC extends AbsDaoProvider implements IIMMentionDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    public final int LJIIL() {
        return 0;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    public final /* synthetic */ Map LLILZ(List list, Map map, boolean z) {
        return IIMMentionDao.CC.$default$getUnreadSelfMentionedForConversationList(this, list, map, z);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    public final /* synthetic */ TableSchema getTableSchema() {
        return IIMMentionDao.CC.$default$getTableSchema(this);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS mention(");
        for (IIMMentionDao.DBMentionColumn dBMentionColumn : IIMMentionDao.DBMentionColumn.values()) {
            sb.append(dBMentionColumn.key);
            sb.append(" ");
            sb.append(dBMentionColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string.substring(0, string.length() - 1));
        sb2.append(");");
        return StringBuilderCache.release(sb2);
    }

    public C20449114tC(IIMSdkClientInternal iIMSdkClientInternal) {
        super(iIMSdkClientInternal);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    public final boolean delete(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IIMMentionDao.DBMentionColumn.COLUMN_UUID.key);
        sb.append("=?");
        return iMDBProxy.delete("mention", StringBuilderCache.release(sb), new String[]{str});
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    public final boolean deleteAll(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID.key);
        sb.append("=?");
        return iMDBProxy.delete("mention", StringBuilderCache.release(sb), new String[]{str});
    }

    public final boolean t3(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String strValueOf = String.valueOf(getUid());
        for (String str2 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            if (strValueOf.equals(str2) || "0".equals(str2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    public final boolean deleteAll(List<String> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            sb.append('\"');
            sb.append(str);
            sb.append("\",");
        }
        String string = sb.toString();
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("delete from mention where ");
        sb2.append(IIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID.key);
        sb2.append(" in (");
        sb2.append(string.substring(0, string.length() - 1));
        sb2.append(")");
        return iMDBProxy.execSQL(StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    public final boolean deleteAllMessage(List<String> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            sb.append('\"');
            sb.append(str);
            sb.append("\",");
        }
        String string = sb.toString();
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("delete from mention where ");
        sb2.append(IIMMentionDao.DBMentionColumn.COLUMN_UUID.key);
        sb2.append(" in (");
        sb2.append(string.substring(0, string.length() - 1));
        sb2.append(")");
        return iMDBProxy.execSQL(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00d0 A[PHI: r5
      0x00d0: PHI (r5v3 com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement) = 
      (r5v2 com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement)
      (r5v0 com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement)
     binds: [B:20:0x00ad, B:12:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean upsert(com.bytedance.im.core.model.Message r11) {
        /*
            r10 = this;
            boolean r0 = r11.isSelf()
            r9 = 1
            if (r0 == 0) goto L8
            return r9
        L8:
            boolean r0 = r11.isBeenMentionedAnyway()
            if (r0 != 0) goto Lf
            return r9
        Lf:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            long r0 = r10.getUid()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r4.add(r0)
            r5 = 0
            r6 = 0
            com.bytedance.im.core.client.IMOptions r0 = r10.getOptions()     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            boolean r0 = r0.optOfflineMsgPullCost     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            if (r0 == 0) goto L3f
            android.content.ContentValues r2 = r10.s3(r4, r11)     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            com.bytedance.im.core.internal.db.base.IIMDBProxy r1 = r10.getIMDBProxy()     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            java.lang.String r0 = "mention"
            long r3 = r1.replace(r0, r5, r2)     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto Ld0
            goto Ld1
        L3f:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            r8.<init>()     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            r7.<init>()     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            java.lang.String r0 = " replace into mention("
            r8.append(r0)     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            com.bytedance.im.core.dependency.dao.IIMMentionDao$DBMentionColumn[] r3 = com.bytedance.im.core.dependency.dao.IIMMentionDao.DBMentionColumn.values()     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            int r2 = r3.length     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            r1 = 0
        L54:
            if (r1 >= r2) goto L6a
            r0 = r3[r1]     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            java.lang.String r0 = r0.key     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            r8.append(r0)     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            java.lang.String r0 = ","
            r8.append(r0)     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            java.lang.String r0 = "?,"
            r7.append(r0)     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            int r1 = r1 + 1
            goto L54
        L6a:
            java.lang.String r3 = r8.toString()     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            java.lang.String r2 = r7.toString()     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            int r0 = r3.length()     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            int r0 = r0 - r9
            java.lang.String r0 = r3.substring(r6, r0)     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            r1.append(r0)     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            java.lang.String r0 = ") values ("
            r1.append(r0)     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            int r0 = r2.length()     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            int r0 = r0 - r9
            java.lang.String r0 = r2.substring(r6, r0)     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            r1.append(r0)     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            java.lang.String r0 = ");"
            r1.append(r0)     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            com.bytedance.im.core.internal.db.base.IIMDBProxy r0 = r10.getIMDBProxy()     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement r5 = r0.compileStatement(r1)     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            r10.r3(r5, r11, r4)     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            if (r5 == 0) goto Ld2
            int r0 = r5.executeUpdateDelete()     // Catch: java.lang.Exception -> Lb0 java.lang.Throwable -> Lda
            if (r0 <= 0) goto Ld0
            goto Ld1
        Lb0:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm2"
            java.lang.String r2 = "ups"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lda
            java.lang.String r0 = "upsert"
            r10.loge(r0, r4)     // Catch: java.lang.Throwable -> Lda
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> Lda
            com.bytedance.im.core.metric.IIMMonitor r1 = r10.getIMMonitor()     // Catch: java.lang.Throwable -> Lda
            com.bytedance.im.core.client.mi.IIMSdkClientInternal r0 = r10.getSdkContext()     // Catch: java.lang.Throwable -> Lda
            r1.monitorException2(r0, r4)     // Catch: java.lang.Throwable -> Lda
            goto Ld2
        Ld0:
            r9 = 0
        Ld1:
            r6 = r9
        Ld2:
            com.bytedance.im.core.internal.db.base.IIMDbHelperMultiInstanceExt r0 = r10.getIMDbHelperMultiInstanceExt()
            r0.close(r5)
            return r6
        Lda:
            r1 = move-exception
            com.bytedance.im.core.internal.db.base.IIMDbHelperMultiInstanceExt r0 = r10.getIMDbHelperMultiInstanceExt()
            r0.close(r5)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20449114tC.upsert(com.bytedance.im.core.model.Message):boolean");
    }

    public final ContentValues s3(List list, Message message) {
        if (message == null) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(IIMMentionDao.DBMentionColumn.COLUMN_UUID.key, getCommonUtil().getSafeString(message.getUuid()));
        contentValues.put(IIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID.key, getCommonUtil().getSafeString(message.getConversationId()));
        contentValues.put(IIMMentionDao.DBMentionColumn.COLUMN_IDS_STR.key, getCommonUtil().LLLLIIL(list, Constants.ACCEPT_TIME_SEPARATOR_SP));
        contentValues.put(IIMMentionDao.DBMentionColumn.COLUMN_SENDER_ID.key, Long.valueOf(message.getSender()));
        contentValues.put(IIMMentionDao.DBMentionColumn.COLUMN_CREATED_TIME.key, Long.valueOf(message.getCreatedAt()));
        return contentValues;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009f  */
    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.im.core.model.Message> getUnreadSelfMentionedMsg(java.lang.String r11, long r12) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            r4 = 0
            if (r0 == 0) goto L8
            return r4
        L8:
            long r1 = java.lang.System.currentTimeMillis()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "select * from mention where "
            r3.append(r0)
            com.bytedance.im.core.dependency.dao.IIMMentionDao$DBMentionColumn r0 = com.bytedance.im.core.dependency.dao.IIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID
            java.lang.String r0 = r0.key
            r3.append(r0)
            java.lang.String r0 = "=? order by "
            r3.append(r0)
            com.bytedance.im.core.dependency.dao.IIMMentionDao$DBMentionColumn r0 = com.bytedance.im.core.dependency.dao.IIMMentionDao.DBMentionColumn.COLUMN_CREATED_TIME
            java.lang.String r0 = r0.key
            r3.append(r0)
            java.lang.String r0 = " desc"
            r3.append(r0)
            java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            com.bytedance.im.core.internal.db.base.IIMDBProxy r6 = r10.getIMDBProxy()     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L72
            r0 = 1
            java.lang.String[] r3 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L72
            r0 = 0
            r3[r0] = r11     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L72
            com.bytedance.im.core.db.wrapper.ICursor r7 = r6.rawQuery(r7, r3)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L72
            if (r7 == 0) goto L92
            com.bytedance.im.core.dependency.dao.IIMMentionDao$DBMentionColumn r0 = com.bytedance.im.core.dependency.dao.IIMMentionDao.DBMentionColumn.COLUMN_IDS_STR     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> Lb3
            java.lang.String r0 = r0.key     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> Lb3
            int r6 = r7.getColumnIndex(r0)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> Lb3
            com.bytedance.im.core.dependency.dao.IIMMentionDao$DBMentionColumn r0 = com.bytedance.im.core.dependency.dao.IIMMentionDao.DBMentionColumn.COLUMN_UUID     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> Lb3
            java.lang.String r0 = r0.key     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> Lb3
            int r3 = r7.getColumnIndex(r0)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> Lb3
        L56:
            boolean r0 = r7.moveToNext()     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> Lb3
            if (r0 == 0) goto L92
            java.lang.String r0 = r7.getString(r6)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> Lb3
            boolean r0 = r10.t3(r0)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> Lb3
            if (r0 == 0) goto L56
            java.lang.String r0 = r7.getString(r3)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> Lb3
            r5.add(r0)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> Lb3
            goto L56
        L6e:
            r9 = move-exception
            goto L74
        L70:
            r1 = move-exception
            goto Lb5
        L72:
            r9 = move-exception
            r7 = r4
        L74:
            java.lang.String r8 = "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm2"
            java.lang.String r6 = "gunrsel2men2ms"
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, r8, r6, r3, r0)     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r0 = "getMentionMsg"
            r10.loge(r0, r9)     // Catch: java.lang.Throwable -> Lb3
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r9)     // Catch: java.lang.Throwable -> Lb3
            com.bytedance.im.core.metric.IIMMonitor r3 = r10.getIMMonitor()     // Catch: java.lang.Throwable -> Lb3
            com.bytedance.im.core.client.mi.IIMSdkClientInternal r0 = r10.getSdkContext()     // Catch: java.lang.Throwable -> Lb3
            r3.monitorException2(r0, r9)     // Catch: java.lang.Throwable -> Lb3
        L92:
            com.bytedance.im.core.internal.db.base.IIMDbHelperMultiInstanceExt r0 = r10.getIMDbHelperMultiInstanceExt()
            r0.close(r7)
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto La9
            com.bytedance.im.core.dependency.dao.IIMMsgDao r0 = r10.o3()
            com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMMsgDao r0 = (com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMMsgDao) r0
            java.util.List r4 = r0.getMsgList(r5, r12)
        La9:
            com.bytedance.im.core.report.IReportManager r3 = r10.getReportManager()
            java.lang.String r0 = "getUnreadSelfMentionedMsg"
            r3.reportDBCost(r0, r1)
            return r4
        Lb3:
            r1 = move-exception
            r4 = r7
        Lb5:
            com.bytedance.im.core.internal.db.base.IIMDbHelperMultiInstanceExt r0 = r10.getIMDbHelperMultiInstanceExt()
            r0.close(r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20449114tC.getUnreadSelfMentionedMsg(java.lang.String, long):java.util.List");
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    public final Map<String, List<Message>> getUnreadSelfMentionedMsgMap(List<String> list, Map<String, Long> map) {
        String[] strArr = null;
        if (list.size() <= 0) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map2 = new HashMap();
        int i = getOptions().optimizeConvListPullConfig.batchQueryEnableAndQueryLimit;
        String str = "select * from mention where " + IIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID.key + " in (";
        StringBuilder sb = new StringBuilder(str);
        ICursor iCursorRawQuery = null;
        int i2 = 0;
        int i3 = 0;
        while (i2 < list.size()) {
            if (i3 != i - 1 && i2 != list.size() - 1) {
                i3++;
                sb.append("'");
                sb.append(list.get(i2));
                sb.append("',");
            } else {
                sb.append("'");
                sb.append(list.get(i2));
                sb.append("') order by ");
                sb.append(IIMMentionDao.DBMentionColumn.COLUMN_CREATED_TIME.key);
                sb.append(" desc");
                try {
                    try {
                        iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), strArr);
                        if (iCursorRawQuery != null) {
                            int columnIndex = iCursorRawQuery.getColumnIndex(IIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID.key);
                            int columnIndex2 = iCursorRawQuery.getColumnIndex(IIMMentionDao.DBMentionColumn.COLUMN_IDS_STR.key);
                            int columnIndex3 = iCursorRawQuery.getColumnIndex(IIMMentionDao.DBMentionColumn.COLUMN_UUID.key);
                            HashMap map3 = new HashMap();
                            while (iCursorRawQuery.moveToNext()) {
                                if (t3(iCursorRawQuery.getString(columnIndex2))) {
                                    String string = iCursorRawQuery.getString(columnIndex);
                                    List arrayList = (List) map3.get(string);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                        map3.put(string, arrayList);
                                    }
                                    arrayList.add(iCursorRawQuery.getString(columnIndex3));
                                }
                            }
                            for (Map.Entry entry : map3.entrySet()) {
                                try {
                                    Long l = map.get(entry.getKey());
                                    List<Message> arrayList2 = new ArrayList<>();
                                    if (l != null) {
                                        try {
                                            arrayList2 = ((IMMsgDao) o3()).getMsgList((List) entry.getValue(), l.longValue());
                                        } catch (Exception e) {
                                            e = e;
                                            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm2", "gunrsel2men2msma", "java/lang/Exception", ProfileManager.VERSION);
                                            loge("getUnreadSelfMentionedMsgMap", e);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            getIMMonitor().monitorException2(getSdkContext(), e);
                                            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                                            sb = new StringBuilder(str);
                                            i3 = 0;
                                            i2++;
                                            strArr = null;
                                        }
                                    }
                                    map2.put((String) entry.getKey(), arrayList2);
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
                getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                sb = new StringBuilder(str);
                i3 = 0;
            }
            i2++;
            strArr = null;
        }
        getReportManager().reportDBCost("getUnreadSelfMentionedMsgMap", jCurrentTimeMillis);
        return map2;
    }

    public final void r3(ISQLiteStatement iSQLiteStatement, Message message, List<Long> list) {
        if (iSQLiteStatement != null && message != null) {
            iSQLiteStatement.bindString(IIMMentionDao.DBMentionColumn.COLUMN_UUID.ordinal() + 1, getCommonUtil().getSafeString(message.getUuid()));
            iSQLiteStatement.bindString(IIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID.ordinal() + 1, getCommonUtil().getSafeString(message.getConversationId()));
            iSQLiteStatement.bindString(IIMMentionDao.DBMentionColumn.COLUMN_IDS_STR.ordinal() + 1, getCommonUtil().LLLLIIL(list, Constants.ACCEPT_TIME_SEPARATOR_SP));
            iSQLiteStatement.bindLong(IIMMentionDao.DBMentionColumn.COLUMN_SENDER_ID.ordinal() + 1, message.getSender());
            iSQLiteStatement.bindLong(IIMMentionDao.DBMentionColumn.COLUMN_CREATED_TIME.ordinal() + 1, message.getCreatedAt());
        }
    }
}
