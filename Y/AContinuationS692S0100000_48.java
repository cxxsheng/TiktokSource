package Y;

import X.AbstractC2246591Cpi;
import X.C1022560cbj;
import X.C1022570cbk;
import X.C196000iR;
import X.C1D46;
import X.C1D9C;
import X.C2209831BUc;
import X.C2242741CjV;
import X.C2242951Cjq;
import X.C2244241Clv;
import X.C2248231CsM;
import X.InterfaceC1340580ksf;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.friends.model.AtFriendsViewModel;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.component.MessageTabDotHelper;
import com.ss.android.ugc.aweme.im.component.MessageTabDotHelperNew;
import com.ss.android.ugc.aweme.im.feedguide.BaseFeedImShareGuidePresenter;
import com.ss.android.ugc.aweme.im.sdk.notification.reform.NotificationManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class AContinuationS692S0100000_48 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            default:
                return null;
        }
    }

    public AContinuationS692S0100000_48(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$0(AContinuationS692S0100000_48 aContinuationS692S0100000_48, Task task) {
        ((C1D46) aContinuationS692S0100000_48.l0).LJIIIZ("switch", null);
        return Unit.INSTANCE;
    }

    public static final Object then$4(AContinuationS692S0100000_48 aContinuationS692S0100000_48, Task task) {
        if (((BaseFeedImShareGuidePresenter) aContinuationS692S0100000_48.l0).checkRealVisible()) {
            BaseFeedImShareGuidePresenter baseFeedImShareGuidePresenter = (BaseFeedImShareGuidePresenter) aContinuationS692S0100000_48.l0;
            if (baseFeedImShareGuidePresenter.needShowDyliteSocialCoin) {
                baseFeedImShareGuidePresenter.tryShowSocialGoldCoin();
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object then$5(AContinuationS692S0100000_48 aContinuationS692S0100000_48, Task task) {
        if (((AbstractC2246591Cpi) aContinuationS692S0100000_48.l0).LJ()) {
            NotificationManager.LIZIZ((AbstractC2246591Cpi) aContinuationS692S0100000_48.l0);
        } else {
            NotificationManager.LIZ((AbstractC2246591Cpi) aContinuationS692S0100000_48.l0);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$6(AContinuationS692S0100000_48 aContinuationS692S0100000_48, Task task) {
        if (((AbstractC2246591Cpi) aContinuationS692S0100000_48.l0).LJ()) {
            NotificationManager.LIZIZ((AbstractC2246591Cpi) aContinuationS692S0100000_48.l0);
        } else {
            NotificationManager.LIZ((AbstractC2246591Cpi) aContinuationS692S0100000_48.l0);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$7(AContinuationS692S0100000_48 aContinuationS692S0100000_48, Task task) {
        DouYinSettingNewVersionActivity douYinSettingNewVersionActivity = (DouYinSettingNewVersionActivity) aContinuationS692S0100000_48.l0;
        douYinSettingNewVersionActivity.getClass();
        if (task.isCompleted()) {
            DmtToast.makePositiveToast(douYinSettingNewVersionActivity, R.string.__res_0x7f111478);
            douYinSettingNewVersionActivity.s.setRightText("0KB");
            return null;
        }
        return null;
    }

    public static final Object then$8(AContinuationS692S0100000_48 aContinuationS692S0100000_48, Task task) {
        C2242951Cjq c2242951Cjq = (C2242951Cjq) aContinuationS692S0100000_48.l0;
        c2242951Cjq.getClass();
        c2242951Cjq.LJIIIZ.LIZ((IMContact) task.getResult(), new C2242741CjV(c2242951Cjq));
        return null;
    }

    public static final Object then$9(AContinuationS692S0100000_48 aContinuationS692S0100000_48, Task task) {
        if (((C1D9C) aContinuationS692S0100000_48.l0).LIZ()) {
            C1D9C c1d9c = (C1D9C) aContinuationS692S0100000_48.l0;
            if (c1d9c.LIZ) {
                c1d9c.LIZLLL();
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object then$1(AContinuationS692S0100000_48 aContinuationS692S0100000_48, Task task) {
        int size;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        int i = 1;
        if (!task.isCancelled() && !task.isFaulted() && iAccountUserServiceUserService.isLogin()) {
            if (TextUtils.isEmpty(((C2244241Clv) aContinuationS692S0100000_48.l0).f.y)) {
                ((C2244241Clv) aContinuationS692S0100000_48.l0).e.x = ((AtFriendsViewModel.Companion.AllFriends) task.getResult()).LIZ();
                ((C2244241Clv) aContinuationS692S0100000_48.l0).e.notifyDataSetChanged();
                C2244241Clv c2244241Clv = (C2244241Clv) aContinuationS692S0100000_48.l0;
                AtFriendsViewModel atFriendsViewModel = c2244241Clv.d;
                List<? extends SummonFriendItem> list = c2244241Clv.e.x;
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                atFriendsViewModel.LJJI(size);
                ((C2244241Clv) aContinuationS692S0100000_48.l0).a.scrollToPosition(0);
                C2244241Clv c2244241Clv2 = (C2244241Clv) aContinuationS692S0100000_48.l0;
                if (c2244241Clv2.e.getItemCount() != 0) {
                    i = -1;
                }
                c2244241Clv2.LJIIIZ(i);
                return null;
            }
            return null;
        }
        ((C2244241Clv) aContinuationS692S0100000_48.l0).LJIIIIZZ(1);
        return null;
    }

    public static final Object then$2(AContinuationS692S0100000_48 aContinuationS692S0100000_48, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        C2248231CsM.LJ("delay");
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        int iIntValue = ((Number) result).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unreaddata ");
        sb.append(iIntValue);
        IMLog.LIZIZ("xxxx wyh", StringBuilderCache.release(sb));
        if (C196000iR.LIZ) {
            iIntValue = Math.min(iIntValue, 99);
        }
        MessageTabDotHelper messageTabDotHelper = (MessageTabDotHelper) aContinuationS692S0100000_48.l0;
        C2248231CsM.LIZIZ(iIntValue, messageTabDotHelper.d, -1001, -1L);
        if (iIntValue <= 0) {
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "MessageTabDotHelper_postUnreadToMainTabSync 取消更新UI,原因A", MapsKt__MapsKt.mapOf(TuplesKt.to("realShowCount", Integer.valueOf(iIntValue)), TuplesKt.to("lastShowUnreadCountFirstFrame", Integer.valueOf(messageTabDotHelper.d)), TuplesKt.to("source", -1001)));
            return null;
        }
        int i = messageTabDotHelper.d;
        if (i == iIntValue) {
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "MessageTabDotHelper_postUnreadToMainTabSync 取消更新UI,原因B", MapsKt__MapsKt.mapOf(TuplesKt.to("realShowCount", Integer.valueOf(iIntValue)), TuplesKt.to("lastShowUnreadCountFirstFrame", Integer.valueOf(i)), TuplesKt.to("source", -1001)));
            return null;
        }
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "MessageTabDotHelper_postUnreadToMainTabSync 更新UI结束", MapsKt__MapsKt.mapOf(TuplesKt.to("realShowCount", Integer.valueOf(iIntValue)), TuplesKt.to("lastShowUnreadCountFirstFrame", Integer.valueOf(i)), TuplesKt.to("source", -1001)));
        InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
        C2209831BUc.LIZ(iIntValue, messageTabDotHelper.n);
        messageTabDotHelper.d = iIntValue;
        IMProxy.get().getMiscService().setUnReadNotification(iIntValue);
        return null;
    }

    public static final Object then$3(AContinuationS692S0100000_48 aContinuationS692S0100000_48, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        C2248231CsM.LJ("delay");
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        Map<Integer, Integer> map = (Map) result;
        MessageTabDotHelperNew messageTabDotHelperNew = (MessageTabDotHelperNew) aContinuationS692S0100000_48.l0;
        int iSumOfInt = CollectionsKt___CollectionsKt.sumOfInt(map.values());
        C2248231CsM.LIZIZ(iSumOfInt, CollectionsKt___CollectionsKt.sumOfInt(messageTabDotHelperNew.d.values()), -1001, -1L);
        if (iSumOfInt <= 0) {
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "MessageTabDotHelperNew_postUnreadToMainTabSync 取消更新UI,原因A", MapsKt__MapsKt.mapOf(TuplesKt.to("unreadMap", map.toString()), TuplesKt.to("source", -1001)));
            return null;
        }
        if (!messageTabDotHelperNew.LIZIZ(map)) {
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "MessageTabDotHelperNew_postUnreadToMainTabSync 取消更新UI,原因B", MapsKt__MapsKt.mapOf(TuplesKt.to("unreadMap", map.toString()), TuplesKt.to("lastShowUnreadCountFirstFrame", messageTabDotHelperNew.d), TuplesKt.to("source", -1001)));
            return null;
        }
        InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), new C1022560cbj(((Number) entry.getValue()).intValue()));
        }
        C2209831BUc.LIZ.Vd(new C1022570cbk(linkedHashMap), true, new ALambdaS520S0200000_48((Map) map, (Map<Integer, Integer>) messageTabDotHelperNew, (MessageTabDotHelperNew) 48));
        return null;
    }
}
