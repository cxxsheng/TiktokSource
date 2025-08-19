package X;

import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SfA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731010SfA {
    public static final C731290Sfc LIZ(InfiniPackData infiniPackData, int i, Function0<Integer> duration) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        Intrinsics.checkNotNullParameter(duration, "duration");
        return new C731290Sfc(i, ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList())).getOriginResourcePath(), infiniPackData.getUuid(), duration);
    }
}
