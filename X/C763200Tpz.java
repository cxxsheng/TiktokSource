package X;

import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.forward.gesture.IBaseGestureProcessorProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tpz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763200Tpz {
    public static final AbstractC762950Tpa LIZ(Context context, String layoutTag, CreationData creationData, Pair<Integer, Integer> previewSize) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutTag, "layoutTag");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        IBaseGestureProcessorProvider.LIZ.getClass();
        List<IBaseGestureProcessorProvider> value = IBaseGestureProcessorProvider.Companion.LIZIZ.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (((IBaseGestureProcessorProvider) obj).LIZIZ(layoutTag)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() <= 1) {
            if (arrayList.isEmpty()) {
                return null;
            }
            return ((IBaseGestureProcessorProvider) arrayList.get(0)).LIZ(context, creationData, previewSize);
        }
        throw new IllegalStateException("invalid tag for target gesture processor");
    }
}
