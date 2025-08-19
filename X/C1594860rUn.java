package X;

import Y.ACListenerS29S1100000_2;
import Y.ACListenerS9S0110000_16;
import android.content.Context;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.OperateInfo;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.PictureTextStyle;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.PinCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1594860rUn extends FrameLayout implements InterfaceC1595330rVY {
    public Map<Integer, View> a;
    public final C1594860rUn b;
    public final TextView c;
    public final TextView d;
    public final LinearLayout e;
    public final LottieAnimationView f;
    public final ConstraintLayout g;
    public final TextView h;
    public final Button i;
    public final LinearLayout j;
    public final RelativeLayout k;
    public final HSImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f3479m;
    public final TextView n;

    @Override // X.InterfaceC1595330rVY
    public View getView() {
        return this.b;
    }

    @Override // X.InterfaceC1595330rVY
    public int getMinHeight() {
        return UtilityKotlinExtentionsKt.LJIIJ(52);
    }

    @Override // X.InterfaceC1595330rVY
    public int getContentHeight() {
        return LJ(R.id.content_layout).getHeight();
    }

    @Override // X.InterfaceC1595330rVY
    public final void LIZIZ(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public final View LJ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.i.PinImHighlightPageItemView", "com_bytedance_android_livesdk_interactivity_pin_business_im_PinImHighlightPageItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1594860rUn(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = this;
        FrameLayout.inflate(context, R.layout.__res_0x7f0d3e91, this);
        this.c = (TextView) LJ(R.id.tv_title);
        this.d = (TextView) LJ(R.id.tv_content);
        this.e = (LinearLayout) LJ(R.id.v7s);
        this.f = (LottieAnimationView) LJ(R.id._471_res_0x7f0aca08);
        this.j = (LinearLayout) LJ(R.id.content_layout);
        this.g = (ConstraintLayout) LJ(R.id.tdp);
        this.h = (TextView) LJ(R.id.ekm);
        this.i = (Button) LJ(R.id.ekg);
        this.k = (RelativeLayout) LJ(R.id.zbx);
        this.l = (HSImageView) LJ(R.id.m6y);
        this.f3479m = (TextView) LJ(R.id.tv_text);
        this.n = (TextView) LJ(R.id._3b3_res_0x7f0abeab);
    }

    @Override // X.InterfaceC1595330rVY
    public final void LIZ(InterfaceC1595270rVS interfaceC1595270rVS, HighlightItem highlightItem) {
        C1594990rV0.LIZIZ(interfaceC1595270rVS, highlightItem);
    }

    @Override // X.InterfaceC1595330rVY
    public final void LIZLLL(InterfaceC1595270rVS interfaceC1595270rVS, HighlightItem highlightItem) {
        C1594990rV0.LIZ(interfaceC1595270rVS, highlightItem);
    }

    @Override // X.InterfaceC1595330rVY
    public final void LIZJ(InterfaceC1595270rVS pinContainer, HighlightItem highlightItem) {
        String creator;
        Intrinsics.checkNotNullParameter(pinContainer, "pinContainer");
        Intrinsics.checkNotNullParameter(highlightItem, "highlightItem");
        boolean zIsAnchor = DataCenterExtensionsKt.isAnchor(pinContainer.getDataCenter(), false);
        final C2426109Vw c2426109Vw = highlightItem.imData;
        if (c2426109Vw == null) {
            this.c.setText("");
            this.d.setText("");
            this.j.setClickable(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, null);
            setClickable(false);
            return;
        }
        this.c.setText(String.valueOf(c2426109Vw.d));
        if (c2426109Vw.isReviewing()) {
            UtilityKotlinExtentionsKt.LJIJI(this.d);
            UtilityKotlinExtentionsKt.LJIL(this.e);
            this.f.playAnimation();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
            setClickable(false);
        } else {
            UtilityKotlinExtentionsKt.LJIL(this.d);
            UtilityKotlinExtentionsKt.LJIJI(this.e);
            this.f.pauseAnimation();
            setClickable(true);
            PictureTextStyle pictureTextStyle = c2426109Vw.g;
            if (pictureTextStyle != null) {
                ImageModel picture = pictureTextStyle.getPicture();
                if (picture != null) {
                    ImageLoader.LJFF(this.l, picture);
                }
                Text text = pictureTextStyle.getText();
                if (text != null) {
                    C1589500rM9.LIZIZ(text, new InterfaceC1589520rMB() { // from class: X.0rUs
                        @Override // X.InterfaceC1589520rMB
                        public final void LIZ(IImageModel model) {
                            Intrinsics.checkNotNullParameter(model, "model");
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZIZ(C1592980rRl rendResult) {
                            Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZLLL(C1592980rRl rendResult) {
                            Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                            this.LIZ.f3479m.setText(rendResult.LIZ);
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                            Intrinsics.checkNotNullParameter(spannable, "spannable");
                            Intrinsics.checkNotNullParameter(info, "info");
                            this.LIZ.f3479m.setText(spannable);
                        }
                    });
                }
                Text subText = pictureTextStyle.getSubText();
                if (subText != null) {
                    C1589500rM9.LIZIZ(subText, new InterfaceC1589520rMB() { // from class: X.0rUt
                        @Override // X.InterfaceC1589520rMB
                        public final void LIZ(IImageModel model) {
                            Intrinsics.checkNotNullParameter(model, "model");
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZIZ(C1592980rRl rendResult) {
                            Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZLLL(C1592980rRl rendResult) {
                            Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                            this.LIZ.n.setText(rendResult.LIZ);
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                            Intrinsics.checkNotNullParameter(spannable, "spannable");
                            Intrinsics.checkNotNullParameter(info, "info");
                            this.LIZ.n.setText(spannable);
                        }
                    });
                }
                String schema = pictureTextStyle.getSchema();
                if (schema != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS29S1100000_2(this, schema, 48));
                }
                UtilityKotlinExtentionsKt.LJIL(this.k);
                UtilityKotlinExtentionsKt.LJIJI(this.d);
            } else {
                Text text2 = c2426109Vw.e;
                if (text2 != null) {
                    C1589500rM9.LIZIZ(text2, new InterfaceC1589520rMB() { // from class: X.0rUu
                        @Override // X.InterfaceC1589520rMB
                        public final void LIZ(IImageModel model) {
                            Intrinsics.checkNotNullParameter(model, "model");
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZIZ(C1592980rRl rendResult) {
                            Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZLLL(C1592980rRl rendResult) {
                            Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                            this.LIZ.d.setText(rendResult.LIZ);
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                            Intrinsics.checkNotNullParameter(spannable, "spannable");
                            Intrinsics.checkNotNullParameter(info, "info");
                            this.LIZ.d.setText(spannable);
                        }
                    });
                    UtilityKotlinExtentionsKt.LJIJI(this.k);
                    UtilityKotlinExtentionsKt.LJIL(this.d);
                }
            }
            if (zIsAnchor) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, new View.OnLongClickListener() { // from class: X.0QSc
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view);
                        }
                        OperateMonitor.onLongClick(view, ViewOnLongClickListenerC674790QSc.class.getName());
                        return LIZ(this, view);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC674790QSc viewOnLongClickListenerC674790QSc, View view) {
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(viewOnLongClickListenerC674790QSc.toString());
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
                            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.i.PinImHighlightPageItemView$doBindView$longClickListener$1", "com_bytedance_android_livesdk_interactivity_pin_business_im_PinImHighlightPageItemView$doBindView$longClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        viewOnLongClickListenerC674790QSc.getClass();
                        C1594760rUd.LIZ(new C1595190rVK(c2426109Vw));
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
            }
        }
        PinCommon pinCommon = c2426109Vw.f;
        if (pinCommon != null) {
            Text title = pinCommon.getTitle();
            if (title != null) {
                C1589500rM9.LIZIZ(title, new InterfaceC1589520rMB() { // from class: X.0rUv
                    @Override // X.InterfaceC1589520rMB
                    public final void LIZ(IImageModel model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                    }

                    @Override // X.InterfaceC1589520rMB
                    public final void LIZIZ(C1592980rRl rendResult) {
                        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                    }

                    @Override // X.InterfaceC1589520rMB
                    public final void LIZLLL(C1592980rRl rendResult) {
                        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                        this.LIZ.c.setText(rendResult.LIZ);
                    }

                    @Override // X.InterfaceC1589520rMB
                    public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                        Intrinsics.checkNotNullParameter(spannable, "spannable");
                        Intrinsics.checkNotNullParameter(info, "info");
                        this.LIZ.c.setText(spannable);
                    }
                });
            }
            OperateInfo operateInfo = pinCommon.getOperateInfo();
            if (operateInfo != null) {
                UtilityKotlinExtentionsKt.LJIL(this.g);
                Text creatorText = operateInfo.getCreatorText();
                if (creatorText != null) {
                    C1589500rM9.LIZIZ(creatorText, new InterfaceC1589520rMB() { // from class: X.0rUw
                        @Override // X.InterfaceC1589520rMB
                        public final void LIZ(IImageModel model) {
                            Intrinsics.checkNotNullParameter(model, "model");
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZIZ(C1592980rRl rendResult) {
                            Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZLLL(C1592980rRl rendResult) {
                            Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                            this.LIZ.h.setText(rendResult.LIZ);
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                            Intrinsics.checkNotNullParameter(spannable, "spannable");
                            Intrinsics.checkNotNullParameter(info, "info");
                            this.LIZ.h.setText(spannable);
                        }
                    });
                }
                if (zIsAnchor || ((creator = operateInfo.getCreator()) != null && creator.equals(pinContainer.getCurrentUserId()))) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, new ACListenerS9S0110000_16(c2426109Vw, zIsAnchor, 3));
                    this.i.setAlpha(1.0f);
                    return;
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, new View.OnClickListener() { // from class: X.04eI
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1189504eI.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1189504eI viewOnClickListenerC1189504eI, View view) {
                            String simpleName;
                            viewOnClickListenerC1189504eI.getClass();
                            ToastUtil.centerToast(R.string.__res_0x7f11aa42);
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1189504eI.toString());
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
                                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.i.PinImHighlightPageItemView$doBindView$6", "com_bytedance_android_livesdk_interactivity_pin_business_im_PinImHighlightPageItemView$doBindView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    this.i.setAlpha(0.34f);
                    return;
                }
            }
        }
        UtilityKotlinExtentionsKt.LJIJI(this.g);
    }
}
