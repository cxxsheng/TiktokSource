package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08a1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2182208a1 extends LinearLayout {
    public final View a;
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
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.groupondetail.v.ContentViewWithUnit", "com_bytedance_locallife_pdp_groupondetail_view_ContentViewWithUnit_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2182208a1(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d218c, this, true);
        setOrientation(0);
        setGravity(48);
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
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = duxTextView;
        C2182508a4.LJ(duxTextView, 13.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3ti_res_0x7f0ac171);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.unit)");
        DuxTextView duxTextView2 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = duxTextView2;
        C2182508a4.LJ(duxTextView2, 11.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qgn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(R.id.price)");
        DuxTextView duxTextView3 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.d = duxTextView3;
        C2182508a4.LJ(duxTextView3, 13.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fv_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(R.id.desc_container)");
        this.e = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }

    public final void setVO(final C2182308a2 vo) {
        Intrinsics.checkNotNullParameter(vo, "vo");
        if (TextUtils.isEmpty(vo.LJI())) {
            this.b.setText(vo.LJII());
        } else {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) vo.LJI());
            lightenImageRequestBuilderLoad.with(getContext());
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.08a3
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    this.a.b.setText(vo.LJII());
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    ImageSpan imageSpan;
                    int length;
                    if (bitmap != null) {
                        C2182208a1 c2182208a1 = this.a;
                        C2182308a2 c2182308a2 = vo;
                        int length2 = 0;
                        if (Build.VERSION.SDK_INT >= 29) {
                            imageSpan = new ImageSpan(c2182208a1.getContext(), bitmap, 2);
                        } else {
                            imageSpan = new ImageSpan(c2182208a1.getContext(), bitmap, 0);
                        }
                        imageSpan.getDrawable().setBounds(0, 0, (bitmap.getWidth() * C2182508a4.LIZJ(C1906080zal.LIZIZ(16))) / bitmap.getHeight(), C2182508a4.LIZJ(C1906080zal.LIZIZ(16)));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c2182308a2.LJII());
                        sb.append(" X");
                        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                        String strLJII = c2182308a2.LJII();
                        if (strLJII != null) {
                            length = strLJII.length();
                        } else {
                            length = 0;
                        }
                        int i = length + 1;
                        String strLJII2 = c2182308a2.LJII();
                        if (strLJII2 != null) {
                            length2 = strLJII2.length();
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, imageSpan, i, length2 + 2, 17);
                        c2182208a1.b.setText(spannableString);
                    }
                }
            });
        }
        if (TextUtils.isEmpty(vo.LJIIIIZZ())) {
            this.c.setVisibility(8);
        } else {
            this.c.setVisibility(0);
            this.c.setText(vo.LJIIIIZZ());
        }
        if (TextUtils.isEmpty(vo.LJFF())) {
            this.d.setVisibility(8);
        } else {
            this.d.setVisibility(0);
            DuxTextView duxTextView = this.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(vo.LJ());
            sb.append(vo.LJFF());
            duxTextView.setText(StringBuilderCache.release(sb));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.e);
        List<String> listLIZLLL = vo.LIZLLL();
        if (listLIZLLL != null) {
            for (String str : listLIZLLL) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                DuxTextView duxTextView2 = new DuxTextView(context, null, 0);
                duxTextView2.setText(str);
                C2182508a4.LJ(duxTextView2, 11.0f);
                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
                this.e.addView(duxTextView2);
            }
        }
    }
}
