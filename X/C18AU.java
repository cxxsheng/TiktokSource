package X;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.calendar.EventRecord;
import com.bytedance.timon.calendar.Frequency;
import com.bytedance.timon.calendar.ICalendarEventCallback;
import com.bytedance.timon.calendar.ResultCode;
import com.bytedance.timon.calendar.TimonCalendarManager;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18AU, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C18AU {
    public final Context LIZ;

    public final boolean LIZIZ() {
        if (ContextCompat.checkSelfPermission(this.LIZ, "android.permission.WRITE_CALENDAR") == 0) {
            return true;
        }
        return false;
    }

    public C18AU(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        TimonCalendarManager.INSTANCE.init(context);
    }

    public final Single LIZJ(final String eventId) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        try {
            if (eventId.length() == 0) {
                Single singleFromCallable = Single.fromCallable(new Callable() { // from class: X.18AZ
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return ICalendarManager.ErrorCode.ArgumentError;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(singleFromCallable, "fromCallable(...)");
                return singleFromCallable;
            }
            if (!LIZIZ()) {
                Single singleFromCallable2 = Single.fromCallable(new Callable() { // from class: X.18Aa
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return ICalendarManager.ErrorCode.NoPermission;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(singleFromCallable2, "fromCallable(...)");
                return singleFromCallable2;
            }
            Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.18Ad
                public final /* synthetic */ String LIZJ = "";

                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(final SingleEmitter<ICalendarManager.ErrorCode> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    TimonCalendarManager timonCalendarManager = TimonCalendarManager.INSTANCE;
                    Context context = this.LIZ.LIZ;
                    final String str = eventId;
                    final String str2 = this.LIZJ;
                    timonCalendarManager.deleteEvent(context, str, new ICalendarEventCallback() { // from class: X.18Ae
                        @Override // com.bytedance.timon.calendar.ICalendarEventCallback
                        public final void onResult(boolean z, ResultCode errorCode, String msg) {
                            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            if (z) {
                                C2359291HGy.LIZLLL().sendLog("livesdk_system_calendar_cancel", MapsKt__MapsKt.mapOf(TuplesKt.to("event_id", str), TuplesKt.to("anchor_id", str2)), new Object[0]);
                                it.onSuccess(ICalendarManager.ErrorCode.Success);
                                return;
                            }
                            int i = C21283718Au.LIZ[errorCode.ordinal()];
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        if (i != 4) {
                                            it.onSuccess(ICalendarManager.ErrorCode.Unknown);
                                            return;
                                        } else {
                                            it.onSuccess(ICalendarManager.ErrorCode.NoAccount);
                                            return;
                                        }
                                    }
                                    it.onSuccess(ICalendarManager.ErrorCode.NoPermission);
                                    return;
                                }
                                it.onSuccess(ICalendarManager.ErrorCode.ArgumentError);
                                return;
                            }
                            it.onSuccess(ICalendarManager.ErrorCode.NotFound);
                        }
                    });
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
            return singleCreate;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.cal.liv145", "rem", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.throwable(5, "CalendarManager", "failed to add calendar event", th);
            Single singleFromCallable3 = Single.fromCallable(new Callable() { // from class: X.18Ab
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return ICalendarManager.ErrorCode.Unknown;
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleFromCallable3, "fromCallable(...)");
            return singleFromCallable3;
        }
    }

    public final Single<ICalendarManager.ErrorCode> LIZ(final ICalendarManager.EventParams event) {
        String title;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            if (event.getEventId() == null) {
                Single<ICalendarManager.ErrorCode> singleFromCallable = Single.fromCallable(new Callable() { // from class: X.18AV
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return ICalendarManager.ErrorCode.ArgumentError;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(singleFromCallable, "fromCallable(...)");
                return singleFromCallable;
            }
            String eventId = event.getEventId();
            if (eventId != null && eventId.length() != 0 && (title = event.getTitle()) != null && title.length() != 0 && event.getStartTime() > 0 && event.getEndTime() > 0 && event.getStartTime() <= event.getEndTime()) {
                if (!LIZIZ()) {
                    ALogger.e("CalendarManager", "no calendar permission: write=" + LIZIZ());
                    Single<ICalendarManager.ErrorCode> singleFromCallable2 = Single.fromCallable(new Callable() { // from class: X.18AX
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return ICalendarManager.ErrorCode.NoPermission;
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(singleFromCallable2, "fromCallable(...)");
                    return singleFromCallable2;
                }
                Single<ICalendarManager.ErrorCode> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.18Al
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(final SingleEmitter<ICalendarManager.ErrorCode> it) {
                        EventRecord eventRecord;
                        Integer numValueOf;
                        Intrinsics.checkNotNullParameter(it, "it");
                        TimonCalendarManager timonCalendarManager = TimonCalendarManager.INSTANCE;
                        C18AU c18au = this.LIZ;
                        Context context = c18au.LIZ;
                        ICalendarManager.EventParams eventParams = event;
                        c18au.getClass();
                        String str = "";
                        if (new SSettingKey<Boolean>() { // from class: X.0OnC
                            {
                                Boolean bool = Boolean.TRUE;
                            }
                        }.getValue().booleanValue()) {
                            Integer value = C902540ZMb.LIZ.getValue();
                            List<Integer> scheduledWeekDays = eventParams.getScheduledWeekDays();
                            boolean z = false;
                            if (scheduledWeekDays != null && !scheduledWeekDays.isEmpty()) {
                                List<Integer> scheduledWeekDays2 = eventParams.getScheduledWeekDays();
                                if (scheduledWeekDays2 != null) {
                                    numValueOf = Integer.valueOf(scheduledWeekDays2.size() * value.intValue() * 4);
                                } else {
                                    numValueOf = null;
                                }
                            } else {
                                numValueOf = 0;
                            }
                            eventRecord = new EventRecord();
                            long j = 1000;
                            eventRecord.setStartTime(eventParams.getStartTime() * j);
                            eventRecord.setEndTime(eventParams.getEndTime() * j);
                            eventRecord.setTitle(eventParams.getTitle());
                            eventRecord.setDescription(eventParams.getDescription());
                            eventRecord.setAlarmMinutes(eventParams.getAlarmMinutes());
                            String eventId2 = eventParams.getEventId();
                            if (eventId2 != null) {
                                str = eventId2;
                            }
                            eventRecord.setEventId(str);
                            eventRecord.setRepeatFrequency(Frequency.WEEKLY.getValue());
                            eventRecord.setRepeatCount(numValueOf);
                            List<Integer> scheduledWeekDays3 = eventParams.getScheduledWeekDays();
                            if (scheduledWeekDays3 == null || scheduledWeekDays3.isEmpty()) {
                                z = true;
                            }
                            eventRecord.setRepeat(!z);
                            eventRecord.setScheduledWeekDays(eventParams.getScheduledWeekDays());
                            eventRecord.setAppUrl(eventParams.getAppUrl());
                        } else {
                            eventRecord = new EventRecord();
                            long j2 = 1000;
                            eventRecord.setStartTime(eventParams.getStartTime() * j2);
                            eventRecord.setEndTime(eventParams.getEndTime() * j2);
                            eventRecord.setTitle(eventParams.getTitle());
                            eventRecord.setDescription(eventParams.getDescription());
                            eventRecord.setAlarmMinutes(eventParams.getAlarmMinutes());
                            String eventId3 = eventParams.getEventId();
                            if (eventId3 != null) {
                                str = eventId3;
                            }
                            eventRecord.setEventId(str);
                            eventRecord.setScheduledWeekDays(eventParams.getScheduledWeekDays());
                            eventRecord.setAppUrl(eventParams.getAppUrl());
                        }
                        final ICalendarManager.EventParams eventParams2 = event;
                        timonCalendarManager.insertOrUpdate(context, eventRecord, new ICalendarEventCallback() { // from class: X.18Aj
                            @Override // com.bytedance.timon.calendar.ICalendarEventCallback
                            public final void onResult(boolean z2, ResultCode errorCode, String msg) {
                                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                if (z2) {
                                    C2359291HGy.LIZLLL().sendLog("livesdk_system_calendar_build", MapsKt__MapsKt.mapOf(TuplesKt.to("event_id", eventParams2.getEventId()), TuplesKt.to("anchor_id", eventParams2.LIZ())), new Object[0]);
                                    it.onSuccess(ICalendarManager.ErrorCode.Success);
                                    return;
                                }
                                int i = C21283818Av.LIZ[errorCode.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            it.onSuccess(ICalendarManager.ErrorCode.Unknown);
                                            return;
                                        } else {
                                            it.onSuccess(ICalendarManager.ErrorCode.NoAccount);
                                            return;
                                        }
                                    }
                                    it.onSuccess(ICalendarManager.ErrorCode.NoPermission);
                                    return;
                                }
                                it.onSuccess(ICalendarManager.ErrorCode.ArgumentError);
                            }
                        });
                    }
                });
                Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
                return singleCreate;
            }
            ALogger.e("CalendarManager", "invalid event params: " + event);
            Single<ICalendarManager.ErrorCode> singleFromCallable3 = Single.fromCallable(new Callable() { // from class: X.18AW
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return ICalendarManager.ErrorCode.ArgumentError;
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleFromCallable3, "fromCallable(...)");
            return singleFromCallable3;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.cal.liv145", "asin", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.throwable(5, "CalendarManager", "failed to add calendar event", th);
            Single<ICalendarManager.ErrorCode> singleFromCallable4 = Single.fromCallable(new Callable() { // from class: X.18AY
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return ICalendarManager.ErrorCode.Unknown;
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleFromCallable4, "fromCallable(...)");
            return singleFromCallable4;
        }
    }
}
