package Y;

import X.AbstractC829290WYi;
import X.AnonymousClass0870;
import X.C0XAI;
import X.C0XX8;
import X.C0XXY;
import X.C10W7;
import X.C1BQX;
import X.C829260WYf;
import X.C829270WYg;
import X.C838790Woc;
import X.C838810Woe;
import X.C849860XFl;
import X.C852410XPg;
import X.C853210XSi;
import X.C853280XSp;
import X.C854460XXd;
import X.InterfaceC2306861FBh;
import X.InterfaceC828980WXd;
import X.InterfaceC852400XPf;
import X.InterfaceC852450XPk;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.AwemeSwitchButton;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.challenge.ui.title.LiveTitleBarWidget;
import com.ss.android.ugc.aweme.closefriends.blur.GaussianBlurView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.ShowItemsStruct;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanEntStyle3Presenter;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanVerticalGuidePresenter;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanVerticalVisiblePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageGuideComponentMobHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.component.BaseListCellComponentProxy;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager;
import com.ss.android.ugc.aweme.sidebar.mob.SideBarMonitorHelper;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS596S0200000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS957S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;

/* loaded from: classes14.dex */
public class AObjectS76S0200000_20 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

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
        }
    }

    public static final void onChanged$10(AObjectS76S0200000_20 aObjectS76S0200000_20, Object obj) {
        int i;
        Boolean bool = (Boolean) obj;
        ((AwemeSwitchButton) aObjectS76S0200000_20.l0).LIZIZ(bool.booleanValue());
        ViewGroup viewGroup = (ViewGroup) aObjectS76S0200000_20.l1;
        if (bool.booleanValue()) {
            i = 0;
        } else {
            i = 8;
        }
        viewGroup.setVisibility(i);
    }

    public static final void onChanged$2(AObjectS76S0200000_20 aObjectS76S0200000_20, Object obj) {
        View view;
        Challenge challenge = (Challenge) obj;
        List<ShowItemsStruct> list = challenge.showItems;
        if ((list == null || list.isEmpty()) && (view = (View) aObjectS76S0200000_20.l0) != null) {
            view.setVisibility(0);
        }
        DmtTextView dmtTextView = ((LiveTitleBarWidget) aObjectS76S0200000_20.l1).n;
        if (dmtTextView != null) {
            Object[] objArr = new Object[1];
            String challengeName = challenge.getChallengeName();
            if (challengeName == null) {
                challengeName = "";
            }
            objArr[0] = challengeName;
            String str = String.format("#%s", Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            dmtTextView.setText(str);
        }
    }

    public static final void onChanged$3(AObjectS76S0200000_20 aObjectS76S0200000_20, Object obj) {
        DmtTextView dmtTextView;
        if (Intrinsics.areEqual(((User) aObjectS76S0200000_20.l0).getUid(), ((C10W7) obj).LIZ) && (dmtTextView = ((GaussianBlurView) aObjectS76S0200000_20.l1).g) != null) {
            dmtTextView.setText(UserNameUtils.LIZIZ((User) aObjectS76S0200000_20.l0, ""));
        }
    }

    public static final void onChanged$4(AObjectS76S0200000_20 aObjectS76S0200000_20, Object obj) {
        String aid;
        int i;
        DanmakuConfig danmakuConfig = (DanmakuConfig) aObjectS76S0200000_20.l0;
        Aweme aweme = ((DanEntStyle3Presenter) aObjectS76S0200000_20.l1).f;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        boolean zLJFF = danmakuConfig.LJFF(aid);
        View view = ((DanEntStyle3Presenter) aObjectS76S0200000_20.l1).getView();
        if (zLJFF && !((DanEntStyle3Presenter) aObjectS76S0200000_20.l1).d) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public static final void onChanged$7(AObjectS76S0200000_20 aObjectS76S0200000_20, Object obj) {
        AnonymousClass0870 anonymousClass0870;
        if ((obj instanceof AnonymousClass0870) && (anonymousClass0870 = (AnonymousClass0870) obj) != null) {
            C838790Woc c838790Woc = (C838790Woc) aObjectS76S0200000_20.l0;
            C849860XFl c849860XFl = (C849860XFl) aObjectS76S0200000_20.l1;
            if (anonymousClass0870.LIZJ) {
                c838790Woc.LJJJZ(anonymousClass0870.LIZIZ);
                return;
            }
            c838790Woc.LJJJZ("");
            Keva keva = C838810Woe.LIZ;
            String businessId = c849860XFl.LIZJ;
            long j = anonymousClass0870.LIZ;
            Intrinsics.checkNotNullParameter(businessId, "businessId");
            Keva keva2 = C838810Woe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sub_title_has_shown_");
            sb.append(businessId);
            keva2.storeLong(StringBuilderCache.release(sb), j);
        }
    }

    public static final void onChanged$0(AObjectS76S0200000_20 aObjectS76S0200000_20, Object obj) {
        String strLJIIJ;
        if (((Boolean) obj).booleanValue()) {
            C854460XXd c854460XXd = C854460XXd.LIZIZ;
            C0XXY c0xxy = (C0XXY) aObjectS76S0200000_20.l0;
            C0XX8 c0xx8 = (C0XX8) aObjectS76S0200000_20.l1;
            View viewLIZIZ = c854460XXd.LIZIZ(c0xxy.e, true, 1);
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type com.bytedance.dux.text.DuxTextView");
            ((TextView) viewLIZIZ).setText("当前");
            View viewLIZIZ2 = c854460XXd.LIZIZ(c0xxy.e, false, 1);
            Intrinsics.checkNotNull(viewLIZIZ2, "null cannot be cast to non-null type com.bytedance.dux.text.DuxTextView");
            TextView textView = (TextView) viewLIZIZ2;
            if (c0xx8 != null) {
                strLJIIJ = c0xx8.LJIIJ();
            } else {
                strLJIIJ = null;
            }
            String strLJIIIIZZ = c0xxy.LJIIIIZZ(strLJIIJ);
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = "双列";
            }
            textView.setText(strLJIIIIZZ);
        }
    }

    public static final void onChanged$1(AObjectS76S0200000_20 aObjectS76S0200000_20, Object obj) {
        String strLJIIJ;
        if (((Boolean) obj).booleanValue()) {
            C854460XXd c854460XXd = C854460XXd.LIZIZ;
            C0XXY c0xxy = (C0XXY) aObjectS76S0200000_20.l0;
            C0XX8 c0xx8 = (C0XX8) aObjectS76S0200000_20.l1;
            View viewLIZIZ = c854460XXd.LIZIZ(c0xxy.e, true, 1);
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type com.bytedance.dux.text.DuxTextView");
            TextView textView = (TextView) viewLIZIZ;
            if (c0xx8 != null) {
                strLJIIJ = c0xx8.LJIIJ();
            } else {
                strLJIIJ = null;
            }
            String strLJIIIIZZ = c0xxy.LJIIIIZZ(strLJIIJ);
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = "单列";
            }
            textView.setText(strLJIIIIZZ);
            View viewLIZIZ2 = c854460XXd.LIZIZ(c0xxy.e, false, 1);
            Intrinsics.checkNotNull(viewLIZIZ2, "null cannot be cast to non-null type com.bytedance.dux.text.DuxTextView");
            ((TextView) viewLIZIZ2).setText("当前");
        }
    }

    public static final void onChanged$11(AObjectS76S0200000_20 aObjectS76S0200000_20, Object obj) {
        C829270WYg c829270WYg;
        if ((obj instanceof C829270WYg) && (c829270WYg = (C829270WYg) obj) != null) {
            AbstractC829290WYi abstractC829290WYi = (AbstractC829290WYi) aObjectS76S0200000_20.l0;
            C849860XFl c849860XFl = (C849860XFl) aObjectS76S0200000_20.l1;
            if (c829270WYg.LIZIZ) {
                InterfaceC828980WXd<T> interfaceC828980WXd = abstractC829290WYi.p;
                if (interfaceC828980WXd != 0) {
                    interfaceC828980WXd.updateDotTip(true);
                    return;
                }
                return;
            }
            InterfaceC828980WXd<T> interfaceC828980WXd2 = abstractC829290WYi.p;
            if (interfaceC828980WXd2 != 0) {
                interfaceC828980WXd2.updateDotTip(false);
            }
            Keva keva = C829260WYf.LIZ;
            String businessId = c849860XFl.LIZJ;
            long j = ((C829270WYg) obj).LIZ;
            Intrinsics.checkNotNullParameter(businessId, "businessId");
            Keva keva2 = C829260WYf.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dot_tip_has_shown_");
            sb.append(businessId);
            keva2.storeLong(StringBuilderCache.release(sb), j);
        }
    }

    public static final void onChanged$5(AObjectS76S0200000_20 aObjectS76S0200000_20, Object obj) {
        String aid;
        int i;
        Aweme aweme;
        DanmakuConfig danmakuConfig = (DanmakuConfig) aObjectS76S0200000_20.l0;
        C0XAI c0xai = ((DanVerticalVisiblePresenter) aObjectS76S0200000_20.l1).f;
        if (c0xai != null && (aweme = c0xai.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        boolean zLJFF = danmakuConfig.LJFF(aid);
        View view = ((DanVerticalVisiblePresenter) aObjectS76S0200000_20.l1).getView();
        if (zLJFF && !((DanVerticalVisiblePresenter) aObjectS76S0200000_20.l1).V()) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        DanVerticalGuidePresenter danVerticalGuidePresenter = ((DanVerticalVisiblePresenter) aObjectS76S0200000_20.l1).d;
        if (danVerticalGuidePresenter != null) {
            danVerticalGuidePresenter.a0();
        }
    }

    public static final void onChanged$8(AObjectS76S0200000_20 aObjectS76S0200000_20, Object obj) {
        final String str = (String) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe dynamic data, bizId:");
        sb.append(((BaseListCellComponentProxy) aObjectS76S0200000_20.l0).LIZIZ.LIZJ);
        sb.append(", data:");
        sb.append(str);
        ALog.i("BaseListCellComponent", StringBuilderCache.release(sb));
        Observable.create(new ObservableOnSubscribe() { // from class: X.023A
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<C023B> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                try {
                    C023B c023b = (C023B) GsonProvider.CC.get().getGson().fromJson(str, C023B.class);
                    if (c023b != null) {
                        it.onNext(c023b);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.BaseListCellComponentProxy$onViewCreated$3$1$1$disposable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("observe dynamic data, error: ");
                    sb2.append(e);
                    it.onError(new Throwable(StringBuilderCache.release(sb2)));
                }
            }
        }).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS493S0200000_20((BaseListCellComponentProxy) aObjectS76S0200000_20.l0, (HomeSideBarDataViewModel) aObjectS76S0200000_20.l1, 85), 60), new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20((BaseListCellComponentProxy) aObjectS76S0200000_20.l0, 308), 60));
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$6(Y.AObjectS76S0200000_20 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS76S0200000_20.onChanged$6(Y.AObjectS76S0200000_20, java.lang.Object):void");
    }

    public static final void onChanged$9(AObjectS76S0200000_20 aObjectS76S0200000_20, Object obj) throws JSONException {
        boolean z;
        boolean zNy0;
        int iDI0;
        int i;
        String strCl1;
        boolean z2;
        String strOH0;
        int i2;
        Map<String, Object> map;
        String strCl12;
        Long lValueOf;
        String strKY0;
        final int i3;
        Map<String, Object> map2;
        String strCl13;
        Long lValueOf2;
        final C852410XPg c852410XPg = (C852410XPg) obj;
        if (Intrinsics.areEqual(c852410XPg.LIZIZ, Boolean.TRUE)) {
            int i4 = c852410XPg.LJ;
            if (i4 != 1) {
                if (i4 == 2) {
                    if (c852410XPg.LIZJ.length() > 0) {
                        InterfaceC852450XPk homeTopLeftPzAbility = EzHomePage.INSTANCE.getHomeTopLeftPzAbility();
                        if (homeTopLeftPzAbility != null) {
                            homeTopLeftPzAbility.dT(c852410XPg.LIZJ, "NumberDot", true);
                        }
                    } else {
                        InterfaceC852450XPk homeTopLeftPzAbility2 = EzHomePage.INSTANCE.getHomeTopLeftPzAbility();
                        if (homeTopLeftPzAbility2 != null) {
                            homeTopLeftPzAbility2.p61("NumberDot");
                        }
                    }
                }
            } else if (c852410XPg.LIZJ.length() > 0) {
                InterfaceC852450XPk homeTopLeftPzAbility3 = EzHomePage.INSTANCE.getHomeTopLeftPzAbility();
                if (homeTopLeftPzAbility3 != null) {
                    homeTopLeftPzAbility3.dT(c852410XPg.LIZJ, "RedDot", true);
                }
            } else {
                InterfaceC852450XPk homeTopLeftPzAbility4 = EzHomePage.INSTANCE.getHomeTopLeftPzAbility();
                if (homeTopLeftPzAbility4 != null) {
                    homeTopLeftPzAbility4.p61("RedDot");
                }
            }
        } else if (Intrinsics.areEqual(c852410XPg.LIZIZ, Boolean.FALSE)) {
            int i5 = c852410XPg.LJ;
            if (i5 != 1) {
                if (i5 == 2) {
                    if (c852410XPg.LIZJ.length() > 0) {
                        InterfaceC852450XPk homeTopLeftPzAbility5 = EzHomePage.INSTANCE.getHomeTopLeftPzAbility();
                        if (homeTopLeftPzAbility5 != null) {
                            homeTopLeftPzAbility5.JJ(c852410XPg.LIZJ, "NumberDot");
                        }
                    } else {
                        InterfaceC852450XPk homeTopLeftPzAbility6 = EzHomePage.INSTANCE.getHomeTopLeftPzAbility();
                        if (homeTopLeftPzAbility6 != null) {
                            homeTopLeftPzAbility6.Ad1("NumberDot");
                        }
                    }
                }
            } else if (c852410XPg.LIZJ.length() > 0) {
                InterfaceC852450XPk homeTopLeftPzAbility7 = EzHomePage.INSTANCE.getHomeTopLeftPzAbility();
                if (homeTopLeftPzAbility7 != null) {
                    homeTopLeftPzAbility7.JJ(c852410XPg.LIZJ, "RedDot");
                }
            } else {
                InterfaceC852450XPk homeTopLeftPzAbility8 = EzHomePage.INSTANCE.getHomeTopLeftPzAbility();
                if (homeTopLeftPzAbility8 != null) {
                    homeTopLeftPzAbility8.Ad1("RedDot");
                }
            }
        }
        if (HomeSideBarEntranceLogicManager.LJIILL(((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).r).length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshEntryDotStatus, can't show cause by pendant. businessId:");
            sb.append(HomeSideBarEntranceLogicManager.LJIILL(((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).r));
            c1bqx.LJIIIIZZ("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
            ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).LJIJ(new ALambdaS957S0100000_20(c852410XPg, 24));
            ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).x = new C853210XSi(false, -1, "");
            Function1<Integer, Unit> function1 = c852410XPg.LJII;
            if (function1 != null) {
                function1.invoke(2);
            }
            int i6 = c852410XPg.LIZ;
            if (i6 != 1) {
                if (i6 == 2) {
                    SideBarMonitorHelper.LJI(1, 2, c852410XPg.LIZJ, "pendant", HomeSideBarEntranceLogicManager.LJIILL(((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).r));
                    return;
                }
                return;
            }
            SideBarMonitorHelper.LJI(1, 1, c852410XPg.LIZJ, "pendant", HomeSideBarEntranceLogicManager.LJIILL(((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).r));
            return;
        }
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).s;
        Long lValueOf3 = null;
        if (homeSideBarContainerViewModel != null) {
            zNy0 = homeSideBarContainerViewModel.ny0(null);
        } else {
            zNy0 = false;
        }
        HomeSideBarContainerViewModel homeSideBarContainerViewModel2 = ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).s;
        if (homeSideBarContainerViewModel2 != null) {
            iDI0 = homeSideBarContainerViewModel2.DI0(null);
        } else {
            iDI0 = 0;
        }
        int showingBadgeType = ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).getShowingBadgeType();
        if (showingBadgeType != 1) {
            if (showingBadgeType != 2) {
                i = 0;
            } else {
                i = 2;
            }
        } else {
            i = 1;
        }
        C1BQX c1bqx2 = C1BQX.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("refreshEntryDotStatus, hasRedDot:");
        sb2.append(zNy0);
        sb2.append("  numDotCount:");
        sb2.append(iDI0);
        sb2.append(" oldDotType:");
        sb2.append(i);
        c1bqx2.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb2));
        if (iDI0 > 0) {
            int badgeCount = ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).getBadgeCount();
            HomeSideBarContainerViewModel homeSideBarContainerViewModel3 = ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).s;
            if (homeSideBarContainerViewModel3 == null || (strKY0 = homeSideBarContainerViewModel3.KY0(null)) == null) {
                strKY0 = "";
            }
            if (iDI0 > 99) {
                i3 = 99;
            } else {
                i3 = iDI0;
            }
            final HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager = (HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0;
            homeSideBarEntranceLogicManager.LJIJ(new Function2<String, InterfaceC852400XPf, Unit>() { // from class: com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager$initSideBarEntry$2$1$2$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, InterfaceC852400XPf interfaceC852400XPf) {
                    String from = str;
                    InterfaceC852400XPf handler = interfaceC852400XPf;
                    Intrinsics.checkNotNullParameter(from, "from");
                    Intrinsics.checkNotNullParameter(handler, "handler");
                    HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager2 = homeSideBarEntranceLogicManager;
                    String str2 = c852410XPg.LIZJ;
                    int i7 = i3;
                    homeSideBarEntranceLogicManager2.getClass();
                    HomeSideBarEntranceLogicManager.LJJIJL(from, handler, str2, i7);
                    return Unit.INSTANCE;
                }
            });
            ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).x = new C853210XSi(true, iDI0, strKY0, System.currentTimeMillis(), c852410XPg.LJI);
            Function1<Integer, Unit> function12 = c852410XPg.LJII;
            if (function12 != null) {
                function12.invoke(0);
            }
            if (iDI0 != badgeCount) {
                InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
                HomePageLeftEntranceList homePageLeftEntranceList = HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR;
                String id = homePageLeftEntranceList.getId();
                String id2 = homePageLeftEntranceList.getId();
                String strValueOf = String.valueOf(RangesKt___RangesKt.coerceAtMost(iDI0, 99));
                HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager2 = (HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0;
                Intrinsics.checkNotNull(c852410XPg);
                homeSideBarEntranceLogicManager2.getClass();
                Map mapLJJIFFI = HomeSideBarEntranceLogicManager.LJJIFFI(c852410XPg);
                C853280XSp c853280XSp = c852410XPg.LIZLLL;
                if (c853280XSp != null) {
                    map2 = c853280XSp.LIZLLL;
                } else {
                    map2 = null;
                }
                HomepageGuideComponentMobHelper.LJFF(id, id2, "badge_number", strKY0, "", strValueOf, mapLJJIFFI, map2, c852410XPg.LIZ(), true);
                if (i != 0) {
                    HomeSideBarContainerViewModel homeSideBarContainerViewModel4 = (HomeSideBarContainerViewModel) aObjectS76S0200000_20.l1;
                    HomeSideBarContainerViewModel homeSideBarContainerViewModel5 = ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).s;
                    if (homeSideBarContainerViewModel5 == null || (strCl13 = homeSideBarContainerViewModel5.cl1(c852410XPg.LIZJ, c852410XPg.LJ)) == null) {
                        strCl13 = "";
                    }
                    Integer num = c852410XPg.LJFF;
                    HomeSideBarContainerViewModel homeSideBarContainerViewModel6 = ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).s;
                    if (homeSideBarContainerViewModel6 != null) {
                        lValueOf2 = Long.valueOf(homeSideBarContainerViewModel6.gl1());
                    } else {
                        lValueOf2 = null;
                    }
                    homeSideBarContainerViewModel4.getClass();
                    HomeSideBarContainerViewModel.ml1(i, strCl13, num, lValueOf2);
                }
                HomeSideBarContainerViewModel homeSideBarContainerViewModel7 = ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).s;
                if (homeSideBarContainerViewModel7 != null) {
                    homeSideBarContainerViewModel7.i = SystemClock.elapsedRealtime();
                }
                SideBarMobHelper.LIZLLL = SystemClock.elapsedRealtime();
            }
            if (zNy0 && c852410XPg.LIZ == 1) {
                SideBarMonitorHelper.LJI(1, 1, c852410XPg.LIZJ, "numdot_show", "");
            }
            if (c852410XPg.LIZ != 2) {
                return;
            }
            SideBarMonitorHelper.LJI(0, 2, c852410XPg.LIZJ, "", "");
            return;
        }
        if (zNy0) {
            if (((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).getShowingBadgeType() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            HomeSideBarContainerViewModel homeSideBarContainerViewModel8 = ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).s;
            if (homeSideBarContainerViewModel8 == null || (strOH0 = homeSideBarContainerViewModel8.oH0(null)) == null) {
                strOH0 = "";
            }
            HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager3 = (HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0;
            homeSideBarEntranceLogicManager3.LJIJ(new ALambdaS596S0200000_20(homeSideBarEntranceLogicManager3, c852410XPg, 4));
            ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).x = new C853210XSi(true, 0, strOH0, System.currentTimeMillis(), c852410XPg.LJI);
            if (c852410XPg.LIZ() != 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            Function1<Integer, Unit> function13 = c852410XPg.LJII;
            if (function13 != null) {
                function13.invoke(Integer.valueOf(i2));
            }
            if (z2 != zNy0) {
                InterfaceC2306861FBh interfaceC2306861FBh2 = HomepageGuideComponentMobHelper.LIZ;
                HomePageLeftEntranceList homePageLeftEntranceList2 = HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR;
                String id3 = homePageLeftEntranceList2.getId();
                String id4 = homePageLeftEntranceList2.getId();
                HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager4 = (HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0;
                Intrinsics.checkNotNull(c852410XPg);
                homeSideBarEntranceLogicManager4.getClass();
                Map mapLJJIFFI2 = HomeSideBarEntranceLogicManager.LJJIFFI(c852410XPg);
                C853280XSp c853280XSp2 = c852410XPg.LIZLLL;
                if (c853280XSp2 != null) {
                    map = c853280XSp2.LIZLLL;
                } else {
                    map = null;
                }
                HomepageGuideComponentMobHelper.LJFF(id3, id4, "badge_dot_default", strOH0, "", null, mapLJJIFFI2, map, c852410XPg.LIZ(), true);
                if (i != 0) {
                    HomeSideBarContainerViewModel homeSideBarContainerViewModel9 = (HomeSideBarContainerViewModel) aObjectS76S0200000_20.l1;
                    HomeSideBarContainerViewModel homeSideBarContainerViewModel10 = ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).s;
                    if (homeSideBarContainerViewModel10 == null || (strCl12 = homeSideBarContainerViewModel10.cl1(c852410XPg.LIZJ, c852410XPg.LJ)) == null) {
                        strCl12 = "";
                    }
                    Integer num2 = c852410XPg.LJFF;
                    HomeSideBarContainerViewModel homeSideBarContainerViewModel11 = ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).s;
                    if (homeSideBarContainerViewModel11 != null) {
                        lValueOf = Long.valueOf(homeSideBarContainerViewModel11.gl1());
                    } else {
                        lValueOf = null;
                    }
                    homeSideBarContainerViewModel9.getClass();
                    HomeSideBarContainerViewModel.ml1(i, strCl12, num2, lValueOf);
                }
                HomeSideBarContainerViewModel homeSideBarContainerViewModel12 = ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).s;
                if (homeSideBarContainerViewModel12 != null) {
                    homeSideBarContainerViewModel12.i = SystemClock.elapsedRealtime();
                }
                SideBarMobHelper.LIZLLL = SystemClock.elapsedRealtime();
            }
            if (c852410XPg.LIZ != 1) {
                return;
            }
            SideBarMonitorHelper.LJI(0, 1, c852410XPg.LIZJ, "", "");
            return;
        }
        ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).LJIJ(new ALambdaS957S0100000_20(c852410XPg, 25));
        ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).x = new C853210XSi(false, 0, "");
        Function1<Integer, Unit> function14 = c852410XPg.LJII;
        if (function14 != null) {
            function14.invoke(2);
        }
        if (i != 0) {
            HomeSideBarContainerViewModel homeSideBarContainerViewModel13 = (HomeSideBarContainerViewModel) aObjectS76S0200000_20.l1;
            HomeSideBarContainerViewModel homeSideBarContainerViewModel14 = ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).s;
            if (homeSideBarContainerViewModel14 == null || (strCl1 = homeSideBarContainerViewModel14.cl1(c852410XPg.LIZJ, c852410XPg.LJ)) == null) {
                strCl1 = "";
            }
            Integer num3 = c852410XPg.LJFF;
            HomeSideBarContainerViewModel homeSideBarContainerViewModel15 = ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).s;
            if (homeSideBarContainerViewModel15 != null) {
                lValueOf3 = Long.valueOf(homeSideBarContainerViewModel15.gl1());
            }
            homeSideBarContainerViewModel13.getClass();
            HomeSideBarContainerViewModel.ml1(i, strCl1, num3, lValueOf3);
        }
        HomeSideBarContainerViewModel homeSideBarContainerViewModel16 = ((HomeSideBarEntranceLogicManager) aObjectS76S0200000_20.l0).s;
        if (homeSideBarContainerViewModel16 != null) {
            homeSideBarContainerViewModel16.i = 0L;
        }
        SideBarMobHelper.LIZLLL = -1L;
        int i7 = c852410XPg.LIZ;
        if (i7 != 1) {
            if (i7 != 2) {
                return;
            }
            SideBarMonitorHelper.LJI(0, 2, c852410XPg.LIZJ, "", "");
            return;
        }
        SideBarMonitorHelper.LJI(0, 1, c852410XPg.LIZJ, "", "");
    }

    public AObjectS76S0200000_20(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
