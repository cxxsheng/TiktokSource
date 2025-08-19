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

/* renamed from: X.0tna, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1683390tna implements QModel, C0Y56 {
    public final Aweme a;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    @Override // X.C0Y56
    public final InterfaceC1684060tof getPlayModel() {
        return new InterfaceC1683600tnv() { // from class: X.0tnu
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
            public final BlurOptions LJI() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final Pair<Float, Float> getContainerSize() {
                return null;
            }

            @Override // X.InterfaceC1684060tof
            public final C1683440tnf LIZ() {
                return C1683610tnw.LJ(this);
            }

            @Override // X.InterfaceC1684060tof
            public final Float LIZJ() {
                return C1683610tnw.LIZ(this);
            }

            @Override // X.InterfaceC1684060tof
            public final FakeHorizontalStruct LJFF() {
                return C1683610tnw.LIZJ(this);
            }

            @Override // X.InterfaceC1683600tnv
            public final Aweme getAweme() {
                return this.LIZ.a;
            }

            @Override // X.InterfaceC1684060tof
            public final String id() {
                return C1683610tnw.LIZLLL(this);
            }

            @Override // X.InterfaceC1684060tof
            public final UrlModel LJII() {
                Video video = this.LIZ.a.getVideo();
                if (video != null) {
                    return video.getOriginCover();
                }
                return null;
            }
        };
    }

    public C1683390tna(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = aweme;
    }
}
