package X;

import Y.ACListenerS42S0100000_4;
import Y.ATListenerS617S0100000_7;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CxZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334740CxZ extends TransitionViewHolder {
    public final TextView a;
    public final TextView b;
    public final SeekBar c;
    public final ImageView d;
    public final PlayerBlock e;
    public final FrameLayout f;
    public ViewGroup g;
    public boolean h;
    public boolean i;
    public final C334760Cxb j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C334740CxZ(View itemView, final InterfaceC333440CvT videoProvider) {
        ViewGroup viewGroup;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(videoProvider, "videoProvider");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2om_res_0x7f0aba5a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2ol_res_0x7f0aba59);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.s9g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        SeekBar seekBar = (SeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = seekBar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mk__res_0x7f0a54ef);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.d = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.f = frameLayout;
        SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = new SeekBar.OnSeekBarChangeListener() { // from class: X.0Cxd
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar2) {
                this.a.i = true;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar2) {
                float progress;
                PlayerBlock playerBlock = this.a.e;
                if (playerBlock != null) {
                    if (seekBar2 != null) {
                        progress = seekBar2.getProgress();
                    } else {
                        progress = 0.0f;
                    }
                    playerBlock.LJJIIZ(progress);
                }
                this.a.i = false;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar2, int i, boolean z) {
                if (z) {
                    this.a.j.onPlayProgressChange(i);
                }
            }
        };
        C334760Cxb c334760Cxb = new C334760Cxb(this);
        this.j = c334760Cxb;
        getTransitionLayout().addTransitionListener(new TransitionListener() { // from class: X.0Cxc
            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionEnd(int i) {
                this.c.setVisibility(0);
                this.d.setVisibility(0);
                this.b.setVisibility(0);
                this.a.setVisibility(0);
            }

            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionBegin(int i) {
                videoProvider.onTransitionBegin(i);
                this.c.setVisibility(4);
                this.d.setVisibility(4);
                this.b.setVisibility(4);
                this.a.setVisibility(4);
            }

            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
            public final void onTransitionChanged(int i, float f) {
                videoProvider.onTransitionChanged(i, f);
            }
        });
        PlayerBlock player = videoProvider.getPlayer();
        this.e = player;
        if (!this.h && player != null) {
            player.LJFF(c334760Cxb);
            ViewParent parent = player.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            this.g = viewGroup;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, player);
            }
            frameLayout.addView(player);
            player.LJIIL(true);
            this.h = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" / ");
            sb.append(C347140DcT.LIZJ(player.LJIILL() / 1000));
            textView2.setText(StringBuilderCache.release(sb));
            textView.setText("00:00");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS42S0100000_4(this, 44));
        PlayerBlock player2 = videoProvider.getPlayer();
        imageView.setSelected((player2 == null || player2.v) ? false : true);
        seekBar.setOnSeekBarChangeListener(onSeekBarChangeListener);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(seekBar, new ATListenerS617S0100000_7(this, 9));
    }
}
