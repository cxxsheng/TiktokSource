package Y;

import X.C0B3N;
import X.C1E7N;
import X.C1E7Q;
import X.C1EID;
import X.C1EM5;
import X.C1EMY;
import X.C1EMZ;
import X.C1EN4;
import X.C1ENK;
import X.C1ENQ;
import X.C1ENR;
import X.C1EO9;
import X.C1EOA;
import X.C1EOP;
import X.C1EOQ;
import X.C1EOR;
import X.C1EQF;
import X.C1HGI;
import X.C20792916Ia;
import X.C2284061ELp;
import X.C2284171EMa;
import X.C2284241EMh;
import X.C2284431ENa;
import X.C276990Amc;
import X.C624702Pa;
import X.InterfaceC2283991ELi;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.network.NetworkStat;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.feed.BannerSwipeRefreshLayout;
import com.bytedance.android.livesdk.feed.drawerfeed.autoplay.DrawerFeedPreviewHelper;
import com.bytedance.android.livesdk.feed.repository.BaseFeedRepository;
import com.bytedance.android.livesdk.feed.widget.LiveFeedFloatTabView;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.TemplateData;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.markdown.IMMarkDownMsgTextView;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class AObserverS275S0100000_49 implements Observer {
    public final int $t;
    public Object l0;

    public static final void onChanged$11(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        LiveVerticalViewPager.LIZ((LiveVerticalViewPager) aObserverS275S0100000_49.l0, (Pair) obj);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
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
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
        }
    }

    public AObserverS275S0100000_49(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$13(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        TextSelectHelper textSelectHelper = ((IMMarkDownMsgTextView) aObserverS275S0100000_49.l0).f;
        if (textSelectHelper != null) {
            textSelectHelper.hideSelection();
        }
    }

    public static final void onChanged$16(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        C276990Amc c276990Amc = ((C1EM5) aObserverS275S0100000_49.l0).p;
        ((Integer) obj).intValue();
        c276990Amc.getClass();
    }

    public static final void onChanged$18(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        ((C2284171EMa) aObserverS275S0100000_49.l0).f4791J = (Integer) obj;
    }

    public static final void onChanged$2(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        ((C1EMZ) aObserverS275S0100000_49.l0).I = (Integer) obj;
    }

    public static final void onChanged$4(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        ((C1EMY) aObserverS275S0100000_49.l0).H = (Integer) obj;
    }

    public static final void onChanged$8(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        ((C2284431ENa) aObserverS275S0100000_49.l0).f4797t.setValue(obj);
    }

    public static final void onChanged$9(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        ((C2284431ENa) aObserverS275S0100000_49.l0).u.setValue(obj);
    }

    public static final void onChanged$15(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        PublishSubject<Object> publishSubject;
        C1EOA c1eoa = (C1EOA) aObserverS275S0100000_49.l0;
        NetworkStat networkStat = (NetworkStat) obj;
        c1eoa.getClass();
        if (networkStat != null && networkStat.isSuccess() && (publishSubject = c1eoa.k) != null) {
            publishSubject.onNext(RxUtil.LIZLLL);
        }
    }

    public static final void onChanged$17(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        boolean z;
        NetworkStat networkStat = (NetworkStat) obj;
        BannerSwipeRefreshLayout bannerSwipeRefreshLayout = ((C1EM5) aObserverS275S0100000_49.l0).j;
        if (bannerSwipeRefreshLayout != null) {
            if (networkStat != null && networkStat.isLoading()) {
                z = true;
            } else {
                z = false;
            }
            bannerSwipeRefreshLayout.setRefreshing(z);
        }
    }

    public static final void onChanged$21(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        PublishSubject<Object> publishSubject;
        C1EO9 c1eo9 = (C1EO9) aObserverS275S0100000_49.l0;
        NetworkStat networkStat = (NetworkStat) obj;
        c1eo9.getClass();
        if (networkStat != null && networkStat.isSuccess() && (publishSubject = c1eo9.k) != null) {
            publishSubject.onNext(RxUtil.LIZLLL);
        }
    }

    public static final void onChanged$1(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        Map<String, Long> map;
        C1ENR c1enr = (C1ENR) aObserverS275S0100000_49.l0;
        c1enr.getClass();
        if (obj == BaseFeedRepository.ApiDataStatus.START && (map = c1enr.LIZ.w) != null) {
            ((HashMap) map).size();
        }
        if (obj == BaseFeedRepository.ApiDataStatus.SUCCESS) {
            C1ENQ.LLLLZ(c1enr.LIZ.w);
            c1enr.LIZIZ.scrollToPosition(0);
        }
    }

    public static final void onChanged$10(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        C2284431ENa c2284431ENa = (C2284431ENa) aObserverS275S0100000_49.l0;
        c2284431ENa.getClass();
        if (obj == BaseFeedRepository.ApiDataStatus.SUCCESS) {
            Integer value = c2284431ENa.w.getValue();
            if (value == null) {
                value = 0;
            }
            c2284431ENa.w.setValue(Integer.valueOf(value.intValue() + 1));
        }
    }

    public static final void onChanged$3(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        C1EMZ c1emz = (C1EMZ) aObserverS275S0100000_49.l0;
        c1emz.getClass();
        if (obj == BaseFeedRepository.ApiDataStatus.SUCCESS) {
            C2284241EMh c2284241EMh = c1emz.k;
            if (c2284241EMh != null && c2284241EMh.Q > 0) {
                int itemCount = c1emz.C.getItemCount();
                C2284241EMh c2284241EMh2 = c1emz.k;
                int i = c2284241EMh2.Q;
                if (itemCount > i) {
                    c1emz.E.scrollToPositionWithOffset(i, c2284241EMh2.R);
                }
            }
            C2284241EMh c2284241EMh3 = c1emz.k;
            c2284241EMh3.R = 0;
            c2284241EMh3.Q = 0;
            TimonTransmit.android_view_View_post(c1emz.e, new ARunnableS385S0100000_49(c1emz, 5));
        }
    }

    public static final void onChanged$5(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        C1EMY c1emy = (C1EMY) aObserverS275S0100000_49.l0;
        c1emy.getClass();
        if (obj == BaseFeedRepository.ApiDataStatus.SUCCESS) {
            C2284241EMh c2284241EMh = c1emy.k;
            int i = c2284241EMh.Q;
            int i2 = c2284241EMh.R;
            if (i > 0 && c1emy.B.getItemCount() > i) {
                C2284061ELp.LIZJ(c1emy.E, i, i2);
            }
            C2284241EMh c2284241EMh2 = c1emy.k;
            c2284241EMh2.R = 0;
            c2284241EMh2.Q = 0;
            TimonTransmit.android_view_View_post(c1emy.e, new ARunnableS385S0100000_49(c1emy, 6));
        }
    }

    public static final void onChanged$0(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        boolean z;
        C1ENR c1enr = (C1ENR) aObserverS275S0100000_49.l0;
        if (c1enr.LJI && !c1enr.LJIIJ) {
            c1enr.LIZJ.fl1("enter_auto");
        }
        if (obj == IBaseUser.Status.Login && !c1enr.LJIIJ) {
            NetworkStat value = c1enr.LIZJ.d.getValue();
            Boolean value2 = c1enr.LIZJ.g.getValue();
            boolean z2 = true;
            if (value != null && value.isFailed()) {
                z = true;
            } else {
                z = false;
            }
            if (value2 != null && !value2.booleanValue()) {
                z2 = false;
            }
            if (z && z2) {
                c1enr.LIZJ.fl1("enter_auto");
            }
        }
    }

    public static final void onChanged$12(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        C1E7N c1e7n = (C1E7N) aObserverS275S0100000_49.l0;
        int i = c1e7n.f4769m;
        c1e7n.f4769m = iIntValue;
        if (c1e7n.o == -1) {
            c1e7n.o = C1E7Q.LIZIZ.LIZLLL(c1e7n.dc());
        }
        int i2 = c1e7n.o;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("curHomePageTabIndex = ");
        sb.append(iIntValue);
        sb.append(", lastHomePageTabIndex = ");
        sb.append(iIntValue);
        sb.append(", homePageTabIndex = ");
        sb.append(i2);
        ALog.d("BaseContainerFragment", StringBuilderCache.release(sb));
        if (i == i2) {
            ((C1E7N) aObserverS275S0100000_49.l0).CV(1, false);
        }
        if (iIntValue == i2) {
            ((C1E7N) aObserverS275S0100000_49.l0).CV(1, true);
        }
    }

    public static final void onChanged$20(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        boolean z;
        C2284171EMa c2284171EMa = (C2284171EMa) aObserverS275S0100000_49.l0;
        NetworkStat networkStat = (NetworkStat) obj;
        BannerSwipeRefreshLayout bannerSwipeRefreshLayout = c2284171EMa.j;
        if (networkStat != null && c2284171EMa.P && networkStat.isLoading() && c2284171EMa.T) {
            z = true;
        } else {
            z = false;
        }
        bannerSwipeRefreshLayout.setRefreshing(z);
        c2284171EMa.T = true;
        LiveFeedFloatTabView liveFeedFloatTabView = c2284171EMa.z;
        if (liveFeedFloatTabView != null && liveFeedFloatTabView.j) {
            liveFeedFloatTabView.LIZJ();
        }
        if (networkStat.mStatus != NetworkStat.Status.RUNNING && c2284171EMa.getActivity() != null && (c2284171EMa.getActivity() instanceof C1ENK)) {
            ((C1ENK) c2284171EMa.getActivity()).LJJLIIIIJ();
        }
    }

    public static final void onChanged$14(AObserverS275S0100000_49 aObserverS275S0100000_49, Object it) throws JSONException {
        long diggCount;
        long collectCount;
        long commentCount;
        Aweme aweme;
        AwemeStatistics statistics;
        Aweme aweme2;
        AwemeStatistics statistics2;
        Aweme aweme3;
        AwemeStatistics statistics3;
        Aweme aweme4;
        AwemeStatistics statistics4;
        Intrinsics.checkNotNullParameter(it, "it");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("active_highlight_id", it);
        C20792916Ia c20792916Ia = ((C1EID) aObserverS275S0100000_49.l0).d;
        long shareCount = 0;
        if (c20792916Ia != null && (aweme4 = c20792916Ia.LIZ) != null && (statistics4 = aweme4.getStatistics()) != null) {
            diggCount = statistics4.getDiggCount();
        } else {
            diggCount = 0;
        }
        jSONObject.put("digg_count_text", C1HGI.LIZIZ(diggCount));
        C20792916Ia c20792916Ia2 = ((C1EID) aObserverS275S0100000_49.l0).d;
        if (c20792916Ia2 != null && (aweme3 = c20792916Ia2.LIZ) != null && (statistics3 = aweme3.getStatistics()) != null) {
            collectCount = statistics3.getCollectCount();
        } else {
            collectCount = 0;
        }
        jSONObject.put("collect_count_text", C1HGI.LIZIZ(collectCount));
        C20792916Ia c20792916Ia3 = ((C1EID) aObserverS275S0100000_49.l0).d;
        if (c20792916Ia3 != null && (aweme2 = c20792916Ia3.LIZ) != null && (statistics2 = aweme2.getStatistics()) != null) {
            commentCount = statistics2.getCommentCount();
        } else {
            commentCount = 0;
        }
        jSONObject.put("comment_count_text", C1HGI.LIZIZ(commentCount));
        C20792916Ia c20792916Ia4 = ((C1EID) aObserverS275S0100000_49.l0).d;
        if (c20792916Ia4 != null && (aweme = c20792916Ia4.LIZ) != null && (statistics = aweme.getStatistics()) != null) {
            shareCount = statistics.getShareCount();
        }
        jSONObject.put("share_count_text", C1HGI.LIZIZ(shareCount));
        AnnieXLynxView annieXLynxView = ((C1EID) aObserverS275S0100000_49.l0).c;
        if (annieXLynxView != null) {
            annieXLynxView.updateData(TemplateData.fromString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        }
    }

    public static final void onChanged$19(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        boolean z;
        C1EOQ c1eoq;
        C2284171EMa c2284171EMa = (C2284171EMa) aObserverS275S0100000_49.l0;
        NetworkStat networkStat = (NetworkStat) obj;
        BannerSwipeRefreshLayout bannerSwipeRefreshLayout = c2284171EMa.j;
        if (networkStat != null && c2284171EMa.P && networkStat.isLoading() && c2284171EMa.T) {
            z = true;
        } else {
            z = false;
        }
        bannerSwipeRefreshLayout.setRefreshing(z);
        c2284171EMa.T = true;
        if (networkStat.mStatus.equals(NetworkStat.Status.SUCCESS) && (c1eoq = c2284171EMa.S) != null) {
            C1EOP c1eop = c1eoq.n;
            if (c1eop != null) {
                c1eop.c.clear();
                c1eop.d.clear();
                c1eop.e.clear();
            }
            C1EOR c1eor = c1eoq.f4806m;
            if (c1eor != null) {
                c1eor.c.clear();
                c1eor.d.clear();
                c1eor.e.clear();
            }
        }
        LiveFeedFloatTabView liveFeedFloatTabView = c2284171EMa.z;
        if (liveFeedFloatTabView != null && liveFeedFloatTabView.j) {
            liveFeedFloatTabView.LIZJ();
        }
        if (networkStat.mStatus != NetworkStat.Status.RUNNING) {
            if (!c2284171EMa.V) {
                HashMap map = new HashMap(1);
                map.put("enter_from_merge", "live_live");
                map.put("enter_method", "live_cover");
                map.put("duration", String.valueOf(System.currentTimeMillis() - c2284171EMa.U));
                C0B3N.LIZLLL("livesdk_live_feed_first_refresh_duration", map);
                c2284171EMa.V = true;
            }
            if (new SSettingKey<Boolean>() { // from class: X.0sqO
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue() && !c2284171EMa.Q) {
                c2284171EMa.Q = true;
                if (TTLiveService.getLiveService() != null) {
                    synchronized (C1EQF.class) {
                        if (!C1EQF.LIZLLL) {
                            C624702Pa.LIZJ("com.bytedance.android.livesdk.TTLiveSDKContext", "initGiftResource", new Object[0]);
                            C1EQF.LIZLLL = true;
                        }
                    }
                }
            }
            if (c2284171EMa.getActivity() != null && (c2284171EMa.getActivity() instanceof C1ENK)) {
                ((C1ENK) c2284171EMa.getActivity()).LJJLIIIIJ();
            }
        }
    }

    public static final void onChanged$6(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        InterfaceC2283991ELi interfaceC2283991ELi;
        C1EOQ c1eoq;
        boolean z;
        boolean z2;
        C1EMZ c1emz = (C1EMZ) aObserverS275S0100000_49.l0;
        NetworkStat networkStat = (NetworkStat) obj;
        BannerSwipeRefreshLayout bannerSwipeRefreshLayout = c1emz.j;
        if (bannerSwipeRefreshLayout != null) {
            if (networkStat != null && c1emz.T && networkStat.isLoading() && c1emz.W) {
                z2 = true;
            } else {
                z2 = false;
            }
            bannerSwipeRefreshLayout.setRefreshing(z2);
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = c1emz.F;
        if (doubleBallSwipeRefreshLayout != null && c1emz.G) {
            if (networkStat != null && c1emz.T && networkStat.isLoading()) {
                z = true;
            } else {
                z = false;
            }
            doubleBallSwipeRefreshLayout.setRefreshing(z);
            if (!c1emz.F.c) {
                c1emz.G = false;
            }
        }
        c1emz.W = true;
        if (networkStat.mStatus.equals(NetworkStat.Status.SUCCESS) && (c1eoq = c1emz.V) != null) {
            C1EOP c1eop = c1eoq.n;
            if (c1eop != null) {
                c1eop.c.clear();
                c1eop.d.clear();
                c1eop.e.clear();
            }
            C1EOR c1eor = c1eoq.f4806m;
            if (c1eor != null) {
                c1eor.c.clear();
                c1eor.d.clear();
                c1eor.e.clear();
            }
        }
        LiveFeedFloatTabView liveFeedFloatTabView = c1emz.z;
        if (liveFeedFloatTabView != null && liveFeedFloatTabView.j) {
            liveFeedFloatTabView.LIZJ();
        }
        if (networkStat.mStatus != NetworkStat.Status.RUNNING && (interfaceC2283991ELi = c1emz.H) != null) {
            interfaceC2283991ELi.LJJLIIIIJ();
        }
    }

    public static final void onChanged$7(AObserverS275S0100000_49 aObserverS275S0100000_49, Object obj) {
        InterfaceC2283991ELi interfaceC2283991ELi;
        boolean z;
        boolean z2;
        C1EMY c1emy = (C1EMY) aObserverS275S0100000_49.l0;
        NetworkStat networkStat = (NetworkStat) obj;
        LiveAccessibilityHelper.LJIIJJI(c1emy.e);
        c1emy.e.setFocusable(false);
        BannerSwipeRefreshLayout bannerSwipeRefreshLayout = c1emy.j;
        if (bannerSwipeRefreshLayout != null) {
            if (networkStat != null && c1emy.P && networkStat.isLoading() && c1emy.S) {
                z2 = true;
            } else {
                z2 = false;
            }
            bannerSwipeRefreshLayout.setRefreshing(z2);
        }
        if (c1emy.V) {
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = c1emy.T;
            if (doubleBallSwipeRefreshLayout != null) {
                if (networkStat != null && c1emy.P && networkStat.isLoading()) {
                    z = true;
                } else {
                    z = false;
                }
                doubleBallSwipeRefreshLayout.setRefreshing(z);
                if (!c1emy.T.c) {
                    c1emy.V = false;
                }
            }
        } else {
            if (networkStat != null && c1emy.P && networkStat.isLoading()) {
                LiveAccessibilityHelper.LIZ(c1emy.e, "面板加载中");
                c1emy.e.setFocusable(true);
            }
            if (c1emy.U != null) {
                if (networkStat != null && networkStat.isLoading()) {
                    c1emy.U.setVisibility(0);
                    c1emy.U.LIZIZ();
                } else {
                    c1emy.U.setVisibility(8);
                    c1emy.U.LIZJ();
                }
            }
        }
        c1emy.S = true;
        if (networkStat.mStatus.equals(NetworkStat.Status.SUCCESS)) {
            C1EOQ c1eoq = c1emy.R;
            if (c1eoq != null) {
                C1EOP c1eop = c1eoq.n;
                if (c1eop != null) {
                    c1eop.c.clear();
                    c1eop.d.clear();
                    c1eop.e.clear();
                }
                C1EOR c1eor = c1eoq.f4806m;
                if (c1eor != null) {
                    c1eor.c.clear();
                    c1eor.d.clear();
                    c1eor.e.clear();
                }
            }
            DrawerFeedPreviewHelper drawerFeedPreviewHelper = c1emy.F;
            RecyclerView recyclerView = drawerFeedPreviewHelper.LIZIZ;
            if (recyclerView != null) {
                TimonTransmit.android_view_View_postDelayed(recyclerView, new C1EN4(drawerFeedPreviewHelper), 300L);
            }
        }
        LiveFeedFloatTabView liveFeedFloatTabView = c1emy.z;
        if (liveFeedFloatTabView != null && liveFeedFloatTabView.j) {
            liveFeedFloatTabView.LIZJ();
        }
        if (networkStat.mStatus != NetworkStat.Status.RUNNING && (interfaceC2283991ELi = c1emy.G) != null) {
            interfaceC2283991ELi.LJJLIIIIJ();
        }
    }
}
