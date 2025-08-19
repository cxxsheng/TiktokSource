package X;

import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.event.ECJs2NativeEvent;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.cardview.legou.pits41.ChannelCardViewNew41$disableChannelSwiper$1;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ChannelVO;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ECCommonCard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N5H, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N5H extends FrameLayout {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final SimpleDraweeView f;
    public final SimpleDraweeView g;
    public final C0N5J h;
    public final List<C0N5I> i;
    public final ChannelCardViewNew41$disableChannelSwiper$1 j;

    public final SimpleDraweeView getBgStyleContainer() {
        return this.f;
    }

    public final SimpleDraweeView getTitle() {
        return this.g;
    }

    public final C0N5J getTitleContainer() {
        return this.h;
    }

    public final void LIZIZ() {
        Iterator it = ((ArrayList) this.i).iterator();
        while (it.hasNext()) {
            ((C0N5I) it.next()).LIZ();
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.cardview.leg8.pits41.ChannelCardViewNew41", "com_bytedance_android_shopping_mall_homepage_card_headercard_channel_cardview_legou_pits41_ChannelCardViewNew41_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setClickItem(Function1<? super Integer, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        int i = 0;
        for (C0N5I c0n5i : this.i) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0n5i, new ACListenerS7S0101000_2(i, action, 6));
            i = i2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.bytedance.android.shopping.mall.homepage.card.headercard.channel.cardview.legou.pits41.ChannelCardViewNew41$disableChannelSwiper$1] */
    public C0N5H(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int i = 0;
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        Context context2 = getContext();
        eCDensityUtil.getClass();
        this.a = ECDensityUtil.LIZJ(89, context2, true);
        this.b = ECDensityUtil.LIZJ(1, getContext(), true);
        int iLIZJ = ECDensityUtil.LIZJ(63, getContext(), true);
        this.c = iLIZJ;
        this.d = iLIZJ;
        ECDensityUtil.LIZJ(5, getContext(), true);
        int iLIZJ2 = ECDensityUtil.LIZJ(28, getContext(), true);
        this.e = iLIZJ2;
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        this.f = simpleDraweeView;
        SimpleDraweeView simpleDraweeView2 = new SimpleDraweeView(context);
        this.g = simpleDraweeView2;
        this.h = new C0N5J(context);
        this.i = new ArrayList();
        this.j = new ECJsEventSubscriber() { // from class: com.bytedance.android.shopping.mall.homepage.card.headercard.channel.cardview.legou.pits41.ChannelCardViewNew41$disableChannelSwiper$1
            @Override // com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber
            public void onReceiveJsEvent(ECJs2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                ECHybridExtensionsKt.LIZIZ(new ALambdaS539S0200000_14(this.LIZ, jsEvent, 72));
            }
        };
        ECDensityUtil.LIZJ(12, context, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, ECDensityUtil.LIZJ(120, getContext(), true)));
        C0DYF.LIZ(context, null, this);
        addView(simpleDraweeView, new FrameLayout.LayoutParams(-1, -1));
        addView(simpleDraweeView2, new FrameLayout.LayoutParams(-1, iLIZJ2));
        LinearLayout linearLayout = new LinearLayout(context, null, 0);
        linearLayout.setOrientation(0);
        do {
            C0N5I c0n5i = new C0N5I(this, context);
            linearLayout.setGravity(16);
            ((ArrayList) this.i).add(c0n5i);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.a, -1);
            layoutParams.setMarginStart(this.b);
            linearLayout.addView(c0n5i, layoutParams);
            i++;
        } while (i < 4);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.topMargin = this.e;
        addView(linearLayout, layoutParams2);
    }

    public final void LIZ(ChannelVO channelVO, C590830Mze cardContext) {
        ECCommonCard eCCommonCard;
        String itemImageUrl;
        String imageUrl;
        final long jLongValue;
        long jLongValue2;
        Map<Integer, ECCommonCard.AnimItem> animItems;
        ECCommonCard.AnimItem animItem;
        Long delayTime;
        Map<Integer, ECCommonCard.AnimItem> animItems2;
        ECCommonCard.AnimItem animItem2;
        Long interval;
        ECCommonCard.AnimItem animItem3;
        ECCommonCard.AnimItem animItem4;
        ChannelVO.Data data;
        List<ECCommonCard> items;
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Iterator it = ((ArrayList) this.i).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final C0N5I c0n5i = (C0N5I) next;
            c0n5i.getClass();
            String imageUrl2 = null;
            if (channelVO != null && (data = channelVO.getData()) != null && (items = data.getItems()) != null) {
                eCCommonCard = items.get(i);
            } else {
                eCCommonCard = null;
            }
            c0n5i.g = eCCommonCard;
            if (eCCommonCard != null) {
                if (!eCCommonCard.getAnimItems().isEmpty()) {
                    ECCommonCard.AnimItem animItem5 = eCCommonCard.getAnimItems().get(0);
                    if (animItem5 != null) {
                        itemImageUrl = animItem5.getImageUrl();
                    } else {
                        itemImageUrl = null;
                    }
                } else {
                    itemImageUrl = channelVO.getItemImageUrl(i);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("data url:");
                sb.append(channelVO.getItemImageUrl(i));
                sb.append("  anim1=");
                Map<Integer, ECCommonCard.AnimItem> animItems3 = eCCommonCard.getAnimItems();
                if (animItems3 != null && (animItem4 = animItems3.get(0)) != null) {
                    imageUrl = animItem4.getImageUrl();
                } else {
                    imageUrl = null;
                }
                sb.append(imageUrl);
                sb.append("  anim2=");
                Map<Integer, ECCommonCard.AnimItem> animItems4 = eCCommonCard.getAnimItems();
                if (animItems4 != null && (animItem3 = animItems4.get(1)) != null) {
                    imageUrl2 = animItem3.getImageUrl();
                }
                sb.append(imageUrl2);
                StringBuilderCache.release(sb);
                if (itemImageUrl != null && itemImageUrl.length() != 0) {
                    C585190MqY.LIZJ(c0n5i.a, itemImageUrl, cardContext.k);
                }
                c0n5i.h = 0;
                c0n5i.b.LIZ(channelVO.getItemPrice(i));
                ECCommonCard.AnimItem animItem6 = eCCommonCard.getAnimItems().get(1);
                if (animItem6 != null) {
                    C1109504Fm c1109504Fm = c0n5i.c;
                    c1109504Fm.getClass();
                    String imageUrl3 = animItem6.getImageUrl();
                    if (imageUrl3 != null && imageUrl3.length() != 0) {
                        String strLIZ = C0N4K.LIZ(animItem6.getImageUrl());
                        if (strLIZ != null) {
                            c1109504Fm.a = true;
                            C585190MqY.LIZJ(c1109504Fm.b, strLIZ, "");
                        } else {
                            c1109504Fm.a = false;
                        }
                        c1109504Fm.c.LIZ(animItem6.getTagContent());
                    } else {
                        c1109504Fm.a = false;
                    }
                    if (c0n5i.c.a) {
                        ECCommonCard eCCommonCard2 = c0n5i.g;
                        if (eCCommonCard2 != null && (animItems2 = eCCommonCard2.getAnimItems()) != null && (animItem2 = animItems2.get(0)) != null && (interval = animItem2.getInterval()) != null) {
                            jLongValue = interval.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        ECCommonCard eCCommonCard3 = c0n5i.g;
                        if (eCCommonCard3 != null && (animItems = eCCommonCard3.getAnimItems()) != null && (animItem = animItems.get(0)) != null && (delayTime = animItem.getDelayTime()) != null) {
                            jLongValue2 = delayTime.longValue();
                        } else {
                            jLongValue2 = 0;
                        }
                        final ALambdaS845S0100000_14 aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(c0n5i, 283);
                        if (c0n5i.g != null && jLongValue > 0 && jLongValue2 > 0) {
                            PthreadTimer pthreadTimer = new PthreadTimer("ChannelCardViewNew41$ContentContainer");
                            pthreadTimer.schedule(new TransmitTimerTask() { // from class: X.0NSM
                                public CallbackRunnable _d_p;

                                @Override // java.util.TimerTask, java.lang.Runnable
                                public final void run() {
                                    try {
                                        StackCarrier.replay(this);
                                        aLambdaS845S0100000_14.invoke();
                                        C0N5I c0n5i2 = c0n5i;
                                        PthreadTimer pthreadTimer2 = new PthreadTimer("ChannelCardViewNew41$ContentContainer$startDelayedAndPeriodicAction$1$1");
                                        long j = jLongValue;
                                        final Function0<Unit> function0 = aLambdaS845S0100000_14;
                                        pthreadTimer2.scheduleAtFixedRate(new TransmitTimerTask() { // from class: X.02hh
                                            public CallbackRunnable _d_p;

                                            @Override // java.util.TimerTask, java.lang.Runnable
                                            public final void run() {
                                                try {
                                                    StackCarrier.replay(this);
                                                    function0.invoke();
                                                } finally {
                                                    StackCarrier.restore(this);
                                                }
                                            }
                                        }, 0L, j);
                                        c0n5i2.setIntervalHandle(pthreadTimer2);
                                    } finally {
                                        StackCarrier.restore(this);
                                    }
                                }
                            }, jLongValue2);
                            c0n5i.e = pthreadTimer;
                        }
                    }
                }
            }
            i = i2;
        }
        ECEventCenter.registerJsEventSubscriber$default("disable_channel_swiper", this.j, cardContext.c, 0L, null, 24, null);
    }
}
