package X;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.OnImDbMigrateListener;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.db.model.DbSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.db.wrapper.delegate.ILocalWcdbOpenHelper;
import com.bytedance.im.core.dependency.IIMSdkDBHelper;
import com.bytedance.im.core.internal.db.wcdb.SQLiteDatabaseWCDB2Impl;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.AbsDaoProvider;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMAttachmentDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationMemberDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationMemberReadDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationSubInfoDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationUnreadCountDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMMsgDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMMsgKvDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMMsgPropertyDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMShareMergeListDao;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.14t9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20448814t9 extends AbsDaoProvider implements IIMSdkDBHelper {
    public static final String r = "mi_pigeon_";
    public String p;
    public IOpenHelper q;

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final /* synthetic */ boolean F0(String str) {
        return IIMSdkDBHelper.CC.$default$tryVacuumIfNeeded(this, str);
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void LLJJLIIIJLLLLLLLZ(SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2Impl) {
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final /* synthetic */ void checkAndDelSaaSHistoryDB() {
        IIMSdkDBHelper.CC.$default$checkAndDelSaaSHistoryDB(this);
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final int getDBVersion() {
        return 45;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final /* synthetic */ DbSchema getDbSchema() {
        return IIMSdkDBHelper.CC.$default$getDbSchema(this);
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final boolean isDbMigrating() {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final boolean isEncrypt() {
        return true;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void onMigrateEnd(boolean z) {
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void onMigrateStart() {
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void registerImDbMigrateListener(OnImDbMigrateListener onImDbMigrateListener) {
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final /* synthetic */ List splitSqlParamList(List list, int i) {
        return Collections.singletonList(list);
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void unRegisterImDbMigrateListener(OnImDbMigrateListener onImDbMigrateListener) {
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void close() {
        IOpenHelper iOpenHelper = this.q;
        if (iOpenHelper != null) {
            iOpenHelper.close();
        }
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final String getPassword() {
        return getOptions().passWord;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final synchronized void closeDatabaseConnection() {
        IOpenHelper iOpenHelper = this.q;
        if (iOpenHelper != null) {
            iOpenHelper.close();
        }
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final ISQLiteDatabase getDatabase() {
        IOpenHelper iOpenHelperT3 = t3();
        if (iOpenHelperT3 == null) {
            return null;
        }
        return iOpenHelperT3.getIWritableDatabase();
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final String getDBNameMayEncrypted() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("encrypted_");
        sb.append(this.p);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final String getOldDBNameMayEncrypted() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("encrypted_");
        sb.append(getDbName());
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final Long getFreeSpaceMayEncrypted() {
        File fileS3;
        String dBNameMayEncrypted = getDBNameMayEncrypted();
        try {
            if (getContext() != null && (fileS3 = s3(dBNameMayEncrypted)) != null) {
                return Long.valueOf(getCommonUtil().convertToKB(fileS3.getFreeSpace()));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imd", "gfre3spa2may1enc4", "java/lang/Exception", ProfileManager.VERSION);
            loge("getFreeSpaceMayEncrypted", e);
        }
        return 0L;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final String getDbName() {
        String strRelease;
        long uid = getUid();
        if (uid <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMDBHelper getDBName, uid invalid: ");
            sb.append(uid);
            logi(StringBuilderCache.release(sb));
            return null;
        }
        if (getOptions().openMultiAppId) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(r);
            sb2.append(uid);
            sb2.append("_aid");
            sb2.append(getBridge().getAppId());
            sb2.append("_im.db");
            strRelease = StringBuilderCache.release(sb2);
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(r);
            sb3.append(uid);
            sb3.append("_im.db");
            strRelease = StringBuilderCache.release(sb3);
        }
        if (!getBridge().isMainProcess()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("sub_");
            sb4.append(strRelease);
            return StringBuilderCache.release(sb4);
        }
        return strRelease;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final Pair<Long, Long> getDBAndWalFileSize() {
        File fileS3;
        long jConvertToKB;
        String dBNameMayEncrypted = getDBNameMayEncrypted();
        try {
            if (getContext() != null && (fileS3 = s3(dBNameMayEncrypted)) != null && fileS3.exists() && fileS3.isFile()) {
                long jConvertToKB2 = getCommonUtil().convertToKB(fileS3.length());
                String parent = fileS3.getParent();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(dBNameMayEncrypted);
                sb.append("-wal");
                File file = new File(parent, StringBuilderCache.release(sb));
                if (file.exists() && file.isFile()) {
                    jConvertToKB = getCommonUtil().convertToKB(file.length());
                } else {
                    jConvertToKB = 0;
                }
                return new Pair<>(Long.valueOf(jConvertToKB2), Long.valueOf(jConvertToKB));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imd", "gdbfisiwdbna", "java/lang/Exception", ProfileManager.VERSION);
            loge("getDBFileSizeWithDbName", e);
            getIMMonitor().monitorException2(getSdkContext(), e);
        }
        return new Pair<>(0L, 0L);
    }

    public final synchronized IOpenHelper t3() {
        String dbName = getDbName();
        if (TextUtils.isEmpty(dbName)) {
            if (this.q != null && !TextUtils.isEmpty(this.p)) {
                loge(O.C("IMDBHelper getOpenHelper, prevDbName: ", this.p, ", closing DB..."));
                this.q.close();
                this.q = null;
                this.p = null;
            }
            loge("IMDBHelper getOpenHelper, db name invalid");
            return null;
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imd", "gophel", "java/lang/Exception", ProfileManager.VERSION);
            loge("IMDBHelper getOpenHelper", e);
        }
        if (this.q == null) {
            logi(O.C("IMDBHelper getOpenHelper, create new:", dbName));
            IOpenHelper iOpenHelperR3 = r3(dbName);
            this.q = iOpenHelperR3;
            return iOpenHelperR3;
        }
        if (dbName.equals(this.p)) {
            return this.q;
        }
        logi(O.C("IMDBHelper getOpenHelper, close previous:", this.p, ", create new:", dbName));
        this.q.close();
        this.q = r3(dbName);
        return this.q;
    }

    public C20448814t9(IIMSdkClientInternal iIMSdkClientInternal) {
        super(iIMSdkClientInternal);
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final Pair<Boolean, String> forceReconstructDB(Function1<Integer, Unit> function1) {
        IOpenHelper iOpenHelperT3 = t3();
        if (iOpenHelperT3 != null && (iOpenHelperT3 instanceof ILocalWcdbOpenHelper)) {
            return iOpenHelperT3.doReconstructDB(getDBNameMayEncrypted(), function1);
        }
        return new Pair<>(Boolean.FALSE, "not wcdb");
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final String getBinderContent(int i) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            int i3 = i - 1;
            if (i2 <= i3) {
                sb.append("?");
                if (i2 != i3) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                i2++;
            } else {
                return sb.toString();
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final String getDbName(boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("encrypted_");
            sb.append(getDbName());
            return StringBuilderCache.release(sb);
        }
        return getDbName();
    }

    public final File s3(String str) {
        if (getContext() != null) {
            return getContext().getDatabasePath(str);
        }
        return null;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void close(ICursor iCursor) {
        if (iCursor != null) {
            try {
                iCursor.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imd", "clo", "java/lang/Exception", ProfileManager.VERSION);
                loge("close cursor", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void close(ISQLiteStatement iSQLiteStatement) {
        if (iSQLiteStatement != null) {
            try {
                iSQLiteStatement.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imd", "clo", "java/lang/Exception", ProfileManager.VERSION);
                loge("close sqLiteStatement", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void deleteDatabase(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMDBHelper deleteDatabase start for encrypted_");
        sb.append(this.p);
        logi(StringBuilderCache.release(sb));
        IOpenHelper iOpenHelper = this.q;
        if (iOpenHelper != null) {
            iOpenHelper.close();
        }
        if (getContext() != null) {
            getContext().deleteDatabase(this.p);
            Context context = getContext();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("encrypted_");
            sb2.append(this.p);
            context.deleteDatabase(StringBuilderCache.release(sb2));
        }
        this.q = null;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("IMDBHelper deleteDatabase end for encrypted_");
        sb3.append(this.p);
        logi(StringBuilderCache.release(sb3));
    }

    public final IOpenHelper r3(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMDBHelper createOpenHelper, dbName:");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
        getBridge().doDBProxy();
        this.p = str;
        Context context = getContext();
        if (context == null) {
            return null;
        }
        String str2 = getOptions().passWord;
        if (TextUtils.isEmpty(str2)) {
            return createLocalWcdbOpenHelper(context, this.p, 45);
        }
        return createLocalWcdbOpenHelper(context, this.p, str2.getBytes(), 45);
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void close(ISQLiteDatabase iSQLiteDatabase) {
        if (iSQLiteDatabase != null) {
            try {
                if (iSQLiteDatabase.inTransaction()) {
                    iSQLiteDatabase.endTransaction();
                }
                iSQLiteDatabase.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imd", "clo", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMDBHelper close db", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void onCreate(ISQLiteDatabase iSQLiteDatabase) {
        logi("IMDBHelper onCreate");
        iSQLiteDatabase.execSQL(((IMConversationDao) this.b.getValue()).getCreator());
        iSQLiteDatabase.execSQL(((IMMsgDao) o3()).getCreator());
        iSQLiteDatabase.execSQL(((IMAttachmentDao) g3()).getCreator());
        iSQLiteDatabase.execSQL(((IMConversationMemberDao) j3()).getCreator());
        iSQLiteDatabase.execSQL(((C20448114t2) h3()).getCreator());
        iSQLiteDatabase.execSQL(((C20448014t1) k3()).getCreator());
        iSQLiteDatabase.execSQL(((IMConversationSubInfoDao) l3()).getCreator());
        iSQLiteDatabase.execSQL(((C20449114tC) n3()).getCreator());
        iSQLiteDatabase.execSQL(((IMConversationMemberReadDao) this.d.getValue()).getCreator());
        iSQLiteDatabase.execSQL(((IMMsgPropertyDao) q3()).getCreator());
        iSQLiteDatabase.execSQL(((C20449314tE) i3()).getCreator());
        iSQLiteDatabase.execSQL(((IMMsgKvDao) p3()).getCreator());
        iSQLiteDatabase.execSQL(((IMConversationUnreadCountDao) m3()).getCreator());
        iSQLiteDatabase.execSQL(((IMShareMergeListDao) this.n.getValue()).getCreator());
        String[] indexCreator = ((IMMsgDao) o3()).getIndexCreator();
        int i = 0;
        int i2 = 0;
        do {
            iSQLiteDatabase.execSQL(indexCreator[i2]);
            i2++;
        } while (i2 < 3);
        String[] indexCreator2 = ((IMConversationMemberDao) j3()).getIndexCreator();
        int i3 = 0;
        do {
            iSQLiteDatabase.execSQL(indexCreator2[i3]);
            i3++;
        } while (i3 < 2);
        iSQLiteDatabase.execSQL(((C20449314tE) i3()).getIndexCreator());
        String[] indexCreator3 = ((IMMsgKvDao) p3()).getIndexCreator();
        int i4 = 0;
        do {
            iSQLiteDatabase.execSQL(indexCreator3[i4]);
            i4++;
        } while (i4 < 2);
        iSQLiteDatabase.execSQL(((IMAttachmentDao) g3()).getIndexCreator());
        String[] indexCreator4 = ((IMConversationUnreadCountDao) m3()).getIndexCreator();
        do {
            iSQLiteDatabase.execSQL(indexCreator4[i]);
            i++;
        } while (i < 2);
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void deleteDatabaseFor(String str, String str2) {
        String str3;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imd", "gdbnafo", "java/lang/Exception", ProfileManager.VERSION);
            loge("IMDBHelper  getDBNameFor ", e);
        }
        if (Long.parseLong(str2) == 0) {
            logi("IMDBHelper getDBName, uid invalid: " + str2);
            str3 = null;
        } else {
            if (getOptions().openMultiAppId) {
                str3 = r + str2 + "_aid" + str + "_im.db";
            } else {
                str3 = r + str2 + "_im.db";
            }
            if (!getBridge().isMainProcess()) {
                str3 = "sub_" + str3;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMDBHelper deleteDatabase start for encrypted_");
        sb.append(str3);
        logi(StringBuilderCache.release(sb));
        if (getContext() != null) {
            getContext().deleteDatabase(str3);
            Context context = getContext();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("encrypted_");
            sb2.append(str3);
            context.deleteDatabase(StringBuilderCache.release(sb2));
        }
        this.q = null;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("IMDBHelper deleteDatabase end for encrypted_");
        sb3.append(str3);
        logi(StringBuilderCache.release(sb3));
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final Long getDBFileTotalSize(String str, List<String> list) {
        File fileS3;
        Long lValueOf = 0L;
        if (getContext() != null && (fileS3 = s3(str)) != null) {
            try {
                if (fileS3.exists() && fileS3.isFile()) {
                    lValueOf = Long.valueOf(lValueOf.longValue() + getCommonUtil().convertToKB(fileS3.length()));
                    if (list != null) {
                        for (String str2 : list) {
                            String parent = fileS3.getParent();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append(str2);
                            File file = new File(parent, StringBuilderCache.release(sb));
                            if (file.exists() && file.isFile()) {
                                lValueOf = Long.valueOf(lValueOf.longValue() + getCommonUtil().convertToKB(file.length()));
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imd", "gdbfitotsi", "java/lang/Exception", ProfileManager.VERSION);
                loge("getDBFileTotalSize", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
        }
        return lValueOf;
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final Pair LJJLIIIJLLLLLLLZ(Long l, Long l2, List list) {
        return new Pair(getFreeSpaceMayEncrypted(), Long.valueOf(Math.max(getDBFileTotalSize(getDBNameMayEncrypted(), list).longValue() * l.longValue(), l2.longValue())));
    }

    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    public final void onDowngrade(ISQLiteDatabase iSQLiteDatabase, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMDBHelper onDowngrade, oldVersion:");
        sb.append(i);
        sb.append(",newVersion:");
        sb.append(i2);
        sb.append(", mDBName:");
        sb.append(this.p);
        logi(StringBuilderCache.release(sb));
        getIMPerfMonitor().monitorDBDowngrade(i, i2);
        recover(true, "onDowngrade recover");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x039c A[Catch: Exception -> 0x03dc, LOOP:1: B:105:0x039a->B:106:0x039c, LOOP_END, TryCatch #0 {Exception -> 0x03dc, blocks: (B:3:0x0007, B:11:0x0028, B:12:0x002d, B:13:0x0032, B:16:0x003a, B:42:0x0086, B:43:0x0090, B:44:0x009d, B:45:0x00a2, B:47:0x00ae, B:48:0x00b8, B:49:0x00bd, B:50:0x00c2, B:51:0x00c7, B:52:0x00cc, B:53:0x00d1, B:55:0x00dd, B:58:0x00ef, B:69:0x0165, B:72:0x0226, B:74:0x0241, B:98:0x0277, B:99:0x0297, B:100:0x02b5, B:101:0x02d0, B:102:0x02fb, B:103:0x0364, B:104:0x0382, B:106:0x039c, B:107:0x03a4, B:108:0x03c2, B:109:0x03c7, B:110:0x03cc, B:66:0x0147, B:65:0x0116, B:41:0x0081), top: B:115:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a A[Catch: Exception -> 0x03dc, TryCatch #0 {Exception -> 0x03dc, blocks: (B:3:0x0007, B:11:0x0028, B:12:0x002d, B:13:0x0032, B:16:0x003a, B:42:0x0086, B:43:0x0090, B:44:0x009d, B:45:0x00a2, B:47:0x00ae, B:48:0x00b8, B:49:0x00bd, B:50:0x00c2, B:51:0x00c7, B:52:0x00cc, B:53:0x00d1, B:55:0x00dd, B:58:0x00ef, B:69:0x0165, B:72:0x0226, B:74:0x0241, B:98:0x0277, B:99:0x0297, B:100:0x02b5, B:101:0x02d0, B:102:0x02fb, B:103:0x0364, B:104:0x0382, B:106:0x039c, B:107:0x03a4, B:108:0x03c2, B:109:0x03c7, B:110:0x03cc, B:66:0x0147, B:65:0x0116, B:41:0x0081), top: B:115:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ae A[Catch: Exception -> 0x03dc, TryCatch #0 {Exception -> 0x03dc, blocks: (B:3:0x0007, B:11:0x0028, B:12:0x002d, B:13:0x0032, B:16:0x003a, B:42:0x0086, B:43:0x0090, B:44:0x009d, B:45:0x00a2, B:47:0x00ae, B:48:0x00b8, B:49:0x00bd, B:50:0x00c2, B:51:0x00c7, B:52:0x00cc, B:53:0x00d1, B:55:0x00dd, B:58:0x00ef, B:69:0x0165, B:72:0x0226, B:74:0x0241, B:98:0x0277, B:99:0x0297, B:100:0x02b5, B:101:0x02d0, B:102:0x02fb, B:103:0x0364, B:104:0x0382, B:106:0x039c, B:107:0x03a4, B:108:0x03c2, B:109:0x03c7, B:110:0x03cc, B:66:0x0147, B:65:0x0116, B:41:0x0081), top: B:115:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00dd A[Catch: Exception -> 0x03dc, TRY_LEAVE, TryCatch #0 {Exception -> 0x03dc, blocks: (B:3:0x0007, B:11:0x0028, B:12:0x002d, B:13:0x0032, B:16:0x003a, B:42:0x0086, B:43:0x0090, B:44:0x009d, B:45:0x00a2, B:47:0x00ae, B:48:0x00b8, B:49:0x00bd, B:50:0x00c2, B:51:0x00c7, B:52:0x00cc, B:53:0x00d1, B:55:0x00dd, B:58:0x00ef, B:69:0x0165, B:72:0x0226, B:74:0x0241, B:98:0x0277, B:99:0x0297, B:100:0x02b5, B:101:0x02d0, B:102:0x02fb, B:103:0x0364, B:104:0x0382, B:106:0x039c, B:107:0x03a4, B:108:0x03c2, B:109:0x03c7, B:110:0x03cc, B:66:0x0147, B:65:0x0116, B:41:0x0081), top: B:115:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ef A[Catch: Exception -> 0x03dc, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x03dc, blocks: (B:3:0x0007, B:11:0x0028, B:12:0x002d, B:13:0x0032, B:16:0x003a, B:42:0x0086, B:43:0x0090, B:44:0x009d, B:45:0x00a2, B:47:0x00ae, B:48:0x00b8, B:49:0x00bd, B:50:0x00c2, B:51:0x00c7, B:52:0x00cc, B:53:0x00d1, B:55:0x00dd, B:58:0x00ef, B:69:0x0165, B:72:0x0226, B:74:0x0241, B:98:0x0277, B:99:0x0297, B:100:0x02b5, B:101:0x02d0, B:102:0x02fb, B:103:0x0364, B:104:0x0382, B:106:0x039c, B:107:0x03a4, B:108:0x03c2, B:109:0x03c7, B:110:0x03cc, B:66:0x0147, B:65:0x0116, B:41:0x0081), top: B:115:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0116 A[Catch: Exception -> 0x03dc, TRY_ENTER, TryCatch #0 {Exception -> 0x03dc, blocks: (B:3:0x0007, B:11:0x0028, B:12:0x002d, B:13:0x0032, B:16:0x003a, B:42:0x0086, B:43:0x0090, B:44:0x009d, B:45:0x00a2, B:47:0x00ae, B:48:0x00b8, B:49:0x00bd, B:50:0x00c2, B:51:0x00c7, B:52:0x00cc, B:53:0x00d1, B:55:0x00dd, B:58:0x00ef, B:69:0x0165, B:72:0x0226, B:74:0x0241, B:98:0x0277, B:99:0x0297, B:100:0x02b5, B:101:0x02d0, B:102:0x02fb, B:103:0x0364, B:104:0x0382, B:106:0x039c, B:107:0x03a4, B:108:0x03c2, B:109:0x03c7, B:110:0x03cc, B:66:0x0147, B:65:0x0116, B:41:0x0081), top: B:115:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0165 A[Catch: Exception -> 0x03dc, TRY_ENTER, TryCatch #0 {Exception -> 0x03dc, blocks: (B:3:0x0007, B:11:0x0028, B:12:0x002d, B:13:0x0032, B:16:0x003a, B:42:0x0086, B:43:0x0090, B:44:0x009d, B:45:0x00a2, B:47:0x00ae, B:48:0x00b8, B:49:0x00bd, B:50:0x00c2, B:51:0x00c7, B:52:0x00cc, B:53:0x00d1, B:55:0x00dd, B:58:0x00ef, B:69:0x0165, B:72:0x0226, B:74:0x0241, B:98:0x0277, B:99:0x0297, B:100:0x02b5, B:101:0x02d0, B:102:0x02fb, B:103:0x0364, B:104:0x0382, B:106:0x039c, B:107:0x03a4, B:108:0x03c2, B:109:0x03c7, B:110:0x03cc, B:66:0x0147, B:65:0x0116, B:41:0x0081), top: B:115:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0226 A[Catch: Exception -> 0x03dc, TryCatch #0 {Exception -> 0x03dc, blocks: (B:3:0x0007, B:11:0x0028, B:12:0x002d, B:13:0x0032, B:16:0x003a, B:42:0x0086, B:43:0x0090, B:44:0x009d, B:45:0x00a2, B:47:0x00ae, B:48:0x00b8, B:49:0x00bd, B:50:0x00c2, B:51:0x00c7, B:52:0x00cc, B:53:0x00d1, B:55:0x00dd, B:58:0x00ef, B:69:0x0165, B:72:0x0226, B:74:0x0241, B:98:0x0277, B:99:0x0297, B:100:0x02b5, B:101:0x02d0, B:102:0x02fb, B:103:0x0364, B:104:0x0382, B:106:0x039c, B:107:0x03a4, B:108:0x03c2, B:109:0x03c7, B:110:0x03cc, B:66:0x0147, B:65:0x0116, B:41:0x0081), top: B:115:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0249  */
    @Override // com.bytedance.im.core.dependency.IIMSdkDBHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onUpgrade(com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 1020
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20448814t9.onUpgrade(com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase, int, int):void");
    }
}
