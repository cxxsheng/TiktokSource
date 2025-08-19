package com.bytedance.android.livesdk.chatroom.widget;

import X.C0BK2;
import X.C0XNL;
import X.C1448530ngm;
import X.C1621630sBy;
import X.C262390A9y;
import X.InterfaceC1480710oWg;
import X.InterfaceC1606790ro2;
import X.InterfaceC290460BJx;
import X.ViewOnClickListenerC290470BJy;
import Y.ACListenerS40S0100000_2;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.ui.livesticker.utils.LiveStickerTtfUtil;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.widget.DecorationView;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class DecorationView extends FrameLayout {
    public static final /* synthetic */ int P = 0;
    public String A;
    public final boolean B;
    public final InterfaceC1480710oWg C;
    public final int D;
    public final boolean E;
    public boolean F;
    public final int[] G;
    public final int[] H;
    public final Rect I;

    /* renamed from: J, reason: collision with root package name */
    public final Rect f6404J;
    public final Lazy K;
    public final ViewOnClickListenerC290470BJy L;
    public boolean M;
    public long N;

    /* renamed from: O, reason: collision with root package name */
    public final ACListenerS40S0100000_2 f6405O;
    public final InterfaceC290460BJx a;
    public final RoomDecoration b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public Button f;
    public View g;
    public View h;
    public View i;
    public View j;
    public final TextView k;
    public final ConstraintLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f6406m;
    public final ImageView n;
    public int[] o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final int f6407t;
    public final int u;
    public float v;
    public float w;
    public float x;
    public float y;
    public boolean z;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private final Handler getNinePatchHandler() {
        return (Handler) this.K.getValue();
    }

    public final int getType() {
        return getRoomDecoration().getType();
    }

    public final void LJFF() {
        this.c.setVisibility(0);
        this.k.setVisibility(8);
        LiveImageUtils.LJIILIIL(this.c, getRoomDecoration().getImage(), new ImageLoadListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.widget.DecorationView$loadImage$1
            public boolean LIZ;

            @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
            public final void onLoadSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
                ImageView imageView;
                InterfaceC1480710oWg interfaceC1480710oWg;
                if (this.LIZ) {
                    return;
                }
                this.LIZ = true;
                DecorationView decorationView = this.LIZIZ;
                decorationView.p = (int) UIUtils.dip2Px(decorationView.getContext(), i / 2.0f);
                DecorationView decorationView2 = this.LIZIZ;
                decorationView2.q = (int) UIUtils.dip2Px(decorationView2.getContext(), i2 / 2.0f);
                DecorationView decorationView3 = this.LIZIZ;
                decorationView3.r = decorationView3.p / 2;
                decorationView3.s = decorationView3.q / 2;
                decorationView3.setDecorationLayout(true);
                DecorationView decorationView4 = this.LIZIZ;
                if (decorationView4.B && (interfaceC1480710oWg = decorationView4.C) != null) {
                    interfaceC1480710oWg.I2();
                }
                if (1 == this.LIZIZ.getRoomDecoration().getType()) {
                    ViewGroup.LayoutParams layoutParams = this.LIZIZ.d.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    if (this.LIZIZ.getRoomDecoration().getInputRect() != null && this.LIZIZ.getRoomDecoration().getInputRect().length == 4) {
                        layoutParams2.leftMargin = (int) UIUtils.dip2Px(this.LIZIZ.getContext(), this.LIZIZ.getRoomDecoration().getInputRect()[0] / 2.0f);
                        layoutParams2.topMargin = (int) UIUtils.dip2Px(this.LIZIZ.getContext(), this.LIZIZ.getRoomDecoration().getInputRect()[1] / 2.0f);
                        layoutParams2.width = (int) UIUtils.dip2Px(this.LIZIZ.getContext(), this.LIZIZ.getRoomDecoration().getInputRect()[2] / 2.0f);
                        layoutParams2.height = (int) UIUtils.dip2Px(this.LIZIZ.getContext(), this.LIZIZ.getRoomDecoration().getInputRect()[3] / 2.0f);
                    }
                    if (this.LIZIZ.getRoomDecoration().getSubType() == 3) {
                        this.LIZIZ.d.setGravity(8388611);
                    } else {
                        this.LIZIZ.d.setGravity(17);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZIZ.d, layoutParams2);
                    this.LIZIZ.d.setTextSize(1, r0.getRoomDecoration().getTextSize() / 2.0f);
                    String textColor = this.LIZIZ.getRoomDecoration().getTextColor();
                    Intrinsics.checkNotNullExpressionValue(textColor, "getTextColor(...)");
                    C0BK2.LJ(textColor, new ALambdaS914S0100000_30(this.LIZIZ, 1106));
                    DecorationView decorationView5 = this.LIZIZ;
                    String content = decorationView5.A;
                    if (content == null && (content = decorationView5.getRoomDecoration().getContent()) == null) {
                        content = "";
                    }
                    this.LIZIZ.d.setText(content);
                    DecorationView decorationView6 = this.LIZIZ;
                    decorationView6.d.setTypeface(decorationView6.getCustomTypeface());
                    DecorationView decorationView7 = this.LIZIZ;
                    if (decorationView7.B) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(decorationView7.d, decorationView7.L);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(decorationView7.d, decorationView7.f6405O);
                    }
                    this.LIZIZ.d.setVisibility(0);
                    UIUtils.setViewVisibility(this.LIZIZ.e, 8);
                    DecorationView decorationView8 = this.LIZIZ;
                    if (decorationView8.M) {
                        decorationView8.LJII();
                    }
                } else {
                    this.LIZIZ.d.setVisibility(8);
                    this.LIZIZ.e.setVisibility(8);
                    DecorationView decorationView9 = this.LIZIZ;
                    if (!decorationView9.B) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(decorationView9.c, decorationView9.f6405O);
                    }
                }
                this.LIZIZ.setVisibility(0);
                final DecorationView decorationView10 = this.LIZIZ;
                if (!decorationView10.B && (imageView = decorationView10.c) != null) {
                    TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.0oWd
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Integer numValueOf;
                            DecorationView decorationView11 = decorationView10;
                            ImageView imageView2 = decorationView11.c;
                            if (imageView2 != null) {
                                numValueOf = Integer.valueOf(imageView2.getWidth());
                            } else {
                                numValueOf = null;
                            }
                            decorationView11.LIZ(numValueOf);
                        }
                    });
                }
            }
        });
    }

    public final void LJIIIIZZ() {
        if (!this.B) {
            ImageView imageView = this.n;
            if (imageView != null) {
                UtilityKotlinExtentionsKt.LJIL(imageView);
            }
            InterfaceC290460BJx interfaceC290460BJx = this.a;
            if (interfaceC290460BJx != null) {
                interfaceC290460BJx.T7(getRoomDecoration().isTextSticker());
            }
        }
    }

    public final RoomDecoration getRoomDecoration() {
        if (this.B) {
            this.b.setScreenWidth(this.f6407t);
            this.b.setScreenHeight(this.u);
        }
        return this.b;
    }

    public final void LIZJ() {
        if (!this.B) {
            return;
        }
        this.M = false;
        if (this.l.getVisibility() == 8) {
            return;
        }
        if (this.k.getVisibility() == 0) {
            TextView textView = this.k;
            textView.setPadding(textView.getPaddingLeft() - UtilityKotlinExtentionsKt.LJIIJ(38), textView.getPaddingTop(), textView.getPaddingRight(), textView.getPaddingBottom());
        } else {
            int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(38);
            this.d.getLayoutParams().width += iLJIIJ;
            TextView textView2 = this.d;
            LayoutParamExtensionsKt.LJIIL(textView2, LayoutParamExtensionsKt.LJFF(textView2) - iLJIIJ);
        }
        this.l.setVisibility(8);
    }

    public final JSONObject getDecorationInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", getRoomDecoration().getId());
            jSONObject.put("x", getRoomDecoration().getX());
            jSONObject.put("y", getRoomDecoration().getY());
            jSONObject.put("w", this.f6407t);
            jSONObject.put("h", this.u);
            jSONObject.put("type", getRoomDecoration().getType());
            jSONObject.put(MiPushMessage.KEY_CONTENT, this.A);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.dec18", "gdec4i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public final String getStickerInfoMonitor() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", String.valueOf(getRoomDecoration().getId()));
        if (getRoomDecoration().isTextSticker()) {
            jSONObject.put("type", "textSticker");
            jSONObject.put(MiPushMessage.KEY_CONTENT, this.A);
            jSONObject.put("fontID", this.N);
        } else {
            jSONObject.put("type", "imageSticker");
        }
        jSONObject.put("x", Float.valueOf(getX()));
        jSONObject.put("y", Float.valueOf(getY()));
        jSONObject.put("w", this.u);
        jSONObject.put("h", this.f6407t);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setDecorationLayout(false);
        if (getRoomDecoration().getNinePatchImage() != null && getRoomDecoration().isTextSticker() && !getRoomDecoration().isReserveDecoration()) {
            LiveImageUtils.LJIJJ(getRoomDecoration().getNinePatchImage(), new InterfaceC1606790ro2() { // from class: com.bytedance.android.livesdk.chatroom.widget.DecorationView$loadNinePatchImage$1
                public boolean LIZ;

                @Override // X.InterfaceC1606790ro2
                public final void onFail(Exception exc) {
                    this.LIZIZ.LJFF();
                }

                @Override // X.InterfaceC1606790ro2
                public final void LIZ(Bitmap bitmap) {
                    InterfaceC1480710oWg interfaceC1480710oWg;
                    ViewGroup.LayoutParams layoutParams;
                    if (this.LIZ) {
                        return;
                    }
                    this.LIZ = true;
                    if (bitmap == null) {
                        this.LIZIZ.LJFF();
                        return;
                    }
                    DecorationView decorationView = this.LIZIZ;
                    decorationView.p = (int) UIUtils.dip2Px(decorationView.getContext(), 160.0f);
                    DecorationView decorationView2 = this.LIZIZ;
                    decorationView2.q = (int) UIUtils.dip2Px(decorationView2.getContext(), bitmap.getHeight() / 2.0f);
                    DecorationView decorationView3 = this.LIZIZ;
                    decorationView3.r = decorationView3.p / 2;
                    decorationView3.s = decorationView3.q / 2;
                    decorationView3.setDecorationLayout(true);
                    DecorationView decorationView4 = this.LIZIZ;
                    if (decorationView4.B && (layoutParams = decorationView4.getLayoutParams()) != null) {
                        layoutParams.width = -2;
                        DecorationView decorationView5 = this.LIZIZ;
                        layoutParams.height = decorationView5.q;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(decorationView5, layoutParams);
                    }
                    DecorationView decorationView6 = this.LIZIZ;
                    if (decorationView6.B && (interfaceC1480710oWg = decorationView6.C) != null) {
                        interfaceC1480710oWg.I2();
                    }
                    final DecorationView decorationView7 = this.LIZIZ;
                    final TextView textView = decorationView7.k;
                    if (decorationView7.B) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, decorationView7.L);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, decorationView7.f6405O);
                    }
                    textView.setBackground(LiveImageUtils.LJII(bitmap, (decorationView7.q * 1.0f) / bitmap.getHeight()));
                    textView.setMaxWidth((int) UIUtils.dip2Px(decorationView7.getContext(), 160.0f));
                    textView.setTextSize(1, decorationView7.getRoomDecoration().getTextSize() / 2.0f);
                    String textColor = decorationView7.getRoomDecoration().getTextColor();
                    Intrinsics.checkNotNullExpressionValue(textColor, "getTextColor(...)");
                    C0BK2.LJ(textColor, new ALambdaS888S0100000_4(textView, 46));
                    textView.setTypeface(decorationView7.getCustomTypeface());
                    String content = decorationView7.A;
                    if (content == null && (content = decorationView7.getRoomDecoration().getContent()) == null) {
                        content = "";
                    }
                    decorationView7.LJI(textView, content);
                    textView.setVisibility(0);
                    decorationView7.d.setVisibility(8);
                    decorationView7.e.setVisibility(8);
                    decorationView7.c.setVisibility(8);
                    if (decorationView7.M) {
                        decorationView7.LJII();
                    }
                    if (!decorationView7.B) {
                        TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0oWe
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Integer numValueOf;
                                DecorationView decorationView8 = decorationView7;
                                TextView textView2 = textView;
                                if (textView2 != null) {
                                    numValueOf = Integer.valueOf(textView2.getWidth());
                                } else {
                                    numValueOf = null;
                                }
                                decorationView8.LIZ(numValueOf);
                            }
                        });
                    }
                }
            });
        } else {
            LJFF();
        }
        if (this.B) {
            C1448530ngm.LIZIZ(1);
        }
    }

    public final void LJII() {
        if (!this.B) {
            return;
        }
        this.M = false;
        if (this.l.getVisibility() == 0) {
            return;
        }
        if (this.k.getVisibility() == 0) {
            TextView textView = this.k;
            ConstraintLayout constraintLayout = this.l;
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.leftMargin = textView.getPaddingLeft();
            layoutParams2.topMargin = textView.getPaddingTop();
            layoutParams2.height = (this.q - textView.getPaddingTop()) - textView.getPaddingBottom();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams2);
            textView.setPadding(textView.getPaddingLeft() + UtilityKotlinExtentionsKt.LJIIJ(38), textView.getPaddingTop(), textView.getPaddingRight(), textView.getPaddingBottom());
        } else if (this.d.getVisibility() == 0) {
            TextView textView2 = this.d;
            ConstraintLayout constraintLayout2 = this.l;
            ViewGroup.LayoutParams layoutParams3 = constraintLayout2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
            layoutParams4.leftMargin = LayoutParamExtensionsKt.LJFF(textView2);
            layoutParams4.topMargin = LayoutParamExtensionsKt.LJII(textView2);
            layoutParams4.height = textView2.getLayoutParams().height;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams4);
            int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(38);
            textView2.getLayoutParams().width -= iLJIIJ;
            LayoutParamExtensionsKt.LJIIL(textView2, LayoutParamExtensionsKt.LJFF(textView2) + iLJIIJ);
        } else {
            this.M = true;
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        String auditTextColor = getRoomDecoration().getAuditTextColor();
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFEBA825");
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(auditTextColor);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.w.dec7", "gcolwdef", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        gradientDrawable.setStroke((int) UtilityKotlinExtentionsKt.LJIIIZ(0.5f), iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LJIIIZ(2));
        this.f6406m.setBackground(gradientDrawable);
        this.f6406m.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        this.l.setVisibility(0);
    }

    public final Typeface getCustomTypeface() {
        Typeface typeface;
        long j;
        C262390A9y textFontConfig = getRoomDecoration().getTextFontConfig();
        if (textFontConfig != null) {
            Long lValueOf = null;
            if (textFontConfig.d == 1) {
                C262390A9y textFontConfig2 = getRoomDecoration().getTextFontConfig();
                if (textFontConfig2 != null) {
                    lValueOf = Long.valueOf(textFontConfig2.b);
                }
                Lazy<String> lazy = LiveStickerTtfUtil.LIZ;
                if (lValueOf != null) {
                    long jLongValue = lValueOf.longValue();
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LiveStickerTtfUtil.LIZIZ;
                    if (concurrentHashMap.containsKey(Long.valueOf(jLongValue))) {
                        typeface = (Typeface) concurrentHashMap.get(Long.valueOf(jLongValue));
                    } else if (LiveStickerTtfUtil.LIZ(lValueOf)) {
                        Typeface typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(LiveStickerTtfUtil.LIZJ(lValueOf.longValue()));
                        if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile != null) {
                            concurrentHashMap.put(Long.valueOf(jLongValue), typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile);
                        }
                        typeface = (Typeface) concurrentHashMap.get(Long.valueOf(jLongValue));
                    }
                    if (typeface != null) {
                        C262390A9y textFontConfig3 = getRoomDecoration().getTextFontConfig();
                        if (textFontConfig3 != null) {
                            j = textFontConfig3.b;
                        } else {
                            j = -1;
                        }
                        this.N = j;
                        return typeface;
                    }
                }
            }
        }
        Typeface DEFAULT = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
        return DEFAULT;
    }

    public final void setText(String str) {
        this.A = str;
        this.d.setText(str);
        if (this.k.getVisibility() == 0) {
            LJI(this.k, this.A);
        }
    }

    public final void LIZ(Integer num) {
        if (num != null) {
            num.intValue();
            ImageView imageView = this.n;
            if (imageView != null) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.leftMargin = num.intValue() - UtilityKotlinExtentionsKt.LJIIJ(14);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Boolean boolValueOf = Boolean.valueOf(this.B);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.dec18", "com_bytedance_android_livesdk_chatroom_widget_DecorationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(MotionEvent motionEvent) {
        if (motionEvent.getX() >= this.e.getX() - 10.0f && motionEvent.getY() >= this.e.getY() - 10.0f && motionEvent.getX() <= this.e.getX() + this.e.getWidth() + 10.0f && motionEvent.getY() <= this.e.getY() + this.e.getHeight() + 10.0f) {
            this.e.performClick();
            return;
        }
        if (this.d.getVisibility() == 0) {
            this.d.performClick();
        }
        if (this.k.getVisibility() != 0) {
            return;
        }
        this.k.performClick();
    }

    public final void LJIIIZ(boolean z) {
        float f;
        if (C0BK2.LIZJ() && C0BK2.LIZIZ()) {
            float x = getX() + this.r;
            int i = this.f6407t;
            if (x <= i / 2) {
                f = 0.0f;
            } else {
                f = i - this.p;
            }
            if (z) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationX", getX(), f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat.start();
                return;
            }
            setX(f);
        }
    }

    public final void LJIIJ(int[] validArea) {
        View view;
        int iLIZLLL;
        int iLJIIJ;
        int iLIZLLL2;
        int iLIZLLL3;
        int iLIZLLL4;
        int iLIZLLL5;
        Intrinsics.checkNotNullParameter(validArea, "validArea");
        if (validArea.length < 4) {
            return;
        }
        if (C0BK2.LIZJ()) {
            if (C0BK2.LIZ()) {
                View view2 = this.i;
                if (view2 != null) {
                    int i = this.u;
                    View view3 = this.h;
                    if (view3 != null) {
                        iLIZLLL4 = LayoutParamExtensionsKt.LIZLLL(view3);
                    } else {
                        iLIZLLL4 = 0;
                    }
                    int i2 = i - iLIZLLL4;
                    View view4 = this.j;
                    if (view4 != null) {
                        iLIZLLL5 = LayoutParamExtensionsKt.LIZLLL(view4);
                    } else {
                        iLIZLLL5 = 0;
                    }
                    LayoutParamExtensionsKt.LJIIJ(view2, (i2 - iLIZLLL5) - UtilityKotlinExtentionsKt.LJIIJ(157));
                }
                validArea[1] = UtilityKotlinExtentionsKt.LJIIJ(260);
            } else if (C0BK2.LIZIZ()) {
                View view5 = this.i;
                if (view5 != null) {
                    int i3 = this.u;
                    View view6 = this.h;
                    if (view6 != null) {
                        iLIZLLL2 = LayoutParamExtensionsKt.LIZLLL(view6);
                    } else {
                        iLIZLLL2 = 0;
                    }
                    int i4 = i3 - iLIZLLL2;
                    View view7 = this.j;
                    if (view7 != null) {
                        iLIZLLL3 = LayoutParamExtensionsKt.LIZLLL(view7);
                    } else {
                        iLIZLLL3 = 0;
                    }
                    LayoutParamExtensionsKt.LJIIJ(view5, (i4 - iLIZLLL3) - UtilityKotlinExtentionsKt.LJIIJ(179));
                }
                validArea[1] = UtilityKotlinExtentionsKt.LJIIJ(280);
            } else {
                View view8 = this.i;
                if (view8 != null) {
                    if (getResources().getConfiguration().orientation == 1) {
                        iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(177);
                    } else {
                        iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(1);
                    }
                    LayoutParamExtensionsKt.LJIIJ(view8, iLJIIJ);
                }
            }
        }
        if (PublicScreenStyleHelper.LJIILJJIL && PublicScreenStyleHelper.LIZLLL().LIZLLL() && (view = this.i) != null) {
            int i5 = this.u - validArea[1];
            View view9 = this.j;
            if (view9 != null) {
                iLIZLLL = LayoutParamExtensionsKt.LIZLLL(view9);
            } else {
                iLIZLLL = 0;
            }
            LayoutParamExtensionsKt.LJIIJ(view, i5 - iLIZLLL);
        }
        this.o = validArea;
        float x = getX();
        float f = this.o[2];
        if (x < f) {
            setX(f);
        } else {
            float x2 = getX() + this.p;
            float f2 = this.o[3];
            if (x2 > f2) {
                setX(f2);
            }
        }
        float y = getY();
        float f3 = this.o[0];
        if (y < f3) {
            setY(f3);
        } else {
            float y2 = getY();
            float f4 = this.q;
            float f5 = y2 + f4;
            float f6 = this.o[1];
            if (f5 > f6) {
                setY(f6 - f4);
            }
        }
        if (C0BK2.LIZJ()) {
            if (C0BK2.LIZLLL((int) UtilityKotlinExtentionsKt.LJIIJJI(this.q * 2))) {
                InterfaceC1480710oWg interfaceC1480710oWg = this.C;
                if (interfaceC1480710oWg != null) {
                    interfaceC1480710oWg.S0(getRoomDecoration());
                    this.C.I2();
                }
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11950a));
                return;
            }
            LJIIIZ(true);
            if (!this.B) {
                return;
            }
            getRoomDecoration().setX((int) (getX() + this.r));
            getRoomDecoration().setY((int) (getY() + this.s));
            InterfaceC1480710oWg interfaceC1480710oWg2 = this.C;
            if (interfaceC1480710oWg2 == null) {
                return;
            }
            interfaceC1480710oWg2.I2();
            return;
        }
        if (!PublicScreenStyleHelper.LJIILJJIL || !PublicScreenStyleHelper.LIZLLL().LIZLLL()) {
            return;
        }
        LJIIIZ(true);
        if (!this.B) {
            return;
        }
        getRoomDecoration().setX((int) (getX() + this.r));
        getRoomDecoration().setY((int) (getY() + this.s));
        InterfaceC1480710oWg interfaceC1480710oWg3 = this.C;
        if (interfaceC1480710oWg3 == null) {
            return;
        }
        interfaceC1480710oWg3.I2();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setDecorationLayout(boolean r12) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.DecorationView.setDecorationLayout(boolean):void");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorScaleX2;
        ViewPropertyAnimator viewPropertyAnimatorScaleY2;
        ViewPropertyAnimator duration2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.E) {
            zOnTouchEvent = super.onTouchEvent(event);
        } else if (!this.B) {
            zOnTouchEvent = false;
        } else {
            int action = event.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            View view = this.g;
                            if (view != null) {
                                Intrinsics.checkNotNull(view);
                                view.setVisibility(4);
                                View view2 = this.g;
                                Intrinsics.checkNotNull(view2);
                                view2.setAlpha(1.0f);
                            }
                            if (this.C != null && C1621630sBy.LJJIIZI()) {
                                this.C.hideTitleLayout(false);
                            }
                        }
                    } else {
                        float fAbs = Math.abs(event.getRawX() - this.x);
                        float fAbs2 = Math.abs(event.getRawY() - this.y);
                        float f = this.D;
                        if (fAbs >= f || fAbs2 >= f) {
                            this.z = true;
                            float rawX = event.getRawX() - this.v;
                            float rawY = event.getRawY() - this.w;
                            if (getX() + rawX >= this.o[2] && getX() + this.p + rawX <= this.o[3]) {
                                this.v = event.getRawX();
                                setX(getX() + rawX);
                            }
                            if (getY() + rawY >= this.o[0] && getY() + this.q + rawY <= this.o[1]) {
                                this.w = event.getRawY();
                                setY(getY() + rawY);
                            }
                            boolean zLJ = LJ(this, this.h);
                            if (zLJ && !this.F) {
                                this.F = true;
                                Button button = this.f;
                                if (button != null && (viewPropertyAnimatorAnimate2 = button.animate()) != null && (viewPropertyAnimatorScaleX2 = viewPropertyAnimatorAnimate2.scaleX(1.2f)) != null && (viewPropertyAnimatorScaleY2 = viewPropertyAnimatorScaleX2.scaleY(1.2f)) != null && (duration2 = viewPropertyAnimatorScaleY2.setDuration(200L)) != null) {
                                    duration2.start();
                                }
                            } else if (this.F && !zLJ) {
                                this.F = false;
                                Button button2 = this.f;
                                if (button2 != null && (viewPropertyAnimatorAnimate = button2.animate()) != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(1.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.0f)) != null && (duration = viewPropertyAnimatorScaleY.setDuration(200L)) != null) {
                                    duration.start();
                                }
                            }
                            if (this.C != null && C1621630sBy.LJJIIZI()) {
                                this.C.hideTitleLayout(true);
                            }
                            View view3 = this.g;
                            if (view3 != null) {
                                Intrinsics.checkNotNull(view3);
                                view3.setAlpha(1.0f);
                                View view4 = this.g;
                                Intrinsics.checkNotNull(view4);
                                if (view4.getVisibility() != 0) {
                                    View view5 = this.g;
                                    Intrinsics.checkNotNull(view5);
                                    view5.setVisibility(0);
                                }
                            }
                        }
                    }
                } else {
                    if (LJ(this, this.h)) {
                        InterfaceC1480710oWg interfaceC1480710oWg = this.C;
                        if (interfaceC1480710oWg != null) {
                            interfaceC1480710oWg.S0(getRoomDecoration());
                            this.C.I2();
                        }
                    } else if (this.d.getVisibility() == 0 && !this.z) {
                        LIZIZ(event);
                    } else if (this.k.getVisibility() == 0 && !this.z) {
                        LIZIZ(event);
                    } else if (this.z) {
                        LJIIIZ(true);
                        getRoomDecoration().setX((int) (getX() + this.r));
                        getRoomDecoration().setY((int) (getY() + this.s));
                        InterfaceC1480710oWg interfaceC1480710oWg2 = this.C;
                        if (interfaceC1480710oWg2 != null) {
                            interfaceC1480710oWg2.I2();
                        }
                        this.z = false;
                    }
                    View view6 = this.g;
                    if (view6 != null) {
                        Intrinsics.checkNotNull(view6);
                        view6.setVisibility(4);
                        View view7 = this.g;
                        Intrinsics.checkNotNull(view7);
                        view7.setAlpha(1.0f);
                    }
                    if (this.C != null && C1621630sBy.LJJIIZI()) {
                        this.C.hideTitleLayout(false);
                    }
                }
            } else {
                this.v = event.getRawX();
                float rawY2 = event.getRawY();
                this.w = rawY2;
                this.x = this.v;
                this.y = rawY2;
            }
            zOnTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.dec18", "com_bytedance_android_livesdk_chatroom_widget_DecorationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(final TextView textView, String str) {
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        if (this.B) {
            getNinePatchHandler().postDelayed(new Runnable() { // from class: X.0oWX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.p = textView.getWidth();
                    float x = this.a.getX();
                    DecorationView decorationView = this.a;
                    int i = decorationView.p;
                    float f = x + i;
                    int i2 = decorationView.o[3];
                    if (f > i2) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(decorationView, "translationX", decorationView.getX(), i2 - i);
                        objectAnimatorOfFloat.setDuration(300L);
                        objectAnimatorOfFloat.start();
                        InterfaceC1480710oWg interfaceC1480710oWg = this.a.C;
                        if (interfaceC1480710oWg != null) {
                            interfaceC1480710oWg.I2();
                        }
                    }
                }
            }, 200L);
        }
    }

    public final boolean LJ(View view, View view2) {
        if (view2 == null) {
            return false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, this.H);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, this.G);
        LIZLLL(view, this.I, this.H);
        LIZLLL(view2, this.f6404J, this.G);
        return this.I.intersect(this.f6404J);
    }

    public static void LIZLLL(View view, Rect rect, int[] iArr) {
        int i = iArr[0];
        rect.left = i;
        rect.top = iArr[1];
        Intrinsics.checkNotNull(view);
        rect.right = i + view.getMeasuredWidth();
        rect.bottom = rect.top + view.getMeasuredHeight();
    }

    public /* synthetic */ DecorationView(ViewGroup viewGroup, RoomDecoration roomDecoration, boolean z, boolean z2, int[] iArr, InterfaceC1480710oWg interfaceC1480710oWg) {
        this(viewGroup, roomDecoration, z, z2, iArr, interfaceC1480710oWg, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x017b  */
    /* JADX WARN: Type inference failed for: r0v56, types: [X.0BJy] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DecorationView(android.view.ViewGroup r4, com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration r5, final boolean r6, boolean r7, int[] r8, X.InterfaceC1480710oWg r9, X.InterfaceC290460BJx r10) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.DecorationView.<init>(android.view.ViewGroup, com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration, boolean, boolean, int[], X.0oWg, X.0BJx):void");
    }
}
