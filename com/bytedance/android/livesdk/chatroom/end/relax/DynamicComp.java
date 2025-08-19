package com.bytedance.android.livesdk.chatroom.end.relax;

import X.C0B29;
import X.C1621630sBy;
import X.C947000adr;
import X.C950020aij;
import X.C950980akH;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdk.chatroom.end.relax.DynamicComp;
import com.bytedance.android.livesdk.end.EndingPageGuideCardInfo;
import com.bytedance.android.livesdk.end.LiveEndPageData;
import com.bytedance.android.livesdk.end.WindowCardType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.event.LynxCustomEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class DynamicComp extends UIGroup<FrameLayout> {
    public String anchorIdStr;
    public Context context;
    public LiveEndPageData dynamicData;
    public boolean hasCreateView;
    public Boolean isFollowing;
    public Long roomId;
    public DynamicCompShadowNode shadowNode;
    public boolean showXTabComp;
    public FrameLayout wrapperLayout;

    public final FrameLayout getWrapperLayout() {
        return this.wrapperLayout;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        Function0<Unit> onUnloadCallback;
        Function0<Unit> onExit;
        super.destroy();
        LiveEndPageData liveEndPageData = this.dynamicData;
        if (liveEndPageData != null && (onExit = liveEndPageData.getOnExit()) != null) {
            onExit.invoke();
        }
        LiveEndPageData liveEndPageData2 = this.dynamicData;
        if (liveEndPageData2 != null && (onUnloadCallback = liveEndPageData2.getOnUnloadCallback()) != null) {
            onUnloadCallback.invoke();
        }
    }

    public final void markShadowNodeDirty() {
        if (this.shadowNode == null) {
            ShadowNode shadowNodeFindShadowNodeBySign = getLynxContext().findShadowNodeBySign(getSign());
            Intrinsics.checkNotNull(shadowNodeFindShadowNodeBySign, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.end.relax.DynamicCompShadowNode");
            DynamicCompShadowNode dynamicCompShadowNode = (DynamicCompShadowNode) shadowNodeFindShadowNodeBySign;
            this.shadowNode = dynamicCompShadowNode;
            if (dynamicCompShadowNode != null) {
                dynamicCompShadowNode.a = this;
            }
        }
        DynamicCompShadowNode dynamicCompShadowNode2 = this.shadowNode;
        if (dynamicCompShadowNode2 != null) {
            dynamicCompShadowNode2.markDirty();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, java.lang.Object] */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        final EndingPageGuideCardInfo endingPageGuideCardInfo;
        boolean z;
        int width;
        int iLIZIZ;
        int iLIZIZ2;
        View content;
        ViewTreeObserver viewTreeObserver;
        View content2;
        Object extraData;
        Map mapLIZ;
        String strLJ;
        Object extraData2;
        Map mapLIZ2;
        View content3;
        List<Integer> margins;
        Long cardType;
        int iLIZIZ3;
        int iLIZIZ4;
        float fIntValue;
        float width2;
        long jLongValue;
        super.onPropsUpdated();
        Long l = this.roomId;
        if (l == null || this.anchorIdStr == null || this.isFollowing == null || this.hasCreateView || (endingPageGuideCardInfo = (EndingPageGuideCardInfo) ((LinkedHashMap) C950020aij.LIZ).get(l)) == null) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r5 = ((LinkedHashMap) C0B29.LIZ).get(this.roomId);
        objectRef.element = r5;
        C947000adr c947000adr = (C947000adr) r5;
        long jLongValue2 = -1;
        if (c947000adr != null) {
            Long cardType2 = endingPageGuideCardInfo.getCardType();
            if (cardType2 != null) {
                jLongValue = cardType2.longValue();
            } else {
                jLongValue = -1;
            }
            c947000adr.LJIIJ(jLongValue);
        }
        this.hasCreateView = true;
        endingPageGuideCardInfo.setUpdateTitle(new ALambdaS906S0100000_22(this, 152));
        LiveEndPageData liveEndPageDataLIZ = (LiveEndPageData) ((LinkedHashMap) C950020aij.LIZIZ).get(this.roomId);
        if (liveEndPageDataLIZ == null) {
            liveEndPageDataLIZ = C950020aij.LIZ(endingPageGuideCardInfo, this.roomId, this.anchorIdStr, this.isFollowing, this.context);
        }
        this.dynamicData = liveEndPageDataLIZ;
        if (liveEndPageDataLIZ == null) {
            return;
        }
        if (liveEndPageDataLIZ.getContent() != null) {
            z = true;
        } else {
            z = false;
        }
        handleShowDynamicData(z);
        LiveEndPageData liveEndPageData = this.dynamicData;
        if (liveEndPageData != null) {
            width = liveEndPageData.getWidth();
        } else {
            width = 0;
        }
        float height = 0.0f;
        if (width > 0) {
            LiveEndPageData liveEndPageData2 = this.dynamicData;
            if (liveEndPageData2 != null) {
                width2 = liveEndPageData2.getWidth();
            } else {
                width2 = 0.0f;
            }
            iLIZIZ = (int) C1621630sBy.LIZIZ(width2);
        } else {
            iLIZIZ = -1;
        }
        LiveEndPageData liveEndPageData3 = this.dynamicData;
        if (liveEndPageData3 != null && liveEndPageData3.getHeight() > 0) {
            LiveEndPageData liveEndPageData4 = this.dynamicData;
            if (liveEndPageData4 != null) {
                height = liveEndPageData4.getHeight();
            }
            iLIZIZ2 = (int) C1621630sBy.LIZIZ(height);
        } else {
            iLIZIZ2 = -2;
        }
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(iLIZIZ, iLIZIZ2);
        LiveEndPageData liveEndPageData5 = this.dynamicData;
        if (liveEndPageData5 != null && (margins = liveEndPageData5.getMargins()) != null && margins.size() == 4) {
            Long cardType3 = endingPageGuideCardInfo.getCardType();
            if ((cardType3 != null && cardType3.longValue() == WindowCardType.SHOP_CARD.getType()) || ((cardType = endingPageGuideCardInfo.getCardType()) != null && cardType.longValue() == WindowCardType.WINDOW_RANK.getType())) {
                iLIZIZ3 = 0;
                iLIZIZ4 = 0;
            } else {
                Intrinsics.checkNotNull(this.dynamicData);
                iLIZIZ3 = (int) C1621630sBy.LIZIZ(r0.getMargins().get(0).intValue());
                Intrinsics.checkNotNull(this.dynamicData);
                iLIZIZ4 = (int) C1621630sBy.LIZIZ(r0.getMargins().get(2).intValue());
            }
            Intrinsics.checkNotNull(this.dynamicData);
            int iLIZIZ5 = (int) C1621630sBy.LIZIZ(r0.getMargins().get(1).intValue());
            if (this.showXTabComp) {
                fIntValue = 8.0f;
            } else {
                LiveEndPageData liveEndPageData6 = this.dynamicData;
                Intrinsics.checkNotNull(liveEndPageData6);
                fIntValue = liveEndPageData6.getMargins().get(3).intValue();
            }
            layoutParams.setMargins(iLIZIZ3, iLIZIZ5, iLIZIZ4, (int) C1621630sBy.LIZIZ(fIntValue));
        }
        FrameLayout frameLayout = this.wrapperLayout;
        Map<String, String> mapLJFF = null;
        if (frameLayout != null) {
            LiveEndPageData liveEndPageData7 = this.dynamicData;
            if (liveEndPageData7 != null) {
                content3 = liveEndPageData7.getContent();
            } else {
                content3 = null;
            }
            frameLayout.addView(content3, layoutParams);
        }
        LiveEndPageData liveEndPageData8 = this.dynamicData;
        if (liveEndPageData8 != null && (extraData = liveEndPageData8.getExtraData()) != null && (mapLIZ = C950980akH.LIZ(extraData)) != null && (strLJ = C950980akH.LJ(mapLIZ, "play_url")) != null && strLJ.length() > 0) {
            LiveEndPageData liveEndPageData9 = this.dynamicData;
            if (liveEndPageData9 != null && (extraData2 = liveEndPageData9.getExtraData()) != null && (mapLIZ2 = C950980akH.LIZ(extraData2)) != null) {
                mapLJFF = C950980akH.LJFF(mapLIZ2, "track_params");
            }
            securityVideoPlayParamsEvent(mapLJFF);
        }
        C947000adr c947000adr2 = (C947000adr) objectRef.element;
        if (c947000adr2 != null) {
            Long cardType4 = endingPageGuideCardInfo.getCardType();
            if (cardType4 != null) {
                jLongValue2 = cardType4.longValue();
            }
            c947000adr2.LJIIIZ(jLongValue2);
        }
        LiveEndPageData liveEndPageData10 = this.dynamicData;
        if (liveEndPageData10 != null && (content2 = liveEndPageData10.getContent()) != null) {
            TimonTransmit.android_view_View_post(content2, new Runnable() { // from class: X.0adp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long jLongValue3;
                    C947000adr c947000adr3 = objectRef.element;
                    if (c947000adr3 != null) {
                        Long cardType5 = endingPageGuideCardInfo.getCardType();
                        if (cardType5 != null) {
                            jLongValue3 = cardType5.longValue();
                        } else {
                            jLongValue3 = -1;
                        }
                        c947000adr3.LJIIL(jLongValue3);
                    }
                }
            });
        }
        LiveEndPageData liveEndPageData11 = this.dynamicData;
        if (liveEndPageData11 != null && (content = liveEndPageData11.getContent()) != null && (viewTreeObserver = content.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, new ViewTreeObserver.OnDrawListener() { // from class: X.0adq
                public boolean a = true;

                @Override // android.view.ViewTreeObserver.OnDrawListener
                public final void onDraw() {
                    long jLongValue3;
                    if (this.a) {
                        C947000adr c947000adr3 = objectRef.element;
                        if (c947000adr3 != null) {
                            Long cardType5 = endingPageGuideCardInfo.getCardType();
                            if (cardType5 != null) {
                                jLongValue3 = cardType5.longValue();
                            } else {
                                jLongValue3 = -1;
                            }
                            c947000adr3.LJIIJJI(jLongValue3);
                        }
                        this.a = false;
                    }
                }
            });
        }
        markShadowNodeDirty();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void removeView(LynxBaseUI lynxBaseUI) {
        super.removeView(lynxBaseUI);
    }

    @LynxProp(name = "anchorId")
    public final void setAnchorId(String anchorId) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        this.anchorIdStr = anchorId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicComp(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @LynxProp(name = "roomId")
    public final void setRoomId(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.roomId = Long.valueOf(Long.parseLong(roomId));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public FrameLayout createView(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context, this) { // from class: X.04Bg
            public final DynamicComp a;
            public int b;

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
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.relax.WrapperLayout", "com_bytedance_android_livesdk_chatroom_end_relax_WrapperLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(this, "dynamicComp");
                this.a = this;
            }

            @Override // android.widget.FrameLayout, android.view.View
            public final void onMeasure(int i, int i2) {
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getContext().getResources().getDisplayMetrics().heightPixels, Integer.MIN_VALUE));
                int i3 = this.b;
                if (i3 != 0 && i3 != getMeasuredHeight()) {
                    this.a.markShadowNodeDirty();
                }
                this.b = getMeasuredHeight();
            }
        };
        this.wrapperLayout = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -2));
        this.context = context;
        FrameLayout frameLayout2 = this.wrapperLayout;
        Intrinsics.checkNotNull(frameLayout2, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.end.relax.WrapperLayout");
        return frameLayout2;
    }

    @LynxProp(name = "isFollowing")
    public final void setIsFollowing(String isFollowing) {
        Intrinsics.checkNotNullParameter(isFollowing, "isFollowing");
        this.isFollowing = Boolean.valueOf(Intrinsics.areEqual(isFollowing, ProfileManager.VERSION));
    }

    private final void handleShowDynamicData(boolean z) {
        LynxCustomEvent lynxCustomEvent = new LynxCustomEvent(getSign(), "showDynamicCard");
        lynxCustomEvent.addDetail("showDynamicCard", Boolean.valueOf(z));
        if (getLynxContext() != null) {
            getLynxContext().getEventEmitter().sendCustomEvent(lynxCustomEvent);
        }
    }

    private final void securityVideoPlayParamsEvent(Map<String, String> map) {
        LynxCustomEvent lynxCustomEvent = new LynxCustomEvent(getSign(), "securityVideoPlayParams");
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        lynxCustomEvent.addDetail("securityVideoPlayParams", map);
        if (getLynxContext() != null) {
            getLynxContext().getEventEmitter().sendCustomEvent(lynxCustomEvent);
        }
    }

    public final void vipUpdateTitleEvent(String str) {
        LynxCustomEvent lynxCustomEvent = new LynxCustomEvent(getSign(), "vipUpdateTitle");
        lynxCustomEvent.addDetail(MiPushMessage.KEY_TITLE, str);
        if (getLynxContext() != null) {
            getLynxContext().getEventEmitter().sendCustomEvent(lynxCustomEvent);
        }
    }

    @LynxProp(name = "showXTabComp")
    public final void setShowXTabComp(String showXTabComp) {
        int iLJFF;
        int iLJII;
        float fIntValue;
        View content;
        View content2;
        View content3;
        Intrinsics.checkNotNullParameter(showXTabComp, "showXTabComp");
        boolean zAreEqual = Intrinsics.areEqual(showXTabComp, ProfileManager.VERSION);
        LiveEndPageData liveEndPageData = this.dynamicData;
        View content4 = null;
        if (liveEndPageData != null && liveEndPageData.getContent() != null) {
            if (this.showXTabComp == zAreEqual) {
                return;
            }
            this.showXTabComp = zAreEqual;
            LiveEndPageData liveEndPageData2 = this.dynamicData;
            if (liveEndPageData2 != null) {
                content4 = liveEndPageData2.getContent();
            }
            LiveEndPageData liveEndPageData3 = this.dynamicData;
            int iLJI = 0;
            if (liveEndPageData3 != null && (content3 = liveEndPageData3.getContent()) != null) {
                iLJFF = LayoutParamExtensionsKt.LJFF(content3);
            } else {
                iLJFF = 0;
            }
            LiveEndPageData liveEndPageData4 = this.dynamicData;
            if (liveEndPageData4 != null && (content2 = liveEndPageData4.getContent()) != null) {
                iLJII = LayoutParamExtensionsKt.LJII(content2);
            } else {
                iLJII = 0;
            }
            LiveEndPageData liveEndPageData5 = this.dynamicData;
            if (liveEndPageData5 != null && (content = liveEndPageData5.getContent()) != null) {
                iLJI = LayoutParamExtensionsKt.LJI(content);
            }
            if (zAreEqual) {
                fIntValue = 8.0f;
            } else {
                LiveEndPageData liveEndPageData6 = this.dynamicData;
                Intrinsics.checkNotNull(liveEndPageData6);
                fIntValue = liveEndPageData6.getMargins().get(3).intValue();
            }
            UIUtils.updateLayoutMargin(content4, iLJFF, iLJII, iLJI, (int) C1621630sBy.LIZIZ(fIntValue));
            return;
        }
        this.showXTabComp = zAreEqual;
    }

    @LynxUIMethod
    public final void endLiveFragmentHide(ReadableMap readableMap, Callback callback) {
        Function0<Unit> onHideFragmentCallback;
        LiveEndPageData liveEndPageData = this.dynamicData;
        if (liveEndPageData != null && (onHideFragmentCallback = liveEndPageData.getOnHideFragmentCallback()) != null) {
            onHideFragmentCallback.invoke();
        }
        if (callback != null) {
            callback.invoke(0);
        }
    }

    @LynxUIMethod
    public final void endLiveFragmentShow(ReadableMap readableMap, Callback callback) {
        Function0<Unit> onShowFragmentCallback;
        LiveEndPageData liveEndPageData = this.dynamicData;
        if (liveEndPageData != null && (onShowFragmentCallback = liveEndPageData.getOnShowFragmentCallback()) != null) {
            onShowFragmentCallback.invoke();
        }
        if (callback != null) {
            callback.invoke(0);
        }
    }

    @LynxUIMethod
    public final void endLiveHide(ReadableMap readableMap, Callback callback) {
        Function0<Unit> onUnloadCallback;
        LiveEndPageData liveEndPageData = this.dynamicData;
        if (liveEndPageData != null && (onUnloadCallback = liveEndPageData.getOnUnloadCallback()) != null) {
            onUnloadCallback.invoke();
        }
        if (callback != null) {
            callback.invoke(0);
        }
    }
}
