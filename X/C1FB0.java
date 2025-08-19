package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleGlobalRecord;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleMessage;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleRecord;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallTabBubbleCID;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBubbleFailType;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FB0, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FB0 {
    public static MallBubbleGlobalRecord LIZ;
    public static List<MallBubbleRecord> LIZIZ = new ArrayList();
    public static Keva LIZJ;

    public static void LIZ(MallBubbleRecord mallBubbleRecord) {
        try {
            String str = new SimpleDateFormat("yyyyMMdd", Locale.CHINA).format(Calendar.getInstance().getTime());
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.CHINA);
            Calendar calendar = Calendar.getInstance();
            calendar.add(5, -30);
            String str2 = simpleDateFormat.format(calendar.getTime());
            Iterator<Map.Entry<String, Integer>> it = mallBubbleRecord.getDailyShowedTimes().entrySet().iterator();
            while (it.hasNext()) {
                if (Integer.parseInt(it.next().getKey()) < Integer.parseInt(str2)) {
                    it.remove();
                }
            }
            Map<String, Integer> dailyShowedTimes = mallBubbleRecord.getDailyShowedTimes();
            Integer num = mallBubbleRecord.getDailyShowedTimes().get(str);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            dailyShowedTimes.put(str, Integer.valueOf(iIntValue));
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.bub.mal7", "adaisho10tim1", "java/lang/RuntimeException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, O.C("addDailyShowedTimes format parse error ,", e.getMessage()));
        }
    }

    public static MallBubbleFailType LIZIZ(MallBubbleMessage mallBubbleMessage) {
        MallBubbleRecord next;
        IAccountUserService iAccountUserServiceUserService;
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null && (iAccountUserServiceUserService = iAccountServiceLIZLLL.userService()) != null && !iAccountUserServiceUserService.isLogin()) {
            return MallBubbleFailType.NOT_LOGIN;
        }
        if (C0NA8.LJ()) {
            return MallBubbleFailType.MALL_VISIBLE;
        }
        Iterator<MallBubbleRecord> it = LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                MallBubbleRecord mallBubbleRecord = next;
                if (mallBubbleRecord.getMsgType() == mallBubbleMessage.getMsgType() && mallBubbleRecord.getMsgSubType() == mallBubbleMessage.getMsgSubType()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        MallBubbleRecord mallBubbleRecord2 = next;
        if (mallBubbleRecord2 == null) {
            return null;
        }
        long j = 1000;
        long jCurrentTimeMillis = System.currentTimeMillis() / j;
        if (DateUtils.isSameDay(mallBubbleRecord2.getLastShowTimeStamp() * j) && mallBubbleRecord2.getTodayShowCount() >= mallBubbleMessage.getEveryDayShowTimes()) {
            return MallBubbleFailType.TODAY_FREQUENCY_LIMITED;
        }
        if (mallBubbleRecord2.getTotalShowCount() >= mallBubbleMessage.getMaxShowTimes()) {
            return MallBubbleFailType.TOTAL_FREQUENCY_LIMITED;
        }
        if (mallBubbleMessage.getMsgUniqueId().length() > 0 && Intrinsics.areEqual(mallBubbleRecord2.getLastShowMsgId(), mallBubbleMessage.getMsgUniqueId())) {
            return MallBubbleFailType.SAME_UNIQUE_ID;
        }
        if (jCurrentTimeMillis <= mallBubbleMessage.getMsgShowEndTime() && jCurrentTimeMillis >= mallBubbleMessage.getMsgShowStartTime()) {
            if (!Intrinsics.areEqual(mallBubbleMessage.getBubbleComponentId(), MallTabBubbleCID.MALL_MOVE_GUIDE_BUBBLE.getCid()) || !FamiliarTabService.INSTANCE.dotService().LJIJJ()) {
                return null;
            }
            return MallBubbleFailType.FAMILIAR_MOVE_GUIDE_BUBBLE_SHOWED;
        }
        return MallBubbleFailType.OUT_OF_TIME;
    }

    public static void LIZJ(MallBubbleMessage message) {
        final MallBubbleGlobalRecord mallBubbleGlobalRecordCopy;
        MallBubbleRecord next;
        Intrinsics.checkNotNullParameter(message, "message");
        long j = 1000;
        long jCurrentTimeMillis = System.currentTimeMillis() / j;
        if (LIZ == null) {
            LIZ = new MallBubbleGlobalRecord(0L, "", 0, 0, 0L);
        }
        MallBubbleGlobalRecord mallBubbleGlobalRecord = LIZ;
        if (mallBubbleGlobalRecord != null) {
            mallBubbleGlobalRecord.setLastShowMsgType(message.getMsgType());
            mallBubbleGlobalRecord.setLastShowMsgSubType(message.getMsgSubType());
            mallBubbleGlobalRecord.setLastShowMsgId(message.getMsgUniqueId());
            mallBubbleGlobalRecord.setLastShowMsgTime(jCurrentTimeMillis);
        }
        Iterator<MallBubbleRecord> it = LIZIZ.iterator();
        while (true) {
            mallBubbleGlobalRecordCopy = null;
            if (it.hasNext()) {
                next = it.next();
                MallBubbleRecord mallBubbleRecord = next;
                if (mallBubbleRecord.getMsgType() == message.getMsgType() && mallBubbleRecord.getMsgSubType() == message.getMsgSubType()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        MallBubbleRecord mallBubbleRecord2 = next;
        if (mallBubbleRecord2 != null) {
            mallBubbleRecord2.setLastShowMsgId(message.getMsgUniqueId());
            if (DateUtils.isSameDay(mallBubbleRecord2.getLastShowTimeStamp() * j)) {
                mallBubbleRecord2.setTodayShowCount(mallBubbleRecord2.getTodayShowCount() + 1);
            } else {
                mallBubbleRecord2.setTodayShowCount(1);
            }
            mallBubbleRecord2.setTotalShowCount(mallBubbleRecord2.getTotalShowCount() + 1);
            mallBubbleRecord2.setLastShowTimeStamp(jCurrentTimeMillis);
            LIZ(mallBubbleRecord2);
        } else {
            MallBubbleRecord mallBubbleRecord3 = new MallBubbleRecord(message.getMsgType(), message.getMsgSubType(), message.getMsgUniqueId(), jCurrentTimeMillis, 1, 1, new LinkedHashMap());
            LIZ(mallBubbleRecord3);
            LIZIZ.add(mallBubbleRecord3);
        }
        final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZIZ);
        MallBubbleGlobalRecord mallBubbleGlobalRecord2 = LIZ;
        if (mallBubbleGlobalRecord2 != null) {
            mallBubbleGlobalRecordCopy = mallBubbleGlobalRecord2.copy(mallBubbleGlobalRecord2.lastTriggerSuccessTime, mallBubbleGlobalRecord2.lastShowMsgId, mallBubbleGlobalRecord2.lastShowMsgType, mallBubbleGlobalRecord2.lastShowMsgSubType, mallBubbleGlobalRecord2.lastShowMsgTime);
        }
        ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.1Dq0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String string;
                MallBubbleGlobalRecord mallBubbleGlobalRecord3 = mallBubbleGlobalRecordCopy;
                List<MallBubbleRecord> list = mutableList;
                if (mallBubbleGlobalRecord3 != null) {
                    try {
                        Keva keva = C1FB0.LIZJ;
                        if (keva != null) {
                            keva.storeString("sp_mall_bubble_global_record", FormatExtensionKtKt.toJSONString(mallBubbleGlobalRecord3));
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.bub.MallBubbleFrequencyHelper$flushData$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return;
                    }
                }
                Keva keva2 = C1FB0.LIZJ;
                if (keva2 != null) {
                    keva2.storeString("sp_mall_bubble_records", FormatExtensionKtKt.toJSONString(list));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sp_mall_bubble_global_record: ");
                Keva keva3 = C1FB0.LIZJ;
                String string2 = null;
                if (keva3 == null) {
                    string = null;
                } else {
                    string = keva3.getString("sp_mall_bubble_global_record", "");
                }
                sb.append(string);
                Logger.d("mall_message", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sp_mall_bubble_records: ");
                Keva keva4 = C1FB0.LIZJ;
                if (keva4 != null) {
                    string2 = keva4.getString("sp_mall_bubble_records", "");
                }
                sb2.append(string2);
                Logger.d("mall_message", StringBuilderCache.release(sb2));
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
        });
    }
}
