package X;

import X.C0XNL;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS42S0100000_4;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.IMultipleContentService;
import com.ss.android.ugc.aweme.api.MultipleContentServiceDefaultImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.playlet.collect_guide.SeriesCollectGuideStrategy;
import com.ss.android.ugc.aweme.playlet.guide_dialog.PlayletTabGuideUtil;
import com.ss.android.ugc.aweme.playlet.guide_dialog.RevisitGuideDialogType;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.util.PlayletCollectGuideUtil;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.SeriesStatusStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0uBi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1698350uBi implements InterfaceC1341470ku6, Observer<Boolean> {
    public final View a;
    public final CheckableImageView b;
    public final DuxTextView c;
    public final String d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final String h;
    public final String i;
    public final PlayletVideoParam j;
    public final String k;
    public final FragmentActivity l;

    /* renamed from: m, reason: collision with root package name */
    public final String f3653m;
    public final Function0<Unit> n;
    public boolean o;
    public SeriesStructV2 p;
    public final CollectActionPresenter q;
    public BubblePopupWindow r;
    public DuxPopover s;

    /* renamed from: t, reason: collision with root package name */
    public String f3654t;
    public Aweme u;
    public final Lazy v;

    public final void LIZLLL() {
        int i;
        CheckableImageView checkableImageView = this.b;
        if (checkableImageView != null) {
            if (this.o) {
                i = R.drawable.__res_0x7f084c2b;
            } else if (this.g) {
                i = R.drawable.__res_0x7f084c2c;
            } else {
                i = R.drawable.__res_0x7f084239;
            }
            checkableImageView.setImageResource(i);
        }
    }

    public void LIZIZ() {
        String seriesFeedGroupId;
        String enterSource;
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(this.f3654t);
        if (awemeById == null) {
            awemeById = this.u;
        }
        boolean z = !this.o;
        SeriesStructV2 seriesStructV2 = this.p;
        String str = this.e;
        String str2 = this.h;
        String str3 = this.d;
        String str4 = this.i;
        PlayletVideoParam playletVideoParam = this.j;
        String trackParamsExtra = null;
        if (playletVideoParam != null) {
            seriesFeedGroupId = playletVideoParam.getSeriesFeedGroupId();
        } else {
            seriesFeedGroupId = null;
        }
        PlayletVideoParam playletVideoParam2 = this.j;
        if (playletVideoParam2 != null) {
            enterSource = playletVideoParam2.getEnterSource();
        } else {
            enterSource = null;
        }
        PlayletVideoParam playletVideoParam3 = this.j;
        if (playletVideoParam3 == null || !playletVideoParam3.isXTabPage()) {
            enterSource = null;
        }
        PlayletVideoParam playletVideoParam4 = this.j;
        if (playletVideoParam4 != null) {
            trackParamsExtra = playletVideoParam4.getTrackParamsExtra();
        }
        C1695090u6S.LIZLLL(z, seriesStructV2, str, str2, str3, awemeById, str4, seriesFeedGroupId, enterSource, trackParamsExtra, null, null, this.k, this.f3653m, 6208);
    }

    public final void LIZJ() {
        Object obj;
        String str;
        String str2;
        CollectActionPresenter collectActionPresenter = this.q;
        Object[] objArr = new Object[3];
        objArr[0] = 9;
        SeriesStructV2 seriesStructV2 = this.p;
        if (seriesStructV2 != null) {
            obj = seriesStructV2.seriesId;
        } else {
            obj = null;
        }
        objArr[1] = obj;
        objArr[2] = Integer.valueOf(!this.o ? 1 : 0);
        collectActionPresenter.sendRequest(objArr);
        this.o = !this.o;
        CheckableImageView checkableImageView = this.b;
        if (checkableImageView != null) {
            checkableImageView.LJI();
        }
        LIZIZ();
        if (this.o) {
            SeriesStructV2 seriesStructV22 = this.p;
            if (seriesStructV22 != null && (str2 = seriesStructV22.seriesId) != null) {
                SeriesCollectGuideStrategy.LIZJ.add(str2);
                return;
            }
            return;
        }
        SeriesStructV2 seriesStructV23 = this.p;
        if (seriesStructV23 != null && (str = seriesStructV23.seriesId) != null) {
            SeriesCollectGuideStrategy.LIZJ.remove(str);
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (!(currentActivity instanceof FragmentActivity) || !LVTServiceImpl.LJJI().LJIJJ()) {
            return;
        }
        LVTServiceImpl.LJJI().LJIJJLI((FragmentActivity) currentActivity, this.e, this.h);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow r1 = r4.r
            if (r1 == 0) goto L11
            boolean r0 = r4.o
            if (r0 != 0) goto L11
            boolean r0 = r1.isShowing()
            if (r0 == 0) goto L11
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(r1)
        L11:
            com.bytedance.dux.popover.DuxPopover r1 = r4.s
            if (r1 == 0) goto L22
            boolean r0 = r4.o
            if (r0 != 0) goto L22
            boolean r0 = r1.isShowing()
            if (r0 == 0) goto L22
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(r1)
        L22:
            com.ss.ugc.aweme.SeriesStructV2 r2 = r4.p
            if (r2 == 0) goto Laa
            com.ss.ugc.aweme.SeriesInteractive r0 = r2.seriesInteractive
            if (r0 == 0) goto Laa
            boolean r1 = r0.enableConfig
            r0 = 1
            if (r1 != r0) goto Laa
        L2f:
            r3 = 0
            if (r0 == 0) goto L96
            if (r2 == 0) goto L40
            com.ss.ugc.aweme.SeriesUIConfig r0 = r2.seriesUiConfig
            if (r0 == 0) goto L40
            com.ss.ugc.aweme.EntButtonInfo r0 = r0.collectionButton
            if (r0 == 0) goto L40
            java.lang.String r1 = r0.text
            if (r1 != 0) goto L51
        L40:
            android.view.View r0 = r4.a
            if (r0 == 0) goto La8
            android.content.Context r1 = r0.getContext()
            if (r1 == 0) goto La8
            r0 = 2131847079(0x7f1167a7, float:1.9327625E38)
            java.lang.String r1 = r1.getString(r0)
        L51:
            boolean r0 = r4.o
            if (r0 == 0) goto L8e
            com.bytedance.dux.text.DuxTextView r1 = r4.c
            if (r1 == 0) goto L5f
            r0 = 2131847085(0x7f1167ad, float:1.9327637E38)
            r1.setText(r0)
        L5f:
            com.bytedance.dux.text.DuxTextView r2 = r4.c
            if (r2 == 0) goto L7b
            boolean r0 = r4.o
            if (r0 == 0) goto L7c
            android.view.View r0 = r4.a
            if (r0 == 0) goto L78
            android.content.Context r1 = r0.getContext()
            if (r1 == 0) goto L78
            r0 = 2131847086(0x7f1167ae, float:1.932764E38)
            java.lang.String r3 = r1.getString(r0)
        L78:
            r2.setContentDescription(r3)
        L7b:
            return
        L7c:
            android.view.View r0 = r4.a
            if (r0 == 0) goto L78
            android.content.Context r1 = r0.getContext()
            if (r1 == 0) goto L78
            r0 = 2131847077(0x7f1167a5, float:1.9327621E38)
            java.lang.String r3 = r1.getString(r0)
            goto L78
        L8e:
            com.bytedance.dux.text.DuxTextView r0 = r4.c
            if (r0 == 0) goto L5f
            r0.setText(r1)
            goto L5f
        L96:
            android.view.View r0 = r4.a
            if (r0 == 0) goto La8
            android.content.Context r1 = r0.getContext()
            if (r1 == 0) goto La8
            r0 = 2131847080(0x7f1167a8, float:1.9327627E38)
            java.lang.String r1 = r1.getString(r0)
            goto L51
        La8:
            r1 = r3
            goto L51
        Laa:
            r0 = 0
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1698350uBi.LJ():void");
    }

    @Override // X.InterfaceC1341470ku6
    public void onCollectFailed(Exception exc) {
        this.o = !this.o;
        LIZLLL();
        LJ();
    }

    public final void LIZ(SeriesStructV2 seriesStructV2) {
        SeriesStatusStruct seriesStatusStruct;
        this.p = seriesStructV2;
        boolean z = false;
        if (seriesStructV2 != null && (seriesStatusStruct = seriesStructV2.status) != null && seriesStatusStruct.isCollected == 1) {
            z = true;
        }
        this.o = z;
        LIZLLL();
        LJ();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        BubblePopupWindow bubblePopupWindow = this.r;
        if (bubblePopupWindow != null && bubblePopupWindow.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(bubblePopupWindow);
        }
        DuxPopover duxPopover = this.s;
        if (duxPopover != null && duxPopover.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
    }

    @Subscribe
    public final void updateCollectStatus(C1696630u8w playletAddCollectEvent) {
        SeriesStructV2 seriesStructV2;
        SeriesStatusStruct seriesStatusStruct;
        Intrinsics.checkNotNullParameter(playletAddCollectEvent, "playletAddCollectEvent");
        String str = playletAddCollectEvent.LIZ;
        if (str != null && (seriesStructV2 = this.p) != null && StringsKt__StringsJVMKt.equals$default(str, seriesStructV2.seriesId, false, 2, null)) {
            SeriesStructV2 seriesStructV22 = this.p;
            if (seriesStructV22 != null && (seriesStatusStruct = seriesStructV22.status) != null) {
                seriesStatusStruct.isCollected = playletAddCollectEvent.LIZIZ;
            }
            LIZ(seriesStructV22);
        }
    }

    @Override // X.InterfaceC1341470ku6
    public void onCollectSuccess(BaseResponse baseResponse) {
        String str;
        Context context;
        String uid;
        String str2;
        CharSequence packageName;
        ViewParent parent;
        Context context2;
        String enterSource;
        String seriesId;
        User user;
        Aweme awemeById;
        SeriesStructV2 seriesStructV2;
        SeriesStatusStruct seriesStatusStruct;
        SeriesStatusStruct seriesStatusStruct2;
        boolean z = this.o;
        SeriesStructV2 seriesStructV22 = this.p;
        if (seriesStructV22 != null && (seriesStatusStruct2 = seriesStructV22.status) != null) {
            seriesStatusStruct2.isCollected = z ? 1 : 0;
        }
        if (!TextUtils.isEmpty(this.f3654t) && (awemeById = AwemeService.LJIJI().getAwemeById(this.f3654t)) != null && (seriesStructV2 = awemeById.seriesInfo) != null && (seriesStatusStruct = seriesStructV2.status) != null) {
            seriesStatusStruct.isCollected = z ? 1 : 0;
        }
        SeriesStructV2 seriesStructV23 = this.p;
        Context context3 = null;
        String str3 = null;
        CharSequence name = null;
        if (seriesStructV23 != null) {
            str = seriesStructV23.seriesId;
        } else {
            str = null;
        }
        EventBusWrapper.post(new C1696630u8w(str, this.o ? 1 : 0, false));
        if (this.o) {
            FragmentActivity fragmentActivity = this.l;
            String str4 = "";
            if (fragmentActivity != null) {
                PlayletTabGuideUtil playletTabGuideUtil = PlayletTabGuideUtil.INSTANCE;
                if (playletTabGuideUtil.canShowCollectGuideDialog()) {
                    Function0<Unit> function0 = this.n;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    String str5 = this.h;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    String str6 = this.e;
                    SeriesStructV2 seriesStructV24 = this.p;
                    if (seriesStructV24 != null) {
                        str3 = seriesStructV24.seriesId;
                    }
                    playletTabGuideUtil.showGuideDialog(fragmentActivity, str4, str6, str3, RevisitGuideDialogType.COLLECT_TIPS_TYPE);
                    return;
                }
            }
            DuxTextView duxTextView = this.c;
            if (duxTextView != null) {
                context = duxTextView.getContext();
            } else {
                context = null;
            }
            final Activity activity = ViewUtils.getActivity(context);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
            SeriesStructV2 seriesStructV25 = this.p;
            if (seriesStructV25 != null && (user = seriesStructV25.author) != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            eventMapBuilderNewBuilder.appendParam("group_id", this.f3654t);
            eventMapBuilderNewBuilder.appendParam("material_type", "compilation");
            eventMapBuilderNewBuilder.appendParam("previous_page", this.e);
            SeriesStructV2 seriesStructV26 = this.p;
            if (seriesStructV26 != null) {
                str2 = seriesStructV26.seriesId;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("playlet_id", str2);
            final Map<String, String> mobParams = eventMapBuilderNewBuilder.builder();
            PlayletVideoParam playletVideoParam = this.j;
            if (playletVideoParam != null && playletVideoParam.isXTabPage()) {
                IMultipleContentService iMultipleContentServiceLIZLLL = MultipleContentServiceDefaultImpl.LIZLLL();
                View view = this.a;
                PlayletVideoParam playletVideoParam2 = this.j;
                if (playletVideoParam2 != null && (seriesId = playletVideoParam2.getSeriesId()) != null) {
                    str4 = seriesId;
                }
                String str7 = this.h;
                PlayletVideoParam playletVideoParam3 = this.j;
                if (playletVideoParam3 != null) {
                    enterSource = playletVideoParam3.getEnterSource();
                } else {
                    enterSource = null;
                }
                this.s = IMultipleContentService.DefaultImpls.showCollectionToast$default(iMultipleContentServiceLIZLLL, view, 0, 0, ProfileManager.VERSION, str4, false, str7, enterSource, null, 256, null);
            } else {
                C0XWR c0xwr = C0XWR.LIZ;
                final View view2 = this.a;
                BubblePopupWindow bubblePopupWindow = this.r;
                final String str8 = this.h;
                final SeriesStructV2 seriesStructV27 = this.p;
                final boolean z2 = this.f;
                Intrinsics.checkNotNull(mobParams);
                c0xwr.getClass();
                Intrinsics.checkNotNullParameter(mobParams, "mobParams");
                if (view2 != null && activity != null) {
                    if (bubblePopupWindow == null) {
                        bubblePopupWindow = new BubblePopupWindow(activity, true);
                    }
                    final BubblePopupWindow bubblePopupWindow2 = bubblePopupWindow;
                    TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: com.ss.android.ugc.aweme.playlet.PlayletFlavorUtils$getCollectSuccessPop$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object systemService = activity.getApplicationContext().getSystemService("layout_inflater");
                            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
                            View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.__res_0x7f0d0afc, (ViewGroup) null);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z_z_res_0x7f0aab61);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
                            ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(R.string.__res_0x7f1123b5);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z_0_res_0x7f0aab62);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
                            ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).setText(R.string.__res_0x7f11245c);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lpe);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "null cannot be cast to non-null type android.widget.LinearLayout");
                            final Map<String, String> map = mobParams;
                            final View view3 = view2;
                            final String str9 = str8;
                            final SeriesStructV2 seriesStructV28 = seriesStructV27;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.playlet.PlayletFlavorUtils$getCollectSuccessPop$1.1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    ViewEventTracker.onViewClick(view4);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view4);
                                    } else {
                                        OperateMonitor.onClick(view4, AnonymousClass1.class.getName());
                                        LIZ(this, view4);
                                    }
                                }

                                public static void LIZ(AnonymousClass1 anonymousClass1, View view4) {
                                    String str10;
                                    int i;
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_favourite_hint", map, "com.ss.android.ugc.aweme.playlet.PlayletFlavorUtils", "com.ss.android.ugc.aweme.playlet.PlayletFlavorUtils$getCollectSuccessPop$1$1", "com_ss_android_ugc_aweme_playlet_PlayletFlavorUtils$getCollectSuccessPop$1$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                                    PlayletCollectGuideUtil playletCollectGuideUtil = PlayletCollectGuideUtil.INSTANCE;
                                    Context context4 = view3.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                                    String str11 = str9;
                                    SeriesStructV2 seriesStructV29 = seriesStructV28;
                                    String simpleName = null;
                                    if (seriesStructV29 != null) {
                                        str10 = seriesStructV29.seriesId;
                                        i = seriesStructV29.contentSubType;
                                    } else {
                                        str10 = null;
                                        i = 0;
                                    }
                                    playletCollectGuideUtil.jumpCollect(context4, str11, str10, i, AFLambdaS310S0000000_13.get$arr$(378));
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(System.currentTimeMillis());
                                            sb.append(",2,");
                                            sb.append(anonymousClass1.toString());
                                            sb.append(',');
                                            if (view4 != null) {
                                                simpleName = view4.getClass().getSimpleName();
                                            }
                                            sb.append(simpleName);
                                            sb.append(',');
                                            sb.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.PlayletFlavorUtils$getCollectSuccessPop$1$1", "com_ss_android_ugc_aweme_playlet_PlayletFlavorUtils$getCollectSuccessPop$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                            layoutParams.leftMargin = (int) UIUtils.dip2Px(activity, 4.0f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z_0_res_0x7f0aab62), layoutParams);
                            bubblePopupWindow2.LJIILJJIL((int) UIUtils.dip2Px(activity, 202.0f), (int) UIUtils.dip2Px(activity, 50.0f));
                            bubblePopupWindow2.LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF"));
                            BubblePopupWindow bubblePopupWindow3 = bubblePopupWindow2;
                            bubblePopupWindow3.LJIIZILJ = 200L;
                            bubblePopupWindow3.LJIJ = 300L;
                            bubblePopupWindow3.LJIIL(viewInflate);
                            BubblePopupWindow bubblePopupWindow4 = bubblePopupWindow2;
                            bubblePopupWindow4.LJIILJJIL = PageSessionHandleDelay.DEFAULT;
                            if (z2) {
                                bubblePopupWindow4.LJIILL(0.0f, 48, view2, true);
                            } else {
                                bubblePopupWindow4.LJIILL(0.0f, 80, view2, true);
                            }
                        }
                    });
                } else {
                    bubblePopupWindow = null;
                }
                this.r = bubblePopupWindow;
            }
            Intrinsics.checkNotNull(mobParams);
            Aweme aweme = this.u;
            Intrinsics.checkNotNullParameter(mobParams, "mobParam");
            C1697090u9g.LJIILJJIL(this.h, "show_favourite_hint", mobParams, aweme, null);
            if (!C0HHR.LIZIZ(AppContextManager.INSTANCE.getApplicationContext())) {
                return;
            }
            try {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
                DuxTextView duxTextView2 = this.c;
                if (duxTextView2 != null && (context2 = duxTextView2.getContext()) != null) {
                    packageName = context2.getPackageName();
                } else {
                    packageName = null;
                }
                accessibilityEventObtain.setPackageName(packageName);
                DuxTextView duxTextView3 = this.c;
                if (duxTextView3 != null) {
                    name = duxTextView3.getClass().getName();
                }
                accessibilityEventObtain.setClassName(name);
                accessibilityEventObtain.setSource(this.c);
                accessibilityEventObtain.getText().add("已添加到我的收藏，去看看");
                DuxTextView duxTextView4 = this.c;
                if (duxTextView4 == null || (parent = duxTextView4.getParent()) == null) {
                    return;
                }
                parent.requestSendAccessibilityEvent(this.c, accessibilityEventObtain);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.pla80", "scol1not", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        View view3 = this.a;
        if (view3 != null) {
            context3 = view3.getContext();
        }
        DmtToast dmtToastMakeNeutralToast = DmtToast.makeNeutralToast(context3, R.string.__res_0x7f11679f, 1);
        if (dmtToastMakeNeutralToast == null) {
            return;
        }
        dmtToastMakeNeutralToast.show();
    }

    public C1698350uBi(View view, CheckableImageView checkableImageView, DuxTextView duxTextView, String mEnterMethod, String str, ACListenerS42S0100000_4 aCListenerS42S0100000_4, boolean z, boolean z2, String str2, PlayletVideoParam playletVideoParam, String str3, FragmentActivity fragmentActivity, String str4, Function0 function0, int i) {
        ACListenerS42S0100000_4 aCListenerS42S0100000_42 = aCListenerS42S0100000_4;
        boolean z3 = z2;
        boolean z4 = z;
        PlayletVideoParam playletVideoParam2 = playletVideoParam;
        String str5 = str2;
        FragmentActivity fragmentActivity2 = fragmentActivity;
        String str6 = str3;
        Function0 function02 = function0;
        String str7 = str4;
        duxTextView = (i & 4) != 0 ? null : duxTextView;
        aCListenerS42S0100000_42 = (i & 32) != 0 ? null : aCListenerS42S0100000_42;
        z4 = (i & 64) != 0 ? false : z4;
        z3 = (i & 128) != 0 ? true : z3;
        str5 = (i & 256) != 0 ? null : str5;
        playletVideoParam2 = (i & 1024) != 0 ? null : playletVideoParam2;
        str6 = (i & 2048) != 0 ? null : str6;
        fragmentActivity2 = (i & 4096) != 0 ? null : fragmentActivity2;
        str7 = (i & 8192) != 0 ? "" : str7;
        function02 = (i & 16384) != 0 ? null : function02;
        Intrinsics.checkNotNullParameter(mEnterMethod, "mEnterMethod");
        this.a = view;
        this.b = checkableImageView;
        this.c = duxTextView;
        this.d = mEnterMethod;
        this.e = str;
        this.f = z4;
        this.g = z3;
        this.h = str5;
        this.i = null;
        this.j = playletVideoParam2;
        this.k = str6;
        this.l = fragmentActivity2;
        this.f3653m = str7;
        this.n = function02;
        CollectActionPresenter collectActionPresenter = new CollectActionPresenter();
        this.q = collectActionPresenter;
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 902));
        EventBusWrapper.register(this);
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(this, aCListenerS42S0100000_42, 864));
        }
        if (checkableImageView != null) {
            checkableImageView.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.0uBj
                @Override // X.InterfaceC1334110kiE
                public final void onAnimationEnd() {
                    this.LIZ.LJ();
                }

                @Override // X.InterfaceC1334110kiE
                public final void onStateChange(int i2) {
                    if (i2 == 1) {
                        this.LIZ.LIZLLL();
                    }
                }
            });
        }
        collectActionPresenter.LJJ(this);
        Activity activity = ViewUtils.getActivity(view);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        NextLiveData<Boolean> nextLiveData = ((C1321610kO4) ViewModelProviders.of((FragmentActivity) activity).get(C1321610kO4.class)).a;
        Activity activity2 = ViewUtils.getActivity(view);
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        nextLiveData.observe((ComponentActivity) activity2, this);
    }
}
