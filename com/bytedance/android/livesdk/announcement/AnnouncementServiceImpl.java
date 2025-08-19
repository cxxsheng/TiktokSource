package com.bytedance.android.livesdk.announcement;

import X.AnonymousClass1896;
import X.C0B46;
import X.C1408730mea;
import X.C1460660o0L;
import X.C1488010oiS;
import X.C1488240oip;
import X.C15FL;
import X.C1637570sbg;
import X.C182W;
import X.C18AF;
import X.C18AH;
import X.C18AI;
import X.C18AU;
import X.C212773188i;
import X.C212778188n;
import X.C212780188p;
import X.C2359291HGy;
import X.C289860BHp;
import X.C305300BrB;
import X.C945080aal;
import X.C950560ajb;
import X.InterfaceC1487870oiE;
import X.InterfaceC1488050oiW;
import X.InterfaceC1488180oij;
import X.InterfaceC1488370oj2;
import X.InterfaceC291200BMt;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS85S0200000_30;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.broadcast.api.IBroadcastAnnounceService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.announcement.AnnouncementServiceImpl;
import com.bytedance.android.livesdk.announcement.AnnouncementViewModel;
import com.bytedance.android.livesdk.announcement.instruction.AnnouncementInstructionDialog;
import com.bytedance.android.livesdk.announcement.time.AnnouncementTimeSettingDialog;
import com.bytedance.android.livesdk.announcement.viewholder.AnchorDynamicCardView;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceSettingConfig;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.calendar.EventRecord;
import com.bytedance.timon.calendar.TimonCalendarManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AnnouncementServiceImpl implements IAnnouncementService {
    public static final C18AI Companion = new Object() { // from class: X.18AI
    };
    public final Lazy needShowFanGroupEntry$delegate;
    public final Lazy stickerSwitch$delegate;

    private final C289860BHp<Boolean> getStickerSwitch() {
        return (C289860BHp) this.stickerSwitch$delegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public void fetchAnnouncement() {
        IBroadcastAnnounceService iBroadcastAnnounceService = (IBroadcastAnnounceService) ServiceManager.getService(IBroadcastAnnounceService.class);
        if (iBroadcastAnnounceService != null) {
            iBroadcastAnnounceService.fetchAnnouncement();
        }
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public boolean getNeedShowFanGroupEntry() {
        return ((Boolean) this.needShowFanGroupEntry$delegate.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public boolean currentAnnouncementStickerSwitchStatus() {
        Boolean boolLIZ = getStickerSwitch().LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        return boolLIZ.booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public boolean enable() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OnU
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public boolean enableAnnounceGroupOpt() {
        IBroadcastAnnounceService iBroadcastAnnounceService = (IBroadcastAnnounceService) ServiceManager.getService(IBroadcastAnnounceService.class);
        if (iBroadcastAnnounceService != null) {
            return iBroadcastAnnounceService.enableAnnounceGroupOpt();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public Observable<Boolean> getAnnouncementObserver() {
        IBroadcastAnnounceService iBroadcastAnnounceService = (IBroadcastAnnounceService) ServiceManager.getService(IBroadcastAnnounceService.class);
        if (iBroadcastAnnounceService != null) {
            return iBroadcastAnnounceService.getAnnouncementObserver();
        }
        return null;
    }

    public AnnouncementServiceImpl() {
        ServiceManager.registerService(IAnnouncementService.class, this);
        ALogger.d("announcement", "register announcement service impl");
        this.needShowFanGroupEntry$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(377));
        this.stickerSwitch$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(423));
    }

    public final boolean contextIsValid(Context context) {
        Activity activity;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        boolean z = context instanceof LifecycleOwner;
        if (context == null || !z || activity == null || activity.isFinishing()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public void openAnnouncementChooseDialogOpt(OpenAnnounceChooseConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        IBroadcastAnnounceService iBroadcastAnnounceService = (IBroadcastAnnounceService) ServiceManager.getService(IBroadcastAnnounceService.class);
        if (iBroadcastAnnounceService != null) {
            iBroadcastAnnounceService.openAnnouncementChooseDialogOpt(config);
        }
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public void openAnnouncementCreateDialogOpt(OpenAnnounceSettingConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        IBroadcastAnnounceService iBroadcastAnnounceService = (IBroadcastAnnounceService) ServiceManager.getService(IBroadcastAnnounceService.class);
        if (iBroadcastAnnounceService != null) {
            iBroadcastAnnounceService.openAnnouncementCreateDialogOpt(config);
        }
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public void openAnnouncementCreateSuccessDialog(AnonymousClass1896 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        IBroadcastAnnounceService iBroadcastAnnounceService = (IBroadcastAnnounceService) ServiceManager.getService(IBroadcastAnnounceService.class);
        if (iBroadcastAnnounceService != null) {
            iBroadcastAnnounceService.openAnnouncementCreateSuccessDialog(config);
        }
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public void openAnnouncementDateChooseDialog(C212778188n config) {
        Intrinsics.checkNotNullParameter(config, "config");
        IBroadcastAnnounceService iBroadcastAnnounceService = (IBroadcastAnnounceService) ServiceManager.getService(IBroadcastAnnounceService.class);
        if (iBroadcastAnnounceService != null) {
            iBroadcastAnnounceService.openAnnouncementDateChooseDialog(config);
        }
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public void openAnnouncementMoreSettingDialog(C212780188p config) {
        Intrinsics.checkNotNullParameter(config, "config");
        IBroadcastAnnounceService iBroadcastAnnounceService = (IBroadcastAnnounceService) ServiceManager.getService(IBroadcastAnnounceService.class);
        if (iBroadcastAnnounceService != null) {
            iBroadcastAnnounceService.openAnnouncementMoreSettingDialog(config);
        }
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public void openAnnouncementRepeatWeekChooseDialog(C212773188i config) {
        Intrinsics.checkNotNullParameter(config, "config");
        IBroadcastAnnounceService iBroadcastAnnounceService = (IBroadcastAnnounceService) ServiceManager.getService(IBroadcastAnnounceService.class);
        if (iBroadcastAnnounceService != null) {
            iBroadcastAnnounceService.openAnnouncementRepeatWeekChooseDialog(config);
        }
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public void openAnnouncementSequenceTipDialog(C0B46 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        IBroadcastAnnounceService iBroadcastAnnounceService = (IBroadcastAnnounceService) ServiceManager.getService(IBroadcastAnnounceService.class);
        if (iBroadcastAnnounceService != null) {
            iBroadcastAnnounceService.openAnnouncementSequenceTipDialog(config);
        }
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public void openAnnouncementUpdateDialogOpt(OpenAnnounceSettingConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        IBroadcastAnnounceService iBroadcastAnnounceService = (IBroadcastAnnounceService) ServiceManager.getService(IBroadcastAnnounceService.class);
        if (iBroadcastAnnounceService != null) {
            iBroadcastAnnounceService.openAnnouncementUpdateDialogOpt(config);
        }
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public void changeAnnounceStickSwitchStatus(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeAnnounceStickSwitchStatus canOpen : ");
        sb.append(z);
        ALogger.d("announcement", StringBuilderCache.release(sb));
        getStickerSwitch().LIZIZ(Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public boolean announcementIsOpen(Context context) {
        if (context == null) {
            ALogger.d("announcement", "announcementIsOpen ->  null context");
            return false;
        }
        AnnouncementInfo announcementInfo = getAnnouncementInfo(context, null);
        if (announcementInfo == null) {
            ALogger.d("announcement", "announcementIsOpen ->  null announcement info");
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("announcementIsOpen -> enable : ");
        sb.append(enable());
        sb.append(" ; isValid : ");
        sb.append(announcementInfo.isValid());
        sb.append(" ; time text : ");
        sb.append(announcementInfo.scheduledTimeText);
        sb.append(" ; audit status : ");
        sb.append(announcementInfo.auditStatus);
        sb.append("; stickerSwitch : ");
        sb.append(getStickerSwitch().LIZ());
        ALogger.d("announcement", StringBuilderCache.release(sb));
        if (!enable() || !announcementInfo.isValid() || !Intrinsics.areEqual(announcementInfo.switchStatus, Boolean.TRUE)) {
            return false;
        }
        String scheduledTimeText = announcementInfo.scheduledTimeText;
        Intrinsics.checkNotNullExpressionValue(scheduledTimeText, "scheduledTimeText");
        if (scheduledTimeText.length() <= 0 || announcementInfo.auditStatus != 3 || !getStickerSwitch().LIZ().booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public void openAnnouncementInstructionDialog(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        AnnouncementInstructionDialog.Companion.getClass();
        C15FL.LIZ(context, z);
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public void setAnnouncementInfo(Context context, AnnouncementInfo announcementInfo) {
        AnnouncementViewModel announcementViewModelLIZ;
        ALogger.d("announcement", "setAnnouncementInfo");
        if (!C950560ajb.LIZ.getValue().booleanValue() && (announcementViewModelLIZ = C1460660o0L.LIZ(context)) != null) {
            announcementViewModelLIZ.gl1(announcementInfo, false);
        }
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public AnnouncementInfo getAnnouncementInfo(Context context, AnnouncementInfo announcementInfo) {
        ALogger.d("announcement", "getAnnouncementInfo");
        AnnouncementViewModel announcementViewModelLIZ = C1460660o0L.LIZ(context);
        if (announcementViewModelLIZ == null) {
            return null;
        }
        AnnouncementInfo value = announcementViewModelLIZ.f6226m.getValue();
        if (value == null) {
            if (announcementInfo != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getAnnouncementInfo : use default announce info -> ");
                sb.append(announcementInfo);
                ALogger.d("announcement", StringBuilderCache.release(sb));
                announcementViewModelLIZ.f6226m.setValue(announcementInfo);
                return announcementInfo;
            }
            ALogger.d("announcement", "announcement service : get announcement info null");
        }
        return value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public void operateAnnouncementFromStickPanel(final Context context, final InterfaceC1487870oiE stickerSetCallback) {
        Intrinsics.checkNotNullParameter(stickerSetCallback, "stickerSetCallback");
        ALogger.d("announcement", "operateAnnouncementFromStickPanel");
        if (!contextIsValid(context)) {
            ALogger.d("announcement", "operateAnnouncementFromStickPanel invalid context");
            return;
        }
        final AnnouncementViewModel announcementViewModelLIZ = C1460660o0L.LIZ(context);
        if (announcementViewModelLIZ == null) {
            return;
        }
        NextLiveData<AnnouncementInfo> nextLiveData = announcementViewModelLIZ.f6226m;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        nextLiveData.observe((LifecycleOwner) context, new Observer() { // from class: X.0oiF
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AnnouncementInfo announcementInfo = (AnnouncementInfo) obj;
                if (announcementInfo != null && this.a.contextIsValid(context)) {
                    if (announcementInfo.auditStatus == 3 && announcementInfo.switchStatus.booleanValue()) {
                        C182W value = announcementViewModelLIZ.o.getValue();
                        ALogger.d("announcement", "operateAnnouncementFromStickPanel ->  announcement audit passed!");
                        if (value != null && value.LJI()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("operateAnnouncementFromStickPanel -> set announcement sticker time : ");
                            sb.append(value.LIZIZ());
                            ALogger.d("announcement", StringBuilderCache.release(sb));
                            stickerSetCallback.LIZ(value.LIZIZ());
                            return;
                        }
                        return;
                    }
                    ALogger.d("announcement", "operateAnnouncementFromStickPanel ->  announcement audit status not passed! popup entry dialog");
                    announcementViewModelLIZ.f6226m.removeObservers((LifecycleOwner) context);
                    final AnnouncementServiceImpl announcementServiceImpl = this.a;
                    final Context context2 = context;
                    final InterfaceC1487870oiE interfaceC1487870oiE = stickerSetCallback;
                    announcementServiceImpl.openAnnouncementSettingDialog(context2, false, false, "trailer_prop", "sticker", false, new InterfaceC1488050oiW() { // from class: X.0oiD
                        @Override // X.InterfaceC1488050oiW
                        public final void LIZIZ() {
                        }

                        @Override // X.InterfaceC1488050oiW
                        public final void onDismiss() {
                        }

                        @Override // X.InterfaceC1488050oiW
                        public final void LIZ(boolean z, AnnouncementInfo announcementInfo2, C182W c182w) {
                            if (announcementInfo2 != null && c182w != null) {
                                Boolean bool = announcementInfo2.switchStatus;
                                String str = announcementInfo2.content;
                                String str2 = announcementInfo2.scheduledTimeText;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("operateAnnouncementFromStickPanel ->  announcement settingDialog2 onClose , isOpen : ");
                                sb2.append(bool);
                                sb2.append(" ; content : ");
                                sb2.append(str);
                                ALogger.d("announcement", StringBuilderCache.release(sb2));
                                if (bool.booleanValue() && announcementServiceImpl.contextIsValid(context2)) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("operateAnnouncementFromStickPanel -> set announcement sticker ");
                                    sb3.append(str2);
                                    ALogger.d("announcement", StringBuilderCache.release(sb3));
                                    InterfaceC1487870oiE interfaceC1487870oiE2 = interfaceC1487870oiE;
                                    Intrinsics.checkNotNull(str2);
                                    interfaceC1487870oiE2.LIZ(str2);
                                }
                            }
                        }
                    });
                    return;
                }
                ALogger.d("announcement", "operateAnnouncementFromStickPanel invalid context observer announce info");
            }
        });
        AnnouncementViewModel.al1(announcementViewModelLIZ);
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService
    public Observable<?> subscribeAnnouncement(String secAnchorId, boolean z) {
        Intrinsics.checkNotNullParameter(secAnchorId, "secAnchorId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeAnnouncement ->  secAnchorId : ");
        sb.append(secAnchorId);
        sb.append(" ; subscribe : ");
        sb.append(z);
        ALogger.d("announcement", StringBuilderCache.release(sb));
        return ((AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class)).subscribeAnnouncement(secAnchorId, z);
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService
    public void logAnnouncementShow(String requestPage, String anchorId) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logAnnouncementShow -> requestPage : ");
        sb.append(requestPage);
        sb.append("  anchorId : ");
        sb.append(anchorId);
        ALogger.d("announcement", StringBuilderCache.release(sb));
        HashMap map = new HashMap();
        map.put("request_page", requestPage);
        map.put("author_id", anchorId);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_user_show", map, new Object[0]);
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService, com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService
    public void removeAudienceAnnounceCalendar(Context context, String appointmentId) {
        Activity currentActivity;
        Pair pair;
        Integer numValueOf;
        ICalendarManager.ErrorCode errorCode;
        ICalendarManager.ErrorCode errorCode2;
        Intrinsics.checkNotNullParameter(appointmentId, "appointmentId");
        ActivityUtil.LIZ.getClass();
        Activity context2 = ActivityUtil.LIZLLL();
        boolean z = false;
        if (!(context2 instanceof FragmentActivity)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create AnnouncementSettingDialogOpt, invalid context: ");
            if (context2 == null) {
                z = true;
            }
            sb.append(z);
            ALogger.e("AnnouncementServiceImpl", StringBuilderCache.release(sb));
            return;
        }
        Intrinsics.checkNotNullParameter(context2, "context");
        if (C1408730mea.LIZ.getValue().booleanValue()) {
            C18AU c18au = new C18AU(context2);
            if (new SSettingKey<Boolean>() { // from class: X.0OpO
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                String eventId = AudienceAnnounceCalendarUtil.LIZJ(appointmentId);
                Intrinsics.checkNotNullParameter(eventId, "eventId");
                try {
                    if (eventId.length() == 0) {
                        pair = TuplesKt.to(ICalendarManager.ErrorCode.ArgumentError, null);
                    } else {
                        EventRecord eventByEventId = TimonCalendarManager.INSTANCE.readEventByEventId(eventId);
                        if (eventByEventId != null) {
                            ICalendarManager.ErrorCode errorCode3 = ICalendarManager.ErrorCode.Success;
                            ICalendarManager.EventRecord eventRecord = new ICalendarManager.EventRecord();
                            eventRecord.setEventId(eventByEventId.getEventId());
                            long j = 1000;
                            eventRecord.setStartTime(eventByEventId.getStartTime() / j);
                            eventRecord.setEndTime(eventByEventId.getEndTime() / j);
                            eventRecord.setTitle(eventByEventId.getTitle());
                            eventRecord.setDescription(eventByEventId.getDescription());
                            eventRecord.setAlarmMinutes(eventByEventId.getAlarmMinutes());
                            pair = TuplesKt.to(errorCode3, eventRecord);
                        } else {
                            pair = TuplesKt.to(ICalendarManager.ErrorCode.NotFound, null);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.cal.liv145", "g", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("failed to get calendar event, eventId=");
                    sb2.append(eventId);
                    ALogger.throwable(5, "CalendarManager", StringBuilderCache.release(sb2), th);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("failed to get calendar event, eventId=");
                    sb3.append(eventId);
                    ALogger.e("CalendarManager", StringBuilderCache.release(sb3));
                    pair = TuplesKt.to(ICalendarManager.ErrorCode.Unknown, null);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("key is ");
                sb4.append(eventId);
                sb4.append(", status is ");
                if (pair != null && (errorCode2 = (ICalendarManager.ErrorCode) pair.getFirst()) != null) {
                    numValueOf = Integer.valueOf(errorCode2.getValue());
                } else {
                    numValueOf = null;
                }
                sb4.append(numValueOf);
                ALogger.i("AudienceAnnounceCalendarUtil", StringBuilderCache.release(sb4));
                if (pair == null || (errorCode = (ICalendarManager.ErrorCode) pair.getFirst()) == null || !errorCode.equals(ICalendarManager.ErrorCode.Success)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(appointmentId);
                    sb5.append(" is not exist, return");
                    ALogger.i("AudienceAnnounceCalendarUtil", StringBuilderCache.release(sb5));
                    return;
                }
            }
            if (c18au.LIZIZ()) {
                AudienceAnnounceCalendarUtil.LJ(c18au, appointmentId);
                return;
            }
            IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
            if (iHostApp != null && (currentActivity = iHostApp.getCurrentActivity()) != null) {
                AudienceAnnounceCalendarUtil.LJFF(currentActivity, c18au, context2, false, null, new LinkedHashMap(), appointmentId);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public RecyclerView.ViewHolder createAnchorAnnouncementDynamicViewHolder(final Context context, final boolean z, final String anchorId, final Function0<Unit> announcementSwitchChangeAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(announcementSwitchChangeAction, "announcementSwitchChangeAction");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createAnchorAnnouncementDynamicViewHolder ->  lightTheme : ");
        sb.append(z);
        ALogger.d("announcement", StringBuilderCache.release(sb));
        return new RecyclerView.ViewHolder(context, z, anchorId, announcementSwitchChangeAction) { // from class: X.06Zv
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(new AnchorDynamicCardView(context, z, anchorId, announcementSwitchChangeAction));
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(anchorId, "anchorId");
                Intrinsics.checkNotNullParameter(announcementSwitchChangeAction, "announcementSwitchChangeAction");
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public void openAnnouncementSettingEntryDialog(final Context context, boolean z, String requestPage, InterfaceC1488370oj2 interfaceC1488370oj2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openAnnouncementSettingEntryDialog -> requestPage : ");
        sb.append(requestPage);
        ALogger.d("announcement", StringBuilderCache.release(sb));
        C18AF c18af = AnnouncementEntryDialog.Companion;
        C18AH c18ah = new C18AH() { // from class: X.18AE
            @Override // X.C18AH
            public final void onClose() {
                this.LIZ.getAnnouncementInfo(context, null);
            }
        };
        c18af.getClass();
        C18AF.LIZ(context, z, requestPage, c18ah, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public void openAnnouncementTimeSettingDialog(Context context, boolean z, String requestPage, Function1<? super C182W, Unit> newDateCallback) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(newDateCallback, "newDateCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openAnnouncementTimeSettingDialog ->  requestPage : ");
        sb.append(requestPage);
        ALogger.d("announcement", StringBuilderCache.release(sb));
        if (!contextIsValid(context)) {
            ALogger.d("announcement", "openAnnouncementTimeSettingDialog invalid context");
            return;
        }
        final AnnouncementViewModel announcementViewModelLIZ = C1460660o0L.LIZ(context);
        if (announcementViewModelLIZ != null) {
            NextLiveData<C1488010oiS> nextLiveData = announcementViewModelLIZ.r;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
            nextLiveData.observe(lifecycleOwner, new Observer() { // from class: X.0oiV
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    String str;
                    C1488010oiS c1488010oiS = (C1488010oiS) obj;
                    if (c1488010oiS == null || (str = c1488010oiS.LIZ) == null) {
                        str = "";
                    }
                    ToastUtil.centerToast(str);
                }
            });
            announcementViewModelLIZ.u.observe(lifecycleOwner, new AObjectS85S0200000_30(newDateCallback, announcementViewModelLIZ, 1));
            C182W value = announcementViewModelLIZ.o.getValue();
            InterfaceC291200BMt interfaceC291200BMt = new InterfaceC291200BMt() { // from class: X.0oic
                @Override // X.InterfaceC291200BMt
                public final void LIZ(C182W c182w, boolean z2) {
                    if (z2) {
                        announcementViewModelLIZ.il1(c182w);
                        AnnouncementViewModel.dl1(announcementViewModelLIZ, 0, true, false, null, 29);
                    }
                }
            };
            AnnouncementTimeSettingDialog.Companion.getClass();
            C305300BrB.LIZ(context, value, interfaceC291200BMt, z, requestPage, false);
        }
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService, com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService
    public Disposable queryAnnouncementStatus(long j, boolean z, Function1<? super Boolean, Unit> onSuccess, final Function1<? super Throwable, Unit> onFailed) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        Observable observableQueryAnnouncementInfoOpt$default = AnnouncementApi.CC.queryAnnouncementInfoOpt$default((AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class), j, false, z, 2, null);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable observableCompose = observableQueryAnnouncementInfoOpt$default.compose(new C945080aal());
        Intrinsics.checkNotNullExpressionValue(observableCompose, "compose(...)");
        return RxUtilKt.LJ(observableCompose).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(onSuccess, (Function1<? super Boolean, Unit>) 268), 153), new AConsumerS130S0100000_43((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.livesdk.announcement.AnnouncementServiceImpl.queryAnnouncementStatus.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Function1<Throwable, Unit> function1 = onFailed;
                Intrinsics.checkNotNull(th2);
                function1.invoke(th2);
                return Unit.INSTANCE;
            }
        }, 153));
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public RecyclerView.ViewHolder createAudienceAnnouncementDynamicViewHolder(final Context context, final String secUid, final boolean z, final String requestPage, final String anchorId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createAudienceAnnouncementDynamicViewHolder ->  requestPage : ");
        sb.append(requestPage);
        sb.append(", lightTheme : ");
        sb.append(z);
        ALogger.d("announcement", StringBuilderCache.release(sb));
        return new RecyclerView.ViewHolder(context, secUid, requestPage, anchorId, z) { // from class: X.06ju
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(new C1733706js(context, secUid, requestPage, anchorId, z));
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(secUid, "secUid");
                Intrinsics.checkNotNullParameter(requestPage, "requestPage");
                Intrinsics.checkNotNullParameter(anchorId, "anchorId");
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService, com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService
    public Disposable subscribeAnnouncementOpt(long j, String str, String str2, boolean z, String str3, Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeAnnouncement ->  appointmentId : ");
        sb.append(j);
        sb.append(" ; subscribe : ");
        sb.append(z);
        ALogger.d("announcement", StringBuilderCache.release(sb));
        if (z) {
            return RxUtilKt.LJ(((AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class)).subscribeAnnouncementOpt(Long.valueOf(j), str, str2, str3)).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(onSuccess, (Function0<Unit>) 269), 153), new AConsumerS130S0100000_43((Function1) AFLambdaS378S0000000_20.get$arr$(14), 153));
        }
        return RxUtilKt.LJ(((AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class)).unSubscribeAnnouncementOpt(Long.valueOf(j), str, str2, str3)).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(onSuccess, (Function0<Unit>) 270), 153), new AConsumerS130S0100000_43((Function1) AFLambdaS378S0000000_20.get$arr$(15), 153));
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public Object createAnnouncementEntryWidget(Context context, boolean z, String requestPage, InterfaceC1488180oij dialogDismissCallback, String liveType, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(dialogDismissCallback, "dialogDismissCallback");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createAnnouncementEntryWidget -> requestPage : ");
        sb.append(requestPage);
        ALogger.d("announcement", StringBuilderCache.release(sb));
        return new AnnouncementEntryWidget(z, requestPage, dialogDismissCallback, liveType, z2, z3);
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public void openAnnouncementSettingDialog(Context context, boolean z, boolean z2, String requestPage, String enterFrom, boolean z3, InterfaceC1488050oiW interfaceC1488050oiW) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openAnnouncementSettingDialog ->  enterFrom: ");
        sb.append(enterFrom);
        ALogger.d("announcement", StringBuilderCache.release(sb));
        C1488240oip c1488240oip = AnnouncementSettingDialog2.Companion;
        boolean needShowFanGroupEntry = getNeedShowFanGroupEntry();
        c1488240oip.getClass();
        C1488240oip.LIZ(context, z, requestPage, enterFrom, "", z2, needShowFanGroupEntry, z3, false, interfaceC1488050oiW);
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService, com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService
    public boolean addAudienceAnnounceCalendar(Context context, long j, String anchorId, String nickName, int i, Map<String, String> logParams, List<Integer> list) {
        boolean z;
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        ActivityUtil.LIZ.getClass();
        Activity activityLIZLLL = ActivityUtil.LIZLLL();
        if (!(activityLIZLLL instanceof FragmentActivity)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create AnnouncementSettingDialogOpt, invalid context: ");
            if (activityLIZLLL == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            ALogger.e("AnnouncementServiceImpl", StringBuilderCache.release(sb));
            return false;
        }
        return AudienceAnnounceCalendarUtil.LIZ(activityLIZLLL, j, anchorId, nickName, i, logParams, list);
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public boolean addAudienceAnnounceCalendar(Context context, String scheduled_date, String scheduled_time, String anchorId, String nickName, int i, Map<String, String> logParams, List<Integer> list) {
        boolean z;
        Intrinsics.checkNotNullParameter(scheduled_date, "scheduled_date");
        Intrinsics.checkNotNullParameter(scheduled_time, "scheduled_time");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        ActivityUtil.LIZ.getClass();
        Activity activityLIZLLL = ActivityUtil.LIZLLL();
        if (!(activityLIZLLL instanceof FragmentActivity)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create AnnouncementSettingDialogOpt, invalid context: ");
            if (activityLIZLLL == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            ALogger.e("AnnouncementServiceImpl", StringBuilderCache.release(sb));
            return false;
        }
        try {
            return AudienceAnnounceCalendarUtil.LIZ(activityLIZLLL, AudienceAnnounceCalendarUtil.LJII(scheduled_date, scheduled_time), anchorId, nickName, i, logParams, list);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ann3.ann38", "aaudann1cal4", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.bytedance.android.livesdkapi.announcement.IAnnouncementService
    public void openAnnouncementSettingDialogPreview(Context context, boolean z, String requestPage, String enterFrom, String liveType, boolean z2, boolean z3, boolean z4, boolean z5, Map<String, String> previewExtraLog, InterfaceC1488050oiW interfaceC1488050oiW) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(previewExtraLog, "previewExtraLog");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openAnnouncementSettingDialog ->  enterFrom: ");
        sb.append(enterFrom);
        ALogger.d("announcement", StringBuilderCache.release(sb));
        AnnouncementSettingDialog2.Companion.getClass();
        C1488240oip.LIZJ(context, z, requestPage, enterFrom, liveType, z2, z3, z4, z5, previewExtraLog, interfaceC1488050oiW);
    }
}
