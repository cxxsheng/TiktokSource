package X;

import android.content.Context;
import com.ss.android.ugc.aweme.specact.legacy.LottieFileManager;
import java.io.InputStream;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ff6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139970ff6 implements C1FOJ {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final int LIZJ;
    public final LottieFileManager LIZLLL;

    @Override // X.C1FOJ
    public final String LJII() {
        return this.LIZLLL.LJIIIIZZ();
    }

    @Override // X.C1FOJ
    public final String LIZIZ() {
        return this.LIZLLL.LJII("feed_big_red_packet_video.mp4");
    }

    @Override // X.C1FOJ
    public final String LIZJ() {
        return this.LIZLLL.LJII("feed_big_red_packet_video.json");
    }

    @Override // X.C1FOJ
    public final String LIZLLL() {
        return this.LIZLLL.LJII("feed_small_red_packet_video.mp4");
    }

    @Override // X.C1FOJ
    public final String LJFF() {
        return this.LIZLLL.LJII("feed_small_red_packet_video.json");
    }

    @Override // X.C1FOJ
    public final InputStream LIZ() {
        String str;
        LottieFileManager lottieFileManager = this.LIZLLL;
        int i = this.LIZJ;
        if (i != 0) {
            if (i != 1) {
                str = "";
            } else {
                str = "feed_big_red_packet_video";
            }
        } else {
            str = "feed_big_red_packet_lottie";
        }
        return lottieFileManager.LJFF(str);
    }

    @Override // X.C1FOJ
    public final InputStream LJI() {
        String str;
        LottieFileManager lottieFileManager = this.LIZLLL;
        int i = this.LIZJ;
        if (i != 0) {
            if (i != 1) {
                str = "";
            } else {
                str = "feed_small_red_packet_video";
            }
        } else {
            str = "feed_small_red_packet_lottie";
        }
        return lottieFileManager.LJFF(str);
    }

    @Override // X.C1FOJ
    public final boolean LJ() {
        String str;
        if (this.LIZLLL.LIZIZ()) {
            LottieFileManager lottieFileManager = this.LIZLLL;
            int i = this.LIZJ;
            String str2 = "";
            if (i != 0) {
                if (i != 1) {
                    str = "";
                } else {
                    str = "feed_big_red_packet_video";
                }
            } else {
                str = "feed_big_red_packet_lottie";
            }
            if (lottieFileManager.LJIIJ(i, str)) {
                LottieFileManager lottieFileManager2 = this.LIZLLL;
                int i2 = this.LIZJ;
                if (i2 != 0) {
                    if (i2 == 1) {
                        str2 = "feed_small_red_packet_video";
                    }
                } else {
                    str2 = "feed_small_red_packet_lottie";
                }
                if (lottieFileManager2.LJIIJ(i2, str2)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.C1FOJ
    public final void LJIIIIZZ(Context context, final InterfaceC1139990ff8 interfaceC1139990ff8) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJ()) {
            if (interfaceC1139990ff8 != null) {
                interfaceC1139990ff8.onSuccess(this.LIZ);
                return;
            }
            return;
        }
        this.LIZLLL.LJIIJJI(context, new InterfaceC1139950ff4() { // from class: X.0ff7
            @Override // X.InterfaceC1139950ff4
            public final void onFail() {
                InterfaceC1139990ff8 interfaceC1139990ff82 = interfaceC1139990ff8;
                if (interfaceC1139990ff82 != null) {
                    interfaceC1139990ff82.onFail(this.LIZ.LIZ);
                }
            }

            @Override // X.InterfaceC1139950ff4
            public final void onSuccess() {
                if (this.LIZ.LJ()) {
                    InterfaceC1139990ff8 interfaceC1139990ff82 = interfaceC1139990ff8;
                    if (interfaceC1139990ff82 != null) {
                        interfaceC1139990ff82.onSuccess(this.LIZ.LIZ);
                        return;
                    }
                    return;
                }
                InterfaceC1139990ff8 interfaceC1139990ff83 = interfaceC1139990ff8;
                if (interfaceC1139990ff83 == null) {
                    return;
                }
                interfaceC1139990ff83.onFail(this.LIZ.LIZ);
            }
        });
    }

    public C1139970ff6(String activityId, List<String> zipUrl, String md5, int i) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(zipUrl, "zipUrl");
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.LIZ = activityId;
        this.LIZIZ = zipUrl;
        this.LIZJ = i;
        this.LIZLLL = new LottieFileManager("Universal_activity", activityId, zipUrl, md5);
    }
}
