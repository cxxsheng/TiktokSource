package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.StringTokenizer;

/* renamed from: X.08LL, reason: invalid class name */
/* loaded from: classes45.dex */
public class C08LL extends LinearLayout {
    public final ImageView a;
    public final TextView b;
    public final View c;

    public int getLayoutResource() {
        return R.layout.__res_0x7f0d3342;
    }

    public ImageView getShareImageView() {
        return this.a;
    }

    public TextView getShareTextView() {
        return this.b;
    }

    public void setIcon(Drawable drawable) {
        this.a.setImageDrawable(drawable);
    }

    public void setIconAlpha(float f) {
        this.a.setAlpha(f);
    }

    public void setText(int i) {
        this.b.setText(i);
    }

    public void setTextAlpha(float f) {
        this.b.setAlpha(f);
    }

    public void setTextSize(float f) {
        this.b.setTextSize(f);
    }

    public void setIcon(int i) {
        this.a.setImageResource(i);
    }

    public void setTextColor(int i) {
        this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha10.v.BottomShareItem", "com_ss_android_ugc_aweme_sharer_view_BottomShareItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C08LL(Context context) {
        super(context, null, 0);
        LayoutInflater.from(context).inflate(getLayoutResource(), this);
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x0z);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x00);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b_w);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        setClipChildren(false);
        setClipToPadding(false);
        setOrientation(1);
        setGravity(1);
    }

    public void setText(String str) {
        int i;
        TextView textView = this.b;
        if (str.contains(" ")) {
            i = 2;
        } else {
            i = 1;
        }
        textView.setMaxLines(i);
        TextView textView2 = this.b;
        StringTokenizer stringTokenizer = new StringTokenizer(str, " ");
        StringBuilder sb = new StringBuilder();
        sb.append(stringTokenizer.nextToken());
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            if (strNextToken.length() >= 8) {
                sb.append(" \n");
                sb.append(strNextToken);
            } else {
                sb.append(" ");
                sb.append(strNextToken);
            }
        }
        textView2.setText(sb.toString());
    }
}
