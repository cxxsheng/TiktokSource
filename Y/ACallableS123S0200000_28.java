package Y;

import X.AbstractC1325470kUI;
import X.C02JM;
import X.C1305620jyH;
import X.C1307170k0m;
import X.C1309090k3s;
import X.C1315610kEO;
import X.C1315620kEP;
import X.C1316590kFy;
import X.C1316930kGW;
import X.C1325110kTi;
import X.C1332100kez;
import X.C1344260kyb;
import X.C819590Vyk;
import X.InterfaceC1344270kyc;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.framework.Trigger;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.core.UsageStatistic;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.search.mob.EnterMvDetailMobEvent;
import com.ss.android.ugc.aweme.search.mob.EnterPropDetailMobEvent;
import com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumVideoMobPresenter;
import com.ss.android.ugc.aweme.teen.base.model.GeneralCard;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVMKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.mob.TeenVideoMobPresenter;
import com.ss.android.ugc.aweme.teen.discovery.adapter.TeenAlbumViewHolder;
import com.ss.android.ugc.aweme.teen.discovery.model.Channel;
import com.ss.android.ugc.aweme.teen.discovery.ui.DiscoverOtherFragment;
import com.ss.android.ugc.aweme.teen.discovery.ui.DiscoverRecommendFragment;
import com.ss.android.ugc.aweme.teen.homepage.content_preference.TeenContentPreferenceViewModel;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class ACallableS123S0200000_28 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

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
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return call$23(this);
            default:
                return null;
        }
    }

    public static final Object call$5(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        ((UsageStatistic) aCallableS123S0200000_28.l0).LIZIZ.LIZIZ((C1316590kFy) aCallableS123S0200000_28.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        return ((AbstractC1325470kUI) aCallableS123S0200000_28.l0).LJIILL((C1325110kTi) aCallableS123S0200000_28.l1);
    }

    public static final Object call$10(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        C1309090k3s.LIZLLL((Aweme) aCallableS123S0200000_28.l1, ((TeenAlbumVideoMobPresenter) aCallableS123S0200000_28.l0).LIZ, ((TeenAlbumVideoMobPresenter) aCallableS123S0200000_28.l0).LJ(), ProfileManager.VERSION, null, 16);
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        C1309090k3s.LIZJ((Aweme) aCallableS123S0200000_28.l1, ((TeenAlbumVideoMobPresenter) aCallableS123S0200000_28.l0).LIZ, ((TeenAlbumVideoMobPresenter) aCallableS123S0200000_28.l0).LJ(), ProfileManager.VERSION, null, 16);
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        Aweme aweme = (Aweme) aCallableS123S0200000_28.l0;
        TeenAlbumVideoMobPresenter teenAlbumVideoMobPresenter = (TeenAlbumVideoMobPresenter) aCallableS123S0200000_28.l1;
        C1309090k3s.LJFF(aweme, teenAlbumVideoMobPresenter.LIZ, TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) teenAlbumVideoMobPresenter.LIZLLL.getValue()));
        return Unit.INSTANCE;
    }

    public static final Object call$13(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        Aweme aweme = (Aweme) aCallableS123S0200000_28.l0;
        TeenAlbumVideoMobPresenter teenAlbumVideoMobPresenter = (TeenAlbumVideoMobPresenter) aCallableS123S0200000_28.l1;
        C1309090k3s.LJI(aweme, teenAlbumVideoMobPresenter.LIZ, teenAlbumVideoMobPresenter.LJ(), ProfileManager.VERSION, ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        String str;
        Aweme aweme = (Aweme) aCallableS123S0200000_28.l0;
        TeenVideoMobPresenter teenVideoMobPresenter = (TeenVideoMobPresenter) aCallableS123S0200000_28.l1;
        MobParams mobParams = teenVideoMobPresenter.LIZ;
        if (teenVideoMobPresenter.LIZJ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C1309090k3s.LIZLLL(aweme, mobParams, str, null, null, 24);
        return Unit.INSTANCE;
    }

    public static final Object call$16(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        String str;
        Aweme aweme = (Aweme) aCallableS123S0200000_28.l0;
        TeenVideoMobPresenter teenVideoMobPresenter = (TeenVideoMobPresenter) aCallableS123S0200000_28.l1;
        MobParams mobParams = teenVideoMobPresenter.LIZ;
        if (!teenVideoMobPresenter.LIZJ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        C1309090k3s.LJI(aweme, mobParams, str, "0", ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    public static final Object call$17(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        String str;
        Aweme aweme = (Aweme) aCallableS123S0200000_28.l0;
        TeenVideoMobPresenter teenVideoMobPresenter = (TeenVideoMobPresenter) aCallableS123S0200000_28.l1;
        MobParams mobParams = teenVideoMobPresenter.LIZ;
        if (teenVideoMobPresenter.LIZJ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C1309090k3s.LIZJ(aweme, mobParams, str, null, null, 24);
        return Unit.INSTANCE;
    }

    public static final Object call$18(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        Aweme aweme = (Aweme) aCallableS123S0200000_28.l0;
        TeenVideoMobPresenter teenVideoMobPresenter = (TeenVideoMobPresenter) aCallableS123S0200000_28.l1;
        C1309090k3s.LJFF(aweme, teenVideoMobPresenter.LIZ, TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) teenVideoMobPresenter.LJ.getValue()));
        return Unit.INSTANCE;
    }

    public static final Object call$19(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        C1309090k3s.LIZLLL((Aweme) aCallableS123S0200000_28.l0, ((TeenVideoMobPresenter) aCallableS123S0200000_28.l1).LIZ, "0", null, null, 24);
        return Unit.INSTANCE;
    }

    public static final Object call$20(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        String str;
        Aweme aweme = (Aweme) aCallableS123S0200000_28.l0;
        TeenVideoMobPresenter teenVideoMobPresenter = (TeenVideoMobPresenter) aCallableS123S0200000_28.l1;
        MobParams mobParams = teenVideoMobPresenter.LIZ;
        if (!teenVideoMobPresenter.LIZJ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        C1309090k3s.LJI(aweme, mobParams, str, "0", ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        ((DisplayReminderManager) aCallableS123S0200000_28.l0).LIZLLL.LJIIJJI((RemindEvent) aCallableS123S0200000_28.l1);
        ((DisplayReminderManager) aCallableS123S0200000_28.l0).LIZIZ().LIZ((RemindEvent) aCallableS123S0200000_28.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        C819590Vyk.LJ(((C1315620kEP) aCallableS123S0200000_28.l1).LIZ.getContext(), (Throwable) aCallableS123S0200000_28.l0);
        return null;
    }

    public static final Object call$7(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        C819590Vyk.LJ(((C1315610kEO) aCallableS123S0200000_28.l1).LIZIZ.getContext(), (Throwable) aCallableS123S0200000_28.l0);
        return null;
    }

    public static final Object call$1(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        try {
            try {
                ((Callable) aCallableS123S0200000_28.l0).call();
                ((WidgetManager) aCallableS123S0200000_28.l1).dataCenter.g.getAndDecrement();
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.arc.wid.ba.WidgetManager$4", "cal", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException("Widget AsyncBind:", e);
                throw e;
            }
        } catch (Throwable th) {
            ((WidgetManager) aCallableS123S0200000_28.l1).dataCenter.g.getAndDecrement();
            throw th;
        }
    }

    public static final Object call$14(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        String str;
        Aweme aweme = (Aweme) aCallableS123S0200000_28.l0;
        TeenVideoMobPresenter teenVideoMobPresenter = (TeenVideoMobPresenter) aCallableS123S0200000_28.l1;
        MobParams mobParams = teenVideoMobPresenter.LIZ;
        boolean zIsInCleanMode = TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) teenVideoMobPresenter.LJ.getValue());
        if (((TeenVideoMobPresenter) aCallableS123S0200000_28.l1).LIZJ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C1309090k3s.LJ(aweme, mobParams, zIsInCleanMode, str, null, null, 48);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        if (((C1332100kez) aCallableS123S0200000_28.l0).j) {
            PoiMobServiceImpl.LJJIJIL().LJJ(((C1332100kez) aCallableS123S0200000_28.l0).vV((PoiStruct) aCallableS123S0200000_28.l1));
            return null;
        }
        PoiMobServiceImpl.LJJIJIL().LJJIIJZLJL(((C1332100kez) aCallableS123S0200000_28.l0).vV((PoiStruct) aCallableS123S0200000_28.l1));
        return null;
    }

    public static final Object call$23(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        String curUserId;
        boolean zBooleanValue;
        Keva keva = TeenContentPreferenceViewModel.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_teen_content_preference_weight_state");
        ((TeenContentPreferenceViewModel) aCallableS123S0200000_28.l0).getClass();
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        if (c1305620jyH.hasLogin()) {
            curUserId = c1305620jyH.getCurUserId();
        } else {
            curUserId = "device_teen_tag";
        }
        sb.append(curUserId);
        String strRelease = StringBuilderCache.release(sb);
        Boolean bool = (Boolean) aCallableS123S0200000_28.l1;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        keva.storeBoolean(strRelease, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        Aweme aweme = (Aweme) aCallableS123S0200000_28.l0;
        TeenAlbumVideoMobPresenter teenAlbumVideoMobPresenter = (TeenAlbumVideoMobPresenter) aCallableS123S0200000_28.l1;
        C1309090k3s.LJ(aweme, teenAlbumVideoMobPresenter.LIZ, TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) teenAlbumVideoMobPresenter.LIZLLL.getValue()), ((TeenAlbumVideoMobPresenter) aCallableS123S0200000_28.l1).LJ(), ProfileManager.VERSION, null, 32);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        C1344260kyb c1344260kyb = (C1344260kyb) aCallableS123S0200000_28.l0;
        InterfaceC1344270kyc interfaceC1344270kyc = (InterfaceC1344270kyc) aCallableS123S0200000_28.l1;
        Map<String, String> mapLIZ = C02JM.LIZ(c1344260kyb.i);
        if (c1344260kyb.e) {
            EnterMvDetailMobEvent enterMvDetailMobEvent = new EnterMvDetailMobEvent();
            enterMvDetailMobEvent.LJJJLZIJ("");
            enterMvDetailMobEvent.LJJIJIIJI("general_search");
            enterMvDetailMobEvent.LJJI("mv_id", interfaceC1344270kyc.id());
            enterMvDetailMobEvent.LJJI("mv_type", "mv/jianying_mv");
            enterMvDetailMobEvent.appendExtraParams(mapLIZ);
            enterMvDetailMobEvent.post();
            return null;
        }
        EnterPropDetailMobEvent enterPropDetailMobEvent = new EnterPropDetailMobEvent();
        enterPropDetailMobEvent.LJJJLZIJ("");
        enterPropDetailMobEvent.LJJIJIIJI("general_search");
        enterPropDetailMobEvent.LJJI("prop_id", interfaceC1344270kyc.id());
        enterPropDetailMobEvent.appendExtraParams(mapLIZ);
        enterPropDetailMobEvent.post();
        return null;
    }

    public static final Object call$21(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        String channelName;
        if (((DiscoverOtherFragment) aCallableS123S0200000_28.l0).f12957t) {
            for (GeneralCard generalCard : (List) aCallableS123S0200000_28.l1) {
                Lazy<int[]> lazy = TeenAlbumViewHolder.q;
                C1307170k0m.LIZ(generalCard);
            }
            StringBuilder sb = StringBuilderCache.get();
            Channel channel = ((DiscoverOtherFragment) aCallableS123S0200000_28.l0).y;
            if (channel != null) {
                channelName = channel.getChannelName();
            } else {
                channelName = null;
            }
            sb.append(channelName);
            sb.append(" 预加载总数量 ");
            sb.append(((List) aCallableS123S0200000_28.l1).size());
            StringBuilderCache.release(sb);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$22(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        String channelName;
        for (GeneralCard generalCard : (List) aCallableS123S0200000_28.l0) {
            Lazy<int[]> lazy = TeenAlbumViewHolder.q;
            C1307170k0m.LIZ(generalCard);
        }
        StringBuilder sb = StringBuilderCache.get();
        Channel channel = ((DiscoverRecommendFragment) aCallableS123S0200000_28.l1).n;
        if (channel != null) {
            channelName = channel.getChannelName();
        } else {
            channelName = null;
        }
        sb.append(channelName);
        sb.append(" 预加载总数量 ");
        sb.append(((List) aCallableS123S0200000_28.l0).size());
        StringBuilderCache.release(sb);
        return 0;
    }

    public static final Object call$4(ACallableS123S0200000_28 aCallableS123S0200000_28) {
        DisplayReminderManager displayReminderManager = (DisplayReminderManager) aCallableS123S0200000_28.l0;
        AntiAddictionNoticeComponent.a.getClass();
        if (Intrinsics.areEqual(displayReminderManager, AntiAddictionNoticeComponent.i)) {
            DisplayReminderManager displayReminderManager2 = (DisplayReminderManager) aCallableS123S0200000_28.l0;
            RemindEvent event = (RemindEvent) aCallableS123S0200000_28.l1;
            displayReminderManager2.getClass();
            Intrinsics.checkNotNullParameter(event, "event");
            if (!displayReminderManager2.LIZLLL(event)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("整点报时提醒");
                sb.append(" requestCheckRemind, currentTime=");
                sb.append(System.currentTimeMillis());
                C1316930kGW.LJ(StringBuilderCache.release(sb));
                Task.callInBackground(new Callable() { // from class: X.0kGz
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        DisplayReminderManager displayReminderManager3 = AntiAddictionNoticeComponent.i;
                        displayReminderManager3.getClass();
                        C1317910kI6.LIZ();
                        ((C1317560kHX) displayReminderManager3.LJIJ.getValue()).LIZ();
                        AntiAddictionNoticeComponent.i.LJII(Trigger.STATISTIC_UPDATE);
                        return Unit.INSTANCE;
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS123S0200000_28(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACallableS123S0200000_28(com.ss.android.ugc.aweme.feed.model.Aweme r2, com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumVideoMobPresenter r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            switch(r4) {
                case 9: goto Le;
                case 10: goto L5;
                case 11: goto L5;
                case 12: goto Le;
                case 13: goto Le;
                default: goto L5;
            }
        L5:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
        La:
            r0.<init>()
            return
        Le:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS123S0200000_28.<init>(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumVideoMobPresenter, int):void");
    }
}
