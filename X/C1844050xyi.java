package X;

import Y.ACListenerS40S0100000_2;
import Y.ACallableS129S0200000_36;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.compatible.LegacyLoggerKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareListSortExp;
import com.ss.android.ugc.aweme.im.sdk.arch.Widget;
import com.ss.android.ugc.aweme.im.sdk.share.ShareStyle;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper;
import com.ss.android.ugc.aweme.im.sdk.share.panel.adapter.SharePanelHeadAdapter;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakeMoreIMContact;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakeRecentShareContact;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.service.experiment.IMShareVideoSuccessMobFixExp;
import com.ss.android.ugc.aweme.im.service.model.AvatarAttachedType;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMFakeWriteAwemeShareCountEvent;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareLandscapePanelCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xyi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844050xyi extends Widget implements InterfaceC1034680cvH {
    public final C1087610eIe b;
    public final IImShareLandscapePanelCallback c;
    public final Context d;
    public SharePanelViewModel e;
    public RecyclerView f;
    public SharePanelHeadAdapter g;
    public C563000Lvr h;
    public DmtTextView i;
    public View j;

    @Override // X.InterfaceC1034680cvH
    public final void onDefaultContactSelect(List<IMContact> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.arch.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1034680cvH
    public final void sendSharePackage(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
    }

    @Override // X.InterfaceC1034680cvH
    public final void showFastReplyFragment(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
    }

    @Override // X.InterfaceC1034680cvH
    public final void onLoadComplete(List<IMContact> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            ShareStyle.LIZJ(false);
            this.b.LIZLLL.setVisibility(8);
        } else {
            ShareStyle.LIZJ(true);
            SharePanelHeadAdapter sharePanelHeadAdapter = this.g;
            if (sharePanelHeadAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headAdapter");
                sharePanelHeadAdapter = null;
            }
            sharePanelHeadAdapter.LLLLLILLIL(list, true);
        }
        this.c.onUpdateContact(list);
    }

    @Override // X.InterfaceC1034680cvH
    public final void onRemoveContact(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        RecyclerView recyclerView = this.f;
        SharePanelHeadAdapter sharePanelHeadAdapter = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headRecyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        SharePanelHeadAdapter sharePanelHeadAdapter2 = this.g;
        if (sharePanelHeadAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headAdapter");
        } else {
            sharePanelHeadAdapter = sharePanelHeadAdapter2;
        }
        sharePanelHeadAdapter.LLLLLIL(contact);
        recyclerView.scrollToPosition(iFindFirstVisibleItemPosition);
    }

    public final void LIZLLL(IMContact iMContact, boolean z) {
        SharePanelViewModel sharePanelViewModel = null;
        if (z) {
            new C1854550yFe();
            C1854550yFe.LLILZ(this.b.LIZIZ, iMContact, false, false, "chat_head");
            SharePanelViewModel sharePanelViewModel2 = this.e;
            if (sharePanelViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel2 = null;
            }
            sharePanelViewModel2.LIZJ().add(iMContact);
            this.c.onChannelShare("chat_mergeIM", this.b.LIZIZ);
        } else {
            SharePanelViewModel sharePanelViewModel3 = this.e;
            if (sharePanelViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel3 = null;
            }
            sharePanelViewModel3.LIZJ().remove(iMContact);
        }
        SharePanelViewModel sharePanelViewModel4 = this.e;
        if (sharePanelViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel4 = null;
        }
        if (CollectionsKt___CollectionsKt.toMutableList((Collection) sharePanelViewModel4.LIZJ()).size() > 1) {
            DmtTextView dmtTextView = this.i;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sendTv");
                dmtTextView = null;
            }
            dmtTextView.setText(C0FEA.LIZ(R.string.__res_0x7f1112fd));
        } else {
            DmtTextView dmtTextView2 = this.i;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sendTv");
                dmtTextView2 = null;
            }
            dmtTextView2.setText(C0FEA.LIZ(R.string.__res_0x7f114952));
        }
        IExternalShareService shareService = IMProxy.get().getShareService();
        DmtTextView dmtTextView3 = this.i;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendTv");
            dmtTextView3 = null;
        }
        shareService.LJLLI(dmtTextView3, false, Boolean.FALSE, null);
        IImShareLandscapePanelCallback iImShareLandscapePanelCallback = this.c;
        SharePanelViewModel sharePanelViewModel5 = this.e;
        if (sharePanelViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            sharePanelViewModel = sharePanelViewModel5;
        }
        iImShareLandscapePanelCallback.onContactSelect(iMContact, z, CollectionsKt___CollectionsKt.toMutableList((Collection) sharePanelViewModel.LIZJ()));
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0Lvr] */
    public C1844050xyi(C1087610eIe payload, IImShareLandscapePanelCallback callback) throws Throwable {
        final boolean z;
        double d;
        int i;
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = payload;
        this.c = callback;
        final Context context = payload.LIZ;
        this.d = context;
        Bundle extras = payload.LIZIZ.getExtras();
        if (extras != null && extras.getInt("dialog_ui_mode") == ChannelUiKey.LANDSCAPE_UI_TYPE_V2.getKey()) {
            z = true;
        } else {
            z = false;
        }
        Lazy lazy = ShareStyle.LIZ;
        ShareStyle.LIZJ = true;
        create();
        SharePanelViewModel sharePanelViewModel = new SharePanelViewModel(payload.LIZIZ, "SharePanelLandscapeWidget-initViewModel");
        sharePanelViewModel.l = true;
        sharePanelViewModel.q = z;
        sharePanelViewModel.r = true;
        this.e = sharePanelViewModel;
        LifecycleRegistry lifecycleRegistry = getLifecycleRegistry();
        SharePanelViewModel sharePanelViewModel2 = this.e;
        SharePanelViewModel sharePanelViewModel3 = null;
        if (sharePanelViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel2 = null;
        }
        lifecycleRegistry.addObserver(sharePanelViewModel2);
        SharePanelViewModel sharePanelViewModel4 = this.e;
        if (sharePanelViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel4 = null;
        }
        sharePanelViewModel4.d = this;
        ?? r0 = new LinearLayout(context, z) { // from class: X.0Lvr
            public final boolean a;
            public Widget b;

            @Override // android.view.ViewGroup, android.view.View
            public final void onAttachedToWindow() {
                super.onAttachedToWindow();
            }

            private final int getLayout() {
                if (this.a) {
                    return R.layout.__res_0x7f0d1ae4;
                }
                return R.layout.__res_0x7f0d1ae3;
            }

            @Override // android.view.ViewGroup, android.view.View
            public final void onDetachedFromWindow() {
                super.onDetachedFromWindow();
                Widget widget = this.b;
                if (widget != null) {
                    widget.destroy();
                }
            }

            public final void setWidget(Widget widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                this.b = widget;
            }

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.lan46.ShareLandscapePanelHeadLayout", "com_ss_android_ugc_aweme_im_sdk_share_landscapepanel_ShareLandscapePanelHeadLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onWindowVisibilityChanged(int i2) {
                Activity activity;
                Widget widget;
                super.onWindowVisibilityChanged(i2);
                if (i2 == 0) {
                    Context context2 = getContext();
                    if ((context2 instanceof Activity) && (activity = (Activity) context2) != null && !activity.isDestroyed() && !activity.isFinishing() && (widget = this.b) != null) {
                        widget.resume();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = z;
                View viewInflate = View.inflate(context, getLayout(), this);
                if (z) {
                    int iPx2dip = UIUtils.px2dip(context, UIUtils.getScreenHeight(context));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("screenWidth ");
                    sb.append(iPx2dip);
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    if (iPx2dip < 360) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x5e);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        C1707880uR5.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    }
                }
            }
        };
        this.h = r0;
        r0.setWidget(this);
        ViewGroup viewGroup = payload.LIZLLL;
        C563000Lvr c563000Lvr = this.h;
        if (c563000Lvr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headLayout");
            c563000Lvr = null;
        }
        viewGroup.addView(c563000Lvr);
        C563000Lvr c563000Lvr2 = this.h;
        if (c563000Lvr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headLayout");
            c563000Lvr2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c563000Lvr2, R.id.vp6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headRecyclerView");
            recyclerView = null;
        }
        int iDp2px = UnitUtils.dp2px(12.0d);
        if (z) {
            d = 4.0d;
        } else {
            d = 6.0d;
        }
        recyclerView.addItemDecoration(new C614380NwX(iDp2px, UnitUtils.dp2px(d), UnitUtils.dp2px(26.0d)));
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headRecyclerView");
            recyclerView2 = null;
        }
        SharePanelViewModel sharePanelViewModel5 = this.e;
        if (sharePanelViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel5 = null;
        }
        this.g = new SharePanelHeadAdapter(recyclerView2, sharePanelViewModel5, false, false);
        RecyclerView recyclerView3 = this.f;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headRecyclerView");
            recyclerView3 = null;
        }
        SharePanelHeadAdapter sharePanelHeadAdapter = this.g;
        if (sharePanelHeadAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headAdapter");
            sharePanelHeadAdapter = null;
        }
        recyclerView3.setAdapter(sharePanelHeadAdapter);
        RecyclerView recyclerView4 = this.f;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headRecyclerView");
            recyclerView4 = null;
        }
        recyclerView4.setLayoutManager(new LinearLayoutManager(context, 0, false));
        C563000Lvr c563000Lvr3 = this.h;
        if (c563000Lvr3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headLayout");
            c563000Lvr3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c563000Lvr3, R.id.kkn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (z) {
            i = R.layout.__res_0x7f0d1ae6;
        } else {
            i = R.layout.__res_0x7f0d1ae5;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, payload.LJFF, true);
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(payload.LJFF, R.id.xr3), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(payload.LJFF, R.id.send);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.i = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        IExternalShareService shareService = IMProxy.get().getShareService();
        DmtTextView dmtTextView = this.i;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendTv");
            dmtTextView = null;
        }
        shareService.LJLLI(dmtTextView, true, Boolean.FALSE, null);
        DmtTextView dmtTextView2 = this.i;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendTv");
            dmtTextView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS40S0100000_2(this, 2910));
        SharePanelViewModel sharePanelViewModel6 = this.e;
        if (sharePanelViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            sharePanelViewModel3 = sharePanelViewModel6;
        }
        sharePanelViewModel3.LJFF();
    }

    @Override // X.InterfaceC1034680cvH
    public final void checkAndShare(boolean z, IMContact iMContact, int i) {
        SharePanelViewModel sharePanelViewModel = this.e;
        SharePanelViewModel sharePanelViewModel2 = null;
        if (sharePanelViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharePanelViewModel = null;
        }
        final Set<IMContact> setLIZJ = sharePanelViewModel.LIZJ();
        if (setLIZJ != null && !setLIZJ.isEmpty()) {
            SharePackage sharePackage = this.b.LIZIZ;
            sharePackage.getExtras().putString("platform", "chat_head");
            Bundle extras = sharePackage.getExtras();
            IMChatShareHelper iMChatShareHelper = IMChatShareHelper.LIZ;
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) setLIZJ);
            iMChatShareHelper.getClass();
            extras.putString("recent_share_cnt", String.valueOf(IMChatShareHelper.LIZJ(mutableList)));
            sharePackage.getExtras().putString("recent_share_con_ids", IMChatShareHelper.LIZLLL());
            SharePanelViewModel sharePanelViewModel3 = this.e;
            if (sharePanelViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel3 = null;
            }
            sharePanelViewModel3.LIZ();
            IMChatShareHelper.LJIIIIZZ(CollectionsKt___CollectionsKt.toList(setLIZJ));
            LegacyLoggerKt.LJIIJJI(this.b.LIZIZ, CollectionsKt___CollectionsKt.toMutableList((Collection) setLIZJ));
            SharePanelViewModel sharePanelViewModel4 = this.e;
            if (sharePanelViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                sharePanelViewModel2 = sharePanelViewModel4;
            }
            SharePackage sharePackage2 = sharePanelViewModel2.b;
            if (sharePackage2 != null) {
                C1084600eDn.LIZIZ(sharePackage2, setLIZJ, "share_merge", false, null, 12);
            }
            new C2348771Gq8(this.d, new InterfaceC2348781Gq9() { // from class: X.0xyk
                @Override // X.InterfaceC2348781Gq9
                public final void sendMsg() {
                    AwemeSharePackage awemeSharePackage;
                    Aweme aweme;
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    List<? extends IMContact> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) setLIZJ);
                    C580120MiN.LIZIZ(this.b.LIZIZ, string, mutableList2);
                    C1844050xyi c1844050xyi = this;
                    c1844050xyi.c.onShareSuccessWithUser(c1844050xyi.b.LIZIZ, mutableList2);
                    Long lValueOf = null;
                    if (C1845760y1T.LJ(mutableList2, "", this.b.LIZIZ, null)) {
                        SharePackage sharePackage3 = this.b.LIZIZ;
                        int size = mutableList2.size();
                        if ((sharePackage3 instanceof AwemeSharePackage) && (awemeSharePackage = (AwemeSharePackage) sharePackage3) != null && (aweme = awemeSharePackage.a) != null) {
                            AwemeStatistics statistics = aweme.getStatistics();
                            if (statistics != null) {
                                lValueOf = Long.valueOf(statistics.getShareCount());
                            }
                            EventBusWrapper.post(new IMFakeWriteAwemeShareCountEvent("more_panel_share", aweme.getAid(), size, lValueOf));
                        }
                    }
                }
            }).sendMsg();
            return;
        }
        DmtToast.makeNegativeToast(this.d, R.string.__res_0x7f1112fb).show();
    }

    @Override // X.InterfaceC1034680cvH
    public final boolean onContactSelect(IMContact contact, boolean z, int i) {
        C1844050xyi c1844050xyi;
        Intrinsics.checkNotNullParameter(contact, "contact");
        SharePanelViewModel sharePanelViewModel = null;
        if (contact instanceof FakeRecentShareContact) {
            c1844050xyi = this;
        } else {
            c1844050xyi = null;
        }
        if (c1844050xyi != null) {
            IMChatShareHelper iMChatShareHelper = IMChatShareHelper.LIZ;
            Context context = this.d;
            SharePanelViewModel sharePanelViewModel2 = this.e;
            if (sharePanelViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel2 = null;
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) sharePanelViewModel2.LIZJ());
            iMChatShareHelper.getClass();
            if (IMChatShareHelper.LIZIZ(context, mutableList)) {
                SharePanelViewModel sharePanelViewModel3 = this.e;
                if (sharePanelViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    sharePanelViewModel3 = null;
                }
                ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(this, 422);
                sharePanelViewModel3.getClass();
                List<IMContact> list = sharePanelViewModel3.s;
                if (list != null) {
                    aLambdaS920S0100000_36.invoke(list);
                } else {
                    if (IMShareListSortExp.LIZ() != 2 && IMShareListSortExp.LIZ() != 1) {
                        aLambdaS920S0100000_36.invoke(null);
                        return false;
                    }
                    Task.call(new ACallableS129S0200000_36(sharePanelViewModel3, aLambdaS920S0100000_36, 13), ImThreadManager.LJFF());
                    return false;
                }
            }
            return false;
        }
        if ((contact instanceof FakeMoreIMContact) && this != null) {
            this.c.onChannelShare("chat_merge", this.b.LIZIZ);
            IExternalContactSelectPanelService contactSelectPanelService = IMProxy.get().getContactSelectPanelService();
            Context context2 = this.d;
            EnterRelationParams.V2.getClass();
            EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(20, null);
            builderLIZ.LIZ.z = 3;
            SharePackage sharePackage = this.b.LIZIZ;
            if (IMShareVideoSuccessMobFixExp.LIZ()) {
                sharePackage.getExtras().putString("click_from", "more");
            }
            builderLIZ.LIZ.b = sharePackage;
            SharePanelViewModel sharePanelViewModel4 = this.e;
            if (sharePanelViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                sharePanelViewModel = sharePanelViewModel4;
            }
            builderLIZ.LIZ.x = new LinkedHashSet<>(sharePanelViewModel.LIZJ());
            ListParams.Builder builder = new ListParams.Builder();
            builder.chatIconLocation("more_share");
            builder.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
            ListParams listParams = builder.build();
            Intrinsics.checkNotNullParameter(listParams, "listParams");
            EnterRelationParams enterRelationParams = builderLIZ.LIZ;
            enterRelationParams.a = listParams;
            contactSelectPanelService.enterChooseContact(context2, enterRelationParams);
            return false;
        }
        if (z) {
            SharePanelViewModel sharePanelViewModel5 = this.e;
            if (sharePanelViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharePanelViewModel5 = null;
            }
            if (sharePanelViewModel5.LIZJ().size() >= 25) {
                SharePanelViewModel sharePanelViewModel6 = this.e;
                if (sharePanelViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    sharePanelViewModel = sharePanelViewModel6;
                }
                if (!sharePanelViewModel.LIZJ().contains(contact)) {
                    Context context3 = this.d;
                    DmtToast.makeNeutralToast(context3, context3.getString(R.string.__res_0x7f114beb, 25)).show();
                    return false;
                }
            }
        }
        LIZLLL(contact, z);
        return true;
    }
}
