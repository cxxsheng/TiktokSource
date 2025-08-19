package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.VideoFullText;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xqz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C865740Xqz {
    public static final int LJIIJ = (int) C938603ev.LIZ(20);
    public static final int LJIIJJI = (int) C938603ev.LIZ(8);
    public final ViewGroup LIZ;
    public ViewGroup LIZIZ;
    public ViewGroup LIZJ;
    public ImageView LIZLLL;
    public TextView LJ;
    public ImageView LJFF;
    public Integer LJI;
    public Integer LJII;
    public final ViewOnLayoutChangeListenerC865770Xr2 LJIIIIZZ;
    public final ViewOnLayoutChangeListenerC865760Xr1 LJIIIZ;

    public final void LIZLLL() {
        this.LJI = null;
        this.LJII = null;
        this.LIZ.removeOnLayoutChangeListener(this.LJIIIIZZ);
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup != null) {
            viewGroup.removeOnLayoutChangeListener(this.LJIIIZ);
        }
        ViewGroup viewGroup2 = this.LIZJ;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, viewGroup2);
        }
    }

    public final void LIZIZ() {
        Integer num = this.LJI;
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = this.LJII;
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                ViewGroup viewGroup = this.LIZJ;
                if (viewGroup != null) {
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.topMargin = ((iIntValue - LJIIJJI) - LJIIJ) - iIntValue2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
                }
            }
        }
    }

    public final void LIZJ() {
        if (this.LIZJ != null) {
            return;
        }
        LinearLayout linearLayout = new LinearLayout(this.LIZ.getContext());
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f085424);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, LJIIJ);
        layoutParams.gravity = 16;
        layoutParams.topMargin = LJIIJJI;
        layoutParams.leftMargin = (int) C938603ev.LIZ(8);
        layoutParams.setMarginStart((int) C938603ev.LIZ(8));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        this.LIZJ = linearLayout;
        ImageView imageView = new ImageView(this.LIZ.getContext());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) C938603ev.LIZ(14), (int) C938603ev.LIZ(14));
        layoutParams2.gravity = 16;
        layoutParams2.leftMargin = (int) C938603ev.LIZ(6);
        layoutParams2.rightMargin = (int) C938603ev.LIZ(4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
        imageView.setImageResource(R.drawable.__res_0x7f0831e0);
        this.LIZLLL = imageView;
        ViewGroup viewGroup = this.LIZJ;
        Intrinsics.checkNotNull(viewGroup);
        viewGroup.addView(this.LIZLLL);
        TextView textView = new TextView(this.LIZ.getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams3);
        textView.setGravity(16);
        textView.setTextSize(2, 12.0f);
        textView.setTextColor(-1);
        this.LJ = textView;
        ViewGroup viewGroup2 = this.LIZJ;
        Intrinsics.checkNotNull(viewGroup2);
        viewGroup2.addView(this.LJ);
        ImageView imageView2 = new ImageView(this.LIZ.getContext());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams((int) C938603ev.LIZ(12), (int) C938603ev.LIZ(12));
        layoutParams4.gravity = 16;
        layoutParams4.leftMargin = (int) C938603ev.LIZ(2);
        layoutParams4.rightMargin = (int) C938603ev.LIZ(6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams4);
        imageView2.setImageResource(R.drawable.__res_0x7f0831df);
        this.LJFF = imageView2;
        ViewGroup viewGroup3 = this.LIZJ;
        Intrinsics.checkNotNull(viewGroup3);
        viewGroup3.addView(this.LJFF);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Xr2] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Xr1] */
    public C865740Xqz(ViewGroup videoLayout) {
        Intrinsics.checkNotNullParameter(videoLayout, "videoLayout");
        this.LIZ = videoLayout;
        this.LJIIIIZZ = new View.OnLayoutChangeListener() { // from class: X.0Xr2
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                Integer num = this.a.LJI;
                int height = view.getHeight();
                if (num != null && num.intValue() == height) {
                    return;
                }
                this.a.LJI = Integer.valueOf(view.getHeight());
                this.a.LIZIZ();
            }
        };
        this.LJIIIZ = new View.OnLayoutChangeListener() { // from class: X.0Xr1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                Integer num = this.a.LJII;
                int height = view.getHeight();
                if (num != null && num.intValue() == height) {
                    return;
                }
                this.a.LJII = Integer.valueOf(view.getHeight());
                this.a.LIZIZ();
            }
        };
    }

    public final void LIZ(Aweme aweme, C865800Xr5 c865800Xr5, View.OnClickListener clickListener) {
        VideoFullText videoFullText;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        if (C863280Xn1.LIZ && aweme != null && (videoFullText = aweme.videoFullText) != null) {
            int i = C331401Af.LIZ;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                if (!C0W41.LIZ(aweme) && C867210XtM.LIZIZ(aweme)) {
                    return;
                }
                LIZJ();
                this.LJI = Integer.valueOf(this.LIZ.getHeight());
                this.LIZ.addOnLayoutChangeListener(this.LJIIIIZZ);
                ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.rd1);
                if (viewGroup2 != null) {
                    this.LIZIZ = viewGroup2;
                    this.LJII = Integer.valueOf(viewGroup2.getHeight());
                    viewGroup2.addOnLayoutChangeListener(this.LJIIIZ);
                }
                LIZIZ();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.ruu);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
            } else {
                LIZJ();
                ViewGroup viewGroup3 = this.LIZJ;
                if (viewGroup3 != null) {
                    ViewGroup.LayoutParams layoutParams = viewGroup3.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.topMargin = LJIIJJI;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, marginLayoutParams);
                }
                if (c865800Xr5 != null && (viewGroup = c865800Xr5.LJFF) != null) {
                    viewGroup.setVisibility(8);
                }
            }
            ViewGroup viewGroup4 = this.LIZJ;
            if (viewGroup4 != null) {
                TextView textView = this.LJ;
                if (textView != null) {
                    textView.setText(videoFullText.getButtonText());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup4, clickListener);
                this.LIZ.addView(viewGroup4);
            }
        }
    }
}
