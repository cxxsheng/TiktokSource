package X;

import android.content.Context;
import android.text.TextPaint;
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
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07MY, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07MY extends LinearLayout {
    public final TextView a;
    public final ImageView b;
    public final ImageView c;
    public String d;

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
                CatcherTrace.reportThrowable(e, "c.b.a.li.dis1.lay.opt16", "com_bytedance_android_livesdk_dislike_layout_OptionDescItemLayoutV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07MY(Context context) {
        TextPaint paint;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = "";
        View.inflate(getContext(), R.layout.__res_0x7f0d3a21, this);
        setOrientation(1);
        setGravity(17);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.desc);
        this.a = textView;
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icon);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nfe);
        if (textView != null && (paint = textView.getPaint()) != null) {
            paint.setFakeBoldText(true);
        }
        setBackgroundResource(R.drawable.__res_0x7f086357);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C1891107Mc r8) {
        /*
            r7 = this;
            java.lang.String r0 = "vo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.android.live.base.model.ImageModel r1 = r8.LJI
            r4 = 0
            if (r1 == 0) goto L14
            android.widget.ImageView r0 = r7.b
            com.bytedance.android.live.core.utils.ImageUtil.LJ(r0, r1, r4)
        Lf:
            android.widget.TextView r6 = r7.a
            if (r6 == 0) goto L3e
            goto L1e
        L14:
            android.widget.ImageView r1 = r7.b
            if (r1 == 0) goto Lf
            int r0 = r8.LIZ
            r1.setImageResource(r0)
            goto Lf
        L1e:
            android.content.Context r0 = r7.getContext()     // Catch: java.lang.Exception -> L2d
            android.content.res.Resources r1 = r0.getResources()     // Catch: java.lang.Exception -> L2d
            int r0 = r8.LIZIZ     // Catch: java.lang.Exception -> L2d
            java.lang.CharSequence r0 = r1.getText(r0)     // Catch: java.lang.Exception -> L2d
            goto L3b
        L2d:
            r5 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.dis1.lay.opt16"
            java.lang.String r0 = "u"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r3, r2)
            java.lang.String r0 = ""
        L3b:
            r6.setText(r0)
        L3e:
            java.lang.String r0 = r8.LIZJ
            if (r0 == 0) goto L51
            int r0 = r0.length()
            if (r0 <= 0) goto L51
            android.widget.TextView r1 = r7.a
            if (r1 == 0) goto L51
            java.lang.String r0 = r8.LIZJ
            r1.setText(r0)
        L51:
            android.widget.TextView r0 = r7.a
            if (r0 == 0) goto L91
            java.lang.CharSequence r0 = r0.getText()
            if (r0 == 0) goto L91
            java.lang.String r3 = r0.toString()
            if (r3 == 0) goto L91
            boolean r0 = r8.LJFF
            if (r0 != 0) goto L80
            boolean r0 = r8.LIZLLL
            if (r0 == 0) goto L92
            com.bytedance.android.livesdk.sharedpref.PluginProperty r2 = new com.bytedance.android.livesdk.sharedpref.PluginProperty
            java.lang.String r0 = "long_press_dot_"
            java.lang.String r0 = r0.concat(r3)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r2.<init>(r0, r1)
            java.lang.Object r0 = r2.LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L92
        L80:
            android.widget.ImageView r0 = r7.c
            if (r0 == 0) goto L87
            r0.setVisibility(r4)
        L87:
            r7.d = r3
        L89:
            boolean r0 = r8.LJ
            if (r0 == 0) goto L91
            r0 = 4
            r7.setVisibility(r0)
        L91:
            return
        L92:
            android.widget.ImageView r1 = r7.c
            if (r1 == 0) goto L89
            r0 = 8
            r1.setVisibility(r0)
            goto L89
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07MY.LIZ(X.07Mc):void");
    }
}
