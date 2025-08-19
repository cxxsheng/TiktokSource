package X;

import Y.ACListenerS35S0200000_22;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.others.LiveNotice;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.LiveNoticeStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0acn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946340acn extends ConstraintLayout implements InterfaceC1665500tKj {
    public InteractStickerStruct a;
    public InteractSceneType b;
    public LiveNoticeStruct c;
    public InteractStickerParams d;
    public Aweme e;
    public ConstraintLayout f;
    public ConstraintLayout g;
    public DmtTextView h;
    public DmtTextView i;
    public LinearLayout j;
    public DmtTextView k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final LiveNotice f2750m;
    public final CompositeDisposable n;
    public AbstractC946360acp o;

    @Override // X.InterfaceC1665500tKj
    public final void S9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void T9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void U9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void X9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final ViewGroup.LayoutParams Z9() {
        return null;
    }

    @Override // X.InterfaceC1665500tKj
    public final void aa(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void clearData() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onPause() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onRenderFirstFrame(String str) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void LJIILLIIL() {
        C1338990kq6.LIZIZ(this);
    }

    public final Aweme getAweme() {
        return this.e;
    }

    public final InteractStickerStruct getData() {
        return this.a;
    }

    public final InteractSceneType getInteractSceneType() {
        return this.b;
    }

    public final InteractStickerParams getInteractStickerParams() {
        return this.d;
    }

    public final LiveNoticeStruct getLiveNoticeStruct() {
        return this.c;
    }

    @Override // X.InterfaceC1665500tKj
    public InteractStickerStruct getStruct() {
        return this.a;
    }

    @Override // X.InterfaceC1665500tKj
    public final void onDestroy() {
        this.n.dispose();
    }

    public final void D1() {
        String promotionNotSubscribe;
        InterfaceC946280ach extra;
        DmtTextView dmtTextView = this.k;
        CharSequence text = null;
        if (dmtTextView != null) {
            LiveNoticeStruct liveNoticeStruct = this.c;
            if (liveNoticeStruct != null && (extra = liveNoticeStruct.getExtra()) != null) {
                promotionNotSubscribe = extra.getPromotionNotSubscribe();
            } else {
                promotionNotSubscribe = null;
            }
            dmtTextView.setText(String.valueOf(promotionNotSubscribe));
        }
        DmtTextView dmtTextView2 = this.k;
        if (dmtTextView2 != null) {
            dmtTextView2.setAlpha(1.0f);
        }
        ImageView imageView = this.l;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        this.o = C946370acq.LIZ;
        LinearLayout linearLayout = this.j;
        if (linearLayout != null) {
            DmtTextView dmtTextView3 = this.k;
            if (dmtTextView3 != null) {
                text = dmtTextView3.getText();
            }
            linearLayout.setContentDescription(String.valueOf(text));
        }
        LinearLayout linearLayout2 = this.j;
        if (linearLayout2 != null) {
            C563750Lx4.LIZ(linearLayout2);
        }
    }

    public final void E1() {
        String promotionIsSubscribe;
        InterfaceC946280ach extra;
        DmtTextView dmtTextView = this.k;
        CharSequence text = null;
        if (dmtTextView != null) {
            LiveNoticeStruct liveNoticeStruct = this.c;
            if (liveNoticeStruct != null && (extra = liveNoticeStruct.getExtra()) != null) {
                promotionIsSubscribe = extra.getPromotionIsSubscribe();
            } else {
                promotionIsSubscribe = null;
            }
            dmtTextView.setText(String.valueOf(promotionIsSubscribe));
        }
        DmtTextView dmtTextView2 = this.k;
        if (dmtTextView2 != null) {
            dmtTextView2.setAlpha(0.5f);
        }
        ImageView imageView = this.l;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        this.o = C946380acr.LIZ;
        LinearLayout linearLayout = this.j;
        if (linearLayout != null) {
            DmtTextView dmtTextView3 = this.k;
            if (dmtTextView3 != null) {
                text = dmtTextView3.getText();
            }
            linearLayout.setContentDescription(String.valueOf(text));
        }
        LinearLayout linearLayout2 = this.j;
        if (linearLayout2 != null) {
            C563750Lx4.LIZ(linearLayout2);
        }
    }

    public final void setAweme(Aweme aweme) {
        this.e = aweme;
    }

    public final void setData(InteractStickerStruct interactStickerStruct) {
        this.a = interactStickerStruct;
    }

    public void setDefaultPosition(InteractStickerContainer interactStickerContainer) {
        C1338990kq6.LIZ(this, interactStickerContainer);
    }

    public final void setInteractStickerParams(InteractStickerParams interactStickerParams) {
        this.d = interactStickerParams;
    }

    public final void setLiveNoticeStruct(LiveNoticeStruct liveNoticeStruct) {
        this.c = liveNoticeStruct;
    }

    @Override // X.InterfaceC1665500tKj
    public final void ba(InteractStickerContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public final void setInteractSceneType(InteractSceneType interactSceneType) {
        Intrinsics.checkNotNullParameter(interactSceneType, "<set-?>");
        this.b = interactSceneType;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro17.PromotionSaleInteractStickerView", "com_ss_android_ugc_aweme_sticker_promotion_PromotionSaleInteractStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C946340acn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, -1);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = InteractSceneType.VIEW;
        LiveNotice.LIZ.getClass();
        this.f2750m = C0G08.LIZ();
        this.n = new CompositeDisposable();
        this.o = C946370acq.LIZ;
    }

    @Override // X.InterfaceC1665500tKj
    public final void W9(InteractStickerStruct data, InteractStickerParams interactStickerParams, InteractSceneType interactSceneType, Aweme aweme, InterfaceC1666970tN6 callback) throws Throwable {
        AbstractC946360acp abstractC946360acp;
        CharSequence text;
        String promotionDescribe;
        InterfaceC946280ach extra;
        String promotionTitle;
        InterfaceC946280ach extra2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interactSceneType, "interactSceneType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = data;
        this.d = interactStickerParams;
        LiveNoticeStruct liveNoticeStruct = data.getLiveNoticeStruct();
        this.c = liveNoticeStruct;
        this.b = interactSceneType;
        this.e = aweme;
        if (liveNoticeStruct != null) {
            InterfaceC946280ach extra3 = liveNoticeStruct.getExtra();
            CharSequence text2 = null;
            if (extra3 != null && extra3.getPromotionTitle() != null) {
                Object systemService = getContext().getSystemService("layout_inflater");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) systemService, R.layout.__res_0x7f0d0a8c, this, true);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                ConstraintLayout constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                this.f = constraintLayout;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentView");
                    constraintLayout = null;
                }
                this.g = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.uq6);
                ConstraintLayout constraintLayout2 = this.f;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentView");
                    constraintLayout2 = null;
                }
                this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout2, R.id.uq_);
                ConstraintLayout constraintLayout3 = this.f;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentView");
                    constraintLayout3 = null;
                }
                this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout3, R.id.uqx);
                ConstraintLayout constraintLayout4 = this.f;
                if (constraintLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentView");
                    constraintLayout4 = null;
                }
                this.j = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout4, R.id.uq8);
                ConstraintLayout constraintLayout5 = this.f;
                if (constraintLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentView");
                    constraintLayout5 = null;
                }
                this.k = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout5, R.id.uq9);
                ConstraintLayout constraintLayout6 = this.f;
                if (constraintLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentView");
                    constraintLayout6 = null;
                }
                this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout6, R.id.uq7);
                DmtTextView dmtTextView = this.h;
                if (dmtTextView != null) {
                    LiveNoticeStruct liveNoticeStruct2 = this.c;
                    if (liveNoticeStruct2 != null && (extra2 = liveNoticeStruct2.getExtra()) != null) {
                        promotionTitle = extra2.getPromotionTitle();
                    } else {
                        promotionTitle = null;
                    }
                    dmtTextView.setText(String.valueOf(promotionTitle));
                }
                DmtTextView dmtTextView2 = this.i;
                if (dmtTextView2 != null) {
                    LiveNoticeStruct liveNoticeStruct3 = this.c;
                    if (liveNoticeStruct3 != null && (extra = liveNoticeStruct3.getExtra()) != null) {
                        promotionDescribe = extra.getPromotionDescribe();
                    } else {
                        promotionDescribe = null;
                    }
                    dmtTextView2.setText(String.valueOf(promotionDescribe));
                }
                LiveNoticeStruct liveNoticeStruct4 = this.c;
                if (liveNoticeStruct4 != null && liveNoticeStruct4.isHasSubscribe()) {
                    abstractC946360acp = C946380acr.LIZ;
                } else {
                    abstractC946360acp = C946370acq.LIZ;
                }
                this.o = abstractC946360acp;
                LinearLayout linearLayout = this.j;
                if (linearLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS35S0200000_22(this, aweme, 42));
                }
                ConstraintLayout constraintLayout7 = this.g;
                if (constraintLayout7 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout7, new View.OnClickListener() { // from class: X.04iI
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1214304iI.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1214304iI viewOnClickListenerC1214304iI, View view) {
                            String simpleName;
                            viewOnClickListenerC1214304iI.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1214304iI.toString());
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro17.PromotionSaleInteractStickerView$bindData$2$1", "com_ss_android_ugc_aweme_sticker_promotion_PromotionSaleInteractStickerView$bindData$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    constraintLayout7.setImportantForAccessibility(1);
                    StringBuilder sb = StringBuilderCache.get();
                    DmtTextView dmtTextView3 = this.h;
                    if (dmtTextView3 != null) {
                        text = dmtTextView3.getText();
                    } else {
                        text = null;
                    }
                    sb.append((Object) text);
                    sb.append(' ');
                    DmtTextView dmtTextView4 = this.i;
                    if (dmtTextView4 != null) {
                        text2 = dmtTextView4.getText();
                    }
                    sb.append((Object) text2);
                    constraintLayout7.setContentDescription(StringBuilderCache.release(sb));
                }
                LiveNoticeStruct liveNoticeStruct5 = this.c;
                if (liveNoticeStruct5 != null && liveNoticeStruct5.isHasSubscribe()) {
                    E1();
                } else {
                    D1();
                }
            }
        }
    }

    @Override // X.InterfaceC1665500tKj
    public final void Y9(InteractStickerStruct interactStickerStruct, NormalTrackTimeStamp normalTrackTimeStamp, C1665620tKv c1665620tKv, InteractStickerContainer interactStickerContainer, int i, int i2, Integer num) {
        C1338990kq6.LIZJ(this, interactStickerStruct, normalTrackTimeStamp, c1665620tKv, interactStickerContainer, i, i2);
    }
}
