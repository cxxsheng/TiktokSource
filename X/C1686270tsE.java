package X;

import android.graphics.drawable.Drawable;
import com.bytedance.lighten.core.BlurOptions;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCardAutoPlayRenderType;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import kotlin.Lazy;
import kotlin.Pair;

/* renamed from: X.0tsE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686270tsE implements InterfaceC1686320tsJ, QModel, InterfaceC945440abL {

    @SerializedName("aweme")
    public Aweme a;

    @Override // X.C09CC
    public final InterfaceC1399020mOv getSeekbarPlayerModel() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final Aweme getAweme() {
        return this.a;
    }

    @Override // X.InterfaceC1686310tsI
    public final C2372809Bj getAwemeInfo() {
        return new C2372809Bj(this.a);
    }

    @Override // X.C0Y56
    public final InterfaceC1684060tof getPlayModel() {
        return new InterfaceC1683600tnv() { // from class: X.0ts9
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

            @Override // X.InterfaceC1684060tof
            public final UrlModel LJII() {
                return C1683610tnw.LIZIZ(this);
            }

            @Override // X.InterfaceC1684060tof
            public final String id() {
                return C1683610tnw.LIZLLL(this);
            }

            @Override // X.InterfaceC1683600tnv
            public final Aweme getAweme() {
                return this.LIZ.getAwemeInfo().LIZ;
            }

            @Override // X.InterfaceC1684060tof
            public final RenderType LIZIZ() {
                int iIntValue;
                int iIntValue2;
                boolean z;
                boolean z2;
                RenderType renderType = RenderType.FIT_CROP;
                Aweme aweme = this.LIZ.getAweme();
                if (aweme != null) {
                    Pair<Integer, Integer> pairLIZLLL = AnonymousClass0976.LIZLLL(aweme);
                    int i = 0;
                    if (pairLIZLLL != null) {
                        iIntValue = pairLIZLLL.getFirst().intValue();
                        iIntValue2 = pairLIZLLL.getSecond().intValue();
                    } else {
                        iIntValue = 0;
                        iIntValue2 = 0;
                    }
                    if (iIntValue < iIntValue2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Integer num = aweme.horizontalType;
                    if (num != null && num.intValue() == 1) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    Lazy lazy = MLChannelCardAutoPlayRenderType.LIZ;
                    if (z) {
                        if (!z2) {
                            i = 1;
                        }
                    } else if (z2) {
                        i = 2;
                    } else {
                        i = 3;
                    }
                    if (MLChannelCardAutoPlayRenderType.LIZIZ.contains(String.valueOf(i))) {
                        return RenderType.FIT_INSIDE;
                    }
                    return renderType;
                }
                return renderType;
            }
        };
    }

    @Override // X.C09CC
    public final OISeekbarModel getSeekbarModel() {
        return new C1IEX(this);
    }

    public final void LIZ(Aweme aweme) {
        this.a = aweme;
    }
}
