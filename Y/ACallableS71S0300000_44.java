package Y;

import X.C18J2;
import X.C18J6;
import X.C18J8;
import X.C18JV;
import X.C21302618Ib;
import X.C21303418Ij;
import X.C21304818Ix;
import X.C21305618Jf;
import X.C21306518Jo;
import X.C21306618Jp;
import X.C21307118Ju;
import X.C21307418Jx;
import X.C21307518Jy;
import android.content.ContentResolver;
import android.database.Cursor;
import android.provider.CalendarContract;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.model.params.XSetCalendarEventMethodParamModel;
import com.bytedance.ies.xbridge.system.bridge.calendar.model.CalendarErrorCode;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.io.CloseableKt;

/* loaded from: classes40.dex */
public class ACallableS71S0300000_44 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS71S0300000_44 aCallableS71S0300000_44) {
        C21307418Jx c21307418Jx = (C21307418Jx) aCallableS71S0300000_44.l0;
        C21307118Ju c21307118Ju = (C21307118Ju) aCallableS71S0300000_44.l1;
        ContentResolver contentResolver = (ContentResolver) aCallableS71S0300000_44.l2;
        c21307418Jx.getClass();
        try {
            return C21306518Jo.LIZ(c21307118Ju, contentResolver);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xb.sys3.br.XSetCalendarEventMethod", "ccal4", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e(c21307418Jx.c, th.getMessage(), th);
            return TuplesKt.to(CalendarErrorCode.Unknown, null);
        }
    }

    public static final Object call$3(ACallableS71S0300000_44 aCallableS71S0300000_44) {
        C21307518Jy c21307518Jy = (C21307518Jy) aCallableS71S0300000_44.l0;
        XSetCalendarEventMethodParamModel xSetCalendarEventMethodParamModel = (XSetCalendarEventMethodParamModel) aCallableS71S0300000_44.l1;
        ContentResolver contentResolver = (ContentResolver) aCallableS71S0300000_44.l2;
        c21307518Jy.getClass();
        try {
            return C21306618Jp.LIZ(xSetCalendarEventMethodParamModel, contentResolver);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xb.ba.br.XSetCalendarEventMethod", "ccal4", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e(c21307518Jy.c, th.getMessage(), th);
            return TuplesKt.to(com.bytedance.ies.xbridge.base.bridge.calendar.model.CalendarErrorCode.Unknown, null);
        }
    }

    public static final Object call$0(ACallableS71S0300000_44 aCallableS71S0300000_44) throws Throwable {
        C21305618Jf c21305618Jf = (C21305618Jf) aCallableS71S0300000_44.l0;
        C18JV c18jv = (C18JV) aCallableS71S0300000_44.l1;
        ContentResolver contentResolver = (ContentResolver) aCallableS71S0300000_44.l2;
        c21305618Jf.getClass();
        boolean z = true;
        boolean z2 = false;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, CalendarContract.Events.CONTENT_URI, new String[]{"sync_data1"}, "sync_data1=?", new String[]{c18jv.LIZLLL()}, null);
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
            Throwable th = null;
            try {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount() <= 0) {
                    z = false;
                }
                CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                z2 = z;
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.a.ann.br.met.cal.cre60", "isexi1e", "java/lang/Throwable", ProfileManager.VERSION);
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    throw th2;
                } catch (Throwable th4) {
                    th = th4;
                    th = th2;
                    CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, th);
                    throw th;
                }
            }
        }
        return Boolean.valueOf(z2);
    }

    public static final Object call$1(ACallableS71S0300000_44 aCallableS71S0300000_44) throws Throwable {
        C18J2 c18j2 = (C18J2) aCallableS71S0300000_44.l0;
        C18J6 c18j6 = (C18J6) aCallableS71S0300000_44.l1;
        ContentResolver contentResolver = (ContentResolver) aCallableS71S0300000_44.l2;
        c18j2.getClass();
        boolean z = true;
        boolean z2 = false;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, CalendarContract.Events.CONTENT_URI, new String[]{"sync_data1"}, "sync_data1=?", new String[]{c18j6.getIdentifier()}, null);
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
            Throwable th = null;
            try {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount() <= 0) {
                    z = false;
                }
                CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                z2 = z;
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.sd.xb.cn.cal.xcr", "isexi1e", "java/lang/Throwable", ProfileManager.VERSION);
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    throw th2;
                } catch (Throwable th4) {
                    th = th4;
                    th = th2;
                    CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, th);
                    throw th;
                }
            }
        }
        return Boolean.valueOf(z2);
    }

    public static final Object call$4(ACallableS71S0300000_44 aCallableS71S0300000_44) throws Throwable {
        C21302618Ib c21302618Ib = (C21302618Ib) aCallableS71S0300000_44.l0;
        C21304818Ix c21304818Ix = (C21304818Ix) aCallableS71S0300000_44.l1;
        ContentResolver contentResolver = (ContentResolver) aCallableS71S0300000_44.l2;
        c21302618Ib.getClass();
        boolean z = true;
        boolean z2 = false;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, CalendarContract.Events.CONTENT_URI, new String[]{"sync_data1"}, "sync_data1=?", new String[]{c21304818Ix.LIZ}, null);
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
            Throwable th = null;
            try {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount() <= 0) {
                    z = false;
                }
                CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                z2 = z;
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.ie.xb.cal.br.xcr", "isexi1e", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th2;
                        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, th);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        return Boolean.valueOf(z2);
    }

    public static final Object call$5(ACallableS71S0300000_44 aCallableS71S0300000_44) throws Throwable {
        C21303418Ij c21303418Ij = (C21303418Ij) aCallableS71S0300000_44.l0;
        C18J8 c18j8 = (C18J8) aCallableS71S0300000_44.l1;
        ContentResolver contentResolver = (ContentResolver) aCallableS71S0300000_44.l2;
        c21303418Ij.getClass();
        boolean z = true;
        boolean z2 = false;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, CalendarContract.Events.CONTENT_URI, new String[]{"sync_data1"}, "sync_data1=?", new String[]{c18j8.getIdentifier()}, null);
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
            Throwable th = null;
            try {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount() <= 0) {
                    z = false;
                }
                CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                z2 = z;
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.ie.xb.cal.idl3.xcr", "isexi1e", "java/lang/Throwable", ProfileManager.VERSION);
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    throw th2;
                } catch (Throwable th4) {
                    th = th4;
                    th = th2;
                    CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, th);
                    throw th;
                }
            }
        }
        return Boolean.valueOf(z2);
    }

    public ACallableS71S0300000_44(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
