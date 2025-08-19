package com.bytedance.android.live.landscape;

import X.C1302750jte;
import X.C1618030s6A;
import X.InterfaceC1618050s6C;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.vs.model.MatchShareParam;
import com.bytedance.android.livesdk.vs.model.PublishParam;
import com.bytedance.android.livesdk.widget.roundcorner.RoundCornerFrameLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LandscapeShareFragment extends C1302750jte {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f5830m = 0;
    public MatchShareParam c;
    public View d;
    public HSImageView e;
    public RoundCornerFrameLayout f;
    public TextView g;
    public DouyinLoadingLayout h;
    public long j;
    public Disposable k;
    public final C1618030s6A l = new C1618030s6A(new InterfaceC1618050s6C() { // from class: X.0s67
        @Override // X.InterfaceC1618050s6C
        public final void LIZ() {
            String str;
            MatchShareParam matchShareParam = this.LIZ.c;
            if (matchShareParam == null || (str = matchShareParam.b) == null) {
                str = "";
            }
            C0BJ2.LIZJ(str);
        }

        @Override // X.InterfaceC1618050s6C
        public final void onPause() {
            String str;
            MatchShareParam matchShareParam = this.LIZ.c;
            if (matchShareParam == null || (str = matchShareParam.b) == null) {
                str = "";
            }
            C0BJ2.LIZIZ(System.currentTimeMillis() - this.LIZ.j, str);
            this.LIZ.j = 0L;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x000f A[PHI: r1
          0x000f: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:7:0x000d, B:5:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // X.InterfaceC1618050s6C
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onPlay() {
            /*
                r3 = this;
                com.bytedance.android.live.landscape.LandscapeShareFragment r0 = r3.LIZ
                com.bytedance.android.livesdk.vs.model.MatchShareParam r0 = r0.c
                java.lang.String r2 = ""
                if (r0 == 0) goto Lc
                java.lang.String r1 = r0.b
                if (r1 != 0) goto Lf
            Lc:
                r1 = r2
                if (r0 == 0) goto L14
            Lf:
                java.lang.String r0 = r0.a
                if (r0 == 0) goto L14
                r2 = r0
            L14:
                X.C0BJ2.LIZ(r1, r2)
                com.bytedance.android.live.landscape.LandscapeShareFragment r2 = r3.LIZ
                long r0 = java.lang.System.currentTimeMillis()
                r2.j = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1618000s67.onPlay():void");
        }
    });

    @Override // X.C1302750jte, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/landscape/LandscapeShareFragment";
    }

    @Override // X.C1302750jte, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LandscapeShareFragment";
    }

    @Override // X.C1302750jte, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.l.LIZIZ();
    }

    public LandscapeShareFragment() {
        String str = "";
        this.c = new MatchShareParam("", "", "", new ArrayList(), new VideoViewParams(0, 0, 0, 0.0f), null, null, 0L, "", null, 0, new PublishParam(str, str, 4, 0), "", new HashMap(), false, 0L);
    }

    @Override // X.C1302750jte, androidx.fragment.app.Fragment
    public final void onDestroy() {
        ViewGroup viewGroup;
        super.onDestroy();
        C1618030s6A c1618030s6A = this.l;
        SimpleMediaView simpleMediaView = c1618030s6A.LIZJ;
        if (simpleMediaView != null) {
            simpleMediaView.pause();
        }
        SimpleMediaView simpleMediaView2 = c1618030s6A.LIZJ;
        if (simpleMediaView2 != null) {
            simpleMediaView2.unregisterVideoPlayListener(c1618030s6A.LJIIJ);
        }
        View view = c1618030s6A.LIZIZ;
        if (view != null) {
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c1618030s6A.LIZIZ);
            }
        }
        C1618030s6A c1618030s6A2 = this.l;
        SimpleMediaView simpleMediaView3 = c1618030s6A2.LIZJ;
        if (simpleMediaView3 != null) {
            simpleMediaView3.setAsyncRelease(true);
        }
        SimpleMediaView simpleMediaView4 = c1618030s6A2.LIZJ;
        if (simpleMediaView4 != null) {
            simpleMediaView4.release();
        }
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x036c  */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v40, types: [java.lang.Object] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r26, android.os.Bundle r27) {
        /*
            Method dump skipped, instructions count: 933
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.landscape.LandscapeShareFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4367, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
