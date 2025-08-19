package X;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.0H5N, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0H5N<T> {
    public final Context LIZ;
    public final String LIZIZ;
    public Uri LIZJ;
    public final HashMap<String, Integer> LIZLLL = new HashMap<>();

    public C0H5N() {
        Context context = ApmContext.getContext();
        this.LIZ = context;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(context.getPackageName());
        sb.append(".apm");
        this.LIZIZ = StringBuilderCache.release(sb);
    }

    public final Uri LIZ() {
        if (this.LIZJ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("content://");
            sb.append(this.LIZIZ);
            sb.append("/");
            sb.append("apm_monitor_t1.db");
            sb.append("/");
            sb.append("t_battery");
            this.LIZJ = Uri.parse(StringBuilderCache.release(sb));
        }
        return this.LIZJ;
    }

    public static void LIZLLL(Cursor cursor) {
        if (cursor != null) {
            try {
                if (!cursor.isClosed()) {
                    cursor.close();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.bat13.da.BaseDao", "safeCloseCursor", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final synchronized <I extends T> long LIZIZ(ContentValues contentValues) {
        try {
            Uri uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(ApmContext.getContext().getContentResolver(), LIZ(), contentValues);
            if (uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert == null) {
                return -1L;
            }
            try {
                return Long.parseLong(uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert.getLastPathSegment());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.bat13.da.BaseDao", "ins", "java/lang/Exception", ProfileManager.VERSION);
                return 1L;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.apm.bat13.da.BaseDao", "ins", "java/lang/Exception", ProfileManager.VERSION);
            return -1L;
        }
    }

    public final List LIZJ(String str, String[] strArr, C0H5O c0h5o) {
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
        try {
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.LIZ.getContentResolver(), LIZ(), C0H5O.LJFF, str, strArr, "_id");
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount() > 0) {
                        TextUtils.isEmpty("_id");
                        LinkedList linkedList = new LinkedList();
                        for (int i = 0; cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext() && i < Integer.MAX_VALUE; i++) {
                            linkedList.add(c0h5o.LJ(new C0H4N(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, this.LIZLLL)));
                        }
                        return linkedList;
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.apm.bat13.da.BaseDao", "q", "java/lang/Throwable", ProfileManager.VERSION);
                        LIZLLL(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
                        return Collections.emptyList();
                    } finally {
                        LIZLLL(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
                    }
                }
            }
            return Collections.emptyList();
        } catch (Throwable th2) {
            th = th2;
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        }
    }
}
