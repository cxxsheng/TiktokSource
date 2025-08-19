package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.BubbleContent;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.TagDesc;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05hw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1466905hw extends LinearLayout implements InterfaceC984090bbg {
    public final View a;
    public View b;
    public LinearLayout c;
    public C05CK d;

    @Override // X.InterfaceC984090bbg
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC984090bbg
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC984090bbg
    public View getView() {
        return this;
    }

    public final View getTargetView() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        View view;
        super.onAttachedToWindow();
        Object parent = getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 4549));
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.com.bub.ElementDuxBubbleView", "com_bytedance_locallife_aweme_groupon_bizmodule_common_bubble_ElementDuxBubbleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1466905hw(Context context, View view) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2677, this, true);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jb1);
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cq_);
    }

    @Override // X.InterfaceC984090bbg
    public final void LIZJ(C05CK callback, ElementGuideBubbleStruct data) {
        List<TagDesc> desc;
        int iLIZIZ;
        int iMeasureText;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        View view = this.a;
        if (view == null) {
            return;
        }
        final Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            setOrientation(1);
            linearLayout.setGravity(17);
            int iLIZIZ2 = DimensUtilKt.LIZIZ(24);
            BubbleContent content = data.getContent();
            if (content != null && (desc = content.getDesc()) != null) {
                for (TagDesc tagDesc : desc) {
                    String type = tagDesc.getType();
                    if (Intrinsics.areEqual(type, "image")) {
                        AbstractC1467005hx abstractC1467005hx = new AbstractC1467005hx(context) { // from class: X.04GW
                            @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
                            public final void onDetachedFromWindow() {
                                super.onDetachedFromWindow();
                                ImageStopLossLanect.clearImage(this);
                            }

                            @Override // X.AbstractC1467005hx
                            public Pair<Integer, Integer> getDefaultImageSize() {
                                return new Pair<>(Integer.valueOf(DuxUnitExtensionKt.dp2px(24)), Integer.valueOf(DuxUnitExtensionKt.dp2px(24)));
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, null, 0);
                                Intrinsics.checkNotNullParameter(context, "context");
                            }

                            @Override // X.AbstractC1467005hx, com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.com.elementbubble.ui.ElementGeneralBubbleImageTagView", "com_bytedance_locallife_aweme_groupon_bizmodule_common_elementbubble_ui_ElementGeneralBubbleImageTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                        };
                        abstractC1467005hx.LJIIJ(linearLayout, tagDesc);
                        abstractC1467005hx.LJIJI(tagDesc);
                        iLIZIZ = DimensUtilKt.LIZIZ(Integer.valueOf(tagDesc.getWidth() + tagDesc.getMarginLeft() + tagDesc.getMarginRight()));
                    } else if (Intrinsics.areEqual(type, "text")) {
                        AbstractC1467205hz abstractC1467205hz = new AbstractC1467205hz(context) { // from class: X.05hu
                            @Override // X.AbstractC1467205hz
                            public float getDefaultFontSize() {
                                return 13.0f;
                            }

                            @Override // X.AbstractC1467205hz
                            public String getDefaultTextColorArgb() {
                                return "#161823";
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, null, 0);
                                Intrinsics.checkNotNullParameter(context, "context");
                            }

                            @Override // X.AbstractC1467205hz, com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.com.elementbubble.ui.ElementGeneralBubbleTextTagView", "com_bytedance_locallife_aweme_groupon_bizmodule_common_elementbubble_ui_ElementGeneralBubbleTextTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                        };
                        abstractC1467205hz.LJIIJ(linearLayout, tagDesc);
                        abstractC1467205hz.LJIJI(tagDesc);
                        String text = tagDesc.getText();
                        float fontSize = tagDesc.getFontSize();
                        if (text != null && text.length() != 0) {
                            Paint paint = new Paint();
                            paint.setTextSize(fontSize);
                            iMeasureText = (int) paint.measureText(C547560LSt.LJFF(text));
                        } else {
                            iMeasureText = 0;
                        }
                        int iLIZIZ3 = DimensUtilKt.LIZIZ(Integer.valueOf(iMeasureText));
                        iLIZIZ = DimensUtilKt.LIZIZ(Integer.valueOf(tagDesc.getMarginLeft() + tagDesc.getMarginRight()));
                        iLIZIZ2 += iLIZIZ3;
                    }
                    iLIZIZ2 += iLIZIZ;
                }
            }
            Integer numValueOf = Integer.valueOf(iLIZIZ2);
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                this.d = callback;
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                int iLIZJ = C840900Ws1.LIZJ();
                int iLIZIZ4 = DimensUtilKt.LIZIZ(8);
                View view2 = this.b;
                if (view2 != null) {
                    int iLIZIZ5 = DimensUtilKt.LIZIZ(8);
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iLIZIZ5;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                    }
                }
                int width = iArr[0] + (view.getWidth() / 2);
                View view3 = this.b;
                if (view3 != null) {
                    C996820bwD.LIZLLL(view3, width - DimensUtilKt.LIZIZ(10));
                }
                int i = iIntValue / 2;
                int i2 = width - i;
                if (i2 < 8) {
                    LinearLayout linearLayout2 = this.c;
                    if (linearLayout2 != null) {
                        C996820bwD.LIZLLL(linearLayout2, iLIZIZ4);
                    }
                } else {
                    int i3 = iLIZJ - iLIZIZ4;
                    if (width + i > i3) {
                        LinearLayout linearLayout3 = this.c;
                        if (linearLayout3 != null) {
                            C996820bwD.LIZLLL(linearLayout3, i3 - iIntValue);
                        }
                    } else {
                        LinearLayout linearLayout4 = this.c;
                        if (linearLayout4 != null) {
                            ViewGroup.LayoutParams layoutParams2 = linearLayout4.getLayoutParams();
                            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                                ((ViewGroup.MarginLayoutParams) layoutParams2).setMarginStart(i2);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout4, layoutParams2);
                            }
                        }
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(callback, 4550));
            }
        }
    }
}
