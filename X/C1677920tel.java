package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.video.config.EventPlayType;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.config.BusinessType;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0tel, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677920tel {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final VideoSurfaceHolderImpl LIZ;
    public OnUIPlayListener LIZIZ;
    public Video LIZJ;
    public Aweme LIZLLL;
    public final ISimPlayer LJ;
    public final C1690670tzK LJFF;
    public final C1677930tem LJI = new InterfaceC20176913qO() { // from class: X.0tem
        @Override // X.InterfaceC20176913qO
        public final void onSurfaceDestroyed() {
        }

        @Override // X.InterfaceC20176913qO
        public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
        }

        @Override // X.InterfaceC20176913qO
        public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
        }

        @Override // X.InterfaceC20176913qO
        public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        }

        @Override // X.InterfaceC20176913qO
        public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
        }

        @Override // X.InterfaceC20176913qO
        public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // X.InterfaceC20176913qO
        public final void onSurfaceAvailable(int i, int i2) {
            View view;
            Surface surface;
            C1677920tel c1677920tel = this.a;
            ISimPlayer iSimPlayer = c1677920tel.LJ;
            if (iSimPlayer != null) {
                VideoSurfaceHolderImpl videoSurfaceHolderImpl = c1677920tel.LIZ;
                if (videoSurfaceHolderImpl != null) {
                    surface = videoSurfaceHolderImpl.getSurface();
                } else {
                    surface = null;
                }
                iSimPlayer.setSurface(surface);
            }
            VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = this.a.LIZ;
            if (videoSurfaceHolderImpl2 != null) {
                videoSurfaceHolderImpl2.LIZJ();
            }
            VideoSurfaceHolderImpl videoSurfaceHolderImpl3 = this.a.LIZ;
            if (videoSurfaceHolderImpl3 != null && (view = videoSurfaceHolderImpl3.getView()) != null) {
                final C1677920tel c1677920tel2 = this.a;
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0ten
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoSurfaceHolderImpl videoSurfaceHolderImpl4 = c1677920tel2.LIZ;
                        if (videoSurfaceHolderImpl4 != null) {
                            videoSurfaceHolderImpl4.LJII(this);
                        }
                    }
                });
            }
        }

        @Override // X.InterfaceC20176913qO
        public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            onSurfaceAvailable(i, i2);
        }
    };
    public final C1677990tes LJII = new InterfaceC1689710txm() { // from class: X.0tes
        @Override // X.InterfaceC1689710txm
        public final boolean LIZJ() {
            return true;
        }

        @Override // X.InterfaceC1689710txm
        public final boolean LJ() {
            return true;
        }

        @Override // X.InterfaceC1689710txm
        public final boolean LJFF() {
            return true;
        }

        @Override // X.InterfaceC1689710txm
        public final boolean LJIJJ() {
            return true;
        }

        @Override // X.InterfaceC1689710txm
        public final boolean LJJIII() {
            return true;
        }

        @Override // X.InterfaceC1689710txm
        public final boolean LJJIIJZLJL() {
            return true;
        }

        @Override // X.InterfaceC1689710txm
        public final boolean LJJIIZ() {
            return true;
        }

        @Override // X.InterfaceC1689710txm
        public final /* synthetic */ HashMap LJJIJIIJIL(String str, JSONObject jSONObject) {
            return null;
        }

        @Override // X.InterfaceC1689710txm
        public final boolean LJJIJLIJ() {
            return true;
        }

        @Override // X.InterfaceC1689710txm
        public final boolean LJJIZ() {
            return true;
        }

        @Override // X.InterfaceC1689710txm
        public final boolean canUseSimReport() {
            return true;
        }

        @Override // X.InterfaceC1689710txm
        public final /* synthetic */ HashMap onReportPlayFailed(int i, String str) {
            return null;
        }

        @Override // X.InterfaceC1689710txm
        public final /* synthetic */ HashMap onReportPlayResponse(String str) {
            return null;
        }

        @Override // X.InterfaceC1689710txm
        public final /* synthetic */ HashMap onReportPreparePlay(String str) {
            return null;
        }

        @Override // X.InterfaceC1689710txm
        public final /* synthetic */ HashMap onReportVideoBuffering(String str, boolean z) {
            return null;
        }

        @Override // X.InterfaceC1689710txm
        public final EventPlayType LJJIJIIJI() {
            return EventPlayType.VIDEO;
        }

        @Override // X.InterfaceC1689710txm
        public final BusinessType businessType() {
            return BusinessType.DEFAULT;
        }

        @Override // X.InterfaceC1689710txm
        public final HashMap<String, Object> LJJJI(String key, boolean z) {
            Intrinsics.checkNotNullParameter(key, "key");
            HashMap<String, Object> map = new HashMap<>();
            C1677920tel c1677920tel = this.a;
            map.put("subtag", "waterfall_flow");
            map.put("enter_from", "homepage_familiar");
            map.put("is_story", Integer.valueOf(C21629519e6.LJJJLZIJ(c1677920tel.LIZLLL) ? 1 : 0));
            map.put("is_24_story", Integer.valueOf(C21629519e6.LJJL(c1677920tel.LIZLLL) ? 1 : 0));
            Aweme aweme = c1677920tel.LIZLLL;
            if (aweme != null) {
                map.put("aweme_type", Integer.valueOf(aweme.getAwemeType()));
            }
            Aweme aweme2 = c1677920tel.LIZLLL;
            if (aweme2 != null) {
                map.put("is_from_familiar_cache", Integer.valueOf(aweme2.isFromFamiliarCache()));
            }
            return map;
        }
    };

    public final void LIZIZ(String from) {
        String aid;
        Intrinsics.checkNotNullParameter(from, "from");
        ISimPlayer iSimPlayer = this.LJ;
        if (iSimPlayer != null) {
            iSimPlayer.stop();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("story2_play_proxy, stopPlay from = ");
        sb.append(from);
        sb.append(", and aid = ");
        Aweme aweme = this.LIZLLL;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C1677760teV.LIZ(StringBuilderCache.release(sb));
    }

    public final void LIZ(OnUIPlayListener onUIPlayListener) {
        ISimPlayer.IConfigSetter configSetter;
        OnUIPlayListener onUIPlayListener2;
        ISimPlayer iSimPlayer;
        Surface surface = null;
        if (onUIPlayListener != null) {
            ISimPlayer iSimPlayer2 = this.LJ;
            if (iSimPlayer2 != null) {
                onUIPlayListener2 = iSimPlayer2.getOnUIPlayListener();
            } else {
                onUIPlayListener2 = null;
            }
            if (!Intrinsics.areEqual(onUIPlayListener2, onUIPlayListener) && (iSimPlayer = this.LJ) != null) {
                iSimPlayer.setOnUIPlayListener(onUIPlayListener);
            }
        }
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.LIZ;
        if (videoSurfaceHolderImpl != null && videoSurfaceHolderImpl.isTextureAvailable()) {
            ISimPlayer iSimPlayer3 = this.LJ;
            if (iSimPlayer3 != null) {
                VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = this.LIZ;
                if (videoSurfaceHolderImpl2 != null) {
                    surface = videoSurfaceHolderImpl2.getSurface();
                }
                iSimPlayer3.setSurface(surface);
            }
        } else {
            VideoSurfaceHolderImpl videoSurfaceHolderImpl3 = this.LIZ;
            if (videoSurfaceHolderImpl3 != null) {
                videoSurfaceHolderImpl3.LJ(this.LJI);
            }
        }
        ISimPlayer iSimPlayer4 = this.LJ;
        if (iSimPlayer4 != null && (configSetter = iSimPlayer4.getConfigSetter()) != null) {
            configSetter.setSdkReporterListener(this.LJII);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006e  */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0tem] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0tes] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1677920tel(androidx.fragment.app.Fragment r4, com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView r5, X.C1678040tex r6) {
        /*
            r3 = this;
            r3.<init>()
            X.0tem r0 = new X.0tem
            r0.<init>()
            r3.LJI = r0
            X.0tes r0 = new X.0tes
            r0.<init>()
            r3.LJII = r0
            com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl r0 = com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl.LJJIIJ(r5)
            r3.LIZ = r0
            r3.LIZIZ = r6
            X.0teo r0 = X.C1162504Zw.LIZ(r4)
            r2 = 0
            if (r0 == 0) goto L37
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r0.a
            if (r0 == 0) goto L37
            X.0teo r0 = X.C1162504Zw.LIZ(r4)
            if (r0 == 0) goto L6e
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r0.a
        L2c:
            r3.LJ = r0
            if (r0 == 0) goto L34
            X.0tzK r2 = X.C1690690tzM.LIZIZ(r0)
        L34:
            r3.LJFF = r2
            return
        L37:
            X.0teo r1 = X.C1162504Zw.LIZ(r4)
            if (r1 == 0) goto L63
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService$Companion r0 = com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService.Companion
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService r0 = r0.get()
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r0.createPlayer()
            r1.a = r0
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener r0 = r0.getOnUIPlayListener()
        L4f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L5c
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r1.a
            if (r0 == 0) goto L5c
            r0.setOnUIPlayListener(r2)
        L5c:
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r1.a
            if (r0 == 0) goto L63
            r0.setOnUIPlayListener(r6)
        L63:
            X.0teo r0 = X.C1162504Zw.LIZ(r4)
            if (r0 == 0) goto L6e
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r0.a
            goto L2c
        L6c:
            r0 = r2
            goto L4f
        L6e:
            r0 = r2
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1677920tel.<init>(androidx.fragment.app.Fragment, com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView, X.0tex):void");
    }
}
