package com.bytedance.android.livesdk.calendar;

import X.C21305218Jb;
import X.InterfaceC21283418Ar;
import Y.AFunctionS463S0100000_30;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.CalendarContract;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS568S0200000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CalendarManager implements ICalendarManager {
    public static final String[] LIZIZ = {"LOCAL", "com.android.huawei.phone", "com.xiaomi"};
    public final Context LIZ;

    public static int LIZIZ(ContentResolver contentResolver, Uri uri, String[] strArr) {
        if (HeliosOptimize.shouldSkip(240019, contentResolver)) {
            return contentResolver.delete(uri, "sync_data1=?", strArr);
        }
        Object[] objArr = {uri, "sync_data1=?", strArr};
        if (HeliosOptimize.shouldSkip(240019, contentResolver, objArr)) {
            return contentResolver.delete(uri, "sync_data1=?", strArr);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1261758214);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240019, "android/content/ContentResolver", "delete", contentResolver, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contentResolver.delete(uri, "sync_data1=?", strArr);
    }

    public final ContentResolver LJ() {
        return this.LIZ.getContentResolver();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C21305218Jb LJFF() throws java.lang.Throwable {
        /*
            r12 = this;
            android.net.Uri r7 = android.provider.CalendarContract.Calendars.CONTENT_URI
            java.lang.String r0 = "CONTENT_URI"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            java.lang.String r0 = "_id"
            java.lang.String r1 = "name"
            java.lang.String r2 = "calendar_displayName"
            java.lang.String r3 = "account_name"
            java.lang.String r4 = "account_type"
            java.lang.String r5 = "visible"
            java.lang.String r6 = "ownerAccount"
            java.lang.String[] r8 = new java.lang.String[]{r0, r1, r2, r3, r4, r5, r6}
            android.content.ContentResolver r6 = r12.LJ()
            r9 = 0
            r10 = r9
            r11 = r9
            android.database.Cursor r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r6, r7, r8, r9, r10, r11)
            r2 = 0
            if (r6 == 0) goto L4f
            com.bytedance.android.livesdk.calendar.CalendarManager$getCalendars$1$1 r0 = new com.bytedance.android.livesdk.calendar.CalendarManager$getCalendars$1$1     // Catch: java.lang.Throwable -> L35
            r0.<init>(r6, r2)     // Catch: java.lang.Throwable -> L35
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.sequence(r0)     // Catch: java.lang.Throwable -> L35
            java.util.List r5 = kotlin.sequences.SequencesKt.toList(r0)     // Catch: java.lang.Throwable -> L35
            goto L4a
        L35:
            r5 = move-exception
            java.lang.String r4 = "c.b.a.li.cal.cal3"
            java.lang.String r3 = "gcal9"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r3, r1, r0)     // Catch: java.lang.Throwable -> L45
            throw r5     // Catch: java.lang.Throwable -> L42
        L42:
            r0 = move-exception
            r2 = r5
            goto L46
        L45:
            r0 = move-exception
        L46:
            kotlin.io.CloseableKt.closeFinally(r6, r2)
            throw r0
        L4a:
            kotlin.io.CloseableKt.closeFinally(r6, r2)
            if (r5 != 0) goto L53
        L4f:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
        L53:
            java.util.Iterator r4 = r5.iterator()
        L57:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Ldf
            java.lang.Object r3 = r4.next()
            r0 = r3
            X.18Jb r0 = (X.C21305218Jb) r0
            java.lang.String[] r1 = com.bytedance.android.livesdk.calendar.CalendarManager.LIZIZ
            java.lang.String r0 = r0.LIZLLL
            boolean r0 = kotlin.collections.ArraysKt.contains(r1, r0)
            if (r0 == 0) goto L57
        L6e:
            X.18Jb r3 = (X.C21305218Jb) r3
            if (r3 != 0) goto Lb0
            java.util.Iterator r6 = r5.iterator()
        L76:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lad
            java.lang.Object r5 = r6.next()
            r4 = r5
            X.18Jb r4 = (X.C21305218Jb) r4
            java.lang.String r3 = r4.LIZLLL
            if (r3 == 0) goto L76
            int r1 = r3.hashCode()
            r0 = -1116924142(0xffffffffbd6d1712, float:-0.05788333)
            if (r1 == r0) goto Lc6
            r0 = 879034182(0x3464ff46, float:2.1327023E-7)
            if (r1 == r0) goto Lb1
            r0 = 1664859374(0x633bbcee, float:3.463155E21)
            if (r1 != r0) goto L76
            java.lang.String r0 = "com.smartisan.localcalendar"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L76
            java.lang.String r1 = r4.LJI
            java.lang.String r0 = "Local"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L76
        Lac:
            r2 = r5
        Lad:
            r3 = r2
            X.18Jb r3 = (X.C21305218Jb) r3
        Lb0:
            return r3
        Lb1:
            java.lang.String r0 = "com.google"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L76
            java.lang.String r1 = r4.LJ
            if (r1 == 0) goto L76
            java.lang.String r0 = r4.LJI
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L76
            goto Lac
        Lc6:
            java.lang.String r1 = "My calendar"
            boolean r0 = r3.equals(r1)
            if (r0 == 0) goto L76
            java.lang.String r0 = r4.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L76
            java.lang.String r0 = r4.LJI
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L76
            goto Lac
        Ldf:
            r3 = r2
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.calendar.CalendarManager.LJFF():X.18Jb");
    }

    public CalendarManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public final Integer LIZLLL(long j) throws Throwable {
        Uri CONTENT_URI = CalendarContract.Reminders.CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(CONTENT_URI, "CONTENT_URI");
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(LJ(), CONTENT_URI, new String[]{"minutes"}, "event_id=?", new String[]{String.valueOf(j)}, null);
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
            try {
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                    Integer numValueOf = Integer.valueOf(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(0));
                    CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                    return numValueOf;
                }
                CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.cal.cal3", "galamin4", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th = th2;
                        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, th);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = null;
                }
            }
        }
        return null;
    }

    public final boolean LJI(String str) throws Throwable {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sync_data1=?");
        sb.append(" and (deleted != 1)");
        String strRelease = StringBuilderCache.release(sb);
        boolean z = true;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(LJ(), CalendarContract.Events.CONTENT_URI, new String[0], strRelease, new String[]{str}, null);
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
            return false;
        }
        Throwable th = null;
        try {
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount() <= 0) {
                z = false;
            }
            CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
            return z;
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.b.a.li.cal.cal3", "iseexi2", "java/lang/Throwable", ProfileManager.VERSION);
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

    public final Pair<ICalendarManager.ErrorCode, ICalendarManager.EventRecord> LIZJ(String eventId) {
        Pair<ICalendarManager.ErrorCode, ICalendarManager.EventRecord> pair;
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.cal.cal3", "g", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed to get calendar event, eventId=");
            sb.append(eventId);
            ALogger.throwable(5, "CalendarManager", StringBuilderCache.release(sb), th);
        }
        if (eventId.length() == 0) {
            return TuplesKt.to(ICalendarManager.ErrorCode.ArgumentError, null);
        }
        if (ContextCompat.checkSelfPermission(this.LIZ, "android.permission.READ_CALENDAR") == 0) {
            Uri CONTENT_URI = CalendarContract.Events.CONTENT_URI;
            Intrinsics.checkNotNullExpressionValue(CONTENT_URI, "CONTENT_URI");
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(LJ(), CONTENT_URI, new String[]{"sync_data1", "dtstart", "dtend", MiPushMessage.KEY_TITLE, MiPushMessage.KEY_DESC, "_id"}, "sync_data1=?", new String[]{eventId}, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                        ICalendarManager.ErrorCode errorCode = ICalendarManager.ErrorCode.Success;
                        ICalendarManager.EventRecord eventRecord = new ICalendarManager.EventRecord();
                        eventRecord.setEventId(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(0));
                        long j = 1000;
                        eventRecord.setStartTime(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(1) / j);
                        eventRecord.setEndTime(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(2) / j);
                        eventRecord.setTitle(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(3));
                        eventRecord.setDescription(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(4));
                        eventRecord.setAlarmMinutes(LIZLLL(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(5)));
                        pair = TuplesKt.to(errorCode, eventRecord);
                    } else {
                        pair = TuplesKt.to(ICalendarManager.ErrorCode.NotFound, null);
                    }
                    CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                    return pair;
                } finally {
                    th = th;
                }
            }
            return TuplesKt.to(ICalendarManager.ErrorCode.Unknown, null);
        }
        return TuplesKt.to(ICalendarManager.ErrorCode.NoPermission, null);
    }

    public final ICalendarManager.ErrorCode LIZ(ICalendarManager.EventParams event) {
        String title;
        boolean z;
        boolean z2;
        boolean z3;
        Long lValueOf;
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            String eventId = event.getEventId();
            if (eventId == null) {
                return ICalendarManager.ErrorCode.ArgumentError;
            }
            String eventId2 = event.getEventId();
            boolean z4 = true;
            if (eventId2 != null && eventId2.length() != 0 && (title = event.getTitle()) != null && title.length() != 0 && event.getStartTime() > 0 && event.getEndTime() > 0 && event.getStartTime() <= event.getEndTime()) {
                if (ContextCompat.checkSelfPermission(this.LIZ, "android.permission.READ_CALENDAR") != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z && ContextCompat.checkSelfPermission(this.LIZ, "android.permission.WRITE_CALENDAR") == 0) {
                    if (LJI(eventId)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("eventId already exists: ");
                        sb.append(event);
                        ALogger.i("CalendarManager", StringBuilderCache.release(sb));
                        return ICalendarManager.ErrorCode.AlreadyExists;
                    }
                    C21305218Jb c21305218JbLJFF = LJFF();
                    if (c21305218JbLJFF == null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("no available local calendar: ");
                        sb2.append(event);
                        ALogger.e("CalendarManager", StringBuilderCache.release(sb2));
                        return ICalendarManager.ErrorCode.NoAccount;
                    }
                    List<Integer> scheduledWeekDays = event.getScheduledWeekDays();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("calendar_id", Long.valueOf(c21305218JbLJFF.LIZ));
                    contentValues.put("eventTimezone", TimeZone.getDefault().getID());
                    long j = 1000;
                    contentValues.put("dtstart", Long.valueOf(event.getStartTime() * j));
                    if (scheduledWeekDays != null && (!scheduledWeekDays.isEmpty())) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(scheduledWeekDays, 10));
                        Iterator<T> it = scheduledWeekDays.iterator();
                        while (it.hasNext()) {
                            switch (((Number) it.next()).intValue()) {
                                case 0:
                                    str = "SU";
                                    break;
                                case 1:
                                    str = "MO";
                                    break;
                                case 2:
                                    str = "TU";
                                    break;
                                case 3:
                                    str = "WE";
                                    break;
                                case 4:
                                    str = "TH";
                                    break;
                                case 5:
                                    str = "FR";
                                    break;
                                case 6:
                                    str = "SA";
                                    break;
                                default:
                                    str = "";
                                    break;
                            }
                            arrayList.add(str);
                        }
                        String strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList);
                        Intrinsics.checkNotNull(strJoin);
                        if (strJoin.length() > 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("FREQ=WEEKLY;INTERVAL=1;BYDAY=");
                            sb3.append(strJoin);
                            contentValues.put("rrule", StringBuilderCache.release(sb3));
                            contentValues.put("duration", "P1H");
                        }
                    } else {
                        contentValues.put("dtend", Long.valueOf(event.getEndTime() * j));
                    }
                    String description = event.getDescription();
                    if (description != null && description.length() != 0) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (!z3) {
                        contentValues.put(MiPushMessage.KEY_DESC, event.getDescription());
                    }
                    contentValues.put(MiPushMessage.KEY_TITLE, event.getTitle());
                    contentValues.put(MiPushMessage.KEY_DESC, event.getDescription());
                    contentValues.put("sync_data1", event.getEventId());
                    ContentResolver contentResolverLJ = LJ();
                    Uri CONTENT_URI = CalendarContract.Events.CONTENT_URI;
                    Intrinsics.checkNotNullExpressionValue(CONTENT_URI, "CONTENT_URI");
                    Uri uriBuild = CONTENT_URI.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter("account_name", "com.bytedance").appendQueryParameter("account_type", "LOCAL").build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                    Uri uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(contentResolverLJ, uriBuild, contentValues);
                    Integer alarmMinutes = event.getAlarmMinutes();
                    if (uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert != null && alarmMinutes != null) {
                        int iIntValue = alarmMinutes.intValue();
                        String lastPathSegment = uriCom_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert.getLastPathSegment();
                        if (lastPathSegment != null) {
                            lValueOf = Long.valueOf(Long.parseLong(lastPathSegment));
                        } else {
                            lValueOf = null;
                        }
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("minutes", Integer.valueOf(iIntValue));
                        contentValues2.put("event_id", lValueOf);
                        contentValues2.put("method", (Integer) 1);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(LJ(), CalendarContract.Reminders.CONTENT_URI, contentValues2);
                    }
                    MiddlewareLiveLogger.inst().sendLog("livesdk_system_calendar_build", MapsKt__MapsKt.mapOf(TuplesKt.to("event_id", event.getEventId()), TuplesKt.to("anchor_id", event.LIZ())), new Object[0]);
                    return ICalendarManager.ErrorCode.Success;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("no calendar permission: read=");
                if (ContextCompat.checkSelfPermission(this.LIZ, "android.permission.READ_CALENDAR") == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb4.append(z2);
                sb4.append(" write=");
                if (ContextCompat.checkSelfPermission(this.LIZ, "android.permission.WRITE_CALENDAR") != 0) {
                    z4 = false;
                }
                sb4.append(z4);
                ALogger.e("CalendarManager", StringBuilderCache.release(sb4));
                return ICalendarManager.ErrorCode.NoPermission;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("invalid event params: ");
            sb5.append(event);
            ALogger.e("CalendarManager", StringBuilderCache.release(sb5));
            return ICalendarManager.ErrorCode.ArgumentError;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.cal.cal3", "a", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.throwable(5, "CalendarManager", "failed to add calendar event", th);
            return ICalendarManager.ErrorCode.Unknown;
        }
    }

    public final ICalendarManager.ErrorCode LJII(String eventId, String anchorId) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        try {
            if (eventId.length() == 0) {
                return ICalendarManager.ErrorCode.ArgumentError;
            }
            if (ContextCompat.checkSelfPermission(this.LIZ, "android.permission.WRITE_CALENDAR") == 0) {
                if (LIZIZ(LJ(), CalendarContract.Events.CONTENT_URI, new String[]{eventId}) > 0) {
                    MiddlewareLiveLogger.inst().sendLog("livesdk_system_calendar_cancel", MapsKt__MapsKt.mapOf(TuplesKt.to("event_id", eventId), TuplesKt.to("anchor_id", anchorId)), new Object[0]);
                    return ICalendarManager.ErrorCode.Success;
                }
                return ICalendarManager.ErrorCode.NotFound;
            }
            return ICalendarManager.ErrorCode.NoPermission;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.cal.cal3", "rem", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.throwable(5, "CalendarManager", "failed to add calendar event", th);
            return ICalendarManager.ErrorCode.Unknown;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Single<ICalendarManager.ErrorCode> LJIIIIZZ(ICalendarManager.EventParams event, InterfaceC21283418Ar handler) {
        Single singleFlatMap;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(handler, "handler");
        ALambdaS568S0200000_43 aLambdaS568S0200000_43 = new ALambdaS568S0200000_43(this, event, 14);
        if (ContextCompat.checkSelfPermission(this.LIZ, "android.permission.READ_CALENDAR") == 0 && ContextCompat.checkSelfPermission(this.LIZ, "android.permission.WRITE_CALENDAR") == 0) {
            Object objInvoke = aLambdaS568S0200000_43.invoke();
            Intrinsics.checkNotNull(objInvoke);
            return (Single) objInvoke;
        }
        if (LivePluginProperties.LJIJJ.LIZ().booleanValue()) {
            singleFlatMap = Single.error(new Exception("user had denied calendar permission before"));
        } else {
            singleFlatMap = handler.LIZIZ().onErrorReturnItem(new int[]{-1}).observeOn(AndroidSchedulers.mainThread()).flatMap(new AFunctionS463S0100000_30((Function1) new ALambdaS927S0100000_43(aLambdaS568S0200000_43, (Function0<Unit>) 276), 41));
        }
        Intrinsics.checkNotNull(singleFlatMap);
        return singleFlatMap;
    }
}
