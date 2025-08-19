package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OK7, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OK7 extends LinearLayout implements TickListener {
    public static final /* synthetic */ int k = 0;
    public final InterfaceC622650ONo a;
    public final ECDraweeView b;
    public final TextView c;
    public C0OK9 d;
    public boolean e;
    public boolean f;
    public long g;
    public final Paint h;
    public final RectF i;
    public Function0<Unit> j;

    public final InterfaceC622650ONo getAbility() {
        return this.a;
    }

    private final long getCurrentMillis() {
        return SystemClock.elapsedRealtime();
    }

    public final boolean LIZIZ() {
        if (this.d == null || getCountDownSeconds() > 10) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final long getCountDownSeconds() {
        /*
            r12 = this;
            X.0OK9 r0 = r12.d
            if (r0 == 0) goto L37
            X.0OK8 r0 = r0.LIZIZ()
            if (r0 == 0) goto L37
            X.0ONo r5 = r12.a
            if (r5 == 0) goto L37
            long r6 = r0.LIZJ()
            long r8 = r0.LIZ()
            boolean r10 = r12.f
            long r0 = r12.g
            r3 = 3
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 != 0) goto L35
            r11 = 1
        L21:
            java.lang.Long r0 = r5.LJ(r6, r8, r10, r11)
            if (r0 == 0) goto L37
            long r2 = r0.longValue()
        L2b:
            long r0 = r12.getCurrentMillis()
            long r2 = r2 - r0
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 / r0
            return r2
        L35:
            r11 = 0
            goto L21
        L37:
            r2 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OK7.getCountDownSeconds():long");
    }

    private final String getCountDownText() {
        C0OK8 c0ok8LIZIZ;
        InterfaceC622650ONo interfaceC622650ONo;
        boolean z;
        C0OK9 c0ok9;
        C0OK8 c0ok8LIZIZ2;
        String strValueOf;
        String strValueOf2;
        C0OK9 c0ok92 = this.d;
        if (c0ok92 != null && (c0ok8LIZIZ = c0ok92.LIZIZ()) != null && (interfaceC622650ONo = this.a) != null) {
            long jLIZJ = c0ok8LIZIZ.LIZJ();
            long jLIZ = c0ok8LIZIZ.LIZ();
            boolean z2 = this.f;
            if (this.g == 3) {
                z = true;
            } else {
                z = false;
            }
            Long lLJ = interfaceC622650ONo.LJ(jLIZJ, jLIZ, z2, z);
            if (lLJ != null) {
                long jLongValue = lLJ.longValue() - getCurrentMillis();
                if (jLongValue >= 1000 && (c0ok9 = this.d) != null && (c0ok8LIZIZ2 = c0ok9.LIZIZ()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    String strLIZIZ = c0ok8LIZIZ2.LIZIZ();
                    String str = "";
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    sb.append(strLIZIZ);
                    long j = jLongValue / 1000;
                    long j2 = 60;
                    long j3 = j % j2;
                    long j4 = j / j2;
                    StringBuilder sb2 = StringBuilderCache.get();
                    if (j4 < 10) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append('0');
                        sb3.append(j4);
                        strValueOf = StringBuilderCache.release(sb3);
                    } else {
                        strValueOf = String.valueOf(j4);
                    }
                    sb2.append(strValueOf);
                    sb2.append(':');
                    if (j3 < 10) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append('0');
                        sb4.append(j3);
                        strValueOf2 = StringBuilderCache.release(sb4);
                    } else {
                        strValueOf2 = String.valueOf(j3);
                    }
                    sb2.append(strValueOf2);
                    sb.append(StringBuilderCache.release(sb2));
                    String strLIZLLL = c0ok8LIZIZ2.LIZLLL();
                    if (strLIZLLL != null) {
                        str = strLIZLLL;
                    }
                    sb.append(str);
                    return StringBuilderCache.release(sb);
                }
            }
        }
        return null;
    }

    public final void LIZ(C0OK9 c0ok9) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        String countDownText = getCountDownText();
        if (countDownText != null) {
            this.c.setVisibility(0);
            this.c.setText(countDownText);
            String strLIZ = c0ok9.LIZ();
            TextView textView = this.c;
            if (!this.e && strLIZ != null) {
                if (LIZIZ()) {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -52412;
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
                }
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
            }
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            return;
        }
        this.c.setVisibility(8);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.inf7.w.TagIVAndCountdownLayout", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_info_widget_TagIVAndCountdownLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0046 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(java.lang.Long r17) {
        /*
            r16 = this;
            r1 = r16
            if (r17 == 0) goto L4c
            long r7 = r17.longValue()
        L8:
            X.0OK9 r0 = r1.d
            r6 = 0
            if (r0 == 0) goto L51
            X.0OK8 r0 = r0.LIZIZ()
            if (r0 == 0) goto L51
            X.0OK9 r0 = r1.d
            r5 = 1
            if (r0 == 0) goto L49
            X.0OK8 r0 = r0.LIZIZ()
            if (r0 == 0) goto L49
            X.0ONo r9 = r1.a
            if (r9 == 0) goto L49
            long r10 = r0.LIZJ()
            long r12 = r0.LIZ()
            boolean r14 = r1.f
            long r1 = r1.g
            r3 = 3
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L47
            r15 = 1
        L35:
            java.lang.Long r0 = r9.LJ(r10, r12, r14, r15)
            if (r0 == 0) goto L49
            long r3 = r0.longValue()
        L3f:
            long r3 = r3 - r7
            r1 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L51
            return r5
        L47:
            r15 = 0
            goto L35
        L49:
            r3 = 0
            goto L3f
        L4c:
            long r7 = r1.getCurrentMillis()
            goto L8
        L51:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OK7.LIZJ(java.lang.Long):boolean");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.c.getVisibility() == 0) {
            Paint paint = this.h;
            if (this.b.getVisibility() == 8) {
                i = 855638016;
            } else if (this.e) {
                if (LIZIZ()) {
                    i = 1476342596;
                } else {
                    i = 1459617792;
                }
            } else if (LIZIZ()) {
                i = 234491406;
            } else {
                i = 135665699;
            }
            paint.setColor(i);
            float fDip2Px = UIUtils.dip2Px(getContext(), 4.0f);
            this.i.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawRoundRect(this.i, fDip2Px, fDip2Px, this.h);
        }
    }

    @Override // com.bytedance.android.shopping.api.common.TickListener
    public final boolean onTick(long j) throws JSONException {
        long j2;
        if (LIZJ(Long.valueOf(j))) {
            C0OK9 c0ok9 = this.d;
            if (c0ok9 != null) {
                LIZ(c0ok9);
                if (getCountDownSeconds() == 10 && this.g != 3) {
                    ECMegaUrlDataUtils eCMegaUrlDataUtils = ECMegaUrlDataUtils.INSTANCE;
                    JSONObject megaObjectById = eCMegaUrlDataUtils.getMegaObjectById("ecom_auction_toast_timestamp");
                    if (megaObjectById != null) {
                        j2 = JSONObjectProtectorUtils.getLong(megaObjectById, "timestamp");
                    } else {
                        j2 = 0;
                    }
                    if (System.currentTimeMillis() - j2 > 2000) {
                        Context context = getContext();
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, PluginResourcesKt.string(context2, R.string.__res_0x7f1182a2), 0));
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("timestamp", System.currentTimeMillis());
                        eCMegaUrlDataUtils.setMegaObjectById("ecom_auction_toast_timestamp", jSONObject);
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        C0OK9 c0ok92 = this.d;
        if (c0ok92 != null) {
            LIZ(c0ok92);
        }
        Function0<Unit> function0 = this.j;
        if (function0 != null) {
            function0.invoke();
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OK7(Context context, InterfaceC622650ONo interfaceC622650ONo) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = interfaceC622650ONo;
        this.h = new Paint(1);
        this.i = new RectF();
        setOrientation(0);
        setWillNotDraw(false);
        ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
        this.b = eCDraweeView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, new LinearLayout.LayoutParams(-2, -1));
        eCDraweeView.setAdjustMode(1);
        eCDraweeView.setVisibility(8);
        addView(eCDraweeView);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setIncludeFontPadding(false);
        textView.setVisibility(8);
        textView.setGravity(16);
        int iDip2Px = (int) UIUtils.dip2Px(context, 4.0f);
        textView.setPadding(iDip2Px, 0, iDip2Px, 0);
        textView.setTextColor(-1);
        textView.setTextSize(1, 10.0f);
        C1879040yt9.LIZIZ(LivePhotoEditExperiments.DEFAULT, textView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, -1));
        addView(textView);
    }
}
