package com.bytedance.android.live.liveinteract.plantform.commonwindow.audio;

import X.AbstractC664820Pvh;
import X.AbstractC665900PxR;
import X.C0C5R;
import X.C0CID;
import X.C0Q9K;
import X.C0Q9O;
import X.C0XF0;
import X.C0XNL;
import X.C1621630sBy;
import X.C662870PsY;
import X.C663070Pss;
import X.C663570Ptg;
import X.C663610Ptk;
import X.C663620Ptl;
import X.C663680Ptr;
import X.C663880PuB;
import X.C663960PuJ;
import X.C663980PuL;
import X.C664000PuN;
import X.C664010PuO;
import X.C664080PuV;
import X.C664150Puc;
import X.C664200Puh;
import X.C664210Pui;
import X.C664220Puj;
import X.C664300Pur;
import X.C664310Pus;
import X.C664340Puv;
import X.C664350Puw;
import X.C664400Pv1;
import X.C664550PvG;
import X.C664560PvH;
import X.C664570PvI;
import X.C666030Pxe;
import X.C666040Pxf;
import X.C666050Pxg;
import X.C666830Pyw;
import X.C667060PzJ;
import X.C668970Q5s;
import X.C849740XEz;
import X.InterfaceC1702306eo;
import X.InterfaceC644870PBa;
import X.InterfaceC663720Ptv;
import X.InterfaceC664330Puu;
import X.InterfaceC664360Pux;
import X.InterfaceC666120Pxn;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.guest.MultiLinkAudioFirstUserMicSeatEnlargeStageLayer;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.guest.MultiLinkAudioFirstUserMicSeatVirtualAvatarLayer;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.seatanim.SeatAnimEngineWrapper;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.viewbinder.LiveTypeForMultiLink;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBasisData;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.util.IMultiSceneCommonStatistics;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class VoiceCommonLinkSeatWindowView extends AbstractC665900PxR implements InterfaceC664360Pux, InterfaceC664330Puu, InterfaceC663720Ptv {
    public final Lazy F;
    public final Lazy G;
    public String H;

    @Override // X.AbstractC665900PxR
    public String getNitaTag() {
        return "MultiLinkVoiceCommonWindowView";
    }

    private final FrameLayout getAnchorSurfaceViewContainer() {
        Object value = this.F.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    private final ConstraintLayout getLyricsContainer() {
        return (ConstraintLayout) this.G.getValue();
    }

    public final boolean D2() {
        if (getAnchorSurfaceViewContainer().getChildCount() > 0) {
            return true;
        }
        return false;
    }

    public final FrameLayout getInteractiveSongMvBg() {
        return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l4t);
    }

    @Override // X.AbstractC665900PxR
    public int getLayoutId() {
        if (C668970Q5s.LJJJJ().LJFF()) {
            return R.layout.__res_0x7f0d3efe;
        }
        return R.layout.__res_0x7f0d3efd;
    }

    public final void E2() {
        this.H = "";
        if (D2()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getAnchorSurfaceViewContainer());
            C0Q9K.c.getClass();
            C0C5R c0c5rLIZ = C0Q9O.LIZ();
            if (c0c5rLIZ != null) {
                c0c5rLIZ.le(null);
            }
        }
    }

    public final void z2() {
        InterfaceC644870PBa interfaceC644870PBaDl1;
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null) {
            interfaceC644870PBaDl1 = interactiveSongContextLIZIZ.dl1();
        } else {
            interfaceC644870PBaDl1 = null;
        }
        ConstraintLayout lyricsContainer = getLyricsContainer();
        if (lyricsContainer != null && interfaceC644870PBaDl1 != null) {
            interfaceC644870PBaDl1.LJFF(lyricsContainer);
        }
        ConstraintLayout lyricsContainer2 = getLyricsContainer();
        if (lyricsContainer2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(lyricsContainer2);
        }
    }

    @Override // X.AbstractC665900PxR, X.InterfaceC663720Ptv
    public final void LJJIIJZLJL(C663570Ptg itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        InterfaceC666120Pxn itemListener = getItemListener();
        if (itemListener != null) {
            itemListener.LJJIIJZLJL(itemData);
        }
    }

    @Override // X.AbstractC665900PxR, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.com29.au.VoiceCommonLinkSeatWindowView", "com_bytedance_android_live_liveinteract_plantform_commonwindow_audio_VoiceCommonLinkSeatWindowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void q2(View surfaceView) {
        C666830Pyw c666830Pyw;
        double dLIZIZ;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        if (!D2()) {
            ViewParent parent = surfaceView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, surfaceView);
            }
            if (getLayoutConfig().LJIIJ() == 5 && getLayoutConfig().LJIJJ() == 25) {
                getAnchorSurfaceViewContainer().addView(surfaceView);
                List<C666830Pyw> listLJIIIIZZ = getLayoutConfig().LJIIIIZZ();
                if (listLJIIIIZZ != null && (c666830Pyw = (C666830Pyw) CollectionsKt___CollectionsKt.first((List) listLJIIIIZZ)) != null) {
                    if (c666830Pyw.LIZIZ() != 0.0d && c666830Pyw.LIZJ() != 0.0d) {
                        dLIZIZ = c666830Pyw.LIZIZ() / c666830Pyw.LIZJ();
                    } else {
                        dLIZIZ = 1.7777777777777777d;
                    }
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (C1621630sBy.LJIILLIIL() / dLIZIZ), C1621630sBy.LJIILLIIL(), 1);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" rtc addAnchorSurfaceViewToContainer ;;  layoutParams.gravity == ");
                    sb.append(layoutParams.gravity);
                    sb.append(" ;; ");
                    sb.append(layoutParams.width);
                    sb.append(" ;; ");
                    sb.append(layoutParams.height);
                    ALogger.i("pc_audio_casting_tag", StringBuilderCache.release(sb));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(surfaceView, layoutParams);
                    C0Q9K.c.getClass();
                    C0C5R c0c5rLIZ = C0Q9O.LIZ();
                    if (c0c5rLIZ != null) {
                        c0c5rLIZ.le(this);
                    }
                }
            }
        }
    }

    public final void v2(LinkWindowLayoutConfig linkWindowLayoutConfig) {
        ConstraintLayout.LayoutParams layoutParams;
        InterfaceC644870PBa interfaceC644870PBaDl1;
        boolean z;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIl1;
        ConstraintLayout lyricsContainer;
        if (linkWindowLayoutConfig == null) {
            return;
        }
        C667060PzJ c667060PzJ = linkWindowLayoutConfig.LJIILL;
        Intrinsics.checkNotNull(c667060PzJ);
        C664340Puv c664340Puv = c667060PzJ.LIZLLL.get(0);
        if (linkWindowLayoutConfig.LJIJJ() == 30) {
            layoutParams = new ConstraintLayout.LayoutParams(C1621630sBy.LIZJ(224.0f), C1621630sBy.LIZJ(150.0f));
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = c664340Puv.LIZLLL + ((int) (c664340Puv.LJFF * 0.72d)) + C1621630sBy.LIZJ(34.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = c664340Puv.LIZJ - ((C1621630sBy.LIZJ(224.0f) - c664340Puv.LJ) / 2);
            layoutParams.topToTop = 0;
            layoutParams.leftToLeft = 0;
        } else {
            layoutParams = new ConstraintLayout.LayoutParams(C1621630sBy.LIZJ(164.0f), c664340Puv.LJFF);
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = c664340Puv.LIZJ + c664340Puv.LJ + C1621630sBy.LIZJ(15.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = c664340Puv.LIZLLL;
            layoutParams.leftToLeft = 0;
        }
        ConstraintLayout lyricsContainer2 = getLyricsContainer();
        if (lyricsContainer2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lyricsContainer2, layoutParams);
        }
        ConstraintLayout lyricsContainer3 = getLyricsContainer();
        if (lyricsContainer3 != null) {
            UtilityKotlinExtentionsKt.LJIL(lyricsContainer3);
        }
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null) {
            interfaceC644870PBaDl1 = interactiveSongContextLIZIZ.dl1();
        } else {
            interfaceC644870PBaDl1 = null;
        }
        if (getMFeedType() != 0) {
            z = true;
        } else {
            z = false;
        }
        InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ2 != null && (interfaceC1702306eoIl1 = interactiveSongContextLIZIZ2.il1()) != null && z == interfaceC1702306eoIl1.getValue().booleanValue() && (lyricsContainer = getLyricsContainer()) != null && interfaceC644870PBaDl1 != null) {
            Context context = lyricsContainer.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            interfaceC644870PBaDl1.LIZIZ(context, lyricsContainer, z);
        }
    }

    @Override // X.AbstractC665900PxR
    public final void Z1(C849740XEz adapter) {
        IRoom mRoom;
        IRoomBasisData basisRoomData;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (getLayoutConfig().LJIJJ() == 29 || ((mRoom = getMRoom()) != null && (basisRoomData = mRoom.getBasisRoomData()) != null && Intrinsics.areEqual(basisRoomData.isCustomizeAudioRoom(), Boolean.TRUE) && getLayoutConfig().LJIJJ() == 25)) {
            LiveTypeForMultiLink liveTypeForMultiLink = LiveTypeForMultiLink.Video;
            adapter.LLLLJI(C663620Ptl.class, new C663960PuJ(liveTypeForMultiLink, getLinkSeatAbilityProvider()));
            adapter.LLLLJI(C663070Pss.class, new C663880PuB(liveTypeForMultiLink, getLinkSeatAbilityProvider()));
            adapter.LLLLJI(C664550PvG.class, new C663980PuL(liveTypeForMultiLink, getLinkSeatAbilityProvider()));
            adapter.LLLLJI(C666050Pxg.class, new C664200Puh(getLinkSeatAbilityProvider()));
            if (getLayoutConfig().LJIJJ() == 29) {
                final C664350Puw linkSeatAbilityProvider = getLinkSeatAbilityProvider();
                adapter.LLLLJI(C664300Pur.class, new C0XF0<C664550PvG, C662870PsY>(linkSeatAbilityProvider) { // from class: X.0PsZ
                    public final InterfaceC664060PuT b;

                    {
                        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
                        this.b = linkSeatAbilityProvider;
                    }

                    @Override // X.C0XF0
                    public final long LIZ(C664550PvG c664550PvG) {
                        C664550PvG item = c664550PvG;
                        Intrinsics.checkNotNullParameter(item, "item");
                        return item.LIZ;
                    }

                    @Override // X.C0XF0
                    public final /* bridge */ /* synthetic */ void LIZIZ(RecyclerView.ViewHolder viewHolder, C664550PvG c664550PvG) {
                        LJII((C662870PsY) viewHolder, c664550PvG);
                    }

                    public static void LJII(C662870PsY holder, C664550PvG item) {
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Intrinsics.checkNotNullParameter(item, "item");
                        holder.getClass();
                        holder.a.LIZIZ(item.LIZ, item);
                    }

                    @Override // X.C0XF0
                    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                        Intrinsics.checkNotNullParameter(inflater, "inflater");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        MicSeatScene scene = MicSeatScene.AUDIO_LINK_HEAD_RADIO;
                        InterfaceC664060PuT linkSeatAbilityProvider2 = this.b;
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider2, "linkSeatAbilityProvider");
                        C663310PtG c663310PtG = new C663310PtG(scene, linkSeatAbilityProvider2);
                        C663830Pu6 c663830Pu6 = new C663830Pu6(parent);
                        c663830Pu6.LJ(c663310PtG);
                        Context context = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        c663830Pu6.LIZ(context);
                        return new C662870PsY(c663830Pu6);
                    }

                    @Override // X.C0XF0
                    public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
                        Bundle bundle;
                        C662870PsY holder = (C662870PsY) viewHolder;
                        C664550PvG item = (C664550PvG) obj;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        if (payloads.size() == 0) {
                            LJII(holder, item);
                            return;
                        }
                        for (Object obj2 : payloads) {
                            if ((obj2 instanceof Bundle) && (bundle = (Bundle) obj2) != null) {
                                if (bundle.size() != 0 && !bundle.containsKey("payload_key_is_not_same_class") && !bundle.containsKey("payload_key_update_for_show_from")) {
                                    holder.getClass();
                                    holder.a.LJIIIZ(item, item.LIZ, bundle);
                                } else {
                                    LJII(holder, item);
                                }
                            }
                        }
                    }
                });
                return;
            } else {
                adapter.LLLLJI(C664300Pur.class, new C664210Pui(getLinkSeatAbilityProvider()));
                return;
            }
        }
        if (getLayoutConfig().LJIJJ() == 24) {
            final LiveTypeForMultiLink liveTypeForMultiLink2 = LiveTypeForMultiLink.Audio;
            final DataCenter mDataCenter = getMDataCenter();
            final C664350Puw linkSeatAbilityProvider2 = getLinkSeatAbilityProvider();
            adapter.LLLLJI(AbstractC664820Pvh.class, new C0XF0<AbstractC664820Pvh, C663680Ptr>(liveTypeForMultiLink2, mDataCenter, linkSeatAbilityProvider2) { // from class: X.0Pts
                public final DataCenter b;
                public final InterfaceC664060PuT c;
                public boolean d;
                public boolean e;

                @Override // X.C0XF0
                public final long LIZ(AbstractC664820Pvh abstractC664820Pvh) {
                    AbstractC664820Pvh item = abstractC664820Pvh;
                    Intrinsics.checkNotNullParameter(item, "item");
                    return item.LIZ;
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    this.c.getLinkWindowLayoutConfig();
                    LinkWindowLayoutConfig linkWindowLayoutConfig = this.c.getLinkWindowLayoutConfig();
                    C666630Pyc audioFeedLayerUIConfig = this.c.getAudioFeedLayerUIConfig();
                    MicSeatScene micSeatScene = MicSeatScene.AUDIO_LINK_DYNAMIC_ISLAND;
                    C663830Pu6 guestLayer = C663990PuM.LIZJ(parent, micSeatScene, audioFeedLayerUIConfig, linkWindowLayoutConfig, this.c);
                    C663830Pu6 emptyLayer = C663990PuM.LIZIZ(parent, micSeatScene, audioFeedLayerUIConfig, linkWindowLayoutConfig, this.c);
                    MicSeatScene micSeatScene2 = MicSeatScene.AUDIO_LINK;
                    C663830Pu6 specialItemLayer = C663990PuM.LIZLLL(parent, micSeatScene2, linkWindowLayoutConfig, this.c);
                    C663830Pu6 preOnlineLayer = C663990PuM.LJ(parent, micSeatScene2, this.c);
                    DataCenter dataCenter = this.b;
                    Intrinsics.checkNotNullParameter(guestLayer, "guestLayer");
                    Intrinsics.checkNotNullParameter(emptyLayer, "emptyLayer");
                    Intrinsics.checkNotNullParameter(specialItemLayer, "specialItemLayer");
                    Intrinsics.checkNotNullParameter(preOnlineLayer, "preOnlineLayer");
                    C663660Ptp c663660Ptp = new C663660Ptp(parent, dataCenter, guestLayer, emptyLayer, specialItemLayer, preOnlineLayer);
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    c663660Ptp.LIZ(context);
                    MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
                    if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
                        multiSceneEnterRoomStatisticsUtilsLIZ.LJFF();
                    }
                    return new C663680Ptr(c663660Ptp);
                }

                @Override // X.C0XF0
                /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
                public final void LIZIZ(C663680Ptr holder, AbstractC664820Pvh item) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.getClass();
                    holder.a.LIZIZ(item.LIZ, item);
                    if (!this.d) {
                        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
                        if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
                            multiSceneEnterRoomStatisticsUtilsLIZ.LJFF();
                        }
                        if (holder.getLayoutPosition() == this.a.getItemCount() - 1) {
                            List<?> list = this.a.a;
                            Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
                            Iterator<T> it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (!(next instanceof C663070Pss)) {
                                    if (next != null) {
                                        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ2 = C307960BvT.LIZ();
                                        if (multiSceneEnterRoomStatisticsUtilsLIZ2 != null) {
                                            IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiSceneEnterRoomStatisticsUtilsLIZ2, "guest_seat_render", 0L, 2, null);
                                        }
                                        this.e = true;
                                        return;
                                    }
                                }
                            }
                            MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ3 = C307960BvT.LIZ();
                            if (multiSceneEnterRoomStatisticsUtilsLIZ3 != null) {
                                IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiSceneEnterRoomStatisticsUtilsLIZ3, "empty_seat_render", 0L, 2, null);
                            }
                            this.d = true;
                        }
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(liveTypeForMultiLink2, "liveTypeForMultiLink");
                    Intrinsics.checkNotNullParameter(linkSeatAbilityProvider2, "linkSeatAbilityProvider");
                    this.b = mDataCenter;
                    this.c = linkSeatAbilityProvider2;
                }

                @Override // X.C0XF0
                public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
                    Bundle bundle;
                    C663680Ptr holder = (C663680Ptr) viewHolder;
                    AbstractC664820Pvh item = (AbstractC664820Pvh) obj;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    Intrinsics.checkNotNullParameter(payloads, "payloads");
                    if (payloads.size() == 0) {
                        LIZIZ(holder, item);
                        return;
                    }
                    for (Object obj2 : payloads) {
                        if ((obj2 instanceof Bundle) && (bundle = (Bundle) obj2) != null) {
                            if (bundle.size() != 0 && !bundle.containsKey("payload_key_is_not_same_class") && !bundle.containsKey("payload_key_update_for_show_from")) {
                                holder.getClass();
                                holder.a.LJIIIZ(item, item.LIZ, bundle);
                            } else {
                                LIZIZ(holder, item);
                            }
                        }
                    }
                    if (this.e) {
                        return;
                    }
                    MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
                    if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
                        multiSceneEnterRoomStatisticsUtilsLIZ.LJFF();
                    }
                    if (holder.getLayoutPosition() != this.a.getItemCount() - 1) {
                        return;
                    }
                    List<?> list = this.a.a;
                    Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
                    for (Object obj3 : list) {
                        if (!(obj3 instanceof C663070Pss)) {
                            if (obj3 == null) {
                                return;
                            }
                            MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ2 = C307960BvT.LIZ();
                            if (multiSceneEnterRoomStatisticsUtilsLIZ2 != null) {
                                IMultiSceneCommonStatistics.DefaultImpls.recordSubElementShow$default(multiSceneEnterRoomStatisticsUtilsLIZ2, "guest_seat_render", 0L, 2, null);
                            }
                            this.e = true;
                            return;
                        }
                    }
                }
            });
            return;
        }
        final C664350Puw linkSeatAbilityProvider3 = getLinkSeatAbilityProvider();
        adapter.LLLLJI(C664570PvI.class, new C0XF0<C664570PvI, C664080PuV>(linkSeatAbilityProvider3) { // from class: X.0PuU
            public final InterfaceC664060PuT b;

            {
                Intrinsics.checkNotNullParameter(linkSeatAbilityProvider3, "linkSeatAbilityProvider");
                this.b = linkSeatAbilityProvider3;
            }

            @Override // X.C0XF0
            public final void LJFF(RecyclerView.ViewHolder viewHolder) {
                C664080PuV holder = (C664080PuV) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                holder.a.onDetach();
            }

            @Override // X.C0XF0
            public final /* bridge */ /* synthetic */ void LIZIZ(RecyclerView.ViewHolder viewHolder, C664570PvI c664570PvI) {
                LJII((C664080PuV) viewHolder, c664570PvI);
            }

            public static void LJII(C664080PuV holder, C664570PvI itemData) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(itemData, "itemData");
                holder.getClass();
                holder.a.LIZIZ(itemData.LIZ, itemData);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                LinkWindowLayoutConfig layoutConfig = this.b.getLinkWindowLayoutConfig();
                C666630Pyc audioFeedLayerUIConfig = this.b.getAudioFeedLayerUIConfig();
                MicSeatScene scene = MicSeatScene.AUDIO_LINK_C_POSITION;
                InterfaceC664060PuT linkSeatAbilityProvider4 = this.b;
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
                Intrinsics.checkNotNullParameter(linkSeatAbilityProvider4, "linkSeatAbilityProvider");
                MultiLinkAudioFirstUserMicSeatVirtualAvatarLayer multiLinkAudioFirstUserMicSeatVirtualAvatarLayer = new MultiLinkAudioFirstUserMicSeatVirtualAvatarLayer(scene, layoutConfig, linkSeatAbilityProvider4);
                multiLinkAudioFirstUserMicSeatVirtualAvatarLayer.LJIL(audioFeedLayerUIConfig);
                C663830Pu6 c663830Pu6 = new C663830Pu6(parent);
                c663830Pu6.LJ(multiLinkAudioFirstUserMicSeatVirtualAvatarLayer);
                c663830Pu6.LJ(new C664500PvB(scene, null, multiLinkAudioFirstUserMicSeatVirtualAvatarLayer, linkSeatAbilityProvider4));
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c663830Pu6.LIZ(context);
                return new C664080PuV(c663830Pu6);
            }

            @Override // X.C0XF0
            public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
                Bundle bundle;
                C664080PuV holder = (C664080PuV) viewHolder;
                C664570PvI item = (C664570PvI) obj;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(payloads, "payloads");
                if (payloads.size() == 0) {
                    LJII(holder, item);
                    return;
                }
                for (Object obj2 : payloads) {
                    if ((obj2 instanceof Bundle) && (bundle = (Bundle) obj2) != null) {
                        if (bundle.size() != 0 && !bundle.containsKey("payload_key_is_not_same_class") && !bundle.containsKey("payload_key_update_for_show_from")) {
                            holder.getClass();
                            holder.a.LJIIIZ(item, item.LIZ, bundle);
                        } else {
                            LJII(holder, item);
                        }
                    }
                }
            }
        });
        final C664350Puw linkSeatAbilityProvider4 = getLinkSeatAbilityProvider();
        adapter.LLLLJI(C664560PvH.class, new C0XF0<C664560PvH, C664150Puc>(linkSeatAbilityProvider4) { // from class: X.0Pua
            public final InterfaceC664060PuT b;

            {
                Intrinsics.checkNotNullParameter(linkSeatAbilityProvider4, "linkSeatAbilityProvider");
                this.b = linkSeatAbilityProvider4;
            }

            @Override // X.C0XF0
            public final /* bridge */ /* synthetic */ void LIZIZ(RecyclerView.ViewHolder viewHolder, C664560PvH c664560PvH) {
                LJII((C664150Puc) viewHolder, c664560PvH);
            }

            public static void LJII(C664150Puc holder, C664560PvH itemData) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(itemData, "itemData");
                holder.getClass();
                holder.a.LIZIZ(itemData.LIZ, itemData);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                C663830Pu6 c663830Pu6;
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                final LinkWindowLayoutConfig linkWindowLayoutConfig = this.b.getLinkWindowLayoutConfig();
                C666630Pyc audioFeedLayerUIConfig = this.b.getAudioFeedLayerUIConfig();
                if (linkWindowLayoutConfig.LJIJJ() != 27 && linkWindowLayoutConfig.LJIJJ() != 26) {
                    if (linkWindowLayoutConfig.LJIJJ() == 28) {
                        final MicSeatScene scene = MicSeatScene.AUDIO_LINK_C_POSITION_V2;
                        final InterfaceC664060PuT linkSeatAbilityProvider5 = this.b;
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider5, "linkSeatAbilityProvider");
                        C664720PvX c664720PvX = new C664720PvX(scene, linkWindowLayoutConfig, linkSeatAbilityProvider5);
                        c664720PvX.LJIL(audioFeedLayerUIConfig);
                        C664690PvU c664690PvU = new C664690PvU(scene, linkWindowLayoutConfig, linkSeatAbilityProvider5) { // from class: X.0Pub
                            public View y;
                            public TextView z;

                            @Override // X.C664690PvU, X.AbstractC663290PtE
                            public final int LJIILIIL() {
                                return R.layout.__res_0x7f0d37e4;
                            }

                            @Override // X.C664690PvU, X.C664680PvT, X.AbstractC663290PtE, X.InterfaceC663840Pu7
                            public final void LIZ(Context context) {
                                Intrinsics.checkNotNullParameter(context, "context");
                                super.LIZ(context);
                                this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.omt);
                                this.z = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.omz);
                            }

                            @Override // X.C664690PvU
                            public final void LJJJJIZL(int i) {
                                String idString;
                                IBaseUser user;
                                View view = this.y;
                                if (view != null) {
                                    view.setVisibility(i);
                                }
                                ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJJJ = LJJJ();
                                String ownerUserIdString = null;
                                if (iLinkPlayerInfoBridgeLJJJ != null && (user = iLinkPlayerInfoBridgeLJJJ.getUser()) != null) {
                                    idString = user.getIdString();
                                } else {
                                    idString = null;
                                }
                                IRoom iRoomLIZLLL = C309430Bxq.LIZLLL();
                                if (iRoomLIZLLL != null) {
                                    ownerUserIdString = iRoomLIZLLL.getOwnerUserIdString();
                                }
                                if (Intrinsics.areEqual(idString, ownerUserIdString)) {
                                    TextView textView = this.z;
                                    if (textView != null) {
                                        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a1ba));
                                        return;
                                    }
                                    return;
                                }
                                TextView textView2 = this.z;
                                if (textView2 == null) {
                                    return;
                                }
                                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a1f8));
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(scene, linkWindowLayoutConfig, linkSeatAbilityProvider5);
                                Intrinsics.checkNotNullParameter(scene, "scene");
                                Intrinsics.checkNotNullParameter(linkWindowLayoutConfig, "layoutConfig");
                                Intrinsics.checkNotNullParameter(linkSeatAbilityProvider5, "linkSeatAbilityProvider");
                            }
                        };
                        c664690PvU.LJIL(audioFeedLayerUIConfig);
                        c663830Pu6 = new C663830Pu6(parent);
                        c663830Pu6.LJ(c664690PvU);
                        c663830Pu6.LJ(c664720PvX);
                        Context context = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        c663830Pu6.LIZ(context);
                    } else if (linkWindowLayoutConfig.LJIJJ() == 30) {
                        MicSeatScene scene2 = MicSeatScene.AUDIO_LINK_STAGE_ENLARGE_MAIN;
                        InterfaceC664060PuT linkSeatAbilityProvider6 = this.b;
                        Intrinsics.checkNotNullParameter(scene2, "scene");
                        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider6, "linkSeatAbilityProvider");
                        MultiLinkAudioFirstUserMicSeatEnlargeStageLayer multiLinkAudioFirstUserMicSeatEnlargeStageLayer = new MultiLinkAudioFirstUserMicSeatEnlargeStageLayer(scene2, linkWindowLayoutConfig, linkSeatAbilityProvider6);
                        multiLinkAudioFirstUserMicSeatEnlargeStageLayer.LJIL(audioFeedLayerUIConfig);
                        c663830Pu6 = new C663830Pu6(parent);
                        c663830Pu6.LJ(multiLinkAudioFirstUserMicSeatEnlargeStageLayer);
                        c663830Pu6.LJ(new C664650PvQ(scene2, multiLinkAudioFirstUserMicSeatEnlargeStageLayer, linkSeatAbilityProvider6));
                        Context context2 = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        c663830Pu6.LIZ(context2);
                    } else {
                        C666540PyT.LIZ("audio_layer_update", "MultiLinkAudioFirstUserViewBinder#onCreateViewHolder", false);
                        MicSeatScene scene3 = MicSeatScene.AUDIO_LINK_C_POSITION;
                        InterfaceC664060PuT linkSeatAbilityProvider7 = this.b;
                        Intrinsics.checkNotNullParameter(scene3, "scene");
                        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider7, "linkSeatAbilityProvider");
                        C664740PvZ c664740PvZ = new C664740PvZ(scene3, linkWindowLayoutConfig, linkSeatAbilityProvider7);
                        c664740PvZ.LJIL(audioFeedLayerUIConfig);
                        C664540PvF c664540PvF = new C664540PvF(scene3, linkWindowLayoutConfig, linkSeatAbilityProvider7);
                        c663830Pu6 = new C663830Pu6(parent);
                        c663830Pu6.LJ(c664740PvZ);
                        c663830Pu6.LJ(new C664090PuW(c664740PvZ, scene3, linkSeatAbilityProvider7));
                        c663830Pu6.LJ(c664540PvF);
                        c663830Pu6.LJ(new C664500PvB(scene3, c664540PvF, c664740PvZ, linkSeatAbilityProvider7));
                        Context context3 = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        c663830Pu6.LIZ(context3);
                    }
                } else {
                    MicSeatScene scene4 = MicSeatScene.AUDIO_LINK_C_POSITION_V2;
                    InterfaceC664060PuT linkSeatAbilityProvider8 = this.b;
                    Intrinsics.checkNotNullParameter(scene4, "scene");
                    Intrinsics.checkNotNullParameter(linkSeatAbilityProvider8, "linkSeatAbilityProvider");
                    C664260Pun c664260Pun = new C664260Pun(scene4, linkWindowLayoutConfig, linkSeatAbilityProvider8);
                    c664260Pun.LJIL(audioFeedLayerUIConfig);
                    C664540PvF c664540PvF2 = new C664540PvF(scene4, linkWindowLayoutConfig, linkSeatAbilityProvider8);
                    c663830Pu6 = new C663830Pu6(parent);
                    c663830Pu6.LJ(c664260Pun);
                    c663830Pu6.LJ(new C664090PuW(c664260Pun, scene4, linkSeatAbilityProvider8));
                    c663830Pu6.LJ(c664540PvF2);
                    c663830Pu6.LJ(new C664500PvB(scene4, c664540PvF2, c664260Pun, linkSeatAbilityProvider8));
                    Context context4 = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    c663830Pu6.LIZ(context4);
                }
                return new C664150Puc(c663830Pu6);
            }

            @Override // X.C0XF0
            public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
                Bundle bundle;
                C664150Puc holder = (C664150Puc) viewHolder;
                C664560PvH item = (C664560PvH) obj;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(payloads, "payloads");
                if (payloads.size() == 0) {
                    LJII(holder, item);
                    return;
                }
                for (Object obj2 : payloads) {
                    if ((obj2 instanceof Bundle) && (bundle = (Bundle) obj2) != null) {
                        if (bundle.size() != 0 && !bundle.containsKey("payload_key_is_not_same_class") && !bundle.containsKey("payload_key_update_for_show_from")) {
                            holder.getClass();
                            holder.a.LJIIIZ(item, item.LIZ, bundle);
                        } else {
                            LJII(holder, item);
                        }
                    }
                }
            }
        });
        final LiveTypeForMultiLink liveTypeForMultiLink3 = LiveTypeForMultiLink.Audio;
        adapter.LLLLJI(C664550PvG.class, new C663980PuL(liveTypeForMultiLink3, getLinkSeatAbilityProvider()));
        final C664350Puw linkSeatAbilityProvider5 = getLinkSeatAbilityProvider();
        adapter.LLLLJI(C663570Ptg.class, new C0XF0<C663570Ptg, C663610Ptk>(linkSeatAbilityProvider5) { // from class: X.0Ptt
            public final InterfaceC664060PuT b;

            {
                Intrinsics.checkNotNullParameter(linkSeatAbilityProvider5, "linkSeatAbilityProvider");
                this.b = linkSeatAbilityProvider5;
            }

            @Override // X.C0XF0
            public final /* bridge */ /* synthetic */ void LIZIZ(RecyclerView.ViewHolder viewHolder, C663570Ptg c663570Ptg) {
                LJII((C663610Ptk) viewHolder, c663570Ptg);
            }

            public static void LJII(C663610Ptk holder, C663570Ptg item) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                holder.a.LIZIZ(item.LIZ, item);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                C663830Pu6 c663830Pu6LJ;
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                LinkWindowLayoutConfig linkWindowLayoutConfig = this.b.getLinkWindowLayoutConfig();
                if (linkWindowLayoutConfig.LJIJJ() == 21) {
                    c663830Pu6LJ = C663990PuM.LJ(parent, MicSeatScene.AUDIO_LINK, this.b);
                } else if (linkWindowLayoutConfig.LJIJJ() == 22) {
                    c663830Pu6LJ = C663990PuM.LJ(parent, MicSeatScene.AUDIO_LINK_LARGE, this.b);
                } else if (linkWindowLayoutConfig.LJIJJ() == 30) {
                    c663830Pu6LJ = C663990PuM.LJ(parent, MicSeatScene.AUDIO_LINK_STAGE_ENLARGE, this.b);
                } else {
                    c663830Pu6LJ = C663990PuM.LJ(parent, MicSeatScene.AUDIO_LINK, this.b);
                }
                return new C663610Ptk(c663830Pu6LJ);
            }

            @Override // X.C0XF0
            public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
                Bundle bundle;
                C663610Ptk holder = (C663610Ptk) viewHolder;
                C663570Ptg item = (C663570Ptg) obj;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(payloads, "payloads");
                if (payloads.size() == 0) {
                    LJII(holder, item);
                    return;
                }
                for (Object obj2 : payloads) {
                    if ((obj2 instanceof Bundle) && (bundle = (Bundle) obj2) != null) {
                        if (bundle.size() != 0 && !bundle.containsKey("payload_key_is_not_same_class")) {
                            holder.getClass();
                            holder.a.LJIIIZ(item, item.LIZ, bundle);
                        } else {
                            LJII(holder, item);
                        }
                    }
                }
            }
        });
        adapter.LLLLJI(C663070Pss.class, new C663880PuB(liveTypeForMultiLink3, getLinkSeatAbilityProvider()));
        final C664350Puw linkSeatAbilityProvider6 = getLinkSeatAbilityProvider();
        adapter.LLLLJI(C666030Pxe.class, new C663880PuB(liveTypeForMultiLink3, linkSeatAbilityProvider6) { // from class: X.0PuC
            public final InterfaceC664060PuT e;

            @Override // X.C663880PuB, X.C0XF0
            public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder LIZLLL(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                return LIZLLL(layoutInflater, viewGroup);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(liveTypeForMultiLink3, linkSeatAbilityProvider6);
                Intrinsics.checkNotNullParameter(liveTypeForMultiLink3, "liveTypeForMultiLink");
                Intrinsics.checkNotNullParameter(linkSeatAbilityProvider6, "linkSeatAbilityProvider");
                this.e = linkSeatAbilityProvider6;
            }

            @Override // X.C663880PuB
            /* renamed from: LJIIIIZZ */
            public final C663100Psv LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                LinkWindowLayoutConfig linkWindowLayoutConfig = this.e.getLinkWindowLayoutConfig();
                return new C663100Psv(C663990PuM.LIZIZ(parent, MicSeatScene.AUDIO_LINK_C_POSITION, this.e.getAudioFeedLayerUIConfig(), linkWindowLayoutConfig, this.e));
            }
        });
        final C664350Puw linkSeatAbilityProvider7 = getLinkSeatAbilityProvider();
        adapter.LLLLJI(C666040Pxf.class, new C663880PuB(liveTypeForMultiLink3, linkSeatAbilityProvider7) { // from class: X.0PuD
            public final InterfaceC664060PuT e;

            @Override // X.C663880PuB, X.C0XF0
            public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder LIZLLL(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                return LIZLLL(layoutInflater, viewGroup);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(liveTypeForMultiLink3, linkSeatAbilityProvider7);
                Intrinsics.checkNotNullParameter(liveTypeForMultiLink3, "liveTypeForMultiLink");
                Intrinsics.checkNotNullParameter(linkSeatAbilityProvider7, "linkSeatAbilityProvider");
                this.e = linkSeatAbilityProvider7;
            }

            @Override // X.C663880PuB
            /* renamed from: LJIIIIZZ */
            public final C663100Psv LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                this.e.getLinkWindowLayoutConfig();
                C666630Pyc audioFeedLayerUIConfig = this.e.getAudioFeedLayerUIConfig();
                final MicSeatScene scene = MicSeatScene.AUDIO_LINK_HAMLET_AVATAR_C_POSITION;
                final InterfaceC664060PuT linkSeatAbilityProvider8 = this.e;
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(linkSeatAbilityProvider8, "linkSeatAbilityProvider");
                AbstractC663910PuE<C663070Pss> abstractC663910PuE = new AbstractC663910PuE<C663070Pss>(scene, linkSeatAbilityProvider8) { // from class: X.0PuF
                    @Override // X.AbstractC663290PtE
                    public final int LJIILIIL() {
                        return R.layout.__res_0x7f0d3dee;
                    }

                    @Override // X.AbstractC663290PtE
                    public final String LJIILL() {
                        return "MultiLinkAudioHamletEmptyLargeLayer";
                    }

                    @Override // X.AbstractC663910PuE
                    public final IVoiceLiveTheme LJIJI() {
                        return null;
                    }

                    @Override // X.InterfaceC663840Pu7
                    public final void LIZIZ(Object itemData, int i) {
                        Intrinsics.checkNotNullParameter(itemData, "itemData");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(scene, linkSeatAbilityProvider8);
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider8, "linkSeatAbilityProvider");
                    }

                    @Override // X.InterfaceC663840Pu7
                    public final void LJIIIZ(Object itemData, int i, Bundle payload) {
                        Intrinsics.checkNotNullParameter(itemData, "itemData");
                        Intrinsics.checkNotNullParameter(payload, "payload");
                    }
                };
                abstractC663910PuE.LJIL(audioFeedLayerUIConfig);
                C663830Pu6 c663830Pu6 = new C663830Pu6(parent);
                c663830Pu6.LJ(abstractC663910PuE);
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c663830Pu6.LIZ(context);
                return new C663100Psv(c663830Pu6);
            }
        });
        adapter.LLLLJI(C663620Ptl.class, new C663960PuJ(liveTypeForMultiLink3, getLinkSeatAbilityProvider()));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VoiceCommonLinkSeatWindowView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC665900PxR
    public final void X1(C849740XEz animAdapter, final SeatAnimEngineWrapper seatAnimEngineWrapper) {
        Intrinsics.checkNotNullParameter(animAdapter, "animAdapter");
        final C664350Puw linkSeatAbilityProvider = getLinkSeatAbilityProvider();
        animAdapter.LLLLJI(C664570PvI.class, new C664000PuN(this, this, seatAnimEngineWrapper, linkSeatAbilityProvider) { // from class: X.0PuP
            public final InterfaceC664370Puy f;
            public final SeatAnimEngineWrapper g;

            @Override // X.C664000PuN, X.C0XF0
            public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder LIZLLL(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                return LIZLLL(layoutInflater, viewGroup);
            }

            @Override // X.C664000PuN
            /* renamed from: LJIIIIZZ */
            public final C664040PuR LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                MicSeatScene scene = MicSeatScene.AUDIO_LINK_C_POSITION;
                InterfaceC664370Puy layerGetter = this.f;
                SeatAnimEngineWrapper seatAnimEngineWrapper2 = this.g;
                InterfaceC664060PuT linkSeatAbilityProvider2 = this.e;
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(layerGetter, "layerGetter");
                Intrinsics.checkNotNullParameter(linkSeatAbilityProvider2, "linkSeatAbilityProvider");
                C663160Pt1 c663160Pt1 = new C663160Pt1(layerGetter, seatAnimEngineWrapper2, scene, linkSeatAbilityProvider2) { // from class: X.0Psz
                    @Override // X.C663160Pt1, X.AbstractC663290PtE
                    public final int LJIILIIL() {
                        return R.layout.__res_0x7f0d3de6;
                    }

                    @Override // X.C663160Pt1, X.AbstractC663290PtE
                    public final String LJIILL() {
                        return "MultiLinkAudioCommonVirtualAvatarAnimLayer";
                    }

                    {
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider2, "linkSeatAbilityProvider");
                    }
                };
                C663830Pu6 c663830Pu6 = new C663830Pu6(parent);
                c663830Pu6.LJ(c663160Pt1);
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c663830Pu6.LIZ(context);
                return new C664040PuR(c663830Pu6);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, this, seatAnimEngineWrapper, linkSeatAbilityProvider);
                Intrinsics.checkNotNullParameter(this, "layoutConfigCallback");
                Intrinsics.checkNotNullParameter(this, "layerGetter");
                Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
                this.f = this;
                this.g = seatAnimEngineWrapper;
            }
        });
        animAdapter.LLLLJI(C664560PvH.class, new C664010PuO(this, this, seatAnimEngineWrapper, getLinkSeatAbilityProvider()));
        animAdapter.LLLLJI(C664550PvG.class, new C664000PuN(this, this, seatAnimEngineWrapper, getLinkSeatAbilityProvider()));
        animAdapter.LLLLJI(AbstractC664820Pvh.class, new C664220Puj());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceCommonLinkSeatWindowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 175));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 176));
        this.H = "";
    }

    @Override // X.AbstractC665900PxR
    public final void d2(LinkWindowLayoutConfig layoutConfig, int i, int i2) {
        C667060PzJ c667060PzJ;
        int iP1;
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        super.d2(layoutConfig, i, i2);
        if (!new SSettingKey<Boolean>() { // from class: X.0Okz
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() || !IsNotNullOrEmptyKt.isNotNullOrEmpty(this.H) || !D2() || (c667060PzJ = layoutConfig.LJIILL) == null) {
            return;
        }
        int size = c667060PzJ.LIZLLL.size();
        C664400Pv1 multiAdapterWrapper = getMultiAdapterWrapper();
        if (multiAdapterWrapper != null) {
            iP1 = multiAdapterWrapper.LIZ("", this.H);
        } else {
            iP1 = P1(this.H);
        }
        if (iP1 >= 0 && iP1 < size) {
            C664340Puv c664340Puv = c667060PzJ.LIZLLL.get(iP1);
            View childAt = getAnchorSurfaceViewContainer().getChildAt(0);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(c664340Puv.LJ, c664340Puv.LJFF, 51);
            layoutParams.leftMargin = c664340Puv.LIZJ;
            layoutParams.topMargin = c664340Puv.LIZLLL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams);
        }
    }

    public static void F2(VoiceCommonLinkSeatWindowView voiceCommonLinkSeatWindowView, String interactId, View surfaceView) {
        int iP1;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        String tag = voiceCommonLinkSeatWindowView.getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[3d-avatar] updateNonSingleViewSurfaceView interactId=");
        sb.append(interactId);
        sb.append(", surfaceView=");
        sb.append(surfaceView);
        sb.append(", isCameraOn=");
        sb.append(true);
        sb.append(", isMicSeatVisible=");
        sb.append(true);
        ALogger.i(tag, StringBuilderCache.release(sb));
        voiceCommonLinkSeatWindowView.H = interactId;
        C667060PzJ c667060PzJ = voiceCommonLinkSeatWindowView.getLayoutConfig().LJIILL;
        if (c667060PzJ != null) {
            int size = c667060PzJ.LIZLLL.size();
            C664400Pv1 multiAdapterWrapper = voiceCommonLinkSeatWindowView.getMultiAdapterWrapper();
            if (multiAdapterWrapper != null) {
                iP1 = multiAdapterWrapper.LIZ("", interactId);
            } else {
                iP1 = voiceCommonLinkSeatWindowView.P1(interactId);
            }
            if (iP1 >= 0 && iP1 < size) {
                final C664340Puv c664340Puv = c667060PzJ.LIZLLL.get(iP1);
                ViewGroup viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(surfaceView);
                if (viewGroupLJIILLIIL != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, surfaceView);
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(c664340Puv.LJ, c664340Puv.LJFF, 51);
                layoutParams.leftMargin = c664340Puv.LIZJ;
                layoutParams.topMargin = c664340Puv.LIZLLL;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(surfaceView, layoutParams);
                if (C664310Pus.LIZ.getValue().booleanValue() && (voiceCommonLinkSeatWindowView.getLayoutConfig().LJIJJ() == 27 || voiceCommonLinkSeatWindowView.getLayoutConfig().LJIJJ() == 30)) {
                    surfaceView.getClipToOutline();
                    voiceCommonLinkSeatWindowView.getClass();
                    surfaceView.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0Pyx
                        @Override // android.view.ViewOutlineProvider
                        public final void getOutline(View view, Outline outline) {
                            C664340Puv c664340Puv2 = c664340Puv;
                            Rect rect = new Rect(0, 0, c664340Puv2.LJ, c664340Puv2.LJFF);
                            if (outline != null) {
                                outline.setRoundRect(rect, C1621630sBy.LIZJ(8.0f));
                            }
                        }
                    });
                    surfaceView.setClipToOutline(true);
                }
                voiceCommonLinkSeatWindowView.getAnchorSurfaceViewContainer().addView(surfaceView);
            }
        }
    }
}
