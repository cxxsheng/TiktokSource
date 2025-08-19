package X;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.pdp.groupondetail.view.baseview.SpaceBetweenText;
import com.bytedance.locallife.pdp.groupondetail.vo.CommonContentVOType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08a4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2182508a4 {
    public static final float LIZIZ() {
        float fLIZLLL = (C1906080zal.LIZLLL(Double.valueOf(C305480BrT.LIZJ())) / 375.0f) * 100;
        if (fLIZLLL <= 98.0f) {
            return 0.96f;
        }
        if (fLIZLLL <= 100.0f) {
            return 1.0f;
        }
        if (fLIZLLL <= 106.0f) {
            return 1.04f;
        }
        return 1.15f;
    }

    public static final int LIZJ(int i) {
        return MathKt__MathJVMKt.roundToInt(i * LIZIZ());
    }

    public static final C2184208aL LIZLLL(C2182908a8 c2182908a8) {
        Intrinsics.checkNotNullParameter(c2182908a8, "<this>");
        Integer numLJIIIIZZ = c2182908a8.LJIIIIZZ();
        int type = CommonContentVOType.TYPE_1.getType();
        if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == type) {
            return c2182908a8.LIZ();
        }
        int type2 = CommonContentVOType.TYPE_2.getType();
        if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == type2) {
            return c2182908a8.LIZIZ();
        }
        int type3 = CommonContentVOType.TYPE_3.getType();
        if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == type3) {
            return c2182908a8.LIZJ();
        }
        int type4 = CommonContentVOType.TYPE_4.getType();
        if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == type4) {
            return c2182908a8.LIZLLL();
        }
        int type5 = CommonContentVOType.TYPE_5.getType();
        if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == type5) {
            return c2182908a8.LJ();
        }
        int type6 = CommonContentVOType.TYPE_6.getType();
        if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == type6) {
            return c2182908a8.LJFF();
        }
        int type7 = CommonContentVOType.TYPE_7.getType();
        if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == type7) {
            return c2182908a8.LJI();
        }
        int type8 = CommonContentVOType.TYPE_8.getType();
        if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == type8) {
            return c2182908a8.LJII();
        }
        return null;
    }

    public static final void LJ(DuxTextView duxTextView, float f) {
        if (duxTextView != null) {
            duxTextView.setTextSize(2, f * LIZIZ());
        }
    }

    public static final void LJFF(DuxTextView duxTextView, int i) {
        if (duxTextView != null && Build.VERSION.SDK_INT >= 28) {
            duxTextView.setTypeface(Typeface.create(duxTextView.getTypeface(), i, false));
        }
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [X.08Zz, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v13, types: [X.08Zr, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v15, types: [X.08a5, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v19, types: [X.08Zv, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v21, types: [X.08Zt, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v23, types: [X.08Zx, android.view.View] */
    public static final View LIZ(C2182908a8 c2182908a8, final Context context) {
        C2182108a0 c2182108a0LJII;
        Intrinsics.checkNotNullParameter(c2182908a8, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numLJIIIIZZ = c2182908a8.LJIIIIZZ();
        int type = CommonContentVOType.TYPE_1.getType();
        if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == type) {
            C2183108aA c2183108aALIZ = c2182908a8.LIZ();
            if (c2183108aALIZ != null) {
                C2182808a7 c2182808a7 = new C2182808a7(context);
                c2182808a7.setVO(c2183108aALIZ);
                return c2182808a7;
            }
            return null;
        }
        int type2 = CommonContentVOType.TYPE_2.getType();
        if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == type2) {
            C2181908Zy c2181908ZyLIZIZ = c2182908a8.LIZIZ();
            if (c2181908ZyLIZIZ != null) {
                ?? r1 = new LinearLayout(context) { // from class: X.08Zx
                    public final DuxTextView a;

                    public final void setVO(C2181908Zy vo) {
                        Intrinsics.checkNotNullParameter(vo, "vo");
                        this.a.setText(vo.LIZLLL());
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2193, this, true);
                        setOrientation(0);
                        setGravity(16);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.title)");
                        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        this.a = duxTextView;
                        C2182508a4.LJ(duxTextView, 12.0f);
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
                                CatcherTrace.reportThrowable(e, "c.b.lo.pd.groupondetail.v.SplitTitleView", "com_bytedance_locallife_pdp_groupondetail_view_SplitTitleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
                r1.setVO(c2181908ZyLIZIZ);
                return r1;
            }
            return null;
        }
        int type3 = CommonContentVOType.TYPE_3.getType();
        if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == type3) {
            C2181508Zu c2181508ZuLIZJ = c2182908a8.LIZJ();
            if (c2181508ZuLIZJ != null) {
                ?? r12 = new LinearLayout(context) { // from class: X.08Zt
                    public final View a;
                    public final SpaceBetweenText b;
                    public final DuxTextView c;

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
                                CatcherTrace.reportThrowable(e, "c.b.lo.pd.groupondetail.v.StructContentView", "com_bytedance_locallife_pdp_groupondetail_view_StructContentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    public final void setVO(C2181508Zu vo) {
                        int i;
                        Intrinsics.checkNotNullParameter(vo, "vo");
                        View view = this.a;
                        if (Intrinsics.areEqual(vo.LJ(), Boolean.TRUE)) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        view.setVisibility(i);
                        this.b.setText(vo.LJFF());
                        this.c.setText(vo.LIZLLL());
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2195, this, true);
                        setOrientation(0);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ei5);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.dot)");
                        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                        Double dValueOf = Double.valueOf(3.5d);
                        layoutParams.width = C2182508a4.LIZJ(C1906080zal.LIZIZ(dValueOf));
                        layoutParams.height = C2182508a4.LIZJ(C1906080zal.LIZIZ(dValueOf));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.title)");
                        SpaceBetweenText spaceBetweenText = (SpaceBetweenText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        this.b = spaceBetweenText;
                        C2182508a4.LJ(spaceBetweenText, 13.0f);
                        ViewGroup.LayoutParams layoutParams2 = spaceBetweenText.getLayoutParams();
                        layoutParams2.width = C2182508a4.LIZJ(C1906080zal.LIZIZ(Float.valueOf(54 * HostServiceUtilsKt.LJIL().getCurrentFontScale())));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(spaceBetweenText, layoutParams2);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.content)");
                        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        this.c = duxTextView;
                        C2182508a4.LJ(duxTextView, 13.0f);
                    }
                };
                r12.setVO(c2181508ZuLIZJ);
                return r12;
            }
            return null;
        }
        int type4 = CommonContentVOType.TYPE_4.getType();
        if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == type4) {
            C2181708Zw c2181708ZwLIZLLL = c2182908a8.LIZLLL();
            if (c2181708ZwLIZLLL != null) {
                ?? r13 = new LinearLayout(context) { // from class: X.08Zv
                    public final View a;
                    public final DuxTextView b;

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
                                CatcherTrace.reportThrowable(e, "c.b.lo.pd.groupondetail.v.SimpleContentView", "com_bytedance_locallife_pdp_groupondetail_view_SimpleContentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    public final void setVO(C2181708Zw vo) {
                        int i;
                        Intrinsics.checkNotNullParameter(vo, "vo");
                        View view = this.a;
                        if (Intrinsics.areEqual(vo.LJ(), Boolean.TRUE)) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        view.setVisibility(i);
                        this.b.setText(vo.LIZLLL());
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2190, this, true);
                        setOrientation(0);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ei5);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.dot)");
                        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                        Double dValueOf = Double.valueOf(3.5d);
                        layoutParams.width = C2182508a4.LIZJ(C1906080zal.LIZIZ(dValueOf));
                        layoutParams.height = C2182508a4.LIZJ(C1906080zal.LIZIZ(dValueOf));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.content)");
                        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        this.b = duxTextView;
                        C2182508a4.LJ(duxTextView, 13.0f);
                    }
                };
                r13.setVO(c2181708ZwLIZLLL);
                return r13;
            }
            return null;
        }
        int type5 = CommonContentVOType.TYPE_5.getType();
        if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == type5) {
            C2182308a2 c2182308a2LJ = c2182908a8.LJ();
            if (c2182308a2LJ != null) {
                C2182208a1 c2182208a1 = new C2182208a1(context);
                c2182208a1.setVO(c2182308a2LJ);
                return c2182208a1;
            }
            return null;
        }
        int type6 = CommonContentVOType.TYPE_6.getType();
        if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == type6) {
            C2183008a9 c2183008a9LJFF = c2182908a8.LJFF();
            if (c2183008a9LJFF != null) {
                ?? r14 = new LinearLayout(context) { // from class: X.08a5
                    public final DuxTextView a;
                    public final DuxTextView b;
                    public final DuxTextView c;
                    public final DuxTextView d;
                    public final LinearLayout e;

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
                                CatcherTrace.reportThrowable(e, "c.b.lo.pd.groupondetail.v.StructContentViewWithBorder", "com_bytedance_locallife_pdp_groupondetail_view_StructContentViewWithBorder_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2196, this, true);
                        setOrientation(1);
                        setBackgroundResource(R.drawable.__res_0x7f084284);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.title)");
                        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        this.a = duxTextView;
                        C2182508a4.LJ(duxTextView, 14.0f);
                        C2182508a4.LJFF(duxTextView, LivePhotoEditExperiments.DEFAULT);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3ti_res_0x7f0ac171);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.unit)");
                        DuxTextView duxTextView2 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        this.b = duxTextView2;
                        C2182508a4.LJFF(duxTextView2, LivePhotoEditExperiments.DEFAULT);
                        C2182508a4.LJ(duxTextView2, 11.0f);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.umr);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.price_prefix)");
                        DuxTextView duxTextView3 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        this.c = duxTextView3;
                        C2182508a4.LJFF(duxTextView3, LivePhotoEditExperiments.DEFAULT);
                        C2182508a4.LJ(duxTextView3, 12.0f);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qgn);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(R.id.price)");
                        DuxTextView duxTextView4 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                        this.d = duxTextView4;
                        C2182508a4.LJFF(duxTextView4, LivePhotoEditExperiments.DEFAULT);
                        C2182508a4.LJ(duxTextView4, 15.0f);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(R.id.container)");
                        this.e = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                    }

                    public final void setVO(C2183008a9 vo) {
                        int iIntValue;
                        int iIntValue2;
                        Integer numLIZIZ;
                        Integer numLIZJ;
                        Intrinsics.checkNotNullParameter(vo, "vo");
                        this.a.setText(vo.LJI());
                        this.b.setText(vo.LJII());
                        if (TextUtils.isEmpty(vo.LJFF())) {
                            this.c.setVisibility(8);
                            this.d.setVisibility(8);
                        } else {
                            this.c.setVisibility(0);
                            this.d.setVisibility(0);
                            this.c.setText(vo.LJ());
                            this.d.setText(vo.LJFF());
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.e);
                        List<C2182908a8> listLIZLLL = vo.LIZLLL();
                        if (listLIZLLL != null) {
                            for (C2182908a8 c2182908a82 : listLIZLLL) {
                                Context context2 = getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "context");
                                View viewLIZ = C2182508a4.LIZ(c2182908a82, context2);
                                if (viewLIZ != null) {
                                    LinearLayout linearLayout = this.e;
                                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                                    C2184208aL c2184208aLLIZLLL = C2182508a4.LIZLLL(c2182908a82);
                                    if (c2184208aLLIZLLL != null && (numLIZJ = c2184208aLLIZLLL.LIZJ()) != null) {
                                        iIntValue = numLIZJ.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    int iLIZIZ = C1906080zal.LIZIZ(Integer.valueOf(iIntValue));
                                    C2184208aL c2184208aLLIZLLL2 = C2182508a4.LIZLLL(c2182908a82);
                                    if (c2184208aLLIZLLL2 != null && (numLIZIZ = c2184208aLLIZLLL2.LIZIZ()) != null) {
                                        iIntValue2 = numLIZIZ.intValue();
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    layoutParams.setMargins(0, iLIZIZ, 0, C1906080zal.LIZIZ(Integer.valueOf(iIntValue2)));
                                    linearLayout.addView(viewLIZ, layoutParams);
                                }
                            }
                        }
                    }
                };
                r14.setVO(c2183008a9LJFF);
                return r14;
            }
            return null;
        }
        int type7 = CommonContentVOType.TYPE_7.getType();
        if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == type7) {
            C2181308Zs c2181308ZsLJI = c2182908a8.LJI();
            if (c2181308ZsLJI != null) {
                ?? r15 = new LinearLayout(context) { // from class: X.08Zr
                    public final SpaceBetweenText a;
                    public final LinearLayout b;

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
                                CatcherTrace.reportThrowable(e, "c.b.lo.pd.groupondetail.v.StructContentInBorderView", "com_bytedance_locallife_pdp_groupondetail_view_StructContentInBorderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2194, this, true);
                        setOrientation(0);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.title)");
                        SpaceBetweenText spaceBetweenText = (SpaceBetweenText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        this.a = spaceBetweenText;
                        ViewGroup.LayoutParams layoutParams = spaceBetweenText.getLayoutParams();
                        layoutParams.width = C2182508a4.LIZJ(C1906080zal.LIZIZ(Float.valueOf(54 * HostServiceUtilsKt.LJIL().getCurrentFontScale())));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(spaceBetweenText, layoutParams);
                        C2182508a4.LJ(spaceBetweenText, 13.0f);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0bs_res_0x7f0aabaa);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.step_container)");
                        this.b = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r4v0, types: [X.08Zq, android.view.View] */
                    public final void setVO(C2181308Zs vo) {
                        int iLIZIZ;
                        Intrinsics.checkNotNullParameter(vo, "vo");
                        this.a.setText(vo.LJFF());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.b);
                        List<C01Q4> listLJ = vo.LJ();
                        if (listLJ != null) {
                            int i = 0;
                            for (Object obj : listLJ) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                C01Q4 c01q4 = (C01Q4) obj;
                                if (Intrinsics.areEqual(vo.LIZLLL(), Boolean.TRUE)) {
                                    c01q4.LIZ = Integer.valueOf(i2);
                                } else {
                                    c01q4.LIZ = 0;
                                }
                                Context context2 = getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "context");
                                ?? r4 = new LinearLayout(context2) { // from class: X.08Zq
                                    public final DuxTextView a;
                                    public final DuxTextView b;
                                    public final LinearLayout c;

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
                                                CatcherTrace.reportThrowable(e, "c.b.lo.pd.groupondetail.v.SingleStepView", "com_bytedance_locallife_pdp_groupondetail_view_SingleStepView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                            return zBooleanValue;
                                        }
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(context2, null, 0);
                                        Intrinsics.checkNotNullParameter(context2, "context");
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context2), R.layout.__res_0x7f0d2192, this, true);
                                        setOrientation(1);
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y12);
                                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.step)");
                                        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                        this.a = duxTextView;
                                        ViewGroup.LayoutParams layoutParams = duxTextView.getLayoutParams();
                                        layoutParams.width = C2182508a4.LIZJ(C1906080zal.LIZIZ(12));
                                        layoutParams.height = C2182508a4.LIZJ(C1906080zal.LIZIZ(12));
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
                                        C2182508a4.LJ(duxTextView, 7.0f);
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content);
                                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.content)");
                                        DuxTextView duxTextView2 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                        this.b = duxTextView2;
                                        C2182508a4.LJ(duxTextView2, 13.0f);
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fv_);
                                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.desc_container)");
                                        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                                        this.c = linearLayout;
                                        linearLayout.setPadding(C2182508a4.LIZJ(C1906080zal.LIZIZ(12)) + C1906080zal.LIZIZ(6), 0, 0, 0);
                                    }

                                    public final void setVO(C01Q4 vo2) {
                                        Intrinsics.checkNotNullParameter(vo2, "vo");
                                        Integer num = vo2.LIZ;
                                        if (num != null && num.intValue() > 0) {
                                            this.a.setVisibility(0);
                                            this.a.setText(String.valueOf(vo2.LIZ));
                                        } else {
                                            this.a.setVisibility(8);
                                        }
                                        this.b.setText(vo2.LIZ());
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.c);
                                        List<String> listLIZIZ = vo2.LIZIZ();
                                        if (listLIZIZ != null) {
                                            for (String str : listLIZIZ) {
                                                Context context3 = getContext();
                                                Intrinsics.checkNotNullExpressionValue(context3, "context");
                                                DuxTextView duxTextView = new DuxTextView(context3, null, 0);
                                                duxTextView.setText(str);
                                                C2182508a4.LJ(duxTextView, 11.0f);
                                                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
                                                LinearLayout linearLayout = this.c;
                                                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                                                layoutParams.setMargins(0, C1906080zal.LIZIZ(2), 0, 0);
                                                linearLayout.addView(duxTextView, layoutParams);
                                            }
                                        }
                                    }
                                };
                                r4.setVO(c01q4);
                                LinearLayout linearLayout = this.b;
                                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                                if (i == 0) {
                                    iLIZIZ = 0;
                                } else {
                                    iLIZIZ = C1906080zal.LIZIZ(6);
                                }
                                layoutParams.setMargins(0, iLIZIZ, 0, 0);
                                linearLayout.addView((View) r4, layoutParams);
                                i = i2;
                            }
                        }
                    }
                };
                r15.setVO(c2181308ZsLJI);
                return r15;
            }
            return null;
        }
        int type8 = CommonContentVOType.TYPE_8.getType();
        if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == type8 && (c2182108a0LJII = c2182908a8.LJII()) != null) {
            ?? r16 = new LinearLayout(context) { // from class: X.08Zz
                public final View a;
                public final DuxTextView b;
                public final FrameLayout c;
                public final DuxTextView d;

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
                            CatcherTrace.reportThrowable(e, "c.b.lo.pd.groupondetail.v.HalfScreenTagView", "com_bytedance_locallife_pdp_groupondetail_view_HalfScreenTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                public final void setVO(C2182108a0 vo) {
                    Intrinsics.checkNotNullParameter(vo, "vo");
                    this.b.setText(vo.LIZLLL());
                    if (TextUtils.isEmpty(vo.LJ())) {
                        this.c.setVisibility(8);
                        return;
                    }
                    this.d.setText(vo.LJ());
                    TextPaint paint = this.d.getPaint();
                    if (paint != null) {
                        if (paint.measureText(vo.LJ()) > 0.0f) {
                            int iLIZJ = C2182508a4.LIZJ(C1906080zal.LIZIZ(Double.valueOf(12.5d)));
                            this.b.setMaxWidth(MathKt__MathJVMKt.roundToInt(((C305480BrT.LIZJ() - C1906080zal.LIZIZ(48)) - iLIZJ) - (r4 + C1906080zal.LIZIZ(8))) - 1);
                        }
                    }
                    this.c.setVisibility(0);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, null, 0);
                    Intrinsics.checkNotNullParameter(context, "context");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d218d, this, true);
                    setOrientation(0);
                    setGravity(16);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ei5);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.dot)");
                    this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Double dValueOf = Double.valueOf(3.5d);
                    layoutParams.width = C2182508a4.LIZJ(C1906080zal.LIZIZ(dValueOf));
                    layoutParams.height = C2182508a4.LIZJ(C1906080zal.LIZIZ(dValueOf));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.content)");
                    DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    this.b = duxTextView;
                    C2182508a4.LJ(duxTextView, 13.0f);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u6z);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.tag_container)");
                    FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    this.c = frameLayout;
                    ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                    layoutParams2.height = C2182508a4.LIZJ(C1906080zal.LIZIZ(16));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u_o);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(R.id.tag)");
                    DuxTextView duxTextView2 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                    this.d = duxTextView2;
                    C2182508a4.LJ(duxTextView2, 10.0f);
                }
            };
            r16.setVO(c2182108a0LJII);
            return r16;
        }
        return null;
    }
}
