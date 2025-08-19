package Y;

import X.AbstractC21647719h2;
import X.C0ISB;
import X.C1859830yOA;
import X.C1862450ySO;
import X.InterfaceC1866530yYy;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.b2c.tab.ui.datashow.SessionEnterpriseModeTitleLogic;
import com.ss.android.ugc.aweme.im.business.duoshan.rips.titlebar.notice.DuoshanTopInteractiveLogic;
import com.ss.android.ugc.aweme.im.picker.rips.container.HalfPickerFragment;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment3;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment5;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.HalfPageMultiTabPagerUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.SessionListHeaderUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.multtab.MultiTabIndicatorUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.DuoshanNoticePushBannerLogic;
import com.ss.android.ugc.aweme.im.sdk.relations.TopOnlineRecyclerView;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineUI;
import com.ss.android.ugc.aweme.message2.viewpager.IMTopViewIndicator2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class AObserverS266S0100000_36 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObserverS266S0100000_36 aObserverS266S0100000_36, Object obj) {
        ((SessionEnterpriseModeTitleLogic) aObserverS266S0100000_36.l0).fetchData();
    }

    public static final void onChanged$13(AObserverS266S0100000_36 aObserverS266S0100000_36, Object obj) {
        ((DuoshanNoticePushBannerLogic) aObserverS266S0100000_36.l0).refresh();
    }

    public AObserverS266S0100000_36(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$11(AObserverS266S0100000_36 aObserverS266S0100000_36, Object obj) {
        if (SessionListHeaderUI.drawListener == null) {
            SessionListHeaderUI.drawListener = ((SessionListHeaderUI) aObserverS266S0100000_36.l0).mOnDrawListener;
        }
    }

    public static final void onChanged$12(AObserverS266S0100000_36 aObserverS266S0100000_36, Object obj) {
        IMTopViewIndicator2 mPagerIndicator = ((MultiTabIndicatorUI) aObserverS266S0100000_36.l0).getMPagerIndicator();
        if (mPagerIndicator != null) {
            mPagerIndicator.LIZLLL("pageUpdateLiveData");
        }
    }

    public static final void onChanged$2(AObserverS266S0100000_36 aObserverS266S0100000_36, Object obj) {
        ((DuoshanTopInteractiveLogic) aObserverS266S0100000_36.l0).setState(((Number) obj).intValue());
    }

    public static final void onChanged$9(AObserverS266S0100000_36 aObserverS266S0100000_36, Object obj) {
        if (obj == null || (obj instanceof String)) {
            ((HalfPageMultiTabPagerUI) aObserverS266S0100000_36.l0).tryToChangeTab((String) obj);
        }
    }

    public static final void onChanged$0(AObserverS266S0100000_36 aObserverS266S0100000_36, Object obj) {
        if (!Intrinsics.areEqual(((AbstractC21647719h2) aObserverS266S0100000_36.l0).getCurrentPagerName(), "HOME")) {
            IMChatShareHelper.LIZ.getClass();
            IMChatShareHelper.LJIIJJI();
        }
    }

    public static final void onChanged$10(AObserverS266S0100000_36 aObserverS266S0100000_36, Object obj) {
        if (SessionListHeaderUI.drawListener == null && !((SessionListHeaderUI) aObserverS266S0100000_36.l0).isDestroyed()) {
            SessionListHeaderUI.drawListener = ((SessionListHeaderUI) aObserverS266S0100000_36.l0).mOnDrawListener;
        }
    }

    public static final void onChanged$8(AObserverS266S0100000_36 aObserverS266S0100000_36, Object obj) {
        if (((HalfPageMultiTabPagerUI) aObserverS266S0100000_36.l0).getViewPager().getCurrentItem() != 0 && C1862450ySO.LIZIZ == null) {
            ((HalfPageMultiTabPagerUI) aObserverS266S0100000_36.l0).getViewPager().setCurrentItem(0);
        }
    }

    public static final void onChanged$14(AObserverS266S0100000_36 aObserverS266S0100000_36, Object obj) {
        TopOnlineRecyclerView topOnlineRecyclerView;
        if (((TopOnlineUI) aObserverS266S0100000_36.l0).getLifecycleOwner().getLifecycle().getCurrentState() == Lifecycle.State.RESUMED && (topOnlineRecyclerView = ((TopOnlineUI) aObserverS266S0100000_36.l0).mOnlineListView) != null) {
            topOnlineRecyclerView.smoothScrollToPosition(0);
        }
    }

    public static final void onChanged$3(AObserverS266S0100000_36 aObserverS266S0100000_36, Object obj) {
        Integer num = (Integer) obj;
        int i = ((HalfPickerFragment) aObserverS266S0100000_36.l0).l;
        if (num == null || i != num.intValue()) {
            HalfPickerFragment halfPickerFragment = (HalfPickerFragment) aObserverS266S0100000_36.l0;
            Intrinsics.checkNotNull(num);
            halfPickerFragment.changeDialogHeight(num.intValue(), "padMaxHeight change");
        }
    }

    public static final void onChanged$4(AObserverS266S0100000_36 aObserverS266S0100000_36, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Context context = ((MessagesFragment3) aObserverS266S0100000_36.l0).getContext();
            if (context != null) {
                MessagesFragment3 messagesFragment3 = (MessagesFragment3) aObserverS266S0100000_36.l0;
                InterfaceC1866530yYy awemePush = PlatformAbility.LIZIZ.getAwemePush();
                String str = messagesFragment3.f10748m;
                if (str == null) {
                    str = "";
                }
                awemePush.LJIIJ(context, messagesFragment3, str);
            }
            MessagesFragment3 messagesFragment32 = (MessagesFragment3) aObserverS266S0100000_36.l0;
            messagesFragment32.g.removeObserver((Observer) messagesFragment32.n.getValue());
        }
    }

    public static final void onChanged$5(AObserverS266S0100000_36 aObserverS266S0100000_36, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Context context = ((MessagesFragment5) aObserverS266S0100000_36.l0).getContext();
            if (context != null) {
                MessagesFragment5 messagesFragment5 = (MessagesFragment5) aObserverS266S0100000_36.l0;
                InterfaceC1866530yYy awemePush = PlatformAbility.LIZIZ.getAwemePush();
                String str = messagesFragment5.l;
                if (str == null) {
                    str = "";
                }
                awemePush.LJIIJ(context, messagesFragment5, str);
            }
            MessagesFragment5 messagesFragment52 = (MessagesFragment5) aObserverS266S0100000_36.l0;
            messagesFragment52.g.removeObserver((Observer) messagesFragment52.f10750m.getValue());
        }
    }

    public static final void onChanged$6(AObserverS266S0100000_36 aObserverS266S0100000_36, Object obj) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImLog_Perf onMessageTabDoubleClick ");
        sb.append(C1859830yOA.LJIIIIZZ().b);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (C0ISB.LIZIZ.LJFF()) {
            z = C1859830yOA.LJIIIIZZ().b;
        } else {
            z = true;
        }
        ((SessionListUI) aObserverS266S0100000_36.l0).jumpUnreadSession(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$7(Y.AObserverS266S0100000_36 r5, java.lang.Object r6) {
        /*
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "ImLog_Perf onMessageTabClick "
            r2.append(r1)
            X.0yOA r0 = X.C1859830yOA.LJIIIIZZ()
            boolean r0 = r0.b
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
            X.0yS9 r0 = X.C0ISB.LIZIZ
            boolean r0 = r0.LJFF()
            if (r0 == 0) goto L5c
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r2.append(r1)
            r2.append(r3)
            r0 = 32
            r2.append(r0)
            long r0 = X.C1738150vDu.LIZ
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
            X.0yOA r0 = X.C1859830yOA.LJIIIIZZ()
            boolean r0 = r0.b
            if (r0 == 0) goto L65
            long r0 = X.C1738150vDu.LIZ
            long r3 = r3 - r0
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.IMTabFpsOptV2Setting.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0b2T r0 = (X.C962260b2T) r0
            int r0 = r0.LIZIZ()
            long r1 = (long) r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L65
        L5c:
            r1 = 1
        L5d:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI r0 = (com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI) r0
            r0.jumpUnreadSession(r1)
            return
        L65:
            r1 = 0
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS266S0100000_36.onChanged$7(Y.AObserverS266S0100000_36, java.lang.Object):void");
    }
}
