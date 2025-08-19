package X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.video.core.VideoGestureSupportViewGroup;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;

/* renamed from: X.1CB4, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1CB4 extends C1CB8 implements C1CBB {
    public abstract /* synthetic */ C1CB2 getPatchAdManager();

    public abstract /* synthetic */ String getPostRollAdUnitId();

    public abstract /* synthetic */ String getPreRollAdUnitId();

    @Override // X.C1CB8
    public C1CBG getVideoController() {
        return (C1CBG) super.getVideoController();
    }

    public final void LIZIZ() {
        this.a.LIZJ(new C1CAT() { // from class: X.1CBm
            public C2230501CBp b;

            @Override // X.C1CAT
            public final int LJ() {
                return 208;
            }

            /* JADX WARN: Removed duplicated region for block: B:76:0x0173  */
            @Override // X.C1CAT, X.C1CAW
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ(X.C1CAU r7) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 414
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2230471CBm.LIZ(X.1CAU):boolean");
            }
        });
        this.a.LIZJ(new C2230571CBw());
        this.a.LIZJ(new C2230481CBn());
        this.a.LIZJ(new C1CAR(this.b));
        getVideoController().LIZJ(new C1CAT(this) { // from class: X.1CB5
            public C1CB6 b;
            public final C1CBB c;
            public int d;
            public int e;

            @Override // X.C1CAT
            public final int LJ() {
                return 208;
            }

            {
                this.c = this;
            }

            @Override // X.C1CAT, X.C1CAW
            public final boolean LIZ(C1CAU c1cau) throws Throwable {
                boolean z;
                if (c1cau != null) {
                    Bundle args = c1cau.getArgs();
                    int type = c1cau.getType();
                    if (type != 200) {
                        if (type != 202) {
                            if (type != 300) {
                                if (type != 302) {
                                    switch (type) {
                                        case 306:
                                            C1CB6 c1cb6 = this.b;
                                            if (c1cb6 != null) {
                                                C496360JRv.LJIJJ(c1cb6.LIZIZ, 4);
                                                c1cb6.LIZIZ.setBackgroundColor(0);
                                                c1cb6.LIZIZ.setEnabled(false);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1cb6.LIZIZ);
                                                break;
                                            }
                                            break;
                                        case 309:
                                            if (this.b != null && args != null) {
                                                this.d = args.getInt("video_view_width");
                                                int i = args.getInt("video_view_height");
                                                this.e = i;
                                                this.b.LIZ(this.d, i);
                                                break;
                                            }
                                            break;
                                    }
                                } else {
                                    C1CB6 c1cb62 = this.b;
                                    if (c1cb62 != null) {
                                        C496360JRv.LJIJJ(c1cb62.LIZIZ, 4);
                                        c1cb62.LIZIZ.setBackgroundColor(0);
                                        c1cb62.LIZIZ.setEnabled(false);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1cb62.LIZIZ);
                                        c1cb62.LIZ.getPatchAdManager();
                                    }
                                }
                            } else {
                                C1CB6 c1cb63 = this.b;
                                if (c1cb63 != null) {
                                    C496360JRv.LJIJJ(c1cb63.LIZIZ, 4);
                                    c1cb63.LIZIZ.setBackgroundColor(0);
                                    c1cb63.LIZIZ.setEnabled(false);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1cb63.LIZIZ);
                                    c1cb63.LIZ.getPatchAdManager();
                                }
                            }
                        } else {
                            C1CB6 c1cb64 = this.b;
                            if (c1cb64 != null && c1cb64.LIZJ != (z = args.getBoolean("fullscreen"))) {
                                c1cb64.LIZJ = z;
                                AppBrandLogger.d("PAdLayout", "onFullScreenChangeInner: from SET");
                            }
                        }
                    } else if (this.b == null) {
                        C1CB6 c1cb65 = new C1CB6(this.c);
                        this.b = c1cb65;
                        Context contextLIZIZ = LIZIZ();
                        VideoGestureSupportViewGroup videoGestureSupportViewGroupLIZLLL = LIZLLL();
                        if (contextLIZIZ != null && videoGestureSupportViewGroupLIZLLL != null) {
                            int screenWidth = DevicesUtil.getScreenWidth(contextLIZIZ);
                            int screenHeight = DevicesUtil.getScreenHeight(contextLIZIZ);
                            Math.max(screenWidth, screenHeight);
                            Math.min(screenWidth, screenHeight);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(contextLIZIZ), R.layout.__res_0x7f0d25a2, videoGestureSupportViewGroupLIZLLL, true);
                            c1cb65.LIZIZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoGestureSupportViewGroupLIZLLL, R.id.nr7);
                            Resources resources = ResUtils.getResources();
                            if (resources != null) {
                                resources.getInteger(android.R.integer.config_shortAnimTime);
                            }
                        }
                        this.b.LIZ(this.d, this.e);
                        this.b.getClass();
                        return true;
                    }
                }
                return super.LIZ(c1cau);
            }
        });
    }

    @Override // X.C1CB8, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.vi.pat7.PatchAdVideoView", "com_minigame_merge_miniapp_video_patchad_PatchAdVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C1CB4(C484670Iso c484670Iso, Context context) {
        super(c484670Iso, context);
    }
}
