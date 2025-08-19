package com.bytedance.android.live.broadcastgame.xplay.littlewindow;

import X.AbstractC1468140oCP;
import X.C0UL2;
import X.C0XNL;
import X.C1464420o6P;
import X.C1464610o6i;
import X.C1466870oAM;
import X.C1467060oAf;
import X.C1467120oAl;
import X.C1467470oBK;
import X.C1467500oBN;
import X.C1468210oCW;
import X.C1468220oCX;
import X.C1478460oT3;
import X.C1621630sBy;
import X.C289910BHu;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1616790s4A;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS106S0100000_19;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.xplay.LittleWindowPos;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.broadcastgame.xplay.littlewindow.LittleWindowLayout;
import com.bytedance.android.live.broadcastgame.xplay.littlewindow.LittleWindowLayoutManager;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class LittleWindowLayout extends FrameLayout {
    public final C1467470oBK a;
    public final C1464610o6i b;
    public final C1464420o6P c;
    public final ViewGroup d;
    public final ImageView e;
    public final C1478460oT3 f;
    public final LittleWindowLayoutManager g;
    public final ViewGroup h;

    private final C1468220oCX getCustomLittleWindowLayout() {
        return getCustomLittleWindow();
    }

    private final boolean getLittleWindowIsSmall() {
        return getLittleWindowState().LIZIZ;
    }

    public final LittleWindowPos getLittleWindowPos() {
        return getLittleWindowState().LIZ;
    }

    public final C1468210oCW getLittleWindowState() {
        return this.a.Zk1().getValue();
    }

    private final C1468220oCX getCustomLittleWindow() throws NumberFormatException {
        float f;
        float f2;
        float f3;
        PublishSubject<Unit> publishSubject = C1467060oAf.LIZ;
        Map<String, ? extends Map<String, ? extends String>> value = new SSettingKey<Map<String, ? extends Map<String, ? extends String>>>() { // from class: X.01kn
            {
                new TypeToken<Map<String, ? extends Map<String, ? extends String>>>() { // from class: X.01km
                }.getType();
                MapsKt__MapsKt.emptyMap();
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Map<String, ? extends String> map = value.get(this.b.LJII.LIZIZ);
        if (map != null) {
            C1468220oCX c1468220oCX = new C1468220oCX();
            String str = map.get("x");
            float f4 = 0.0f;
            if (str != null) {
                f = Float.parseFloat(str);
            } else {
                f = 0.0f;
            }
            c1468220oCX.LJIIIIZZ(f);
            String str2 = map.get("y");
            if (str2 != null) {
                f2 = Float.parseFloat(str2);
            } else {
                f2 = 0.0f;
            }
            c1468220oCX.LJIIIZ(f2);
            String str3 = map.get("w");
            if (str3 != null) {
                f3 = Float.parseFloat(str3);
            } else {
                f3 = 0.0f;
            }
            c1468220oCX.LJII(f3);
            String str4 = map.get("h");
            if (str4 != null) {
                f4 = Float.parseFloat(str4);
            }
            c1468220oCX.LJI(f4);
            c1468220oCX.LJFF(Intrinsics.areEqual(map.get("open"), "true"));
            return c1468220oCX;
        }
        return null;
    }

    public final void LIZJ() {
        String str;
        boolean littleWindowIsSmall = getLittleWindowIsSmall();
        boolean z = !littleWindowIsSmall;
        setLittleWindowIsSmall(z);
        LIZ(getLittleWindowState());
        LIZLLL();
        String str2 = "small";
        if (littleWindowIsSmall) {
            str = "small";
        } else {
            str = "large";
        }
        if (!z) {
            str2 = "large";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zoomIV from ");
        sb.append(str);
        sb.append(" to ");
        sb.append(str2);
        XplayLog.LIZJ("LittleWindowLayout", StringBuilderCache.release(sb));
        this.c.LIZIZ("size", str, str2);
    }

    public final void LIZLLL() {
        ViewGroup viewGroup = this.d;
        int x = (int) viewGroup.getX();
        int y = (int) viewGroup.getY();
        int iLJIIIIZZ = LayoutParamExtensionsKt.LJIIIIZZ(viewGroup);
        int iLIZLLL = LayoutParamExtensionsKt.LIZLLL(viewGroup);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update cast little window info: width=");
        sb.append(iLJIIIIZZ);
        sb.append(", height=");
        sb.append(iLIZLLL);
        sb.append(", left=");
        sb.append(x);
        sb.append(", top=");
        sb.append(y);
        XplayLog.LIZ("LittleWindowLayout", StringBuilderCache.release(sb));
        Rect rect = new Rect(x, y, x + iLJIIIIZZ, y + iLIZLLL);
        C1467470oBK c1467470oBK = this.a;
        C951570alE c951570alE = c1467470oBK.d;
        KProperty<?>[] kPropertyArr = C1467470oBK.i;
        ((InterfaceC1162304Zu) c951570alE.LIZ(c1467470oBK, kPropertyArr[2])).setValue(rect);
        ((InterfaceC1616790s4A) c1467470oBK.f.LIZ(c1467470oBK, kPropertyArr[4])).LIZ(Unit.INSTANCE);
    }

    private final void setLittleWindowState(C1468210oCW c1468210oCW) {
        LJ(c1468210oCW);
    }

    private final void setLittleWindowIsSmall(boolean z) {
        LJ(C1468210oCW.LIZ(getLittleWindowState(), null, z, 29));
    }

    public final void setLittleWindowPos(LittleWindowPos littleWindowPos) {
        LJ(C1468210oCW.LIZ(getLittleWindowState(), littleWindowPos, false, 30));
    }

    public static String LIZIZ(LittleWindowPos littleWindowPos) {
        int i = C0UL2.LIZ[littleWindowPos.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return "";
                    }
                    return "D";
                }
                return "C";
            }
            return "B";
        }
        return "A";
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.xpl.lit6.LittleWindowLayout", "com_bytedance_android_live_broadcastgame_xplay_littlewindow_LittleWindowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C1468210oCW c1468210oCW) {
        LittleWindowLayoutManager.LayoutMode layoutMode;
        int i;
        LittleWindowLayoutManager littleWindowLayoutManager = this.g;
        if (c1468210oCW.LIZIZ) {
            layoutMode = LittleWindowLayoutManager.LayoutMode.SmallSize;
        } else if (c1468210oCW.LIZJ) {
            layoutMode = LittleWindowLayoutManager.LayoutMode.CustomSize;
        } else {
            layoutMode = LittleWindowLayoutManager.LayoutMode.LargeSize;
        }
        Rect rectLIZ = littleWindowLayoutManager.LIZ(layoutMode, c1468210oCW.LIZ, c1468210oCW.LIZLLL, c1468210oCW.LJ);
        ViewGroup viewGroup = this.d;
        viewGroup.setX(rectLIZ.left);
        viewGroup.setY(rectLIZ.top);
        LayoutParamExtensionsKt.LJIILL(viewGroup, rectLIZ.width());
        LayoutParamExtensionsKt.LJIIJ(viewGroup, rectLIZ.height());
        LayoutParamExtensionsKt.getLayoutGravity(viewGroup);
        if (c1468210oCW.LIZIZ) {
            i = R.drawable.__res_0x7f0865e7;
        } else {
            i = R.drawable.__res_0x7f0865e6;
        }
        this.e.setImageResource(i);
    }

    public final void LJ(C1468210oCW state) {
        this.a.Zk1().setValue(state);
        String appId = this.b.LJII.LIZIZ;
        PublishSubject<Unit> publishSubject = C1467060oAf.LIZ;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(state, "state");
        PluginProperty<Map<String, String>> pluginProperty = LivePluginProperties.LIVE_INTERACT_PLAY_ANCHOR_CAST_LITTLE_WINDOW_POSITION;
        Map<String, String> mapLIZ = pluginProperty.LIZ();
        Map<String, String> map = mapLIZ;
        Intrinsics.checkNotNull(map);
        C1468210oCW c1468210oCW = C1467500oBN.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(state.LIZ.getId());
        sb.append(' ');
        sb.append(state.LIZIZ);
        map.put(appId, StringBuilderCache.release(sb));
        C289910BHu.LJ(pluginProperty, mapLIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0oT3, android.view.View] */
    public LittleWindowLayout(Context context, C1467470oBK littleWindowContext, C1464610o6i newEnv, C1464420o6P xplayLogService) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(littleWindowContext, "littleWindowContext");
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(xplayLogService, "xplayLogService");
        this.a = littleWindowContext;
        this.b = newEnv;
        this.c = xplayLogService;
        LittleWindowLayoutManager littleWindowLayoutManager = new LittleWindowLayoutManager(context);
        this.g = littleWindowLayoutManager;
        ?? r4 = new View(context) { // from class: X.0oT3
            public final Paint a;
            public final Paint b;
            public final float c;
            public LittleWindowLayoutManager d;
            public final List<RectF> e;
            public final Path f;
            public final RectF g;

            public final void LIZIZ() {
                LittleWindowLayoutManager littleWindowLayoutManager2 = this.d;
                if (littleWindowLayoutManager2 == null) {
                    return;
                }
                for (LittleWindowPos littleWindowPos : LittleWindowPos.values()) {
                    Rect rectLIZ = littleWindowLayoutManager2.LIZ(LittleWindowLayoutManager.LayoutMode.DragIndicator, littleWindowPos, 0.0f, 0.0f);
                    RectF rectF = (RectF) ((ArrayList) this.e).get(littleWindowPos.ordinal());
                    rectF.left = rectLIZ.left;
                    rectF.top = rectLIZ.top;
                    rectF.right = rectLIZ.right;
                    rectF.bottom = rectLIZ.bottom;
                }
            }

            public final void setLayoutManager(LittleWindowLayoutManager littleWindowLayoutManager2) {
                this.d = littleWindowLayoutManager2;
                LIZIZ();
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.xpl.lit6.LittleWindowDragIndicatorView", "com_bytedance_android_live_broadcastgame_xplay_littlewindow_LittleWindowDragIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onDraw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                RectF rectF = (RectF) ((ArrayList) this.e).get(LittleWindowPos.TOP.ordinal());
                RectF rectF2 = (RectF) ((ArrayList) this.e).get(LittleWindowPos.LEFT.ordinal());
                RectF rectF3 = (RectF) ((ArrayList) this.e).get(LittleWindowPos.RIGHT.ordinal());
                RectF rectF4 = (RectF) ((ArrayList) this.e).get(LittleWindowPos.RIGHT_BOTTOM.ordinal());
                this.g.setEmpty();
                this.g.union(rectF);
                this.g.union(rectF2);
                this.g.union(rectF3);
                RectF rectF5 = this.g;
                float f = this.c;
                canvas.drawRoundRect(rectF5, f, f, this.b);
                LIZ(canvas, rectF);
                LIZ(canvas, rectF2);
                LIZ(canvas, rectF3);
                float f2 = this.c;
                canvas.drawRoundRect(rectF4, f2, f2, this.b);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
                Paint paint = new Paint();
                this.a = paint;
                Paint paint2 = new Paint();
                this.b = paint2;
                float fLIZ = C1752906my.LIZ(context, 1.0f);
                float fLIZ2 = C1752906my.LIZ(context, 6.0f);
                this.c = C1752906my.LIZ(context, 3.0f);
                paint.setColor(-1);
                paint.setAlpha(178);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(fLIZ);
                paint.setPathEffect(new DashPathEffect(new float[]{fLIZ2, fLIZ2}, fLIZ2));
                paint.setAntiAlias(true);
                paint2.setColor(-1);
                paint2.setAlpha(77);
                paint2.setStyle(Paint.Style.FILL);
                paint2.setAntiAlias(true);
                LittleWindowPos[] littleWindowPosArrValues = LittleWindowPos.values();
                ArrayList arrayList = new ArrayList(littleWindowPosArrValues.length);
                int length = littleWindowPosArrValues.length;
                for (int i = 0; i < length; i++) {
                    arrayList.add(new RectF(0.0f, 0.0f, 0.0f, 0.0f));
                }
                this.e = arrayList;
                this.f = new Path();
                this.g = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
            }

            public final void LIZ(Canvas canvas, RectF rectF) {
                this.f.reset();
                Path path = this.f;
                float f = this.c;
                path.addRoundRect(rectF, f, f, Path.Direction.CW);
                canvas.drawPath(this.f, this.a);
            }

            @Override // android.view.View
            public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
                LIZIZ();
            }
        };
        this.f = r4;
        r4.setVisibility(8);
        r4.setLayoutManager(littleWindowLayoutManager);
        addView((View) r4, -1, -1);
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3c75, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wg3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._5gk_res_0x7f0acc02);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c02);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        LayoutParamExtensionsKt.LJIIIZ(viewGroup, 51);
        int screenWidth = ScreenUtils.getScreenWidth();
        int screenHeight = ScreenUtils.getScreenHeight() - ((int) C1621630sBy.LIZIZ(52.0f));
        littleWindowLayoutManager.LIZJ = screenWidth;
        littleWindowLayoutManager.LIZLLL = screenHeight;
        if (newEnv.LJFF == XplayScene.Video && C1467060oAf.LIZJ(newEnv.LJII.LIZIZ)) {
            littleWindowLayoutManager.LJII = new Rect(22, 0, 22, 0);
        }
        RxUtilKt.getOnGlobalLayoutObservable(this, false).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS914S0100000_30(this, 734), 2));
        C1466870oAM c1466870oAM = newEnv.LJII.LJIIJJI;
        C1468220oCX customLittleWindowLayout = getCustomLittleWindowLayout();
        if (customLittleWindowLayout != null && customLittleWindowLayout.LIZ() && c1466870oAM != null) {
            Rect rectLIZ = C1467060oAf.LIZ(new C1467120oAl(screenWidth, screenHeight), new C1467120oAl(c1466870oAM.LJ(), c1466870oAM.LIZJ()));
            int iWidth = rectLIZ.width();
            int iHeight = rectLIZ.height();
            littleWindowLayoutManager.LJ = iWidth;
            littleWindowLayoutManager.LJFF = iHeight;
            float fLIZJ = customLittleWindowLayout.LIZJ();
            float fLIZIZ = customLittleWindowLayout.LIZIZ();
            littleWindowLayoutManager.LJI = MathKt__MathJVMKt.roundToInt(littleWindowLayoutManager.LJ * fLIZJ);
            final int iRoundToInt = MathKt__MathJVMKt.roundToInt(littleWindowLayoutManager.LJFF * fLIZIZ);
            LittleWindowLayoutManager.LayoutMode layoutMode = LittleWindowLayoutManager.LayoutMode.CustomSize;
            final Context context2 = littleWindowLayoutManager.LIZ;
            final int i = littleWindowLayoutManager.LJI;
            littleWindowLayoutManager.LIZIZ.put(layoutMode, new AbstractC1468140oCP(context2, i, iRoundToInt) { // from class: X.0oCT
                public final C1467120oAl LIZJ;

                @Override // X.AbstractC1468140oCP
                public final int LIZIZ() {
                    return 0;
                }

                @Override // X.AbstractC1468140oCP
                public final C1467120oAl LIZJ() {
                    return this.LIZJ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context2);
                    Intrinsics.checkNotNullParameter(context2, "context");
                    this.LIZJ = new C1467120oAl(i, iRoundToInt);
                }
            });
            littleWindowContext.Zk1().setValue(new C1468210oCW(LittleWindowPos.CUSTOM, false, true, customLittleWindowLayout.LIZLLL(), customLittleWindowLayout.LJ()));
            ((InterfaceC1162304Zu) littleWindowContext.g.LIZ(littleWindowContext, C1467470oBK.i[5])).setValue(Boolean.FALSE);
            ViewGroup viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(imageView);
            if (viewGroupLJIILLIIL != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, imageView);
            }
            UtilityKotlinExtentionsKt.LJJIFFI(r4, false);
        } else {
            InterfaceC1162204Zt<C1468210oCW> interfaceC1162204ZtZk1 = littleWindowContext.Zk1();
            String appId = newEnv.LJII.LIZIZ;
            PublishSubject<Unit> publishSubject = C1467060oAf.LIZ;
            Intrinsics.checkNotNullParameter(appId, "appId");
            String str = LivePluginProperties.LIVE_INTERACT_PLAY_ANCHOR_CAST_LITTLE_WINDOW_POSITION.LIZ().get(appId);
            C1468210oCW c1468210oCW = null;
            if (str != null) {
                C1468210oCW c1468210oCW2 = C1467500oBN.LIZ;
                try {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new char[]{' '}, false, 0, 6, (Object) null);
                    int i2 = Integer.parseInt((String) listSplit$default.get(0));
                    LittleWindowPos littleWindowPos = LittleWindowPos.TOP;
                    if (i2 != littleWindowPos.getId()) {
                        littleWindowPos = LittleWindowPos.LEFT;
                        if (i2 != littleWindowPos.getId()) {
                            littleWindowPos = LittleWindowPos.RIGHT;
                            if (i2 != littleWindowPos.getId()) {
                                littleWindowPos = LittleWindowPos.RIGHT_BOTTOM;
                                if (i2 != littleWindowPos.getId()) {
                                    littleWindowPos = null;
                                }
                            }
                        }
                    }
                    Intrinsics.checkNotNull(littleWindowPos);
                    c1468210oCW = new C1468210oCW(littleWindowPos, Intrinsics.areEqual(listSplit$default.get(1), "true"));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.xpl.lit6.lit7", "des2lit1wista1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadAnchorLittleWindowState ");
            sb.append(appId);
            sb.append(' ');
            sb.append(c1468210oCW);
            XplayLog.LIZJ("XplayUtils", StringBuilderCache.release(sb));
            interfaceC1162204ZtZk1.setValue(c1468210oCW == null ? C1467500oBN.LIZ : c1468210oCW);
            ViewGroup viewGroup2 = this.d;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup2, new View.OnTouchListener() { // from class: X.0oCV
                    public int a;
                    public int b;

                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        LittleWindowPos littleWindowPos2;
                        LittleWindowLayoutManager.LayoutMode layoutMode2;
                        Integer numValueOf;
                        int iWidth2;
                        if (motionEvent == null || view == null) {
                            return false;
                        }
                        int action = motionEvent.getAction();
                        if (action != 0) {
                            if (action != 1) {
                                if (action != 2) {
                                    return false;
                                }
                                int rawX = (int) motionEvent.getRawX();
                                int rawY = (int) motionEvent.getRawY();
                                int i3 = rawX - this.a;
                                int i4 = rawY - this.b;
                                this.a = rawX;
                                this.b = rawY;
                                ViewGroup viewGroup3 = this.c.d;
                                viewGroup3.setX(viewGroup3.getX() + i3);
                                viewGroup3.setY(viewGroup3.getY() + i4);
                                return true;
                            }
                            Rect rect = new Rect(0, 0, this.c.d.getWidth(), this.c.d.getHeight());
                            rect.offsetTo((int) this.c.d.getX(), (int) this.c.d.getY());
                            LittleWindowPos littleWindowPos3 = this.c.getLittleWindowPos();
                            LittleWindowLayout littleWindowLayout = this.c;
                            littleWindowLayout.getClass();
                            LittleWindowPos[] littleWindowPosArrValues = LittleWindowPos.values();
                            ArrayList arrayList = new ArrayList();
                            for (LittleWindowPos littleWindowPos4 : littleWindowPosArrValues) {
                                if (littleWindowPos4 != LittleWindowPos.CUSTOM) {
                                    arrayList.add(littleWindowPos4);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(littleWindowLayout.g.LIZ(LittleWindowLayoutManager.LayoutMode.DragIndicator, (LittleWindowPos) it.next(), 0.0f, 0.0f));
                            }
                            Rect rect2 = new Rect();
                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                if (rect2.setIntersect(rect, (Rect) it2.next())) {
                                    iWidth2 = rect2.width() * rect2.height();
                                } else {
                                    iWidth2 = 0;
                                }
                                arrayList3.add(Integer.valueOf(iWidth2));
                            }
                            Iterator it3 = CollectionsKt___CollectionsKt.withIndex(arrayList3).iterator();
                            Object next = null;
                            if (it3.hasNext()) {
                                next = it3.next();
                                if (it3.hasNext()) {
                                    int iIntValue = ((Number) ((IndexedValue) next).getValue()).intValue();
                                    do {
                                        Object next2 = it3.next();
                                        int iIntValue2 = ((Number) ((IndexedValue) next2).getValue()).intValue();
                                        if (iIntValue < iIntValue2) {
                                            next = next2;
                                            iIntValue = iIntValue2;
                                        }
                                    } while (it3.hasNext());
                                }
                            }
                            IndexedValue indexedValue = (IndexedValue) next;
                            if (indexedValue == null || (numValueOf = Integer.valueOf(indexedValue.getIndex())) == null || ((Number) arrayList3.get(numValueOf.intValue())).intValue() == 0 || (littleWindowPos2 = littleWindowPosArrValues[numValueOf.intValue()]) == null) {
                                littleWindowPos2 = littleWindowPos3;
                            }
                            if (littleWindowPos2 == littleWindowPos3) {
                                ToastUtil.centerToast(R.string.__res_0x7f11b3e0);
                            }
                            LittleWindowLayout littleWindowLayout2 = this.c;
                            littleWindowLayout2.getClass();
                            String strLIZIZ = LittleWindowLayout.LIZIZ(littleWindowPos3);
                            String strLIZIZ2 = LittleWindowLayout.LIZIZ(littleWindowPos2);
                            littleWindowLayout2.c.LIZIZ("drag", strLIZIZ, strLIZIZ2);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("drag form ");
                            sb2.append(strLIZIZ);
                            sb2.append(" to ");
                            sb2.append(strLIZIZ2);
                            XplayLog.LIZJ("LittleWindowLayout", StringBuilderCache.release(sb2));
                            this.c.setLittleWindowPos(littleWindowPos2);
                            LittleWindowLayout littleWindowLayout3 = this.c;
                            C1468210oCW littleWindowState = littleWindowLayout3.getLittleWindowState();
                            LittleWindowLayoutManager littleWindowLayoutManager2 = littleWindowLayout3.g;
                            if (littleWindowState.LIZIZ) {
                                layoutMode2 = LittleWindowLayoutManager.LayoutMode.SmallSize;
                            } else if (littleWindowState.LIZJ) {
                                layoutMode2 = LittleWindowLayoutManager.LayoutMode.CustomSize;
                            } else {
                                layoutMode2 = LittleWindowLayoutManager.LayoutMode.LargeSize;
                            }
                            Rect rectLIZ2 = littleWindowLayoutManager2.LIZ(layoutMode2, littleWindowState.LIZ, 0.0f, 0.0f);
                            Pair pair = TuplesKt.to(Float.valueOf(rectLIZ2.left), Float.valueOf(rectLIZ2.top));
                            ViewGroup viewGroup4 = littleWindowLayout3.d;
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup4, (Property<ViewGroup, Float>) View.TRANSLATION_X, ((Number) pair.getFirst()).floatValue());
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewGroup4, (Property<ViewGroup, Float>) View.TRANSLATION_Y, ((Number) pair.getSecond()).floatValue());
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                            animatorSet.setDuration(200L);
                            AnimatorUtilsKt.doOnEnd(animatorSet, new ALambdaS503S0200000_30(littleWindowLayout3, (LittleWindowLayout) pair, (Pair<Float, Float>) 90));
                            animatorSet.start();
                            C1467470oBK c1467470oBK = this.c.a;
                            ((InterfaceC1162304Zu) c1467470oBK.h.LIZ(c1467470oBK, C1467470oBK.i[6])).setValue(Boolean.FALSE);
                            return false;
                        }
                        this.a = (int) motionEvent.getRawX();
                        this.b = (int) motionEvent.getRawY();
                        motionEvent.getRawX();
                        motionEvent.getRawY();
                        C1467470oBK c1467470oBK2 = this.c.a;
                        ((InterfaceC1162304Zu) c1467470oBK2.h.LIZ(c1467470oBK2, C1467470oBK.i[6])).setValue(Boolean.TRUE);
                        return true;
                    }
                });
            }
        }
        LIZ(getLittleWindowState());
        LIZLLL();
        C1467470oBK c1467470oBK = this.a;
        C951570alE c951570alE = c1467470oBK.c;
        KProperty<?>[] kPropertyArr = C1467470oBK.i;
        ((InterfaceC1616790s4A) c951570alE.LIZ(c1467470oBK, kPropertyArr[1])).onEvent().subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS914S0100000_30(this, 735), 2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, new ACListenerS40S0100000_2(this, 300));
        C1467470oBK c1467470oBK2 = this.a;
        ((InterfaceC1162204Zt) c1467470oBK2.g.LIZ(c1467470oBK2, kPropertyArr[5])).onValueChanged().subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS914S0100000_30(this, 736), 2));
        C1467470oBK c1467470oBK3 = this.a;
        ((InterfaceC1162204Zt) c1467470oBK3.h.LIZ(c1467470oBK3, kPropertyArr[6])).onValueChanged().subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS914S0100000_30(this, 737), 2));
    }
}
