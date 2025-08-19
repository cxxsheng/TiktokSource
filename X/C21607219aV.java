package X;

import O.O;
import Y.ACListenerS61S0100000_24;
import Y.AObjectS162S0100000_24;
import Y.AObjectS333S0100000_44;
import Y.AObjectS346S0200000_44;
import Y.AObjectS503S0100000_24;
import Y.ARunnableS11S0210000_44;
import Y.ARunnableS161S0200000_28;
import Y.ARunnableS380S0100000_44;
import Y.ARunnableS47S0101000_44;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeNativeGoldTaskManagerImpl;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.eldermode.FeedElderModeHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.experiment.LeftHandEnlargeAb;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.FeedRightMenuEnlargeHelper;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.share.long_click.FeedLongClickNewUserGuideComponent;
import com.ss.android.ugc.aweme.feed.share.long_click.FeedLongClickShare;
import com.ss.android.ugc.aweme.feed.share.long_click.FeedLongClickShareAllScene;
import com.ss.android.ugc.aweme.feed.share.long_click.FeedQuickSharePopupWindow;
import com.ss.android.ugc.aweme.feed.share.long_click.FrameLayoutHoldTouchListener;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.feed.utils.LongTouchListener;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMFakeWriteAwemeShareCountEvent;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareVideoTaskManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.19aV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21607219aV extends IExtendBusinessFeedAsyncPresenter<C19ZV, InterfaceC1350650l8u> implements InterfaceC1077600e2V<AsyncQuery, InterfaceC1350650l8u> {
    public final HashMap<String, IMContact> A;
    public boolean B;
    public boolean C;
    public long D;
    public boolean E;
    public final InterfaceC1658650t9g F;
    public final List<Callable> G;
    public Context H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public String f4531J;
    public String K;
    public String L;
    public boolean M;
    public C1077540e2P N;

    /* renamed from: O, reason: collision with root package name */
    public final C144W f4532O;
    public C21611519bC P;
    public boolean Q;
    public boolean R;
    public final ACListenerS61S0100000_24 S;
    public final ViewOnLongClickListenerC1078790e4Q T;
    public LongTouchListener U;
    public AObjectS162S0100000_24 V;
    public final C1350640l8t x;
    public boolean y;
    public boolean z;

    @Override // X.C1348700l5l
    public final String LJJIJ() {
        return "FeedSharePresenter";
    }

    @Override // X.C1348700l5l
    public final boolean LJJIJL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final Class<C19ZV> LJJJJ() {
        return C19ZV.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final Class<InterfaceC1350650l8u> LJJJJI() {
        return InterfaceC1350650l8u.class;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:63:0x023c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJLJLI(android.view.View r34) {
        /*
            Method dump skipped, instructions count: 2928
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21607219aV.LJJLIIIJLJLI(android.view.View):void");
    }

    public C21607219aV() {
        this(null);
    }

    @Override // X.InterfaceC1077600e2V
    public final List<InterfaceC1350650l8u> LJIJJLI() {
        return LJJJJIZL();
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final InterfaceC861103Hy LJJJIL() {
        return new C19ZV() { // from class: X.19aX
            @Override // X.C19ZV
            public final void LLILLIZIL() {
            }

            @Override // X.C19ZV
            public final void LJLLI() {
                this.a.LJJLIIIJJI();
            }

            @Override // X.C19ZV
            public final void LJZ() {
                this.a.E = true;
            }

            @Override // X.C19ZV
            public final boolean LLIIII() {
                return this.a.LJJJJLI();
            }

            @Override // X.C19ZV
            public final boolean LLJ() {
                return this.a.y;
            }

            @Override // X.C19ZV
            public final C1350640l8t LLJI() {
                return this.a.x;
            }

            @Override // X.C19ZV
            public final void LLJJIJI() {
                this.a.z = true;
            }

            @Override // X.C19ZV
            public final boolean LLLII() {
                return this.a.z;
            }

            @Override // X.C19ZV
            public final boolean LLLIL() {
                return this.a.M;
            }

            @Override // X.C19ZV
            public final boolean LLLLLIL() {
                return this.a.B;
            }

            @Override // X.C19ZV
            public final void LLLZLZ() {
                C21607219aV c21607219aV = this.a;
                if (c21607219aV.N != null) {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                        c21607219aV.N.d.setValue(Boolean.TRUE);
                    } else {
                        c21607219aV.N.d.postValue(Boolean.TRUE);
                    }
                }
            }

            @Override // X.C19ZV
            public final void p() {
                try {
                    View viewLJJIJL = this.a.b.LJIIJ(R.id.share_container).LJJIJL();
                    if (viewLJJIJL != null) {
                        viewLJJIJL.performClick();
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.pre.FeedSharePresenter$20", "performShareClick", "java/lang/Throwable", ProfileManager.VERSION);
                    C1278390jGM.LIZIZ("FeedSharePresenter", O.C("share ability, try share fail, error msg: ", th.getMessage()), null);
                }
            }

            @Override // X.C19ZV
            public final void LLLIIIL(Drawable drawable) {
                this.a.LJJLIIJ(drawable);
            }

            @Override // X.C19ZV
            public final void LLLIILIL(boolean z) {
                this.a.y = z;
            }

            @Override // X.C19ZV
            public final void LJLJI(String str, IMContact iMContact) {
                if (str.equals(this.a.g.getAweme().getAid())) {
                    if (iMContact == null) {
                        this.a.A.remove(str);
                    } else {
                        this.a.A.put(str, iMContact);
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC1077600e2V
    public final AsyncQuery query() {
        AsyncQuery asyncQuery = this.b;
        if (asyncQuery == null) {
            return null;
        }
        return asyncQuery;
    }

    public final boolean LJJJZ() {
        Aweme aweme = this.h;
        if (aweme != null && aweme.isImage()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter, X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        super.mustUnbind();
        EventBusWrapper.unregister(this);
        C144W c144w = this.f4532O;
        c144w.getClass();
        EventBusWrapper.unregister(c144w);
    }

    public final void LJJLIIIJJI() {
        this.b.LJIIJ(R.id.x62).LJII(this.a.context().getString(R.string.__res_0x7f115e3d));
    }

    public final boolean LJJJJLI() {
        ShareVideoTaskManager shareVideoTaskManagerLJLJJI;
        if (this.M || (shareVideoTaskManagerLJLJJI = IMProxy.get().getShareService().LJLJJI()) == null || !shareVideoTaskManagerLJLJJI.LIZJ(this.i) || C817990VwA.LIZ(this.h)) {
            return false;
        }
        return true;
    }

    public final boolean LJJL() {
        User author;
        Aweme aweme = this.h;
        if (aweme == null || (author = aweme.getAuthor()) == null) {
            return false;
        }
        return TextUtils.equals(author.getUid(), AccountProxyService.userService().getCurUser().getUid());
    }

    public final void LJJLI() {
        if (this.N != null) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                this.N.d.setValue(Boolean.FALSE);
            } else {
                this.N.d.postValue(Boolean.FALSE);
            }
        }
        LJJJJLL();
    }

    @Override // X.C1348700l5l
    public final void LJJIZ() throws Exception {
        ICoinShareManagerService iCoinShareManagerServiceLJJIJLIJ = CoinShareManagerServiceImpl.LJJIJLIJ();
        if (iCoinShareManagerServiceLJJIJLIJ.isFeedShareDecoupleOptEnable()) {
            C1278390jGM.LIZJ("FeedSharePresenter_Coin", "unInitViewReplacer rejected, because decouple opt is enable");
        } else {
            iCoinShareManagerServiceLJJIJLIJ.LJJIJ(null);
            this.P = null;
        }
        Iterator it = ((ArrayList) this.G).iterator();
        while (it.hasNext()) {
            try {
                ((Callable) it.next()).call();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee20", "oasunbi", "java/lang/Exception", ProfileManager.VERSION);
                FeedCommonLogger.LIZ.e(null, e.getMessage(), e);
            }
        }
        this.b.LJJ(new AObjectS503S0100000_24(this, 4));
    }

    public final void LJJJJLL() {
        if (this.z) {
            this.z = false;
            this.b.LJIIJ(R.id.x37).LJIJJ(new Rect(0, 0, 0, 0));
            TimonTransmit.android_view_View_post(this.c, new ARunnableS380S0100000_44(this, 61));
            if (this.I) {
                LJJLIIIJJIZ(this.f4531J);
                this.I = false;
            }
        }
        if (this.B) {
            this.B = false;
            this.C = false;
            TimonTransmit.android_view_View_post(this.c, new ARunnableS380S0100000_44(this, 61));
        }
        if (this.y) {
            this.y = false;
            TimonTransmit.android_view_View_post(this.c, new ARunnableS380S0100000_44(this, 61));
        }
    }

    public final void LJJLIIIJ() {
        String string;
        String string2;
        int i;
        if (!TextUtils.isEmpty(this.K) && !LJJL()) {
            if (this.b.LJIIJ(R.id.x1__res_0x7f0a9cee).LJIIJJI() != null) {
                string2 = this.b.LJIIJ(R.id.x1__res_0x7f0a9cee).LJIIJJI().toString();
            } else {
                string2 = "";
            }
            this.f4531J = string2;
            this.I = true;
            Application application = ApplicationUtil.INSTANCE.getApplication();
            if (TextUtils.equals(this.K, "chat_merge")) {
                i = R.string.__res_0x7f111971;
            } else {
                i = R.string.__res_0x7f11b76a;
            }
            LJJLIIIJJIZ(application.getString(i));
        }
        if (this.K.equals(ChannelKey.share_to_daily.getValue())) {
            string = this.H.getString(R.string.__res_0x7f1181ce);
        } else {
            string = this.K;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.i);
        eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(this.h));
        eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(this.h));
        eventMapBuilderNewBuilder.appendParam("show_content", string);
        eventMapBuilderNewBuilder.appendParam("is_own_video", LJJL() ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_highlight", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedSharePresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedSharePresenter", "replaceShareText", "()V", "0");
    }

    public final void LJJLIIIJILLIZJL() {
        Aweme aweme = this.h;
        if (aweme != null && aweme.getAuthor() != null && TextUtils.equals(aweme.getAuthor().getUid(), AccountProxyService.userService().getCurUser().getUid())) {
            if (PadLongPressSpeedExperiment.LIZ().LJIIIZ() == 1) {
                this.b.LJIIJ(R.id.x37).LJIILIIL(R.drawable.__res_0x7f084220);
            } else if (C192240102p.LIZ(this.h)) {
                this.b.LJIIJ(R.id.x37).LJIILIIL(R.drawable.__res_0x7f081426);
            } else {
                this.b.LJIIJ(R.id.x37).LJIILIIL(R.drawable.__res_0x7f08424b);
            }
            LJJLIIIJJI();
            return;
        }
        try {
            if (CoinShareManagerServiceImpl.LJJIJLIJ().LIZ()) {
                return;
            }
            LJJLIL(C1348650l5g.LIZ(this.h), this.h);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee20", "res6fesic", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static String LJJJLIIL(View view) {
        return EventTrackingUtils.getBtmMobParam("c70244.d314478", view);
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public boolean LJJJJJL(QModel qModel) {
        return !C21621719cq.LJIJ(qModel);
    }

    public final void LJJLIIJ(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        LJJLIIIJJI();
        TimonTransmit.android_view_View_post(this.c, new ARunnableS161S0200000_28(drawable, this, 1));
        DowngradeNativeGoldTaskManagerImpl.LIZ().otherBusinessShareTaskStart(this.h);
    }

    public static String LJJJJZ(Activity activity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("weixin");
        arrayList.add("qq");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            InterfaceC1094210eTI interfaceC1094210eTIKeyToChannel = ShareProxyService.extService().keyToChannel(str, activity);
            if (interfaceC1094210eTIKeyToChannel != null && interfaceC1094210eTIKeyToChannel.isInstalled(activity)) {
                return str;
            }
        }
        return "";
    }

    public final boolean LJJLIIIIJ(View view) {
        if (!AccountProxyService.userService().isLogin()) {
            view.performClick();
            return true;
        }
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return true;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            ComplianceServiceProvider.businessService().showExitGuestModeDialog(this.a.context());
            return true;
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() || this.h == null) {
            return true;
        }
        return false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventDiggUpdate(C318970CVo c318970CVo) {
        if (c318970CVo != null) {
            try {
                if (TextUtils.equals(c318970CVo.LIZ, this.h.getAid())) {
                    this.b.LJIIJ(R.id.share_container).LJJIJIL().performClick();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.pre.fee20", "oedigu", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0e4Q] */
    public C21607219aV(InterfaceC792640UwN interfaceC792640UwN) {
        this.x = new C1350640l8t(this);
        this.y = false;
        this.z = false;
        this.A = new HashMap<>();
        this.C = false;
        this.D = 0L;
        this.E = false;
        this.F = C1ISK.LIZIZ.LJIILIIL();
        this.G = new ArrayList();
        this.K = "";
        this.L = "";
        this.M = false;
        this.f4532O = new C144W();
        this.Q = false;
        this.R = false;
        this.S = new ACListenerS61S0100000_24(this, 83);
        this.T = new View.OnLongClickListener() { // from class: X.0e4Q
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1078790e4Q.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC1078790e4Q viewOnLongClickListenerC1078790e4Q, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC1078790e4Q.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedSharePresenter$16", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedSharePresenter$16_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (!viewOnLongClickListenerC1078790e4Q.a.x.interceptLongClick(view)) {
                    Aweme aweme = viewOnLongClickListenerC1078790e4Q.a.h;
                    if (aweme != null && aweme.getVideoControl() != null && viewOnLongClickListenerC1078790e4Q.a.h.getVideoControl().timerStatus == 0) {
                        DmtToast.makeNeutralToast(viewOnLongClickListenerC1078790e4Q.a.H, R.string.__res_0x7f11b736).show();
                    } else {
                        final C1093720eSV c1093720eSV = new C1093720eSV(viewOnLongClickListenerC1078790e4Q.a.a.activity(), viewOnLongClickListenerC1078790e4Q.a.h, viewOnLongClickListenerC1078790e4Q.a.g.getEventType(), view);
                        IMProxy.get().getContactService().LJJIJL(4, new IImContactService.ILoadCallback() { // from class: X.0eSX
                            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                            public final void onLoadError(Throwable t2) {
                                Intrinsics.checkNotNullParameter(t2, "t");
                            }

                            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                            public final void onLoadSuccess(List<IMContact> list) throws Throwable {
                                LongTouchListener longTouchListener;
                                Intrinsics.checkNotNullParameter(list, "list");
                                ArrayList arrayList = new ArrayList();
                                for (Object obj : list) {
                                    if (!(obj instanceof IMConversation) || FeedLongClickShareAllScene.LIZ()) {
                                        arrayList.add(obj);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    View view2 = c1093720eSV.LIZLLL;
                                    if (view2 != null) {
                                        view2.performClick();
                                        return;
                                    }
                                    return;
                                }
                                try {
                                    final FeedQuickSharePopupWindow feedQuickSharePopupWindow = new FeedQuickSharePopupWindow(c1093720eSV);
                                    View view3 = c1093720eSV.LIZLLL;
                                    if (view3 instanceof FrameLayoutHoldTouchListener) {
                                        View.OnTouchListener touchListener = ((FrameLayoutHoldTouchListener) view3).getTouchListener();
                                        if ((touchListener instanceof LongTouchListener) && (longTouchListener = (LongTouchListener) touchListener) != null) {
                                            longTouchListener.n = feedQuickSharePopupWindow;
                                        }
                                    }
                                    feedQuickSharePopupWindow.LIZLLL(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
                                    FeedLongClickNewUserGuideComponent.k.getValue().storeBoolean("has_shown", true);
                                    ComponentCallbacks2 componentCallbacks2 = c1093720eSV.LIZ;
                                    C2002107m4.Zk1((FragmentActivity) componentCallbacks2, (LifecycleOwner) componentCallbacks2, new InterfaceC2137908Ja() { // from class: X.0eSa
                                        @Override // X.InterfaceC2137908Ja
                                        public final void Uj(Aweme aweme2) {
                                            FeedQuickSharePopupWindow feedQuickSharePopupWindow2 = feedQuickSharePopupWindow;
                                            feedQuickSharePopupWindow2.getClass();
                                            FeedQuickSharePopupWindow.LIZ(feedQuickSharePopupWindow2);
                                            View view4 = feedQuickSharePopupWindow2.c;
                                            if (view4 != null) {
                                                view4.requestLayout();
                                            }
                                        }
                                    });
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.sha.long_click.FeedLongClickSharePerform$showSharePanel$1", "olosu", "java/lang/Exception", ProfileManager.VERSION);
                                    CrashlyticsWrapper.catchException(e2);
                                }
                            }
                        });
                        C21607219aV c21607219aV = viewOnLongClickListenerC1078790e4Q.a;
                        ((FeedItemFragmentVM) c21607219aV.a.vmOfFragment(FeedItemFragmentVM.class, c21607219aV.g.feedItemFragment)).n6.postValue(viewOnLongClickListenerC1078790e4Q.a.h);
                    }
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        this.V = null;
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) this.a.vmOfFragment(FeedItemFragmentVM.class, fragment);
        C792950Uws.LIZIZ(feedItemFragmentVM.b, fragment, this.f, new AbstractC1321470kNq<Boolean>() { // from class: X.19aj
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                Boolean bool2 = bool;
                this.a.R = bool2.booleanValue();
                if (bool2.booleanValue()) {
                    C21607219aV c21607219aV = this.a;
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c21607219aV.c, R.id.share_container) != null) {
                        TimonTransmit.android_view_View_post(c21607219aV.c, new ARunnableS380S0100000_44(c21607219aV, 48));
                        return;
                    }
                    return;
                }
                this.a.LJJLI();
            }
        });
        feedItemFragmentVM.e.observe(fragment, new AbstractC1321470kNq<Integer>() { // from class: X.19ae
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Integer num) {
                if (IMProxy.get().getShareService().LJLJJI() != null && ShareVideoTaskManager.LIZJ) {
                    C21607219aV c21607219aV = this.a;
                    if (c21607219aV.LJJJJLI()) {
                        TimonTransmit.android_view_View_postDelayed(c21607219aV.c, new ARunnableS380S0100000_44(c21607219aV, 59), 200L);
                    }
                }
            }
        });
        final C1025120cfr c1025120cfr = (C1025120cfr) fragment;
        feedItemFragmentVM.f10062J.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.0kQF
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                this.b.LJJLIIJ(C1301950jsM.LIZ.LIZIZ(c1025120cfr.getContext()));
            }
        });
        feedItemFragmentVM.K.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.19b2
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                this.a.M = true;
            }
        });
        feedItemFragmentVM.P.observe(fragment, new AbstractC1321470kNq<Integer>() { // from class: X.19as
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Integer num) {
                this.a.LJJLIIIJLLLLLLLZ(num.intValue());
            }
        });
        feedItemFragmentVM.S.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.19b1
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                this.a.LJJLI();
            }
        });
        feedItemFragmentVM.T.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.19ak
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                C21607219aV c21607219aV = this.a;
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c21607219aV.c, R.id.share_container) != null) {
                    TimonTransmit.android_view_View_post(c21607219aV.c, new ARunnableS380S0100000_44(c21607219aV, 48));
                }
            }
        });
        feedItemFragmentVM.D.observe(fragment, new AbstractC1321470kNq<VideoItemParams>() { // from class: X.19aq
            @Override // X.AbstractC1321470kNq
            public final void LIZ(VideoItemParams videoItemParams) throws Resources.NotFoundException {
                C21607219aV c21607219aV = this.a;
                c21607219aV.LJJJJL(c21607219aV.g);
            }
        });
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        this.N = (C1077540e2P) ViewModelProviders.of(this.g.fragment).get(C1077540e2P.class);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
    }

    public final void LJJLIIIJJIZ(CharSequence charSequence) {
        C1025120cfr c1025120cfr;
        try {
            this.b.LJIIJ(R.id.x1__res_0x7f0a9cee).LJJIII(charSequence);
            VideoItemParams videoItemParams = this.g;
            if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && c1025120cfr.getActivity() != null) {
                ((FeedItemFragmentVM) this.a.vmOfFragment(FeedItemFragmentVM.class, this.g.feedItemFragment)).F4.postValue(charSequence);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.pre.fee20", "seshcoute", "java/lang/Throwable", ProfileManager.VERSION);
            FeedCommonLogger.LIZ.e(null, th.getMessage(), th);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(IMFakeWriteAwemeShareCountEvent iMFakeWriteAwemeShareCountEvent) {
        if (!((Boolean) FeedElderModeHelper.LIZ.getValue()).booleanValue() && iMFakeWriteAwemeShareCountEvent != null && iMFakeWriteAwemeShareCountEvent.getShareCount() != null && iMFakeWriteAwemeShareCountEvent.getAid() != null) {
            AwemeStatistics statistics = this.h.getStatistics();
            long jLongValue = iMFakeWriteAwemeShareCountEvent.getShareCount().longValue() + iMFakeWriteAwemeShareCountEvent.getAddCount();
            if (statistics != null && TextUtils.equals(iMFakeWriteAwemeShareCountEvent.getAid(), this.h.getAid())) {
                statistics.setShareCount(jLongValue);
                LJJLIIIJJIZ(C1077650e2a.LIZ.LIZ(jLongValue, "分享"));
            }
        }
    }

    public final void LJJLIIIJLLLLLLLZ(int i) {
        Aweme aweme;
        if (this.M || this.z || C10W6.LJIIIZ() || this.B || (aweme = this.h) == null || PrivacyPermissionService.LIZIZ.LIZ(aweme) || this.y || this.C || this.h.isMeteor() || C817990VwA.LIZ(this.h)) {
            return;
        }
        Context context = this.H;
        if (context != null && DialogShowingManager.getInstance(context).isShareToDailyGuideShowing()) {
            return;
        }
        if (i != 2) {
            C1150430fvy c1150430fvy = C0LNQ.LIZ;
            if (c1150430fvy.LIZIZ(this.h.getAid()) || !ShareUtilImpl.LJJJLIIL().LJJIJLIJ(i)) {
                return;
            }
            c1150430fvy.LIZ(this.h.getAid());
            ShareUtilImpl.LJJJLIIL().LJIIZILJ(i);
        }
        String strLJJJIL = ShareUtilImpl.LJJJLIIL().LJJJIL();
        if (TextUtils.equals(strLJJJIL, ChannelKey.share_to_daily.getValue()) && LJJJLL((Activity) this.H, strLJJJIL) != null) {
            this.z = true;
            TimonTransmit.android_view_View_post(this.c, new ARunnableS47S0101000_44(this, i, 2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJJJL(com.ss.android.ugc.aweme.feed.model.VideoItemParams r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21607219aV.LJJJJL(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }

    public final Drawable LJJJLL(Activity activity, String str) {
        InterfaceC1094210eTI interfaceC1094210eTIKeyToChannel = ShareProxyService.extService().keyToChannel(str, activity);
        if (interfaceC1094210eTIKeyToChannel != null && interfaceC1094210eTIKeyToChannel.isInstalled(activity)) {
            return ContextCompat.getDrawable(activity, interfaceC1094210eTIKeyToChannel.LJIIJ());
        }
        return null;
    }

    public final void LJJLIL(int i, Aweme aweme) {
        if (!C814680Vqp.LIZ(aweme)) {
            this.b.LJIIJ(R.id.x37).LJIILIIL(R.drawable.__res_0x7f0814a1);
            return;
        }
        AsyncQuery asyncQueryLJIIJ = this.b.LJIIJ(R.id.x37);
        if (i <= 0) {
            i = R.drawable.__res_0x7f084220;
        }
        asyncQueryLJIIJ.LJIILIIL(i);
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.19bC] */
    @Override // X.C1348700l5l
    public void LJJIL(View view, VideoItemParams videoItemParams) throws Resources.NotFoundException {
        boolean z;
        View viewLJJIJL;
        View viewLJJIJL2;
        this.i = this.g.getEventType();
        EventBusWrapper.register(this);
        C144W c144w = this.f4532O;
        c144w.getClass();
        EventBusWrapper.register(c144w);
        this.H = this.a.context();
        this.b.LJIIJ(R.id.x62).LJFF(this.S);
        this.b.LJIIJ(R.id.x1__res_0x7f0a9cee).LJFF(this.S);
        this.b.LJIIJ(R.id.share_container).LJFF(this.S);
        Lazy lazy = FeedLongClickShare.LIZ;
        String eventType = this.i;
        Aweme aweme = this.h;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (aweme != null && (((Intrinsics.areEqual(eventType, "homepage_hot") && ((Boolean) FeedLongClickShare.LIZ.getValue()).booleanValue()) || FeedLongClickShareAllScene.LIZ()) && ArraysKt___ArraysKt.contains(FeedLongClickShare.LIZIZ, aweme.getAwemeType()) && !MusicCardExtKt.LIZIZ(aweme))) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.b.LJIIJ(R.id.share_container).LJIJI(this.T);
            this.b.LJIIJ(R.id.share_container).LJJIJIIJI(new LongTouchListener(this.b.LJIIJ(R.id.share_container).LJJIJIL(), 300, true, new AObjectS333S0100000_44(this, 7)));
            if (LeftHandEnlargeAb.LIZIZ("share") && LeftHandEnlargeAb.LIZ(this.g) && (viewLJJIJL2 = this.b.LJIIJ(R.id.x62).LJIJJLI().LJJIJL()) != null) {
                this.U = new LongTouchListener(viewLJJIJL2, 300, true, new AObjectS333S0100000_44(this, 8));
            }
        } else {
            this.b.LJIIJ(R.id.share_container).LJJIJIIJI(ViewUtils.LJIIIIZZ());
        }
        if (LeftHandEnlargeAb.LIZIZ("share") && LeftHandEnlargeAb.LIZ(this.g) && (viewLJJIJL = this.b.LJIIJ(R.id.x62).LJIJJLI().LJJIJL()) != null) {
            ARunnableS11S0210000_44 aRunnableS11S0210000_44 = new ARunnableS11S0210000_44(this, FeedRightMenuEnlargeHelper.LIZIZ(), viewLJJIJL, 3);
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                aRunnableS11S0210000_44.run();
            } else {
                TimonTransmit.android_view_View_post(viewLJJIJL, aRunnableS11S0210000_44);
            }
        }
        LJJJJL(this.g);
        ICoinShareManagerService iCoinShareManagerServiceLJJIJLIJ = CoinShareManagerServiceImpl.LJJIJLIJ();
        if (iCoinShareManagerServiceLJJIJLIJ.isFeedShareDecoupleOptEnable()) {
            C1278390jGM.LIZJ("FeedSharePresenter_Coin", "initItemViewReplacer rejected, because decouple opt is enable");
        } else if (this.P == null && iCoinShareManagerServiceLJJIJLIJ.LIZ() && iCoinShareManagerServiceLJJIJLIJ.LJIIJ()) {
            this.P = new Object() { // from class: X.19bC
            };
            final C21610919b6 c21610919b6 = new C21610919b6(this);
            iCoinShareManagerServiceLJJIJLIJ.LJJIJ(new InterfaceC1104470ejq() { // from class: X.19ab
                @Override // X.InterfaceC1104470ejq
                public final void LJFF() {
                    C21607219aV c21607219aV = this.b;
                    C21611519bC c21611519bC = c21607219aV.P;
                    AsyncQuery targetQuery = c21607219aV.b;
                    Aweme aweme2 = c21607219aV.g.getAweme();
                    c21611519bC.getClass();
                    Intrinsics.checkNotNullParameter(targetQuery, "targetQuery");
                    IMLog.i("CoinFeedShareItemViewReplacer", "backToShareOrigin");
                    int iLIZ = C1348650l5g.LIZ(aweme2);
                    if (iLIZ > 0) {
                        targetQuery.LJIIJ(R.id.x37).LJIILIIL(iLIZ);
                    } else {
                        targetQuery.LJIIJ(R.id.x37).LJIILIIL(R.drawable.__res_0x7f084220);
                    }
                }

                @Override // X.InterfaceC1104470ejq
                public final void LJIIZILJ(String feedUrl) {
                    C21607219aV c21607219aV = this.b;
                    C21611519bC c21611519bC = c21607219aV.P;
                    Context mContext = c21607219aV.H;
                    AsyncQuery targetQuery = c21607219aV.b;
                    InterfaceC21612019bH feedShareReplacerCallback = c21610919b6;
                    c21611519bC.getClass();
                    Intrinsics.checkNotNullParameter(mContext, "mContext");
                    Intrinsics.checkNotNullParameter(targetQuery, "targetQuery");
                    Intrinsics.checkNotNullParameter(feedUrl, "feedUrl");
                    Intrinsics.checkNotNullParameter(feedShareReplacerCallback, "feedShareReplacerCallback");
                    IMLog.i("CoinFeedShareItemViewReplacer", "startReplaceShare");
                    Drawable drawableLJIJ = CoinShareManagerServiceImpl.LJJIJLIJ().LJIJ();
                    if (drawableLJIJ != null) {
                        ((C21610919b6) feedShareReplacerCallback).LIZ.LJJLIIJ(drawableLJIJ);
                    }
                }
            });
        }
        this.b.LJJ(new AObjectS346S0200000_44(this, view, 8));
        if (this.g.feedItemFragment.getActivity() != null) {
            try {
                Intent intent = this.g.feedItemFragment.requireActivity().getIntent();
                if (intent != null && ShareProxyService.shareService().isInterceptShare(intent)) {
                    LJJLIIIJLJLI(view);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee20", "oasbi", "java/lang/Exception", ProfileManager.VERSION);
                FeedCommonLogger.LIZ.e(null, e.getMessage(), e);
            }
        }
        if (C1091320eOd.LIZ.LJ(this.g.getEventType())) {
            this.b.LJJ(new AObjectS503S0100000_24(this, 7));
        }
    }
}
