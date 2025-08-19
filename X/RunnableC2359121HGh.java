package X;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1HGh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class RunnableC2359121HGh implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ TextView a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ View c;
    public final /* synthetic */ LinearLayout d;
    public final /* synthetic */ TextView e;
    public final /* synthetic */ ScrollView f;

    @Override // java.lang.Runnable
    public final void run() {
        TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.1HGg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iPx2dip = UIUtils.px2dip(this.a.b, r0.c.getMeasuredHeight());
                int iPx2dip2 = UIUtils.px2dip(this.a.b, r0.d.getMeasuredHeight());
                int lineCount = this.a.e.getLineCount();
                int lineCount2 = this.a.a.getLineCount();
                if (lineCount >= 1) {
                    if (lineCount2 == 0) {
                        ScrollView scrollView = this.a.f;
                        scrollView.setPadding(scrollView.getPaddingLeft(), 0, this.a.f.getPaddingRight(), this.a.f.getPaddingBottom());
                        int iPx2dip3 = ((iPx2dip - iPx2dip2) - UIUtils.px2dip(this.a.b, (r0.e.getMeasuredHeight() - this.a.e.getPaddingTop()) - this.a.e.getPaddingBottom())) / 2;
                        TextView textView = this.a.e;
                        float f = iPx2dip3;
                        textView.setPadding(textView.getPaddingLeft(), (int) UIUtils.dip2Px(this.a.b, f), this.a.e.getPaddingRight(), (int) UIUtils.dip2Px(this.a.b, f));
                        return;
                    }
                    return;
                }
                if (lineCount != 0) {
                    return;
                }
                if (lineCount2 != 1 && lineCount2 != 2) {
                    return;
                }
                ScrollView scrollView2 = this.a.f;
                scrollView2.setPadding(scrollView2.getPaddingLeft(), 0, this.a.f.getPaddingRight(), this.a.f.getPaddingBottom());
                int iPx2dip4 = ((iPx2dip - iPx2dip2) - UIUtils.px2dip(this.a.b, (r0.a.getMeasuredHeight() - this.a.a.getPaddingTop()) - this.a.a.getPaddingBottom())) / 2;
                TextView textView2 = this.a.a;
                float f2 = iPx2dip4;
                textView2.setPadding(textView2.getPaddingLeft(), (int) UIUtils.dip2Px(this.a.b, f2), this.a.a.getPaddingRight(), (int) UIUtils.dip2Px(this.a.b, f2));
            }
        });
    }

    public RunnableC2359121HGh(TextView textView, Context context, View view, LinearLayout linearLayout, TextView textView2, ScrollView scrollView) {
        this.a = textView;
        this.b = context;
        this.c = view;
        this.d = linearLayout;
        this.e = textView2;
        this.f = scrollView;
    }
}
