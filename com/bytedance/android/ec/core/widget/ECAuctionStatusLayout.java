package com.bytedance.android.ec.core.widget;

import X.C0XNL;
import X.C1879040yt9;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.response.ECPromotionAuctionInfo;
import com.bytedance.android.ec.model.utils.ECTimeUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.common.TickListener;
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

/* loaded from: classes7.dex */
public final class ECAuctionStatusLayout extends LinearLayout implements TickListener {
    public final ImageView a;
    public final TextView b;
    public ECPromotionAuctionInfo c;
    public boolean d;
    public final Paint e;
    public final RectF f;
    public Function0<Unit> g;
    public long h;

    private final long getCurrentMillis() {
        return SystemClock.elapsedRealtime();
    }

    private final long getCountDownSeconds() {
        return (this.h - getCurrentMillis()) / 1000;
    }

    public final boolean LIZJ() {
        if (this.c == null || getCountDownSeconds() > 10) {
            return false;
        }
        return true;
    }

    private final String getCountDownText() {
        long currentMillis = this.h - getCurrentMillis();
        if (currentMillis < 1000) {
            return null;
        }
        if (this.d) {
            return LIZIZ(currentMillis);
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return PluginResourcesKt.string(context, R.string.__res_0x7f11829d, LIZIZ(currentMillis));
    }

    public final boolean LIZLLL(Long l) {
        long currentMillis;
        if (l != null) {
            currentMillis = l.longValue();
        } else {
            currentMillis = getCurrentMillis();
        }
        ECPromotionAuctionInfo eCPromotionAuctionInfo = this.c;
        if (eCPromotionAuctionInfo != null) {
            this.h = ECTimeUtil.INSTANCE.convertServerToLocalTimeSinceBoot(eCPromotionAuctionInfo.getEndTime());
            Integer status = eCPromotionAuctionInfo.getStatus();
            if (status != null && status.intValue() == 2 && this.h - currentMillis >= 1000) {
                return true;
            }
            return false;
        }
        return false;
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.ECAuctionStatusLayout", "com_bytedance_android_ec_core_widget_ECAuctionStatusLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final boolean updateAuctionStateIfNeed(ECPromotionAuctionInfo auctionInfo) {
        Intrinsics.checkNotNullParameter(auctionInfo, "auctionInfo");
        Integer status = auctionInfo.getStatus();
        if (status != null && status.intValue() == 2 && auctionInfo.getBizId() == 1) {
            auctionInfo.setStatus(6);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            auctionInfo.setButtonLabel(PluginResourcesKt.string(context, R.string.__res_0x7f11829e));
            return true;
        }
        return false;
    }

    public final String LIZIZ(long j) {
        String strValueOf;
        String strValueOf2;
        long j2 = j / 1000;
        long j3 = 60;
        long j4 = j2 % j3;
        long j5 = j2 / j3;
        StringBuilder sb = StringBuilderCache.get();
        if (j5 < 10) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('0');
            sb2.append(j5);
            strValueOf = StringBuilderCache.release(sb2);
        } else {
            strValueOf = String.valueOf(j5);
        }
        sb.append(strValueOf);
        sb.append(':');
        if (j4 < 10) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('0');
            sb3.append(j4);
            strValueOf2 = StringBuilderCache.release(sb3);
        } else {
            strValueOf2 = String.valueOf(j4);
        }
        sb.append(strValueOf2);
        return StringBuilderCache.release(sb);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.b.getVisibility() == 0) {
            Paint paint = this.e;
            if (this.a.getVisibility() == 8) {
                i = 855638016;
            } else if (this.d) {
                if (LIZJ()) {
                    i = 1476342596;
                } else {
                    i = 1459617792;
                }
            } else if (LIZJ()) {
                i = 234491406;
            } else {
                i = 135665699;
            }
            paint.setColor(i);
            float fDip2Px = UIUtils.dip2Px(getContext(), 4.0f);
            this.f.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawRoundRect(this.f, fDip2Px, fDip2Px, this.e);
        }
    }

    @Override // com.bytedance.android.shopping.api.common.TickListener
    public final boolean onTick(long j) throws JSONException {
        long j2;
        if (LIZLLL(Long.valueOf(j))) {
            ECPromotionAuctionInfo eCPromotionAuctionInfo = this.c;
            if (eCPromotionAuctionInfo != null) {
                LIZ(eCPromotionAuctionInfo);
                if (getCountDownSeconds() == 10) {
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
        ECPromotionAuctionInfo eCPromotionAuctionInfo2 = this.c;
        if (eCPromotionAuctionInfo2 != null) {
            LIZ(eCPromotionAuctionInfo2);
        }
        Function0<Unit> function0 = this.g;
        if (function0 != null) {
            function0.invoke();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.ec.model.response.ECPromotionAuctionInfo r8) {
        /*
            r7 = this;
            java.lang.Integer r6 = r8.getStatus()
            r3 = 2
            r2 = 0
            r4 = 0
            if (r6 == 0) goto L66
            int r1 = r6.intValue()
            r0 = 1
            if (r1 != r0) goto L58
            r5 = 2131254037(0x7f085b15, float:1.8124793E38)
        L13:
            r1 = 8
            if (r5 == 0) goto L52
            android.widget.ImageView r0 = r7.a
            r0.setVisibility(r2)
            android.widget.ImageView r0 = r7.a
            r0.setImageResource(r5)
        L21:
            if (r4 == 0) goto L9e
            android.widget.TextView r0 = r7.b
            r0.setVisibility(r2)
            android.widget.TextView r0 = r7.b
            r0.setText(r4)
            android.widget.TextView r1 = r7.b
            boolean r0 = r7.d
            if (r0 != 0) goto L50
            java.lang.Integer r0 = r8.getStatus()
            if (r0 == 0) goto L50
            int r0 = r0.intValue()
            if (r0 != r3) goto L50
            boolean r0 = r7.LIZJ()
            if (r0 == 0) goto L4c
            r0 = -52412(0xffffffffffff3344, float:NaN)
        L48:
            r1.setTextColor(r0)
            return
        L4c:
            r0 = -2146035677(0xffffffff80161823, float:-2.02904E-39)
            goto L48
        L50:
            r0 = -1
            goto L48
        L52:
            android.widget.ImageView r0 = r7.a
            r0.setVisibility(r1)
            goto L21
        L58:
            int r0 = r6.intValue()
            if (r0 != r3) goto L66
            java.lang.String r4 = r7.getCountDownText()
            r5 = 2131254038(0x7f085b16, float:1.8124795E38)
            goto L13
        L66:
            java.lang.String r5 = "getContext(...)"
            if (r6 == 0) goto L8d
            int r1 = r6.intValue()
            r0 = 3
            if (r1 == r0) goto L8f
            int r1 = r6.intValue()
            r0 = 6
            if (r1 == r0) goto L8f
            int r1 = r6.intValue()
            r0 = 4
            if (r1 != r0) goto L8d
            android.content.Context r1 = r7.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            r0 = 2131853984(0x7f1182a0, float:1.934163E38)
            java.lang.String r4 = com.bytedance.android.ec.core.plugin.PluginResourcesKt.string(r1, r0)
        L8d:
            r5 = 0
            goto L13
        L8f:
            android.content.Context r1 = r7.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            r0 = 2131853983(0x7f11829f, float:1.9341628E38)
            java.lang.String r4 = com.bytedance.android.ec.core.plugin.PluginResourcesKt.string(r1, r0)
            goto L8d
        L9e:
            android.widget.TextView r0 = r7.b
            r0.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.widget.ECAuctionStatusLayout.LIZ(com.bytedance.android.ec.model.response.ECPromotionAuctionInfo):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECAuctionStatusLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new Paint(1);
        this.f = new RectF();
        setOrientation(0);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setAdjustViewBounds(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new LinearLayout.LayoutParams(-2, -1));
        addView(imageView);
        TextView textView = new TextView(context);
        this.b = textView;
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

    public final void bind(boolean z, ECPromotionAuctionInfo auctionInfo, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(auctionInfo, "auctionInfo");
        this.d = z;
        this.g = function0;
        this.c = auctionInfo;
        this.h = ECTimeUtil.INSTANCE.convertServerToLocalTimeSinceBoot(auctionInfo.getEndTime());
        LIZ(auctionInfo);
    }
}
