package X;

import Y.ACListenerS47S0100000_10;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.push.permission.boot.component.GoogleTstSysActivity;
import com.bytedance.android.push.permission.boot.service.impl.GoogleCustomSysDialogServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0Hi3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class RunnableC452520Hi3 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbstractActivityC452480Hhz a;
    public final /* synthetic */ InterfaceC452670HiI b;
    public final /* synthetic */ GoogleTstSysActivity c;

    @Override // java.lang.Runnable
    public final void run() {
        C0HZA.LJI("GoogleTstSysActivity", "[showCustomDialogView]execute internal");
        InterfaceC452280Hhf interfaceC452280HhfLIZ = C452310Hhi.LIZ();
        GoogleCustomSysDialogServiceImpl googleCustomSysDialogServiceImpl = (GoogleCustomSysDialogServiceImpl) interfaceC452280HhfLIZ;
        this.c.h = googleCustomSysDialogServiceImpl.LIZLLL();
        this.c.i = googleCustomSysDialogServiceImpl.LJ(this.a);
        C452870Hic c452870HicLJIIIIZZ = this.c.h.LJIIIIZZ();
        GoogleTstSysActivity googleTstSysActivity = this.c;
        View view = googleCustomSysDialogServiceImpl.LIZIZ;
        googleTstSysActivity.r = view;
        if (view == null) {
            googleTstSysActivity.LJII(false, "dialog has release");
            return;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(googleTstSysActivity.q, iArr);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[showCustomDialogView]root view actual Y:");
        sb.append(iArr[1]);
        sb.append(" deviceHeight:");
        sb.append(c452870HicLJIIIIZZ.LIZJ);
        sb.append(" resource bar height:");
        sb.append(c452870HicLJIIIIZZ.LJ);
        C0HZA.LJI("GoogleTstSysActivity", StringBuilderCache.release(sb));
        c452870HicLJIIIIZZ.LJ = 0;
        if (iArr[1] < c452870HicLJIIIIZZ.LIZJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[showCustomDialogView]find bottom navigation bar,actual bar height:");
            sb2.append(c452870HicLJIIIIZZ.LIZJ - iArr[1]);
            sb2.append(" resource bar height:");
            sb2.append(c452870HicLJIIIIZZ.LJ);
            C0HZA.LJI("GoogleTstSysActivity", StringBuilderCache.release(sb2));
            GoogleTstSysActivity googleTstSysActivity2 = this.c;
            if (googleTstSysActivity2.i.LJJII) {
                c452870HicLJIIIIZZ.LJ = c452870HicLJIIIIZZ.LIZJ - iArr[1];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(googleTstSysActivity2.getWindow()), CameraPositionConfigMaxFrameSize.DEFAULT);
            }
        }
        GoogleTstSysActivity googleTstSysActivity3 = this.c;
        googleTstSysActivity3.r = googleTstSysActivity3.h.LIZ(this.a, googleTstSysActivity3.r);
        if (c452870HicLJIIIIZZ.LJFF > 0) {
            ViewGroup.MarginLayoutParams layoutParams = (ViewGroup.MarginLayoutParams) this.c.r.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new LinearLayout.LayoutParams(-1, -2);
            }
            int i = c452870HicLJIIIIZZ.LJFF;
            layoutParams.setMargins(i, 0, i, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c.r, layoutParams);
        }
        if (((GoogleCustomSysDialogServiceImpl) GoogleCustomSysDialogServiceImpl.LJFF()).LJI().LIZJ) {
            FrameLayout frameLayout = new FrameLayout(this.a);
            ImageView imageView = new ImageView(this.a);
            imageView.setPadding(0, 0, 0, 0);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 8388661;
            int i2 = this.c.h.LJIIIIZZ().LJI / 2;
            layoutParams2.setMargins(0, i2, i2, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
            imageView.setImageResource(R.drawable.__res_0x7f081057);
            frameLayout.addView(this.c.r);
            frameLayout.addView(imageView);
            this.c.q.addView(frameLayout);
        } else {
            GoogleTstSysActivity googleTstSysActivity4 = this.c;
            googleTstSysActivity4.q.addView(googleTstSysActivity4.r);
        }
        this.c.q.setGravity(80);
        ((ViewGroup.MarginLayoutParams) this.c.q.getLayoutParams()).setMargins(0, 0, 0, (int) this.c.h.LJIIIIZZ().LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c.r, 2), new ACListenerS47S0100000_10(this, 1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c.r, 3), new ACListenerS47S0100000_10(this, 2));
        TimonTransmit.android_view_View_post(this.c.q, new RunnableC452570Hi8(this));
    }

    public RunnableC452520Hi3(GoogleTstSysActivity googleTstSysActivity, AbstractActivityC452480Hhz abstractActivityC452480Hhz, InterfaceC452670HiI interfaceC452670HiI) {
        this.c = googleTstSysActivity;
        this.a = abstractActivityC452480Hhz;
        this.b = interfaceC452670HiI;
    }
}
