package X;

import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.wavepublish.infini.utils.CompileType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T83, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T83 {
    public static final C0T85<InfiniPackData, InfiniPackSyntheticData> LIZ(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        return new C0T85<>(CompileType.IMAGE, infiniPackData, infiniPackData.getSyntheticData());
    }

    public static final C0T85<InfiniPackData, InfiniPackSyntheticData> LIZIZ(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        return new C0T85<>(CompileType.VIDEO, infiniPackData, infiniPackData.getSyntheticData());
    }
}
