package com.bytedance.android.live.broadcast.utils;

import X.C1408590meM;
import X.C1621630sBy;
import X.C18AO;
import X.C18AU;
import X.C212781188q;
import Y.AConsumerS130S0100000_43;
import android.content.Context;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import com.bytedance.android.live.broadcast.utils.AnnounceCalendarUtil;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS94S1000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnnounceCalendarUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static final class Companion {
        public static String LIZIZ(String str) {
            if (!C1408590meM.LIZ.getValue().booleanValue()) {
                return "announced_broadcast_event";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("announced_broadcast_event");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }

        public static void LIZJ(C18AU c18au, Context context, String appointmentId) {
            Disposable disposableSubscribe;
            Single singleLIZJ;
            Single singleSubscribeOn;
            Intrinsics.checkNotNullParameter(appointmentId, "appointmentId");
            String strLIZIZ = LIZIZ(appointmentId);
            if (c18au != null && (singleLIZJ = c18au.LIZJ(strLIZIZ)) != null && (singleSubscribeOn = singleLIZJ.subscribeOn(AndroidSchedulers.mainThread())) != null) {
                disposableSubscribe = singleSubscribeOn.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS94S1000000_43(strLIZIZ, 3), 86), new AConsumerS130S0100000_43((Function1) new ALambdaS94S1000000_43(strLIZIZ, 4), 86));
            } else {
                disposableSubscribe = null;
            }
            C212781188q.LIZ(context, disposableSubscribe);
        }

        public static void LIZ(final C18AU c18au, final Context context, final boolean z, final C18AO c18ao, final List list, final String appointmentId) {
            Disposable disposableSubscribe;
            Single singleLIZJ;
            Single singleSubscribeOn;
            Intrinsics.checkNotNullParameter(appointmentId, "appointmentId");
            String strLIZIZ = LIZIZ(appointmentId);
            if (c18au != null && (singleLIZJ = c18au.LIZJ(strLIZIZ)) != null && (singleSubscribeOn = singleLIZJ.subscribeOn(AndroidSchedulers.mainThread())) != null) {
                disposableSubscribe = singleSubscribeOn.subscribe(new AConsumerS130S0100000_43((Function1) new Function1<ICalendarManager.ErrorCode, Unit>() { // from class: com.bytedance.android.live.broadcast.utils.AnnounceCalendarUtil$Companion$addCalendar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ICalendarManager.ErrorCode errorCode) {
                        ICalendarManager.EventParams eventParams;
                        String str;
                        String str2;
                        Single<ICalendarManager.ErrorCode> singleLIZ;
                        Single<ICalendarManager.ErrorCode> singleSubscribeOn2;
                        Single<ICalendarManager.ErrorCode> singleObserveOn;
                        ICalendarManager.ErrorCode errorCode2 = errorCode;
                        if (errorCode2 == ICalendarManager.ErrorCode.Success || errorCode2 == ICalendarManager.ErrorCode.NotFound) {
                            C18AU c18au2 = c18au;
                            Context context2 = context;
                            boolean z2 = z;
                            C18AO c18ao2 = c18ao;
                            List<Integer> list2 = list;
                            String strLIZIZ2 = AnnounceCalendarUtil.Companion.LIZIZ(appointmentId);
                            long j = 0;
                            Disposable disposableSubscribe2 = null;
                            if (z2) {
                                eventParams = new ICalendarManager.EventParams();
                                eventParams.setEventId(strLIZIZ2);
                                AnnouncementDataSource announcementDataSourceLIZJ = AnnouncementDataSource.Companion.LIZJ(context2);
                                if (announcementDataSourceLIZJ != null) {
                                    j = announcementDataSourceLIZJ.d;
                                }
                                eventParams.setStartTime(j);
                                eventParams.setEndTime(eventParams.getStartTime() + 3600);
                                eventParams.setTitle(C1621630sBy.LJJIII(R.string.__res_0x7f118f94));
                                eventParams.setAlarmMinutes(15);
                                eventParams.setScheduledWeekDays(list2);
                                if (LiveFlavorUtils.isDylite) {
                                    eventParams.setDescription("https://l.douyin.com/dDWJ 点击链接立刻打开抖音极速版开播，你的粉丝都在等你");
                                } else if (LiveFlavorUtils.isDouyinOrHuoshan) {
                                    eventParams.setDescription("https://z.douyin.com/LgEB 点击链接立刻打开抖音开播，你的粉丝都在等你");
                                }
                            } else {
                                eventParams = new ICalendarManager.EventParams();
                                eventParams.setEventId(strLIZIZ2);
                                if (c18ao2 != null) {
                                    j = c18ao2.LIZ;
                                }
                                eventParams.setStartTime(j);
                                eventParams.setEndTime(eventParams.getStartTime() + 3600);
                                if (c18ao2 != null) {
                                    str = c18ao2.LIZIZ;
                                } else {
                                    str = null;
                                }
                                eventParams.setTitle(str);
                                eventParams.setAlarmMinutes(15);
                                eventParams.setScheduledWeekDays(list2);
                                if (c18ao2 != null) {
                                    str2 = c18ao2.LIZJ;
                                } else {
                                    str2 = null;
                                }
                                eventParams.setDescription(str2);
                            }
                            if (c18au2 != null && (singleLIZ = c18au2.LIZ(eventParams)) != null && (singleSubscribeOn2 = singleLIZ.subscribeOn(Schedulers.io())) != null && (singleObserveOn = singleSubscribeOn2.observeOn(AndroidSchedulers.mainThread())) != null) {
                                disposableSubscribe2 = singleObserveOn.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS94S1000000_43(strLIZIZ2, 1), 86), new AConsumerS130S0100000_43((Function1) new ALambdaS94S1000000_43(strLIZIZ2, 2), 86));
                            }
                            C212781188q.LIZ(context2, disposableSubscribe2);
                        }
                        return Unit.INSTANCE;
                    }
                }, 86), new AConsumerS130S0100000_43((Function1) new ALambdaS94S1000000_43(strLIZIZ, 0), 86));
            } else {
                disposableSubscribe = null;
            }
            C212781188q.LIZ(context, disposableSubscribe);
        }
    }
}
