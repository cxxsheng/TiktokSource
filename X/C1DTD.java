package X;

import Y.ACListenerS42S0100000_4;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.uipack.view.MusicLongPressLayout;
import com.ss.android.ugc.aweme.music.uipack.view.MusicUIPackImageTextView;
import com.ss.android.ugc.aweme.music.view.MusicPlayingAnimationView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DTD, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DTD extends RecyclerView.ViewHolder {
    public final InterfaceC2260511DTa a;
    public final C08NG b;
    public final boolean c;
    public final MusicUIPackImageTextView d;
    public final TextView e;
    public final View f;
    public final ImageView g;
    public final ImageView h;
    public final ImageView i;
    public final TextView j;
    public final View k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f4697m;
    public final View n;
    public final View o;
    public final MusicLongPressLayout p;
    public final FrameLayout q;
    public final MusicPlayingAnimationView r;

    public final void i2(boolean z, ImageView imageView) {
        if (z) {
            imageView.clearColorFilter();
        } else {
            imageView.setColorFilter(ResourcesCompat.getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f0603ae, null), PorterDuff.Mode.SRC_IN);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1DTD(final View itemView, InterfaceC2260511DTa musicPanelListConfig, C08NG clickListener, boolean z) {
        C1DRW c1drwLJIIIIZZ;
        IMusicExternalService iMusicExternalService;
        C1DRW c1drwLJIIIIZZ2;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(musicPanelListConfig, "musicPanelListConfig");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.a = musicPanelListConfig;
        this.b = clickListener;
        this.c = z;
        this.d = (MusicUIPackImageTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l_8_res_0x7f0a530c);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2qi_res_0x7f0abaa6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bgo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f4697m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2qg_res_0x7f0abaa4);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2p__res_0x7f0aba9d);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nu2);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nus);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nur);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nuy);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nuz);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qsj);
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qsk);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_8_res_0x7f0a5908);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_7_res_0x7f0a5907);
        this.r = (MusicPlayingAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rp0);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xtx);
        MusicLongPressLayout musicLongPressLayout = (MusicLongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jqf);
        this.p = musicLongPressLayout;
        this.q = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ps__res_0x7f0a6916);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nu1);
        this.j = textView;
        if (musicLongPressLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(musicLongPressLayout, new ACListenerS42S0100000_4(this, 434));
        }
        if (z && musicLongPressLayout != null) {
            musicLongPressLayout.setEnableLongClick(true);
            musicLongPressLayout.setLongClickListener(new InterfaceC1365860lXR() { // from class: X.1DTE
                @Override // X.InterfaceC1365860lXR
                public final void LIZ(int i, int i2) {
                    TextView textView2;
                    int left;
                    int top;
                    View view;
                    View view2;
                    if (this.LIZ.a.LJIIIZ() && (textView2 = this.LIZ.j) != null) {
                        Object parent = textView2.getParent();
                        if ((parent instanceof View) && (view2 = (View) parent) != null) {
                            left = view2.getLeft();
                        } else {
                            left = 0;
                        }
                        int left2 = left + textView2.getLeft();
                        Object parent2 = textView2.getParent();
                        if ((parent2 instanceof View) && (view = (View) parent2) != null) {
                            top = view.getTop();
                        } else {
                            top = 0;
                        }
                        int top2 = top + textView2.getTop();
                        if (left2 > 0 && top2 > 0 && i > left2 && i < left2 + textView2.getWidth() && i2 > top2 && i2 < top2 + textView2.getHeight()) {
                            return;
                        }
                    }
                    C1DTD c1dtd = this.LIZ;
                    c1dtd.b.LJFF(c1dtd.getAdapterPosition(), new Point(i, i2), itemView);
                    itemView.setPressed(false);
                }
            });
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS42S0100000_4(this, 435));
        }
        if (musicPanelListConfig.LJIIIZ() && textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS42S0100000_4(this, 436));
        }
        IMusicExternalService iMusicExternalService2 = (IMusicExternalService) ServiceManagerExt.getOrNull(IMusicExternalService.class);
        if (iMusicExternalService2 != null && (c1drwLJIIIIZZ = iMusicExternalService2.LJIIIIZZ()) != null && c1drwLJIIIIZZ.enableFontScaleModeInCamera() && (iMusicExternalService = (IMusicExternalService) ServiceManagerExt.getOrNull(IMusicExternalService.class)) != null && (c1drwLJIIIIZZ2 = iMusicExternalService.LJIIIIZZ()) != null) {
            c1drwLJIIIIZZ2.zoomView(itemView, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02c7 A[PHI: r1
      0x02c7: PHI (r1v6 java.lang.String) = (r1v3 java.lang.String), (r1v8 java.lang.String) binds: [B:189:0x02c5, B:187:0x02c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02df A[PHI: r1
      0x02df: PHI (r1v4 java.lang.String) = (r1v3 java.lang.String), (r1v6 java.lang.String), (r1v6 java.lang.String) binds: [B:189:0x02c5, B:191:0x02cb, B:193:0x02cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x034d A[PHI: r2 r3
      0x034d: PHI (r2v14 boolean) = (r2v13 boolean), (r2v22 boolean), (r2v22 boolean) binds: [B:199:0x02db, B:41:0x009d, B:43:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x034d: PHI (r3v5 int) = (r3v4 int), (r3v11 int), (r3v11 int) binds: [B:199:0x02db, B:41:0x009d, B:43:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0352 A[PHI: r1 r2 r3
      0x0352: PHI (r1v10 java.lang.String) = (r1v9 java.lang.String), (r1v24 java.lang.String) binds: [B:223:0x034e, B:46:0x00ad] A[DONT_GENERATE, DONT_INLINE]
      0x0352: PHI (r2v15 boolean) = (r2v14 boolean), (r2v21 boolean) binds: [B:223:0x034e, B:46:0x00ad] A[DONT_GENERATE, DONT_INLINE]
      0x0352: PHI (r3v6 int) = (r3v5 int), (r3v10 int) binds: [B:223:0x034e, B:46:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a9 A[PHI: r1 r2 r3
      0x00a9: PHI (r1v24 java.lang.String) = (r1v9 java.lang.String), (r1v25 java.lang.String) binds: [B:223:0x034e, B:44:0x00a5] A[DONT_GENERATE, DONT_INLINE]
      0x00a9: PHI (r2v21 boolean) = (r2v14 boolean), (r2v22 boolean) binds: [B:223:0x034e, B:44:0x00a5] A[DONT_GENERATE, DONT_INLINE]
      0x00a9: PHI (r3v10 int) = (r3v5 int), (r3v11 int) binds: [B:223:0x034e, B:44:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r13, final boolean r14, int r15, boolean r16, boolean r17, com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic r18, boolean r19, X.AbstractC1390720mBX r20) {
        /*
            Method dump skipped, instructions count: 898
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DTD.h2(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel, boolean, int, boolean, boolean, com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic, boolean, X.0mBX):void");
    }
}
