package X;

import com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioDataProvider;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0mRq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400830mRq implements IAudioDataProvider {
    public static final List<Float> LIZIZ;
    public final InterfaceC1400810mRo LIZ;

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioDataProvider
    public final List<Float> getOriginWaveList() {
        List<Float> listLIZLLL;
        InterfaceC1400810mRo interfaceC1400810mRo = this.LIZ;
        if (interfaceC1400810mRo == null || (listLIZLLL = interfaceC1400810mRo.LIZLLL()) == null) {
            return LIZIZ;
        }
        return listLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioDataProvider
    public final int getWaveSize() {
        InterfaceC1400810mRo interfaceC1400810mRo = this.LIZ;
        if (interfaceC1400810mRo != null) {
            long duration = interfaceC1400810mRo.getDuration();
            if (duration >= 20000) {
                return 27;
            }
            if (duration <= PageSessionHandleDelay.DEFAULT) {
                return 10;
            }
            return ((int) (duration / 1000)) + 10;
        }
        return 15;
    }

    static {
        Float fValueOf = Float.valueOf(0.0f);
        LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf});
    }

    public C1400830mRq(InterfaceC1400810mRo interfaceC1400810mRo) {
        this.LIZ = interfaceC1400810mRo;
    }
}
