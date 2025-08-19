package Y;

import X.C05LQ;
import Y.ARunnableS341S0100000_2;
import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.scrollablelayout.ScrollableLayout;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class ARunnableS0S0800000_2 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS0S0800000_2 aRunnableS0S0800000_2) {
        final TextView textView = (TextView) aRunnableS0S0800000_2.l0;
        final SpannableString spannableString = (SpannableString) aRunnableS0S0800000_2.l1;
        final TextView textView2 = (TextView) aRunnableS0S0800000_2.l2;
        final ImageView imageView = (ImageView) aRunnableS0S0800000_2.l3;
        View view = (View) aRunnableS0S0800000_2.l4;
        final ViewGroup viewGroup = (ViewGroup) aRunnableS0S0800000_2.l5;
        final SpannableString spannableString2 = (SpannableString) aRunnableS0S0800000_2.l6;
        final Challenge challenge = (Challenge) aRunnableS0S0800000_2.l7;
        int height = textView.getHeight();
        C05LQ.LIZ.getClass();
        if (height == C05LQ.LIZ(textView, spannableString).LIZIZ.intValue()) {
            textView.setText(spannableString);
            textView2.setVisibility(8);
            imageView.setVisibility(8);
        } else {
            imageView.setSelected(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(imageView, 1541));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(imageView, 1539));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: X.05nt
                public final /* synthetic */ boolean f = false;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i;
                    ImageView imageView2 = imageView;
                    View view3 = viewGroup;
                    TextView textView3 = textView;
                    SpannableString spannableString3 = spannableString2;
                    Challenge challenge2 = challenge;
                    boolean z = this.f;
                    SpannableString spannableString4 = spannableString;
                    TextView textView4 = textView2;
                    boolean zIsSelected = imageView2.isSelected();
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                    if (!zIsSelected) {
                        textView3.setText(C0XWC.LIZ(textView3.getContext(), spannableString3.toString(), challenge2.getCid(), challenge2.getChallengeName()));
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView3, ViewOnTouchListenerC1212490hY4.LIZ());
                        imageView2.setImageResource(R.drawable.__res_0x7f084244);
                        if (z) {
                            marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(imageView2.getContext(), 20.0f);
                        } else {
                            marginLayoutParams.topMargin = (int) imageView2.getResources().getDimension(R.dimen.__res_0x7f070257);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
                    } else {
                        textView3.setText(spannableString4);
                        imageView2.setImageResource(R.drawable.__res_0x7f084243);
                        if (z) {
                            marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(imageView2.getContext(), 12.0f);
                        } else {
                            marginLayoutParams.topMargin = (int) UIUtils.dip2Px(imageView2.getContext(), 0.0f);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
                    }
                    Context context = textView3.getContext();
                    if (zIsSelected) {
                        i = R.string.__res_0x7f11314c;
                    } else {
                        i = R.string.__res_0x7f112c77;
                    }
                    textView4.setText(context.getString(i));
                    imageView2.setSelected(!zIsSelected);
                    if (!zIsSelected) {
                        while ((view3 instanceof View) && (view3.getParent() instanceof View)) {
                            view3 = (View) view3.getParent();
                            if (view3 instanceof ScrollableLayout) {
                                break;
                            }
                        }
                        if (view3 instanceof ScrollableLayout) {
                            ((ScrollableLayout) view3).scrollTo(0, 0);
                        }
                    }
                }
            });
        }
    }

    public static final void run$1(ARunnableS0S0800000_2 aRunnableS0S0800000_2) {
        int iIntValue;
        final TextView textView = (TextView) aRunnableS0S0800000_2.l0;
        final SpannableString spannableString = (SpannableString) aRunnableS0S0800000_2.l1;
        final TextView textView2 = (TextView) aRunnableS0S0800000_2.l2;
        final ImageView imageView = (ImageView) aRunnableS0S0800000_2.l3;
        View view = (View) aRunnableS0S0800000_2.l4;
        final ViewGroup viewGroup = (ViewGroup) aRunnableS0S0800000_2.l5;
        final SpannableString spannableString2 = (SpannableString) aRunnableS0S0800000_2.l6;
        final Challenge challenge = (Challenge) aRunnableS0S0800000_2.l7;
        int height = textView.getHeight();
        C05LQ.LIZ.getClass();
        Integer num = C05LQ.LIZ(textView, spannableString).LIZIZ;
        if (num == null) {
            iIntValue = 0;
        } else {
            iIntValue = num.intValue();
        }
        if (height == iIntValue) {
            textView.setText(spannableString);
            textView2.setVisibility(8);
            imageView.setVisibility(8);
        } else {
            imageView.setSelected(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(imageView, 4530));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(imageView, 4529));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: X.05pD
                public final /* synthetic */ boolean f = false;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i;
                    ImageView imageView2 = imageView;
                    View view3 = viewGroup;
                    TextView textView3 = textView;
                    SpannableString spannableString3 = spannableString2;
                    Challenge challenge2 = challenge;
                    boolean z = this.f;
                    SpannableString spannableString4 = spannableString;
                    TextView textView4 = textView2;
                    boolean zIsSelected = imageView2.isSelected();
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view3.getLayoutParams();
                    if (!zIsSelected) {
                        textView3.setText(C0XWD.LIZ(textView3.getContext(), spannableString3.toString(), challenge2.getCid(), challenge2.getChallengeName()));
                        if (ViewOnTouchListenerC1212480hY3.a == null) {
                            ViewOnTouchListenerC1212480hY3.a = new ViewOnTouchListenerC1212480hY3();
                        }
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView3, ViewOnTouchListenerC1212480hY3.a);
                        imageView2.setImageResource(R.drawable.__res_0x7f0856e9);
                        if (z) {
                            layoutParams.bottomMargin = (int) UIUtils.dip2Px(imageView2.getContext(), 20.0f);
                        } else {
                            layoutParams.topMargin = (int) imageView2.getResources().getDimension(R.dimen.__res_0x7f070a19);
                        }
                        layoutParams.addRule(12);
                        layoutParams.removeRule(3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                    } else {
                        textView3.setText(spannableString4);
                        imageView2.setImageResource(R.drawable.__res_0x7f0856e8);
                        if (z) {
                            layoutParams.bottomMargin = (int) UIUtils.dip2Px(imageView2.getContext(), 12.0f);
                        } else {
                            layoutParams.topMargin = (int) UIUtils.dip2Px(imageView2.getContext(), 0.0f);
                        }
                        layoutParams.addRule(3, R.id.tv_desc);
                        layoutParams.removeRule(12);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                    }
                    Context context = textView3.getContext();
                    if (zIsSelected) {
                        i = R.string.__res_0x7f11314c;
                    } else {
                        i = R.string.__res_0x7f112c77;
                    }
                    textView4.setText(context.getString(i));
                    imageView2.setSelected(!zIsSelected);
                    if (!zIsSelected) {
                        while ((view3 instanceof View) && (view3.getParent() instanceof View)) {
                            view3 = (View) view3.getParent();
                            if (view3 instanceof ScrollableLayout) {
                                break;
                            }
                        }
                        if (view3 instanceof ScrollableLayout) {
                            ((ScrollableLayout) view3).scrollTo(0, 0);
                        }
                    }
                    TimonTransmit.android_view_View_post(imageView2, new ARunnableS341S0100000_2(imageView2, 2));
                }
            });
        }
    }

    public ARunnableS0S0800000_2(SpannableString spannableString, SpannableString spannableString2, View view, ViewGroup viewGroup, ImageView imageView, DmtTextView dmtTextView, DmtTextView dmtTextView2, Challenge challenge, int i) {
        this.$t = i;
        this.l0 = dmtTextView;
        this.l1 = spannableString;
        this.l2 = dmtTextView2;
        this.l3 = imageView;
        this.l4 = view;
        this.l5 = viewGroup;
        this.l6 = spannableString2;
        this.l7 = challenge;
    }
}
