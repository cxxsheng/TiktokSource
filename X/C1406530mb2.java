package X;

import com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioDataProvider;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioWaveConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mb2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406530mb2 {
    public final IAudioDataProvider LIZ;
    public final AudioWaveConfig LIZIZ;
    public final List<Float> LIZJ;

    public static List LIZ(int i, List list) {
        if (list.size() <= i) {
            return list;
        }
        double dFloatValue = 0.0d;
        while (list.iterator().hasNext()) {
            dFloatValue += ((Number) ((Pair) r2.next()).getSecond()).floatValue();
        }
        double size = dFloatValue / list.size();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Number) ((Pair) obj).getSecond()).floatValue() > size) {
                arrayList.add(obj);
            }
        }
        return LIZ(i, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
    }

    public C1406530mb2(IAudioDataProvider dataProvider, AudioWaveConfig waveConfig) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(waveConfig, "waveConfig");
        this.LIZ = dataProvider;
        this.LIZIZ = waveConfig;
        Float fValueOf = Float.valueOf(6.0f);
        Float fValueOf2 = Float.valueOf(8.0f);
        Float fValueOf3 = Float.valueOf(10.0f);
        Float fValueOf4 = Float.valueOf(12.0f);
        Float fValueOf5 = Float.valueOf(14.0f);
        Float fValueOf6 = Float.valueOf(16.0f);
        Float fValueOf7 = Float.valueOf(4.0f);
        this.LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf5, fValueOf6, fValueOf5, fValueOf4, fValueOf3, fValueOf2, fValueOf, fValueOf7, fValueOf4, fValueOf3, fValueOf2, fValueOf, fValueOf7, fValueOf7, fValueOf7, fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf3, fValueOf2, fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf5, fValueOf6});
    }
}
