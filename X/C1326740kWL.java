package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.video.config.EventPlayType;
import com.ss.android.ugc.aweme.video.simkit.picker.portrait.parser.VideoWidthParser;
import com.ss.android.ugc.playerkit.config.BusinessType;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0kWL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326740kWL extends AbstractC1326810kWS {
    public static final C1326820kWT LJIIJ = new InterfaceC1689710txm() { // from class: X.0kWT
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
        public final HashMap<String, Object> LJJJI(String str, boolean z) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("subtag", "trending_page_video_list");
            map.put("enter_from", "trending_detail_page");
            HashMap<String, Integer> map2 = C1326740kWL.LJIILIIL;
            if (map2.containsKey(str)) {
                map.put("had_prepare", map2.get(str));
                map2.remove(str);
            }
            return map;
        }
    };
    public static int LJIIJJI = -1;
    public static int LJIIL = -1;
    public static final HashMap<String, Integer> LJIILIIL = new HashMap<>();
    public final OnUIPlayListener LIZ;
    public final VideoSurfaceHolderImpl LIZIZ;
    public final C13ZT LIZJ;
    public Video LIZLLL;
    public Aweme LJ;
    public final ViewGroup LJFF;
    public final boolean LJI;
    public final C1326750kWM LJII = new C1326750kWM(this);
    public final C1326760kWN LJIIIIZZ = new C1326760kWN(this);
    public final C1326770kWO LJIIIZ;

    public final void LIZ() {
        if (this.LIZIZ.isTextureAvailable()) {
            C1326840kWV.LIZ.setSurface(this.LIZIZ.getSurface());
            return;
        }
        C13ZT c13zt = this.LIZJ;
        c13zt.b.LJ(this.LJII);
    }

    public final void LIZIZ(int i, int i2) {
        if (i > i2 && LJIIJJI < 0) {
            LJIIJJI = i;
            VideoWidthParser.LIZ(i, i2, Boolean.TRUE, "trending_page_video_list");
        } else if (LJIIL < 0) {
            LJIIL = i;
            VideoWidthParser.LIZ(i, i2, Boolean.FALSE, "trending_page_video_list");
        }
        if (LJIIJJI > 0 && LJIIL > 0) {
            this.LIZJ.LJ(this.LJIIIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0kWO, X.13qO] */
    public C1326740kWL(ViewGroup viewGroup, OnUIPlayListener onUIPlayListener, boolean z) {
        ?? r2 = new InterfaceC20176913qO() { // from class: X.0kWO
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
                this.a.LIZIZ(i, i2);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(int i, int i2) {
                this.a.LIZIZ(i, i2);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceTextureSizeChanged(i, i2);
            }
        };
        this.LJIIIZ = r2;
        this.LJFF = viewGroup;
        C13ZT c13zt = new C13ZT();
        c13zt.b = VideoSurfaceHolderImpl.LJIIJ(viewGroup, false);
        viewGroup.getContext();
        c13zt.b.LJ(new C1323440kR1(c13zt));
        this.LIZJ = c13zt;
        this.LIZIZ = c13zt.b;
        this.LIZ = onUIPlayListener;
        C1326840kWV.LIZ.getConfigSetter().setSdkReporterListener(LJIIJ);
        if (LJIIJJI < 0 || LJIIL < 0) {
            c13zt.b.LJ(r2);
        }
        this.LJI = z;
    }
}
