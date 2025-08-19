package X;

import android.content.ContentValues;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImResCachedExpiredTimeSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel;
import com.ss.android.ugc.aweme.im.sdk.storage.column.DBImResCacheColumn;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729970v0i {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("drop table if exists ");
        sb.append("IM_RES_CACHE");
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create table if not exists ");
        sb2.append("IM_RES_CACHE");
        sb2.append(" (");
        sb.append(StringBuilderCache.release(sb2));
        for (DBImResCacheColumn dBImResCacheColumn : DBImResCacheColumn.values()) {
            sb.append(dBImResCacheColumn.key);
            sb.append(" ");
            sb.append(dBImResCacheColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.append(" primary key (");
        sb.append(DBImResCacheColumn.COLUMN_MD5.key);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(DBImResCacheColumn.COLUMN_TYPE.key);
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

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b3, code lost:
    
        if (java.lang.System.currentTimeMillis() <= r8.longValue()) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel LIZ(X.InterfaceC1729870v0Y r10) {
        /*
            com.ss.android.ugc.aweme.im.sdk.storage.column.DBImResCacheColumn r0 = com.ss.android.ugc.aweme.im.sdk.storage.column.DBImResCacheColumn.COLUMN_MD5
            java.lang.String r0 = r0.key
            java.lang.Integer r0 = r10.getColumnIndex(r0)
            r9 = 0
            if (r0 == 0) goto Lbc
            int r4 = r0.intValue()
            com.ss.android.ugc.aweme.im.sdk.storage.column.DBImResCacheColumn r0 = com.ss.android.ugc.aweme.im.sdk.storage.column.DBImResCacheColumn.COLUMN_TYPE
            java.lang.String r0 = r0.key
            java.lang.Integer r0 = r10.getColumnIndex(r0)
            if (r0 == 0) goto Lbc
            int r3 = r0.intValue()
            com.ss.android.ugc.aweme.im.sdk.storage.column.DBImResCacheColumn r0 = com.ss.android.ugc.aweme.im.sdk.storage.column.DBImResCacheColumn.COLUMN_CONTENT_JSON
            java.lang.String r0 = r0.key
            java.lang.Integer r0 = r10.getColumnIndex(r0)
            if (r0 == 0) goto Lbc
            int r2 = r0.intValue()
            com.ss.android.ugc.aweme.im.sdk.storage.column.DBImResCacheColumn r0 = com.ss.android.ugc.aweme.im.sdk.storage.column.DBImResCacheColumn.COLUMN_VIDEO_JSON
            java.lang.String r0 = r0.key
            java.lang.Integer r1 = r10.getColumnIndex(r0)
            com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel r7 = new com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel
            r7.<init>()
            java.lang.String r0 = r10.getString(r4)
            r7.setMd5(r0)
            java.lang.Integer r0 = r10.getInt(r3)
            r7.setType(r0)
            java.lang.String r6 = r10.getString(r2)
            if (r1 == 0) goto Lb6
            int r0 = r1.intValue()
            java.lang.String r5 = r10.getString(r0)
        L54:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImResCachedExpiredTimeSetting.LIZJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lb8
            com.ss.android.ugc.aweme.im.sdk.storage.column.DBImResCacheColumn r0 = com.ss.android.ugc.aweme.im.sdk.storage.column.DBImResCacheColumn.COLUMN_CACHED_EXPIRE_TIME
            java.lang.String r0 = r0.key
            java.lang.Integer r0 = r10.getColumnIndex(r0)
            if (r0 == 0) goto Lb5
            int r0 = r0.intValue()
            java.lang.Long r8 = r10.getLong(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "cached expired type is "
            r1.append(r0)
            java.lang.Integer r0 = r7.getType()
            r1.append(r0)
            java.lang.String r0 = " expiredTime "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ImResCacheDao"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0, r1)
            if (r8 == 0) goto Lb5
            long r1 = r8.longValue()
            r3 = 0
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto Lb5
            long r1 = r8.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto Lb8
            long r3 = java.lang.System.currentTimeMillis()
            long r1 = r8.longValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lb8
        Lb5:
            return r9
        Lb6:
            r5 = r9
            goto L54
        Lb8:
            r7.setContentJson(r6, r5)
            return r7
        Lbc:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1729970v0i.LIZ(X.0v0Y):com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel");
    }

    public static boolean LJ(ImResCacheModel imResCacheModel) {
        long jCurrentTimeMillis;
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBImResCacheColumn.COLUMN_MD5.key, imResCacheModel.getMd5());
        contentValues.put(DBImResCacheColumn.COLUMN_TYPE.key, imResCacheModel.getType());
        contentValues.put(DBImResCacheColumn.COLUMN_CONTENT_JSON.key, imResCacheModel.getContentJson());
        contentValues.put(DBImResCacheColumn.COLUMN_VIDEO_JSON.key, imResCacheModel.getVideoJson());
        if (((Boolean) ImResCachedExpiredTimeSetting.LIZJ.getValue()).booleanValue()) {
            jCurrentTimeMillis = System.currentTimeMillis() + ((Number) ImResCachedExpiredTimeSetting.LIZLLL.getValue()).longValue();
        } else {
            jCurrentTimeMillis = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expiredTime store  ");
        sb.append(jCurrentTimeMillis);
        sb.append(" type is ");
        sb.append(imResCacheModel.getType());
        IMLog.i("ImResCacheDao", StringBuilderCache.release(sb));
        contentValues.put(DBImResCacheColumn.COLUMN_CACHED_EXPIRE_TIME.key, Long.valueOf(jCurrentTimeMillis));
        if (C1754270vdu.LIZJ().LIZJ("IM_RES_CACHE", contentValues) > 0) {
            return true;
        }
        return false;
    }

    public static ImResCacheModel LIZLLL(int i, String md5) {
        InterfaceC1729870v0Y interfaceC1729870v0YLIZ;
        Intrinsics.checkNotNullParameter(md5, "md5");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select * from  ");
            sb.append("IM_RES_CACHE");
            sb.append("  where  ");
            sb.append(DBImResCacheColumn.COLUMN_MD5.key);
            sb.append(" = '");
            sb.append(md5);
            sb.append("' and ");
            sb.append(DBImResCacheColumn.COLUMN_TYPE.key);
            sb.append(" = ");
            sb.append(i);
            interfaceC1729870v0YLIZ = C1754270vdu.LIZJ().LIZ(StringBuilderCache.release(sb));
        } catch (Exception e) {
            e = e;
            interfaceC1729870v0YLIZ = null;
        } catch (Throwable th) {
            throw th;
        }
        if (interfaceC1729870v0YLIZ != null) {
            try {
                try {
                    if (Intrinsics.areEqual(interfaceC1729870v0YLIZ.moveToNext(), Boolean.TRUE)) {
                        ImResCacheModel imResCacheModelLIZ = LIZ(interfaceC1729870v0YLIZ);
                        interfaceC1729870v0YLIZ.close();
                        return imResCacheModelLIZ;
                    }
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.da.imr17", "gimres4ca", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJI(e, false, false, 12);
                    if (interfaceC1729870v0YLIZ != null) {
                        interfaceC1729870v0YLIZ.close();
                    }
                    return null;
                }
                interfaceC1729870v0YLIZ.close();
            } finally {
            }
        }
        return null;
    }
}
