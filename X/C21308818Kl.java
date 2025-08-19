package X;

import android.app.Activity;
import android.content.ContentResolver;
import android.database.Cursor;
import android.provider.CalendarContract;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.calendar.model.CalendarErrorCode;
import kotlin.io.CloseableKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.18Kl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21308818Kl extends AbstractC21308718Kk {
    public final void LJ(C21309118Ko c21309118Ko, InterfaceC21309418Kr interfaceC21309418Kr, ContentResolver contentResolver) throws Throwable {
        CalendarErrorCode calendarErrorCode;
        Activity curActivity = getCurActivity();
        if (curActivity == null) {
            interfaceC21309418Kr.onFailure(1, "delete failed.");
            return;
        }
        if (c21309118Ko.LIZIZ) {
            String str = c21309118Ko.LIZJ;
            if (str != null && !StringsKt__StringsKt.isBlank(str) && C818880Vxb.LIZ.LJII(curActivity, c21309118Ko.LIZJ, c21309118Ko.LIZLLL).LIZ()) {
                calendarErrorCode = CalendarErrorCode.Success;
            } else {
                calendarErrorCode = CalendarErrorCode.Failed;
            }
        } else {
            String[] strArr = {c21309118Ko.LIZ};
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, CalendarContract.Events.CONTENT_URI, new String[]{"_id"}, "sync_data1=?", strArr, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                Throwable th = null;
                try {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                        C0H3J.LIZ(contentResolver, CalendarContract.Reminders.CONTENT_URI, "event_id=?", new String[]{String.valueOf(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(0))});
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("delete failed. maybe this identifier ");
                        sb.append(c21309118Ko.LIZ);
                        sb.append(" matches nothing.");
                        StringBuilderCache.release(sb);
                    }
                    CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                } catch (Throwable th2) {
                    try {
                        CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.con.js.xb.cal.reducer.CalendarRemoveReducer", "deleteCalendar", "java/lang/Throwable", ProfileManager.VERSION);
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
            if (C0H3J.LIZ(contentResolver, CalendarContract.Events.CONTENT_URI, "sync_data1=?", strArr) > 0) {
                calendarErrorCode = CalendarErrorCode.Success;
            } else {
                calendarErrorCode = CalendarErrorCode.Failed;
            }
        }
        if (calendarErrorCode != null) {
            if (calendarErrorCode.getValue() == CalendarErrorCode.Success.getValue()) {
                new C19917712pg();
                interfaceC21309418Kr.onSuccess();
            } else {
                interfaceC21309418Kr.onFailure(calendarErrorCode.getValue(), "delete failed.");
            }
        }
    }
}
