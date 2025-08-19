package X;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.TimeZone;
import org.json.JSONObject;

/* renamed from: X.18Lh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21311018Lh {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public static int LIZLLL(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1142970848);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static int LJ(ContentResolver contentResolver, Uri uri) {
        if (HeliosOptimize.shouldSkip(240019, contentResolver)) {
            return contentResolver.delete(uri, null, null);
        }
        Object[] objArr = {uri, null, null};
        if (HeliosOptimize.shouldSkip(240019, contentResolver, objArr)) {
            return contentResolver.delete(uri, null, null);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1606041010);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240019, "android/content/ContentResolver", "delete", contentResolver, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contentResolver.delete(uri, null, null);
    }

    public static int LJFF(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1606041010);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static int LJI(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("_id");
        }
        Object[] objArr = {"_id"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("_id");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1821125754);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("_id");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public C21311018Lh() {
        this.LIZ = "content://com.android.calendar/calendars";
        this.LIZIZ = "content://com.android.calendar/events";
        this.LIZJ = "content://com.android.calendar/reminders";
        this.LIZLLL = "luckycatCalendar";
        this.LJ = "luckycat@bytedance.com";
        this.LJFF = "com.bytedance.ug.sdk.luckycat";
        this.LJI = "";
        try {
            JSONObject calendarReminderConfig = LuckyCatConfigManager.getInstance().getCalendarReminderConfig();
            if (calendarReminderConfig != null) {
                this.LIZ = calendarReminderConfig.optString("calendar_url", "content://com.android.calendar/calendars");
                this.LIZIZ = calendarReminderConfig.optString("calendar_event_url", "content://com.android.calendar/events");
                this.LIZJ = calendarReminderConfig.optString("calendar_remind_url", "content://com.android.calendar/reminders");
                this.LIZLLL = calendarReminderConfig.optString("calendar_name", "luckycatCalendar");
                this.LJ = calendarReminderConfig.optString("calendar_account_name", "luckycat@bytedance.com");
                this.LJFF = calendarReminderConfig.optString("calendar_account_type", "com.bytedance.ug.sdk.luckycat");
                this.LJI = calendarReminderConfig.optString("calendar_display_name", "");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.CalendarReminderManager", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
        }
    }

    public final int LIZJ(Context context) {
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        try {
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), Uri.parse(this.LIZ), null, null, null, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                return -1;
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount() > 0) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst();
                int i = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(LJI(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query));
                try {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    return i;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.CalendarReminderManager", "chcal4acc1", "java/lang/Throwable", ProfileManager.VERSION);
                    th.getMessage();
                    C1160410gC4.LIZJ("CalendarReminderManager", th.getMessage());
                    return i;
                }
            }
            try {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                return -1;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.im.man.CalendarReminderManager", "chcal4acc1", "java/lang/Throwable", ProfileManager.VERSION);
                th2.getMessage();
                C1160410gC4.LIZJ("CalendarReminderManager", th2.getMessage());
                return -1;
            }
        } catch (Throwable th3) {
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    throw th3;
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.b.ug.sd.lu.im.man.CalendarReminderManager", "chcal4acc1", "java/lang/Throwable", ProfileManager.VERSION);
                    th4.getMessage();
                    C1160410gC4.LIZJ("CalendarReminderManager", th4.getMessage());
                    throw th3;
                }
            }
            throw th3;
        }
    }

    public final long LIZ(Context context) {
        TimeZone timeZone = TimeZone.getDefault();
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", this.LIZLLL);
        contentValues.put("account_name", this.LJ);
        contentValues.put("account_type", this.LJFF);
        contentValues.put("calendar_displayName", this.LJI);
        contentValues.put("visible", (Integer) 1);
        contentValues.put("calendar_color", (Integer) (-16776961));
        contentValues.put("calendar_access_level", (Integer) 700);
        contentValues.put("sync_events", (Integer) 1);
        contentValues.put("calendar_timezone", timeZone.getID());
        contentValues.put("ownerAccount", this.LJ);
        contentValues.put("canOrganizerRespond", (Integer) 0);
        long id = -1;
        try {
            Uri uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), Uri.parse(this.LIZ).buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter("account_name", this.LJ).appendQueryParameter("account_type", this.LJFF).build(), contentValues);
            if (uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert == null) {
                return -1L;
            }
            id = ContentUris.parseId(uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert);
            return id;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.CalendarReminderManager", "addCalendarAccount", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
            C1160410gC4.LIZJ("CalendarReminderManager", th.getMessage());
            return id;
        }
    }

    public static void LJIIIZ(final C18LK c18lk, final InterfaceC817480VvL interfaceC817480VvL) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CalendarReminderManager_postMainThreadCallback");
        transmitHandler.post(new Runnable() { // from class: X.0VvM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC817480VvL interfaceC817480VvL2 = interfaceC817480VvL;
                if (interfaceC817480VvL2 != null) {
                    interfaceC817480VvL2.LIZ(c18lk);
                }
            }
        });
    }

    public static void LJIIJ(String str, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", str);
            if (!z) {
                jSONObject.put("result", "failure");
            } else {
                jSONObject.put("result", "success");
            }
            C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_webview_calendar", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.CalendarReminderManager", "senappl", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
        }
    }

    public final C18LK LJIIIIZZ(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            Cursor cursor = null;
            try {
                Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), Uri.parse(this.LIZIZ), null, null, null, null);
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null && cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount() > 0) {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst();
                    while (!cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isAfterLast()) {
                        String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(LIZLLL(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, MiPushMessage.KEY_TITLE));
                        boolean z = true;
                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(LIZLLL(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "deleted")) != 1) {
                            z = false;
                        }
                        if (!str.equals(string) || z) {
                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext();
                        } else {
                            C18LK c18lk = new C18LK(0, "");
                            try {
                                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                return c18lk;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.CalendarReminderManager", "isAddedCalendarRemind", "java/lang/Throwable", ProfileManager.VERSION);
                                th.getMessage();
                                return c18lk;
                            }
                        }
                    }
                }
                C18LK c18lk2 = new C18LK(-8, "msg_calendar_remind_not_exist");
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                    try {
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                        return c18lk2;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.im.man.CalendarReminderManager", "isAddedCalendarRemind", "java/lang/Throwable", ProfileManager.VERSION);
                        th2.getMessage();
                    }
                }
                return c18lk2;
            } catch (Throwable th3) {
                try {
                    CatcherTrace.reportThrowable(th3, "c.b.ug.sd.lu.im.man.CalendarReminderManager", "isAddedCalendarRemind", "java/lang/Throwable", ProfileManager.VERSION);
                    String stackTraceString = Log.getStackTraceString(th3);
                    th3.getMessage();
                    C1160410gC4.LIZJ("CalendarReminderManager", th3.getMessage());
                    if (0 != 0) {
                        try {
                            cursor.close();
                        } catch (Throwable th4) {
                            CatcherTrace.reportThrowable(th4, "c.b.ug.sd.lu.im.man.CalendarReminderManager", "isAddedCalendarRemind", "java/lang/Throwable", ProfileManager.VERSION);
                            th4.getMessage();
                        }
                    }
                    return new C18LK(-100, stackTraceString);
                } catch (Throwable th5) {
                    if (0 != 0) {
                        try {
                            cursor.close();
                            throw th5;
                        } catch (Throwable th6) {
                            CatcherTrace.reportThrowable(th6, "c.b.ug.sd.lu.im.man.CalendarReminderManager", "isAddedCalendarRemind", "java/lang/Throwable", ProfileManager.VERSION);
                            th6.getMessage();
                            throw th5;
                        }
                    }
                    throw th5;
                }
            }
        }
        return new C18LK(-1, "msg_param_error");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c A[Catch: all -> 0x016a, TryCatch #0 {all -> 0x016a, blocks: (B:22:0x0049, B:24:0x0054, B:26:0x0058, B:28:0x005c, B:30:0x0076, B:31:0x0080, B:47:0x0164, B:34:0x008c, B:36:0x00a0, B:37:0x00a7, B:39:0x0115, B:41:0x011e, B:43:0x0153, B:45:0x015c), top: B:57:0x0049 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C18LK LIZIZ(android.content.Context r14, X.C816680Vu3 r15) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21311018Lh.LIZIZ(android.content.Context, X.0Vu3):X.18LK");
    }

    public final void LJIIL(final Activity activity, final String str, final InterfaceC817480VvL interfaceC817480VvL) {
        if (LuckyCatConfigManager.getInstance().hasPermissions(activity.getApplicationContext(), new String[]{"android.permission.WRITE_CALENDAR"})) {
            RunnableC436420GxB.LIZ(new Runnable() { // from class: X.18Ln
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C18LK c18lkLJIIIIZZ = this.d.LJIIIIZZ(activity.getApplicationContext(), str);
                    C21311018Lh c21311018Lh = this.d;
                    InterfaceC817480VvL interfaceC817480VvL2 = interfaceC817480VvL;
                    c21311018Lh.getClass();
                    C21311018Lh.LJIIIZ(c18lkLJIIIIZZ, interfaceC817480VvL2);
                    C21311018Lh.LJIIJ("check", true);
                }
            });
        } else {
            LJIIIZ(new C18LK(-6, "msg_permission_denied"), interfaceC817480VvL);
            LJIIJ("check", false);
        }
    }

    public final void LJIIJJI(final Activity activity, final C816680Vu3 c816680Vu3, final InterfaceC817480VvL interfaceC817480VvL) {
        String[] strArr = {"android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"};
        if (LuckyCatConfigManager.getInstance().hasPermissions(activity.getApplicationContext(), strArr)) {
            RunnableC436420GxB.LIZ(new Runnable() { // from class: X.18Lk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C18LK c18lkLIZIZ = this.d.LIZIZ(activity.getApplicationContext(), c816680Vu3);
                    C21311018Lh c21311018Lh = this.d;
                    InterfaceC817480VvL interfaceC817480VvL2 = interfaceC817480VvL;
                    c21311018Lh.getClass();
                    C21311018Lh.LJIIIZ(c18lkLIZIZ, interfaceC817480VvL2);
                    C21311018Lh.LJIIJ("add", true);
                }
            });
        } else if (!c816680Vu3.LJI) {
            LJIIIZ(new C18LK(-7, "msg_no_permission"), interfaceC817480VvL);
            LJIIJ("add", false);
        } else {
            LuckyCatConfigManager.getInstance().requestPermissions(activity, strArr, new C21311118Li(this, activity, c816680Vu3, interfaceC817480VvL));
        }
    }

    public final C18LK LJII(Context context, String str, boolean z) {
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
        String stackTraceString;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), Uri.parse(this.LIZIZ), null, null, null, null);
                try {
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.CalendarReminderManager", "deleteCalendarEvent", "java/lang/Throwable", ProfileManager.VERSION);
                        stackTraceString = Log.getStackTraceString(th);
                        th.getMessage();
                        C1160410gC4.LIZJ("CalendarReminderManager", th.getMessage());
                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                            try {
                                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.im.man.CalendarReminderManager", "deleteCalendarEvent", "java/lang/Throwable", ProfileManager.VERSION);
                                th2.getMessage();
                                C1160410gC4.LIZJ("CalendarReminderManager", th2.getMessage());
                            }
                        }
                        LJIIJ("delete", false);
                        return new C18LK(-100, stackTraceString);
                    } catch (Throwable th3) {
                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                            try {
                                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                throw th3;
                            } catch (Throwable th4) {
                                CatcherTrace.reportThrowable(th4, "c.b.ug.sd.lu.im.man.CalendarReminderManager", "deleteCalendarEvent", "java/lang/Throwable", ProfileManager.VERSION);
                                th4.getMessage();
                                C1160410gC4.LIZJ("CalendarReminderManager", th4.getMessage());
                                throw th3;
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                LJIIJ("delete", false);
                return new C18LK(-9, "msg_calendar_remind_query_cursor_null");
            }
            stackTraceString = "";
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount() > 0) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst();
                while (true) {
                    boolean z2 = true;
                    if (!cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isAfterLast()) {
                        String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(LJFF(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, MiPushMessage.KEY_TITLE));
                        if (!TextUtils.isEmpty(string)) {
                            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(LJFF(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "deleted")) != 1) {
                                z2 = false;
                            }
                            if ((str.equals(string) || (!z && string.contains(str))) && !z2) {
                                if (LJ(context.getContentResolver(), ContentUris.withAppendedId(Uri.parse(this.LIZIZ), cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(LJFF(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_id")))) == -1) {
                                    C18LK c18lk = new C18LK(-10, "msg_calendar_remind_delete_failed");
                                    try {
                                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                        return c18lk;
                                    } catch (Throwable th6) {
                                        CatcherTrace.reportThrowable(th6, "c.b.ug.sd.lu.im.man.CalendarReminderManager", "deleteCalendarEvent", "java/lang/Throwable", ProfileManager.VERSION);
                                        th6.getMessage();
                                        C1160410gC4.LIZJ("CalendarReminderManager", th6.getMessage());
                                        return c18lk;
                                    }
                                }
                            }
                        }
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext();
                    } else {
                        LJIIJ("delete", true);
                        C18LK c18lk2 = new C18LK(0, "");
                        try {
                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                            return c18lk2;
                        } catch (Throwable th7) {
                            CatcherTrace.reportThrowable(th7, "c.b.ug.sd.lu.im.man.CalendarReminderManager", "deleteCalendarEvent", "java/lang/Throwable", ProfileManager.VERSION);
                            th7.getMessage();
                            C1160410gC4.LIZJ("CalendarReminderManager", th7.getMessage());
                            return c18lk2;
                        }
                    }
                }
            }
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            LJIIJ("delete", false);
            return new C18LK(-100, stackTraceString);
        }
        LJIIJ("delete", false);
        return new C18LK(-1, "msg_param_error");
    }

    public final void LJIILIIL(final Activity activity, final String str, final InterfaceC817480VvL interfaceC817480VvL, final boolean z) {
        String[] strArr = {"android.permission.WRITE_CALENDAR"};
        if (LuckyCatConfigManager.getInstance().hasPermissions(activity.getApplicationContext(), strArr)) {
            RunnableC436420GxB.LIZ(new Runnable() { // from class: X.18Lo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C18LK c18lkLJII = this.e.LJII(activity.getApplicationContext(), str, z);
                    C21311018Lh c21311018Lh = this.e;
                    InterfaceC817480VvL interfaceC817480VvL2 = interfaceC817480VvL;
                    c21311018Lh.getClass();
                    C21311018Lh.LJIIIZ(c18lkLJII, interfaceC817480VvL2);
                    C21311018Lh.LJIIJ("delete", true);
                }
            });
        } else {
            LuckyCatConfigManager.getInstance().requestPermissions(activity, strArr, new C21311418Ll(this, activity, str, z, interfaceC817480VvL));
        }
    }
}
