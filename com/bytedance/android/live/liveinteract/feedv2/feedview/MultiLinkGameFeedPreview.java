package com.bytedance.android.live.liveinteract.feedv2.feedview;

import X.AbstractC665900PxR;
import X.C0Q7X;
import X.C0Q80;
import X.C0Q8A;
import X.C0Q8P;
import X.C0XNL;
import X.C666250Py0;
import X.C666520PyR;
import X.C666830Pyw;
import X.C668640Q4l;
import X.C669330Q7c;
import X.InterfaceC668580Q4f;
import X.InterfaceC669760Q8t;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStore;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.liveinteract.feed.datamerge.FeedViewWindowListHelper;
import com.bytedance.android.live.liveinteract.feed.datamerge.LinkMicGameFeedViewWindowListHelper;
import com.bytedance.android.live.liveinteract.feedv2.datamerge.LPMultiLinkRemoteOnlineUserListHandler;
import com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkGameFeedPreview;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class MultiLinkGameFeedPreview extends MultiLinkCommonVideoFeedPreview {
    public boolean E;
    public boolean F;
    public C0Q7X G;
    public LPMultiLinkRemoteOnlineUserListHandler H;

    @Override // com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkCommonVideoFeedPreview
    public final boolean LJJII() {
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkCommonVideoFeedPreview, X.InterfaceC669510Q7u
    public final void LJLIL() {
        LPMultiLinkRemoteOnlineUserListHandler lPMultiLinkRemoteOnlineUserListHandler = this.H;
        if (lPMultiLinkRemoteOnlineUserListHandler != null) {
            lPMultiLinkRemoteOnlineUserListHandler.LJII();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkCommonVideoFeedPreview, androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkCommonVideoFeedPreview, androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        return LJJIJLIJ();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onAttachedToWindow();
        View rootView = getRootView();
        if (rootView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4ju_res_0x7f0ac635)) != null) {
            ALogger.i("MultiLinkGameFeedPreview", "show videoTalkCover");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onDetachedFromWindow();
        View rootView = getRootView();
        if (rootView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4ju_res_0x7f0ac635)) != null) {
            ALogger.i("MultiLinkGameFeedPreview", "hide videoTalkCover");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkCommonVideoFeedPreview, X.InterfaceC669510Q7u
    public final void release() {
        super.release();
        C669330Q7c c669330Q7cLIZ = getConfigInnerProvider().LIZ();
        LPMultiLinkRemoteOnlineUserListHandler lPMultiLinkRemoteOnlineUserListHandler = this.H;
        if (lPMultiLinkRemoteOnlineUserListHandler != null) {
            c669330Q7cLIZ.LIZIZ(lPMultiLinkRemoteOnlineUserListHandler);
        }
        C0Q7X c0q7x = this.G;
        if (c0q7x != null) {
            c669330Q7cLIZ.LIZIZ(c0q7x);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkCommonVideoFeedPreview, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.fee91.fee36.MultiLinkGameFeedPreview", "com_bytedance_android_live_liveinteract_feedv2_feedview_MultiLinkGameFeedPreview_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkCommonVideoFeedPreview
    public final void LJJIFFI(LinkWindowLayoutConfig layoutConfig) {
        int size;
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        List<C666830Pyw> listLJIIIIZZ = layoutConfig.LJIIIIZZ();
        int size2 = 0;
        if (listLJIIIIZZ != null) {
            size = listLJIIIIZZ.size();
        } else {
            size = 0;
        }
        List<C668640Q4l> listLJIIJJI = layoutConfig.LJIIJJI();
        if (listLJIIJJI != null) {
            size2 = listLJIIJJI.size();
        }
        setWindowListHelper(new LinkMicGameFeedViewWindowListHelper(getConfigOuterProvider().getRoom(), layoutConfig, new C666250Py0(size + size2), getConfigInnerProvider().LIZ(), new ALambdaS846S0100000_15(this, 171)));
        C0Q80 configOuterProvider = getConfigOuterProvider();
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initWindowListHelper, dataMergeCenter = ");
        sb.append(getConfigInnerProvider().LIZ());
        sb.append(", windowListHelper = ");
        sb.append(getWindowListHelper());
        configOuterProvider.a8(iHashCode, "MultiLinkGameFeedPreview", StringBuilderCache.release(sb), true);
        FeedViewWindowListHelper windowListHelper = getWindowListHelper();
        if (windowListHelper != null) {
            windowListHelper.LJIIZILJ(getConfigOuterProvider().getRoom());
        }
        AbstractC665900PxR baseWindowView = getBaseWindowView();
        if (baseWindowView != null) {
            baseWindowView.z = getWindowListHelper();
        }
        C0Q8A dynamicWidget = getDynamicWidget();
        if (dynamicWidget != null) {
            dynamicWidget.he(getWindowListHelper());
        }
    }

    @Override // com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkCommonVideoFeedPreview, X.InterfaceC669510Q7u
    public final void LJJZZIII(SeiAppData seiAppData) throws JSONException {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(seiAppData, "seiAppData");
        super.LJJZZIII(seiAppData);
        C0Q7X c0q7x = this.G;
        if (c0q7x != null) {
            c0q7x.LJI(seiAppData);
        }
        if (seiAppData.getPositionStashStatus() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.E || !this.F) {
            this.F = true;
            JsonObject jsonObject = new JsonObject();
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jsonObject.addProperty("fold_status", str);
            C0Q8A dynamicWidget = getDynamicWidget();
            if (dynamicWidget != null) {
                dynamicWidget.X3("seat", jsonObject, "barrage_layout_data", false);
            }
        }
        if (z != this.E) {
            ALogger.i("MultiLinkGameFeedPreview", "onSeiUpdated, isMicSeatStash change from " + this.E + " to " + z + ", status: " + seiAppData.getPositionStashStatus());
            this.E = z;
            C666520PyR.LIZ(z, getConfigInnerProvider().LJIJJLI(), getConfigInnerProvider().getContainerHeight(), new InterfaceC668580Q4f() { // from class: X.0Q8J
                @Override // X.InterfaceC668580Q4f
                public final void LIZ(C668770Q4y request) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    ALogger.e("MultiLinkGameFeedPreview", "onSeiUpdated loadLayoutConfig onFailed ");
                }

                @Override // X.InterfaceC668580Q4f
                public final void LIZIZ(C668770Q4y request, final C304500Bpt response) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(response, "response");
                    ALogger.i("MultiLinkGameFeedPreview", "onSeiUpdated loadLayoutConfig success ");
                    final MultiLinkGameFeedPreview multiLinkGameFeedPreview = this.LIZ;
                    MainThreadPostUtils.LJ(new Runnable() { // from class: X.0Q8M
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            multiLinkGameFeedPreview.LJJIJIIJIL(response.LIZ);
                            FeedViewWindowListHelper windowListHelper = multiLinkGameFeedPreview.getWindowListHelper();
                            if (windowListHelper != null) {
                                windowListHelper.LJIILLIIL();
                            }
                        }
                    });
                }
            });
        }
    }

    @Override // com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkCommonVideoFeedPreview
    public final void LJJI(int i, int i2) {
        C666520PyR.LIZ(this.E, getConfigInnerProvider().LJIJJLI(), getConfigInnerProvider().getContainerHeight(), new InterfaceC668580Q4f() { // from class: X.0Q7x
            @Override // X.InterfaceC668580Q4f
            public final void LIZ(C668770Q4y request) {
                Intrinsics.checkNotNullParameter(request, "request");
                ALogger.e("MultiLinkGameFeedPreview", "tryAdjustWindowUI loadLayoutConfig onFailed");
            }

            @Override // X.InterfaceC668580Q4f
            public final void LIZIZ(C668770Q4y request, C304500Bpt response) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                ALogger.i("MultiLinkGameFeedPreview", "tryAdjustWindowUI loadLayoutConfig success");
                this.LIZ.LJJIIJ(response.LIZ, 0);
                if (C669160Q6l.LIZ.getValue().booleanValue()) {
                    this.LIZ.LJJ();
                    LinkWindowLayoutConfig layoutConfig = this.LIZ.getLayoutConfig();
                    if (layoutConfig != null) {
                        this.LIZ.LJJIIJZLJL(null, layoutConfig);
                    }
                    C0Q8A dynamicWidget = this.LIZ.getDynamicWidget();
                    if (dynamicWidget != null) {
                        dynamicWidget.LIZIZ();
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.live.liveinteract.feedv2.feedview.MultiLinkCommonVideoFeedPreview, X.InterfaceC669510Q7u
    public final void LJL(C0Q80 configOuterProvider, C0Q8P configInnerProvider) {
        Intrinsics.checkNotNullParameter(configOuterProvider, "configOuterProvider");
        Intrinsics.checkNotNullParameter(configInnerProvider, "configInnerProvider");
        super.LJL(configOuterProvider, configInnerProvider);
        C669330Q7c c669330Q7cLIZ = getConfigInnerProvider().LIZ();
        this.G = new C0Q7X(getConfigOuterProvider().getRoom(), new InterfaceC669760Q8t() { // from class: X.0Q8S
            @Override // X.InterfaceC669760Q8t
            public final IRoom getRoom() {
                return this.LIZ.getConfigOuterProvider().getRoom();
            }
        });
        ArrayList arrayList = new ArrayList();
        C0Q7X c0q7x = this.G;
        Intrinsics.checkNotNull(c0q7x);
        c0q7x.LJFF(c669330Q7cLIZ);
        arrayList.add(c0q7x);
        this.H = new LPMultiLinkRemoteOnlineUserListHandler(arrayList, getConfigOuterProvider());
        C0Q7X c0q7x2 = this.G;
        Intrinsics.checkNotNull(c0q7x2);
        c669330Q7cLIZ.LIZ(c0q7x2);
        LPMultiLinkRemoteOnlineUserListHandler lPMultiLinkRemoteOnlineUserListHandler = this.H;
        Intrinsics.checkNotNull(lPMultiLinkRemoteOnlineUserListHandler);
        lPMultiLinkRemoteOnlineUserListHandler.LJFF(c669330Q7cLIZ);
        c669330Q7cLIZ.LIZ(lPMultiLinkRemoteOnlineUserListHandler);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkGameFeedPreview(Context context, ParseSeiData parseSeiData, int i, int i2) {
        super(context, i, i2, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parseSeiData, "parseSeiData");
        this.E = parseSeiData.LJ == 2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init, isCurrentMicSeatStash: ");
        sb.append(this.E);
        ALogger.i("MultiLinkGameFeedPreview", StringBuilderCache.release(sb));
    }
}
