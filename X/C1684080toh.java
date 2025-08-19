package X;

import android.graphics.drawable.Drawable;
import com.bytedance.lighten.core.BlurOptions;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0toh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1684080toh implements C09CC, C0Y56 {
    public final Aweme a;

    @Override // X.C09CC
    public final InterfaceC1399020mOv getSeekbarPlayerModel() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    @Override // X.C0Y56
    public final InterfaceC1684060tof getPlayModel() {
        return new InterfaceC1684060tof() { // from class: X.0tog
            @Override // X.InterfaceC1684060tof
            public final RenderType LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            @Deprecated(message = "直接用videoSize", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.o.oplayer.model.DIPlayModel.videoSize", imports = {}))
            public final Float LIZJ() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final Drawable LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final Drawable LJ() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final FakeHorizontalStruct LJFF() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final BlurOptions LJI() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final UrlModel LJII() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final Pair<Float, Float> getContainerSize() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final String id() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final C1683440tnf LIZ() {
                int width;
                Video video = this.LIZ.a.getVideo();
                int height = 0;
                if (video != null) {
                    width = video.getWidth();
                } else {
                    width = 0;
                }
                Video video2 = this.LIZ.a.getVideo();
                if (video2 != null) {
                    height = video2.getHeight();
                }
                return new C1683440tnf(width, height);
            }
        };
    }

    @Override // X.C09CC
    public final OISeekbarModel getSeekbarModel() {
        return new InterfaceC1366030lXi() { // from class: X.1IEW
            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final C2327008xN LIZJ() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final boolean LJI() {
                return true;
            }

            @Override // X.InterfaceC1366030lXi, com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final Pair<Integer, Integer> LIZ() {
                return C1IEU.LJII(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final long LIZIZ() {
                return C1IEU.LJFF(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final long LIZLLL() {
                return C1IEU.LJ(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final List<EpisodeHighlight> LJ() {
                return C1IEU.LIZLLL(this);
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final boolean LJFF() {
                return C1IEU.LJI(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final Aweme LJII() {
                return this.LIZ.a;
            }

            @Override // X.InterfaceC1366030lXi
            public final List<ChapterInfo> LJIIIIZZ() {
                return C1IEU.LIZ(this);
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final long duration() {
                return C1IEU.LIZIZ(this);
            }

            @Override // X.InterfaceC1366030lXi, com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final String getSourceId() {
                return C1IEU.LIZJ(this);
            }
        };
    }

    public C1684080toh(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = aweme;
    }
}
