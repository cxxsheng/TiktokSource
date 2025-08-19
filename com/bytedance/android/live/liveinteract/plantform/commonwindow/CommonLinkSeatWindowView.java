package com.bytedance.android.live.liveinteract.plantform.commonwindow;

import X.AbstractC664820Pvh;
import X.AbstractC665900PxR;
import X.C0C3A;
import X.C0CFF;
import X.C0CFH;
import X.C0CFM;
import X.C0CHZ;
import X.C0CI6;
import X.C0Q6W;
import X.C0Q6X;
import X.C0XF0;
import X.C0XNL;
import X.C266130AOi;
import X.C300080Bil;
import X.C307320BuR;
import X.C308750Bwk;
import X.C308760Bwl;
import X.C309360Bxj;
import X.C314530CEm;
import X.C662940Psf;
import X.C662990Psk;
import X.C663070Pss;
import X.C663470PtW;
import X.C663600Ptj;
import X.C663620Ptl;
import X.C663640Ptn;
import X.C663650Pto;
import X.C663880PuB;
import X.C663960PuJ;
import X.C663980PuL;
import X.C664000PuN;
import X.C664010PuO;
import X.C664200Puh;
import X.C664210Pui;
import X.C664220Puj;
import X.C664300Pur;
import X.C664350Puw;
import X.C664550PvG;
import X.C665940PxV;
import X.C666050Pxg;
import X.C666540PyT;
import X.C668970Q5s;
import X.C849740XEz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.seatanim.SeatAnimEngineWrapper;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.viewbinder.LiveTypeForMultiLink;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.ui.SelfDisciplineEndView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.ILayerControlExt;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.utils.TEBundle;
import defpackage.v2;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class CommonLinkSeatWindowView extends AbstractC665900PxR {
    public static final /* synthetic */ int G = 0;
    public ConstraintLayout F;

    @Override // X.AbstractC665900PxR
    public String getNitaTag() {
        return "MultiLinkVideoCommonWindowView";
    }

    public final ConstraintLayout getSingleSurfaceViewContainer() {
        return this.F;
    }

    @Override // X.AbstractC665900PxR
    public int getLayoutId() {
        if (C668970Q5s.LJJJJ().LJFF()) {
            return R.layout.__res_0x7f0d3efc;
        }
        return R.layout.__res_0x7f0d3efb;
    }

    public final void setSingleSurfaceViewContainer(ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.F = constraintLayout;
    }

    @Override // X.AbstractC665900PxR, X.InterfaceC663480PtX
    public final void s(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        D2(interactId, true, true, true);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.com29.CommonLinkSeatWindowView", "com_bytedance_android_live_liveinteract_plantform_commonwindow_CommonLinkSeatWindowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAnchorLayerToOriginLayer(ILayerControl.ILayer iLayer) {
        C0CFM callBack;
        LiveCore liveCore;
        ILayerControl layerControl;
        TransmitHandler transmitHandler = C0CFH.LIZ;
        if (!C0CFF.LIZ() && (callBack = getCallBack()) != null && (liveCore = callBack.getLiveCore()) != null && (layerControl = liveCore.getLayerControl()) != null) {
            layerControl.setOriginTriggering(iLayer.name());
        }
    }

    @Override // X.AbstractC665900PxR
    public final void Z1(C849740XEz adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        LiveTypeForMultiLink liveTypeForMultiLink = LiveTypeForMultiLink.Video;
        adapter.LLLLJI(C663620Ptl.class, new C663960PuJ(liveTypeForMultiLink, getLinkSeatAbilityProvider()));
        adapter.LLLLJI(C663070Pss.class, new C663880PuB(liveTypeForMultiLink, getLinkSeatAbilityProvider()));
        adapter.LLLLJI(C664550PvG.class, new C663980PuL(liveTypeForMultiLink, getLinkSeatAbilityProvider()));
        adapter.LLLLJI(C308760Bwl.class, new C0XF0<C308760Bwl, C307320BuR>() { // from class: X.0BuS
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3cea, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hp__res_0x7f0a35cf);
                if (textView != null) {
                    textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119d54, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc()));
                }
                return new C307320BuR(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, parent);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C308760Bwl c308760Bwl) {
                HSImageView hSImageView;
                IImageModel avatarThumb;
                final C307320BuR holder = (C307320BuR) viewHolder;
                C308760Bwl item = c308760Bwl;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                final ILinkPlayerInfoBridge linkPlayInfo = item.LJIIJ;
                holder.getClass();
                Intrinsics.checkNotNullParameter(linkPlayInfo, "linkPlayInfo");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bind viewHolder: ");
                sb.append(holder.hashCode());
                ALogger.d("MultiLinkPaidViewBinder", StringBuilderCache.release(sb));
                if (holder.g || ((hSImageView = holder.d) != null && hSImageView.LJI())) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("bind viewHolder: ");
                    sb2.append(holder.hashCode());
                    sb2.append(", return");
                    ALogger.d("MultiLinkPaidViewBinder", StringBuilderCache.release(sb2));
                    return;
                }
                if (!linkPlayInfo.isPaidUserLeave() || linkPlayInfo.getPaidCount() <= 0) {
                    return;
                }
                IBaseUser user = linkPlayInfo.getUser();
                if (user != null && (avatarThumb = user.getAvatarThumb()) != null) {
                    ImageLoader.LJIIIZ(holder.c, avatarThumb, new LiveBlurProcessor(5, holder.b.getWidth() / holder.b.getHeight(), null));
                }
                HSImageView hSImageView2 = holder.d;
                if (hSImageView2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(hSImageView2);
                }
                HSImageView hSImageView3 = holder.d;
                if (hSImageView3 == null) {
                    return;
                }
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(holder.a);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0BuT
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                        C307320BuR c307320BuR = holder;
                        if (!c307320BuR.g) {
                            HSImageView hSImageView4 = c307320BuR.d;
                            if ((hSImageView4 != null && hSImageView4.LJI()) || !(animatable instanceof AnimatedDrawable2)) {
                                return;
                            }
                            C668790Q5a.LIZ((AnimatedDrawable2) animatable, new ALambdaS531S0200000_6(holder, linkPlayInfo, 9));
                        }
                    }
                });
                hSImageView3.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            }

            @Override // X.C0XF0
            public final void LIZJ(Object item, RecyclerView.ViewHolder holder, List payloads) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(payloads, "payloads");
                LIZIZ(holder, item);
            }
        });
        adapter.LLLLJI(C308750Bwk.class, new C0XF0<C308750Bwk, C300080Bil>() { // from class: X.0Bik
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3cec, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C300080Bil(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, parent);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C308750Bwk c308750Bwk) {
                long jLongValue;
                SelfDisciplineContext selfDisciplineContextLIZLLL;
                InterfaceC1162304Zu interfaceC1162304Zu;
                IImageModel avatarMedium;
                ConcurrentHashMap concurrentHashMap;
                Long l;
                C300080Bil holder = (C300080Bil) viewHolder;
                C308750Bwk item = c308750Bwk;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                ILinkPlayerInfoBridge linkPlayInfo = item.LJIIJ;
                holder.getClass();
                Intrinsics.checkNotNullParameter(linkPlayInfo, "linkPlayInfo");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bind viewHolder: ");
                sb.append(holder.hashCode());
                ALogger.d("MultiLinkSelfDisciplineEndViewBinder", StringBuilderCache.release(sb));
                SelfDisciplineEndView selfDisciplineEndView = holder.b;
                if (selfDisciplineEndView != null) {
                    SelfDisciplineContext.i.getClass();
                    SelfDisciplineContext selfDisciplineContextLIZLLL2 = C311330C2e.LIZLLL();
                    if (selfDisciplineContextLIZLLL2 != null && (concurrentHashMap = (ConcurrentHashMap) selfDisciplineContextLIZLLL2.f.getValue()) != null && (l = (Long) concurrentHashMap.get(C309430Bxq.LJJJJZI())) != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    View viewLIZ = selfDisciplineEndView.LIZ(R.id.container);
                    if (viewLIZ != null) {
                        viewLIZ.setVisibility(0);
                    }
                    TextView textView = (TextView) selfDisciplineEndView.LIZ(R.id._24h_res_0x7f0abcd9);
                    long j = 60;
                    long j2 = jLongValue % j;
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    long minutes = timeUnit.toMinutes(jLongValue) % j;
                    long hours = timeUnit.toHours(jLongValue);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(SelfDisciplineEndView.LIZIZ(hours));
                    sb2.append(':');
                    sb2.append(SelfDisciplineEndView.LIZIZ(minutes));
                    sb2.append(':');
                    sb2.append(SelfDisciplineEndView.LIZIZ(j2));
                    textView.setText(StringBuilderCache.release(sb2));
                    int iLIZIZ = C311330C2e.LIZIZ();
                    if (iLIZIZ != 1) {
                        if (iLIZIZ == 2) {
                            ((ImageView) selfDisciplineEndView.LIZ(R.id.hqm)).setVisibility(8);
                        }
                    } else {
                        ((ImageView) selfDisciplineEndView.LIZ(R.id.hqm)).setVisibility(0);
                        if (jLongValue >= linkPlayInfo.getSelfDisciplineTargetDuration() || ((selfDisciplineContextLIZLLL = C311330C2e.LIZLLL()) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) selfDisciplineContextLIZLLL.h.LIZ(selfDisciplineContextLIZLLL, SelfDisciplineContext.j[5])) != null && ((Number) interfaceC1162304Zu.getValue()).intValue() == 2)) {
                            ((SimpleDraweeView) selfDisciplineEndView.LIZ(R.id.hqm)).setImageResource(R.drawable.__res_0x7f086517);
                            ((TextView) selfDisciplineEndView.LIZ(R.id.tv_hint)).setText(selfDisciplineEndView.getContext().getResources().getString(R.string.__res_0x7f11aefa));
                        } else {
                            ((SimpleDraweeView) selfDisciplineEndView.LIZ(R.id.hqm)).setImageResource(R.drawable.__res_0x7f086516);
                            ((TextView) selfDisciplineEndView.LIZ(R.id.tv_hint)).setText(selfDisciplineEndView.getContext().getResources().getString(R.string.__res_0x7f11aefb));
                        }
                    }
                    HSImageView hSImageView = (HSImageView) selfDisciplineEndView.LIZ(R.id.b1);
                    IBaseUser user = linkPlayInfo.getUser();
                    if (user != null) {
                        avatarMedium = user.getAvatarMedium();
                    } else {
                        avatarMedium = null;
                    }
                    ImageLoader.LJIIIZ(hSImageView, avatarMedium, new LiveBlurProcessor(5));
                }
            }
        });
        final C664350Puw linkSeatAbilityProvider = getLinkSeatAbilityProvider();
        adapter.LLLLJI(C663600Ptj.class, new C0XF0<C663600Ptj, C663470PtW>(linkSeatAbilityProvider) { // from class: X.0PtV
            public final InterfaceC664060PuT b;

            {
                Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
                this.b = linkSeatAbilityProvider;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                MicSeatScene scene = MicSeatScene.VIDEO_LINK;
                InterfaceC664060PuT linkSeatAbilityProvider2 = this.b;
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(linkSeatAbilityProvider2, "linkSeatAbilityProvider");
                AbstractC663910PuE<C663600Ptj> abstractC663910PuE = new AbstractC663910PuE<C663600Ptj>(scene, linkSeatAbilityProvider2) { // from class: X.0PtU
                    @Override // X.AbstractC663290PtE
                    public final int LJIILIIL() {
                        return R.layout.__res_0x7f0d3df6;
                    }

                    @Override // X.AbstractC663290PtE
                    public final String LJIILL() {
                        return "MultiLinkPCLandscapeMicSeatBasicLayer";
                    }

                    @Override // X.AbstractC663910PuE
                    public final IVoiceLiveTheme LJIJI() {
                        return null;
                    }

                    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
                    public final void LIZJ(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        super.LIZJ(context);
                    }

                    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
                    public final void LIZ(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        super.LIZ(context);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_7_res_0x7f0ab14f);
                    }

                    @Override // X.InterfaceC663840Pu7
                    public final void LIZIZ(Object itemData, int i) {
                        Intrinsics.checkNotNullParameter(itemData, "itemData");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(scene, linkSeatAbilityProvider2);
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider2, "linkSeatAbilityProvider");
                    }

                    @Override // X.InterfaceC663840Pu7
                    public final void LJIIIZ(Object itemData, int i, Bundle payload) {
                        Intrinsics.checkNotNullParameter(itemData, "itemData");
                        Intrinsics.checkNotNullParameter(payload, "payload");
                    }
                };
                C663830Pu6 c663830Pu6 = new C663830Pu6(parent);
                c663830Pu6.LJ(abstractC663910PuE);
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c663830Pu6.LIZ(context);
                return new C663470PtW(c663830Pu6);
            }

            @Override // X.C0XF0
            /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
            public final void LIZIZ(C663470PtW holder, C663600Ptj item) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                holder.a.LIZIZ(item.LIZ, item);
                InterfaceC664060PuT interfaceC664060PuT = this.b;
                if (interfaceC664060PuT != null) {
                    String interactId = item.LJIIJ.LIZ.getInteractId();
                    if (interactId == null) {
                        interactId = "";
                    }
                    interfaceC664060PuT.s(interactId);
                }
            }

            @Override // X.C0XF0
            public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
                C663470PtW holder = (C663470PtW) viewHolder;
                C663600Ptj item = (C663600Ptj) obj;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(payloads, "payloads");
                LIZIZ(holder, item);
            }
        });
        adapter.LLLLJI(C664300Pur.class, new C664210Pui(getLinkSeatAbilityProvider()));
        adapter.LLLLJI(C666050Pxg.class, new C664200Puh(getLinkSeatAbilityProvider()));
        final C664350Puw linkSeatAbilityProvider2 = getLinkSeatAbilityProvider();
        adapter.LLLLJI(C662940Psf.class, new C0XF0<C662940Psf, C662990Psk>(linkSeatAbilityProvider2) { // from class: X.0Psj
            public final InterfaceC664060PuT b;

            {
                Intrinsics.checkNotNullParameter(linkSeatAbilityProvider2, "linkSeatAbilityProvider");
                this.b = linkSeatAbilityProvider2;
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C662940Psf c662940Psf) {
                C662990Psk itemViewHolder = (C662990Psk) viewHolder;
                C662940Psf data = c662940Psf;
                Intrinsics.checkNotNullParameter(itemViewHolder, "itemViewHolder");
                Intrinsics.checkNotNullParameter(data, "data");
                itemViewHolder.getClass();
                itemViewHolder.a.LIZIZ(data.LIZ, data);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                MicSeatScene scene = MicSeatScene.VIDEO_LINK;
                InterfaceC664060PuT linkSeatAbilityProvider3 = this.b;
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(linkSeatAbilityProvider3, "linkSeatAbilityProvider");
                C662930Pse c662930Pse = new C662930Pse(scene, linkSeatAbilityProvider3);
                C663830Pu6 c663830Pu6 = new C663830Pu6(parent);
                c663830Pu6.LJ(c662930Pse);
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c663830Pu6.LIZ(context);
                return new C662990Psk(c663830Pu6);
            }
        });
        adapter.LLLLJI(C663650Pto.class, new C0XF0<C663650Pto, C663640Ptn>() { // from class: X.0Ptm
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder p0, C663650Pto p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                final View view = new View(parent.getContext());
                return new RecyclerView.ViewHolder(view) { // from class: X.0Ptn
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(view);
                        Intrinsics.checkNotNullParameter(view, "itemView");
                    }
                };
            }
        });
    }

    public final void q2(View surfaceView) {
        C0CFM callBack;
        LiveCore liveCore;
        ILayerControl layerControl;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addSurfaceView4SingleViewMode, add surfaceView width=");
        sb.append(surfaceView.getWidth());
        sb.append("-height=");
        sb.append(surfaceView.getHeight());
        sb.append(" measuredWidth=");
        sb.append(surfaceView.getMeasuredWidth());
        sb.append("-measuredHeight=");
        sb.append(surfaceView.getMeasuredHeight());
        C666540PyT.LIZ("SingleView", StringBuilderCache.release(sb), false);
        ViewParent parent = surfaceView.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, surfaceView);
        }
        if (this.F.indexOfChild(surfaceView) == -1) {
            if (((Boolean) C0Q6W.c2.getValue(null, C0Q6W.LIZ[390])).booleanValue()) {
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -1);
                layoutParams.leftToLeft = 0;
                layoutParams.rightToRight = 0;
                layoutParams.bottomToBottom = 0;
                layoutParams.topToTop = 0;
                this.F.addView(surfaceView, layoutParams);
            } else {
                this.F.addView(surfaceView);
            }
        }
        if (((Boolean) C0Q6W.b2.getValue(null, C0Q6W.LIZ[389])).booleanValue() && (callBack = getCallBack()) != null && (liveCore = callBack.getLiveCore()) != null && (layerControl = liveCore.getLayerControl()) != null) {
            VideoMixer videoMixer = ((ILayerControlExt) layerControl).getVideoMixer();
            videoMixer.setEnable(true);
            TEBundle tEBundle = new TEBundle();
            videoMixer.getParameter(tEBundle);
            tEBundle.setInt("vmixer_bg_color", 2003199);
            videoMixer.setParameter(tEBundle);
            tEBundle.release();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonLinkSeatWindowView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC665900PxR
    public final void X1(C849740XEz animAdapter, SeatAnimEngineWrapper seatAnimEngineWrapper) {
        Intrinsics.checkNotNullParameter(animAdapter, "animAdapter");
        animAdapter.LLLLJI(C664300Pur.class, new C664010PuO(this, this, seatAnimEngineWrapper, getLinkSeatAbilityProvider()));
        animAdapter.LLLLJI(C664550PvG.class, new C664000PuN(this, this, seatAnimEngineWrapper, getLinkSeatAbilityProvider()));
        animAdapter.LLLLJI(AbstractC664820Pvh.class, new C664220Puj());
    }

    @Override // X.AbstractC665900PxR, X.InterfaceC664360Pux
    public final void t0(C664550PvG itemData, boolean z) {
        String idString;
        IRoom value;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        if (this.n) {
            IBaseUser user = itemData.LJIIJ.LIZ.getUser();
            String ownerUserIdString = null;
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value = room.getValue()) != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            }
            boolean zAreEqual = Intrinsics.areEqual(idString, ownerUserIdString);
            String interactId = itemData.LJIIJ.LIZ.getInteractId();
            if (interactId == null) {
                interactId = "";
            }
            D2(interactId, z, zAreEqual, itemData.LJIIIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonLinkSeatWindowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zkg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.F = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static float v2(float f, int i, boolean z) {
        String strLIZ;
        int iOptInt;
        float f2;
        if (z && C314530CEm.LJI() && C314530CEm.LJII() && ((Boolean) C0Q6W.LLLLJ.getValue(null, C0Q6W.LIZ[185])).booleanValue()) {
            float f3 = 0.0f;
            if (!C314530CEm.LJI() || !C314530CEm.LJII() || (strLIZ = C266130AOi.LIZ(0)) == null) {
                return 0.0f;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strLIZ).optJSONObject("PushBase");
                try {
                    if (jSONObjectOptJSONObject != null) {
                        iOptInt = jSONObjectOptJSONObject.optInt("cap_adapted_width", -1);
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("cap_adapted_height", -1);
                        if (iOptInt != -1 && iOptInt2 != -1) {
                            float f4 = iOptInt;
                            f3 = (f4 / iOptInt2) * i;
                            f2 = ((f4 - f3) / f3) / 2.0f;
                        }
                        ALogger.e("MultiCastHelper", "getLeftOffset ;; capAdaptedWidth == " + iOptInt + " ;; adaptedWidth == " + f3 + " ;; containerHeight == " + i + " ;; leftOffset == " + f2);
                        return f2;
                    }
                    iOptInt = -1;
                    ALogger.e("MultiCastHelper", "getLeftOffset ;; capAdaptedWidth == " + iOptInt + " ;; adaptedWidth == " + f3 + " ;; containerHeight == " + i + " ;; leftOffset == " + f2);
                    return f2;
                } catch (Exception e) {
                    e = e;
                    f3 = f2;
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin9.man.mul88", "glefoff1", "java/lang/Exception", ProfileManager.VERSION);
                    return f3;
                }
                f2 = 0.0f;
            } catch (Exception e2) {
                e = e2;
            }
        } else {
            return f;
        }
    }

    @Override // X.AbstractC665900PxR
    public final void d2(LinkWindowLayoutConfig layoutConfig, int i, int i2) {
        List<C0CI6> listEmptyList;
        String idString;
        String ownerUserIdString;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        BehaviorSubject<List<C0CI6>> behaviorSubject;
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        super.d2(layoutConfig, i, i2);
        if (((Boolean) C0Q6X.LIZJ.getValue(null, C0Q6X.LIZ[1])).booleanValue() && layoutConfig.LJIJJ() == 2) {
            C0CHZ linkUserDataMergeCenter = getLinkUserDataMergeCenter();
            if ((linkUserDataMergeCenter != null && (behaviorSubject = linkUserDataMergeCenter.LJI) != null && (listEmptyList = behaviorSubject.getValue()) != null) || (listEmptyList = CollectionsKt__CollectionsKt.emptyList()) != null) {
                for (C0CI6 c0ci6 : listEmptyList) {
                    IBaseUser user = c0ci6.LIZ.getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                    if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null) {
                        ownerUserIdString = value.getOwnerUserIdString();
                    } else {
                        ownerUserIdString = null;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(idString, ownerUserIdString);
                    boolean zLIZ = C0C3A.LIZ(c0ci6, null);
                    String interactId = c0ci6.LIZ.getInteractId();
                    if (interactId == null) {
                        interactId = "";
                    }
                    D2(interactId, zLIZ, zAreEqual, true);
                }
            }
        }
    }

    public final void z2(ILayerControl.ILayer iLayer, VideoMixer.VideoMixerDescription videoMixerDescription, String str, int i) {
        IInteractService iInteractService;
        VideoMixer.VideoMixerDescription layerDescription = iLayer.getLayerDescription();
        if (!layerDescription.isVisible() && !videoMixerDescription.isVisible()) {
            return;
        }
        if (layerDescription.left != videoMixerDescription.left || layerDescription.top != videoMixerDescription.top || layerDescription.right != videoMixerDescription.right || layerDescription.bottom != videoMixerDescription.bottom || layerDescription.isVisible() != videoMixerDescription.isVisible() || layerDescription.getMode() != layerDescription.getMode() || layerDescription.zOrder != videoMixerDescription.zOrder) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateLayerDescription, interactId: ");
            sb.append(str);
            sb.append(", uiPosition: ");
            sb.append(i);
            sb.append("\nparams[");
            sb.append(videoMixerDescription.left);
            sb.append(", ");
            sb.append(videoMixerDescription.top);
            sb.append(", ");
            sb.append(videoMixerDescription.right);
            sb.append(", ");
            sb.append(videoMixerDescription.bottom);
            sb.append("], visible = ");
            sb.append(videoMixerDescription.isVisible());
            sb.append(", mode = ");
            sb.append(videoMixerDescription.getMode());
            sb.append(", zOrder = ");
            sb.append(videoMixerDescription.zOrder);
            C666540PyT.LIZ("SingleView", StringBuilderCache.release(sb), false);
            iLayer.updateDescription(videoMixerDescription);
            List<String> list = C665940PxV.LIZ;
            if (C665940PxV.LIZ.contains(String.valueOf(getLayoutConfig().LJIJJ())) && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null) {
                iInteractService.commonWMUpdateLiveCoreAndRtcInfo("SingleViewLayerUpdate");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D2(final java.lang.String r20, final boolean r21, final boolean r22, final boolean r23) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.CommonLinkSeatWindowView.D2(java.lang.String, boolean, boolean, boolean):void");
    }
}
