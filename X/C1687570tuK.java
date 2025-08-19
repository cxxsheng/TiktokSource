package X;

import android.graphics.drawable.Drawable;
import com.bytedance.lighten.core.BlurOptions;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tuK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687570tuK implements QModel, C0Y56 {
    public final Aweme a;
    public Pair<Float, Float> b;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    @Override // X.C0Y56
    public final InterfaceC1684060tof getPlayModel() {
        return new InterfaceC1684060tof() { // from class: X.0tuJ
            @Override // X.InterfaceC1684060tof
            public final C1683440tnf LIZ() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final RenderType LIZIZ() {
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
            public final String id() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final Pair<Float, Float> getContainerSize() {
                return this.LIZ.b;
            }

            @Override // X.InterfaceC1684060tof
            public final Float LIZJ() {
                if (this.LIZ.a.getVideo() != null) {
                    return Float.valueOf(r2.getWidth() / r2.getHeight());
                }
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final UrlModel LJII() {
                UrlModel resetCover;
                Video video = this.LIZ.a.getVideo();
                if (video == null || (resetCover = video.getResetCover()) == null) {
                    if (video == null) {
                        return null;
                    }
                    UrlModel intelligentCover = video.getIntelligentCover();
                    if (intelligentCover == null) {
                        if (video == null) {
                            return null;
                        }
                        return video.getOriginCover();
                    }
                    return intelligentCover;
                }
                return resetCover;
            }
        };
    }

    public C1687570tuK(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = aweme;
    }
}
