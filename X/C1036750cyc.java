package X;

import X.C0XNL;
import X.C1036750cyc;
import X.C1044620dBJ;
import X.C1053000dOp;
import X.C1366290lY8;
import X.C1366310lYA;
import X.InterfaceC1036180cxh;
import Y.ACListenerS37S0200000_24;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedVHHunterUIModule;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedVHLivePhotoTagUIModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0cyc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1036750cyc extends AbstractC1035510cwc {
    public static final /* synthetic */ int r = 0;
    public final HunterContainerView i;
    public final HunterDynamicData j;
    public String k;
    public AnonymousClass0442 l;

    /* renamed from: m, reason: collision with root package name */
    public DuxPopover f2827m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final C2322831FpO q;

    @Override // X.AbstractC1035870cxC
    public final boolean Y() {
        return false;
    }

    @Override // X.AbstractC1035870cxC
    public final void c0() {
    }

    @Override // X.AbstractC1035870cxC
    public final Class<? extends QUIModule> U() {
        return CommentFeedVHHunterUIModule.class;
    }

    @Override // X.AbstractC1035870cxC
    public final void b0() {
        this.i.setVisibility(8);
        this.o = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0026 A[PHI: r1
      0x0026: PHI (r1v3 java.lang.String) = (r1v1 java.lang.String), (r1v4 java.lang.String) binds: [B:16:0x0024, B:14:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC1035870cxC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a0() {
        /*
            r4 = this;
            boolean r0 = r4.o
            if (r0 != 0) goto L5
            return
        L5:
            r1 = 0
            r4.o = r1
            boolean r0 = r4.n
            if (r0 == 0) goto L11
            com.bytedance.ies.hunter.base.HunterContainerView r0 = r4.i
            r0.setVisibility(r1)
        L11:
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r4.g
            r3 = 0
            if (r0 == 0) goto L30
            java.lang.String r2 = r0.getCid()
        L1a:
            X.0cx8 r0 = r4.d
            if (r0 == 0) goto L22
            java.lang.String r1 = r0.LJFF
            if (r1 != 0) goto L26
        L22:
            java.lang.String r1 = "comment_board"
            if (r0 == 0) goto L2a
        L26:
            java.util.Map r3 = r0.LIZ()
        L2a:
            java.lang.String r0 = "pinch_comment"
            X.C1048920dIF.LJII(r2, r0, r1, r3)
            return
        L30:
            r2 = r3
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1036750cyc.a0():void");
    }

    public final void e0() {
        String str;
        String aid;
        Aweme aweme = this.h;
        if (aweme != null && (str = (String) aweme.getOtherParam("lynx_schema")) != null) {
            this.i.setVisibility(0);
            this.n = true;
            Aweme aweme2 = this.h;
            String str2 = null;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(aid, this.k)) {
                this.k = aid;
                this.i.LJIJ();
            }
            HunterContainerView hunterContainerView = this.i;
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            HunterDynamicData hunterDynamicData = this.j;
            JSONObject jSONObject = new JSONObject();
            try {
                Aweme aweme3 = this.h;
                if (aweme3 != null) {
                    str2 = (String) aweme3.getOtherParam("lynx_data");
                }
                Result.m1866constructorimpl(jSONObject.put("lynx_data", str2));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com49.uim.fra.vie.CommentFeedImageVHHunterPresenter", "bindHunter", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            hunterDynamicData.LIZIZ = jSONObject;
            hunterContainerView.LIZ(uri, hunterDynamicData, new HunterConfig(1, null, null, null, false, null, null, 126), this.q);
            return;
        }
        this.n = false;
        this.i.setVisibility(8);
    }

    @Override // X.AbstractC1035510cwc, X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        e0();
    }

    @Override // X.AbstractC1035870cxC
    public final void X(int i) {
        View tagLivePhotoView;
        AnonymousClass0442 anonymousClass0442 = this.l;
        if (anonymousClass0442 != null) {
            tagLivePhotoView = anonymousClass0442.getTagLivePhotoView();
        } else {
            tagLivePhotoView = null;
        }
        final boolean zLIZ = C1036100cxZ.LIZ(i, T());
        if (tagLivePhotoView != null) {
            TimonTransmit.android_view_View_post(tagLivePhotoView, new Runnable() { // from class: X.0cxK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i2;
                    QUIManager uiManager = this.a.getQContext().getUiManager();
                    if (zLIZ) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    uiManager.setVisibility(CommentFeedVHLivePhotoTagUIModule.class, i2);
                }
            });
            ViewExtentionKt.LIZIZ(tagLivePhotoView, zLIZ);
        }
    }

    @Override // X.AbstractC1035870cxC
    public final void d0(int i) {
        boolean z;
        String str;
        View tagLivePhotoView;
        e0();
        C1035830cx8 c1035830cx8 = this.d;
        if (c1035830cx8 != null && i == c1035830cx8.LJIIIZ) {
            z = true;
        } else {
            z = false;
        }
        if (z && !this.p) {
            this.p = true;
        } else {
            Aweme aweme = this.h;
            if (aweme == null || (str = (String) aweme.getOtherParam("lynx_data")) == null) {
                str = "";
            }
            C1036100cxZ.LIZJ(i, "downslip", str);
        }
        AnonymousClass0442 anonymousClass0442 = this.l;
        if (anonymousClass0442 != null && (tagLivePhotoView = anonymousClass0442.getTagLivePhotoView()) != null) {
            tagLivePhotoView.getVisibility();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1FpO] */
    public C1036750cyc(HunterContainerView rootView, CommentFeedFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.i = rootView;
        this.j = new HunterDynamicData(null, null, null, null, null, null, null, null, 1023);
        this.q = new IHunterAbility() { // from class: X.1FpO
            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IAnnieXLifeCycle getAnnieXLifecycle() {
                return null;
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadFail(Throwable th) {
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onDestroy() {
                IHunterAbility.DefaultImpls.onDestroy(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onJSRuntimeReady() {
                IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final String getAbilityId() {
                return IHunterAbility.DefaultImpls.getAbilityId(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletLifeCycle getBulletLifecycle() {
                return IHunterAbility.DefaultImpls.getBulletLifecycle(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletPerfClient getBulletPerfClient() {
                return IHunterAbility.DefaultImpls.getBulletPerfClient(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final List<View> getChildViews() {
                return IHunterAbility.DefaultImpls.getChildViews(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBind(HunterContext hunterContext) {
                IHunterAbility.DefaultImpls.onHunterBind(this, hunterContext);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindEnd(HunterBindParams hunterBindParams) {
                IHunterAbility.DefaultImpls.onHunterBindEnd(this, hunterBindParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindStart(HunterBindParams hunterBindParams) {
                IHunterAbility.DefaultImpls.onHunterBindStart(this, hunterBindParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewStart(HunterCreateViewParams hunterCreateViewParams) {
                IHunterAbility.DefaultImpls.onHunterCreateViewStart(this, hunterCreateViewParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadEnd(HunterLoadParams hunterLoadParams) {
                IHunterAbility.DefaultImpls.onHunterLoadEnd(this, hunterLoadParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadStart(HunterLoadParams hunterLoadParams) {
                IHunterAbility.DefaultImpls.onHunterLoadStart(this, hunterLoadParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
                IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessEnd(HunterProcessParams hunterProcessParams) {
                IHunterAbility.DefaultImpls.onHunterProcessEnd(this, hunterProcessParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessStart(HunterProcessParams hunterProcessParams) {
                IHunterAbility.DefaultImpls.onHunterProcessStart(this, hunterProcessParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
                IHunterAbility.DefaultImpls.onHunterProcessTemplateData(this, lynxInitDataWrapper);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessUri(IHunterUri iHunterUri) {
                IHunterAbility.DefaultImpls.onHunterProcessUri(this, iHunterUri);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadSuccess(String str) {
                IHunterAbility.DefaultImpls.onLoadSuccess(this, str);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final void processRawSchema(IHunterUri iHunterUri) {
                IHunterAbility.DefaultImpls.processRawSchema(this, iHunterUri);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void LLIZ(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final boolean matchRules(HunterContext hunterContext) {
                return IHunterAbility.DefaultImpls.matchRules(this, hunterContext);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewEnd(HunterCreateViewParams params) {
                View viewFindViewByName;
                AnonymousClass0442 anonymousClass0442;
                int iIntValue;
                View tagLivePhotoView;
                MutableLiveData<Integer> mutableLiveData;
                Integer value;
                DmtTextView feedName;
                Intrinsics.checkNotNullParameter(params, "params");
                IHunterAbility.DefaultImpls.onHunterCreateViewEnd(this, params);
                C1036750cyc c1036750cyc = this.a;
                LynxView lynxView = c1036750cyc.i.getLynxView();
                if (lynxView != null) {
                    viewFindViewByName = lynxView.findViewByName("mediafeed-username");
                } else {
                    viewFindViewByName = null;
                }
                if (viewFindViewByName instanceof AnonymousClass0442) {
                    anonymousClass0442 = (AnonymousClass0442) viewFindViewByName;
                } else {
                    anonymousClass0442 = null;
                }
                c1036750cyc.l = anonymousClass0442;
                C1036750cyc c1036750cyc2 = this.a;
                AnonymousClass0442 anonymousClass04422 = c1036750cyc2.l;
                if (anonymousClass04422 != null && (feedName = anonymousClass04422.getFeedName()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(feedName, new ACListenerS37S0200000_24(c1036750cyc2, feedName, 25));
                }
                final C1036750cyc c1036750cyc3 = this.a;
                Aweme awemeT = c1036750cyc3.T();
                C1036530cyG c1036530cyGV = c1036750cyc3.V();
                if (c1036530cyGV != null && (mutableLiveData = c1036530cyGV.B) != null && (value = mutableLiveData.getValue()) != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = 0;
                }
                final boolean zLIZ = C1036100cxZ.LIZ(iIntValue, awemeT);
                AnonymousClass0442 anonymousClass04423 = c1036750cyc3.l;
                if (anonymousClass04423 != null && (tagLivePhotoView = anonymousClass04423.getTagLivePhotoView()) != null) {
                    C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(tagLivePhotoView);
                    c1317904z0LIZ.LIZ(R.color.__res_0x7f060078);
                    c1317904z0LIZ.LIZJ.setCornerRadius(UnitUtils.dp2px(4.0d));
                    c1317904z0LIZ.LIZJ();
                    DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tagLivePhotoView, R.id.d_c_res_0x7f0a2026);
                    if (duxImageView != null) {
                        CommentColorUtil commentColorUtil = CommentColorUtil.LIZ;
                        CommentColorMode commentColorMode = CommentColorMode.MODE_LIGHT;
                        commentColorUtil.getClass();
                        CommentColorUtil.LJ(duxImageView, R.color.ConstTextInverse, commentColorMode);
                    }
                    if (tagLivePhotoView != null) {
                        DuxImageView duxImageView2 = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tagLivePhotoView, R.id.d_b_res_0x7f0a2025);
                        if (duxImageView2 != null) {
                            CommentColorUtil commentColorUtil2 = CommentColorUtil.LIZ;
                            CommentColorMode commentColorMode2 = CommentColorMode.MODE_LIGHT;
                            commentColorUtil2.getClass();
                            CommentColorUtil.LJ(duxImageView2, R.color.ConstTextInverse, commentColorMode2);
                        }
                        if (tagLivePhotoView != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(tagLivePhotoView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedImageVHHunterPresenter$checkLiveTagVisible$4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ViewEventTracker.onViewClick(view);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view);
                                    } else {
                                        OperateMonitor.onClick(view, CommentFeedImageVHHunterPresenter$checkLiveTagVisible$4.class.getName());
                                        LIZ(this, view);
                                    }
                                }

                                public static void LIZ(CommentFeedImageVHHunterPresenter$checkLiveTagVisible$4 commentFeedImageVHHunterPresenter$checkLiveTagVisible$4, View view) {
                                    Boolean boolValueOf;
                                    FragmentActivity activity = c1036750cyc3.a.getActivity();
                                    String simpleName = null;
                                    if (activity != null) {
                                        final C1036750cyc c1036750cyc4 = c1036750cyc3;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("CommentFeed#ImageVH: LiveTag, onClick ");
                                        DuxPopover duxPopover = c1036750cyc4.f2827m;
                                        if (duxPopover != null) {
                                            boolValueOf = Boolean.valueOf(duxPopover.isShowing());
                                        } else {
                                            boolValueOf = null;
                                        }
                                        sb.append(boolValueOf);
                                        C1053000dOp.LJI(StringBuilderCache.release(sb));
                                        DuxPopover duxPopover2 = c1036750cyc4.f2827m;
                                        if (duxPopover2 == null || !duxPopover2.isShowing()) {
                                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                                            DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                                            builder.setUseDefaultView(false);
                                            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f06012a));
                                            builder.LJJIIJZLJL = true;
                                            builder.setAutoDismissDelayMillis(Long.MIN_VALUE);
                                            C1366310lYA c1366310lYA = new C1366310lYA(activity);
                                            C1366310lYA.LIZ(c1366310lYA, C1044620dBJ.LJJJJZ(R.string.__res_0x7f1109a5), new ALambdaS497S0200000_24(c1036750cyc4, booleanRef, 65), false, 12);
                                            C1366310lYA.LIZ(c1366310lYA, C1044620dBJ.LJJJJZ(R.string.__res_0x7f1109a4), new ALambdaS497S0200000_24(c1036750cyc4, booleanRef, 66), false, 12);
                                            C1366290lY8 c1366290lY8LIZIZ = c1366310lYA.LIZIZ();
                                            c1366290lY8LIZIZ.setElevation(100.0f);
                                            builder.setView(c1366290lY8LIZIZ);
                                            builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0cyI
                                                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                                                public final void bubbleDismiss() {
                                                    C1053000dOp.LJI("CommentFeed#ImageVH: LiveTag, dismiss");
                                                    C1036530cyG c1036530cyGV2 = c1036750cyc4.V();
                                                    if (c1036530cyGV2 != null) {
                                                        c1036530cyGV2.z = false;
                                                    }
                                                    c1036750cyc4.f2827m = null;
                                                    booleanRef.element = false;
                                                }
                                            });
                                            InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.0cyJ
                                                @Override // X.InterfaceC1036180cxh
                                                public final void bubbleShow() {
                                                    C1053000dOp.LJI("CommentFeed#ImageVH: LiveTag, show");
                                                    C1036530cyG c1036530cyGV2 = c1036750cyc4.V();
                                                    if (c1036530cyGV2 != null) {
                                                        c1036530cyGV2.z = true;
                                                    }
                                                }
                                            };
                                            builder.getClass();
                                            builder.LJIJJLI = interfaceC1036180cxh;
                                            builder.LIZ(80);
                                            DuxPopover duxPopoverBuild = builder.build();
                                            c1036750cyc4.f2827m = duxPopoverBuild;
                                            if (duxPopoverBuild != null) {
                                                PopoverHelper popoverHelper = PopoverHelper.LIZ;
                                                Intrinsics.checkNotNull(view);
                                                popoverHelper.showPopoverSmartly(duxPopoverBuild, view, 80, true, 0.0f, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), false);
                                            }
                                        }
                                    }
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(System.currentTimeMillis());
                                            sb2.append(",2,");
                                            sb2.append(commentFeedImageVHHunterPresenter$checkLiveTagVisible$4.toString());
                                            sb2.append(',');
                                            if (view != null) {
                                                simpleName = view.getClass().getSimpleName();
                                            }
                                            sb2.append(simpleName);
                                            sb2.append(',');
                                            sb2.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb2.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com49.uim.fra.vie.CommentFeedImageVHHunterPresenter$checkLiveTagVisible$4", "com_ss_android_ugc_aweme_commentfeed_uimodule_fragment_viewholder_CommentFeedImageVHHunterPresenter$checkLiveTagVisible$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                            TimonTransmit.android_view_View_post(tagLivePhotoView, new Runnable() { // from class: X.0cxL
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i;
                                    QUIManager uiManager = c1036750cyc3.getQContext().getUiManager();
                                    if (zLIZ) {
                                        i = 0;
                                    } else {
                                        i = 8;
                                    }
                                    uiManager.setVisibility(CommentFeedVHLivePhotoTagUIModule.class, i);
                                }
                            });
                            ViewExtentionKt.LIZIZ(tagLivePhotoView, zLIZ);
                        }
                    }
                }
            }
        };
    }
}
