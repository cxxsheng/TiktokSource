package X;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.SystemProperties;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.LogUtils;

/* renamed from: X.0ICG, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0ICG implements InterfaceC467160IDn {
    public static final C467000ICx LIZ = new AbstractC442360HGd<Boolean>() { // from class: X.0ICx
        @Override // X.AbstractC442360HGd
        public final Boolean LIZ(Object[] objArr) {
            return Boolean.valueOf(ProfileManager.VERSION.equals(C0ICG.LIZLLL()));
        }
    };

    public static int LIZJ(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("value");
        }
        Object[] objArr = {"value"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("value");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1173244368);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("value");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static String LIZLLL() {
        String str = "0";
        try {
            str = SystemProperties.get("persist.sys.identifierid.supported", "0");
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dev4.ba.OaidVivoImpl", "getSystemProperties", "java/lang/Throwable", ProfileManager.VERSION);
            return str;
        }
    }

    @Override // X.InterfaceC467160IDn
    public final boolean LIZIZ(Context context) {
        return LIZ.LIZIZ(new Object[0]).booleanValue();
    }

    @Override // X.InterfaceC467160IDn
    public final C0IDP LIZ(Context context) {
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
        Object[] objArr = {context};
        if (!(HeliosOptimize.shouldSkip(9000001, this, objArr) | HeliosOptimize.shouldSkip(9000001, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Context;)Lcom/ss/android/deviceregister/base/OaidApi$Result;");
            extraInfo.setHashTokenValue(2041035980);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(9000001, "com/ss/android/deviceregister/base/OaidVivoImpl", "getOaid", this, objArr, "com.ss.android.deviceregister.base.OaidApi$Result", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                return (C0IDP) resultPreInvoke.getReturnValue();
            }
        }
        C0IDP c0idp = new C0IDP();
        Uri uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID");
        String string = null;
        if (uri != null) {
            try {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), uri, null, null, null, null);
            } catch (Exception e) {
                e = e;
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
            } catch (Throwable th) {
                throw th;
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    try {
                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                            string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(LIZJ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query));
                        }
                    } catch (Exception e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.s.a.dev4.ba.OaidVivoImpl", "q", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        LogUtils.d(LogUtils.TAG, "OaidVivo#query", e);
                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                        }
                        c0idp.LIZ = string;
                        return c0idp;
                    }
                    try {
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.dev4.ba.OaidVivoImpl", "q", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        LogUtils.d(LogUtils.TAG, "OaidVivo#query close cursor exception.", e3);
                    }
                } catch (Throwable th2) {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                        try {
                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                            throw th2;
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.dev4.ba.OaidVivoImpl", "q", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                            LogUtils.d(LogUtils.TAG, "OaidVivo#query close cursor exception.", e4);
                            throw th2;
                        }
                    }
                    throw th2;
                }
            }
        }
        c0idp.LIZ = string;
        return c0idp;
    }
}
