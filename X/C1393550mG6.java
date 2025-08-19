package X;

import com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mG6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393550mG6 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final List<BeautyComposerInfo> LIZ(List<BeautyComposerInfo> nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        ArrayList arrayList = new ArrayList();
        for (Object obj : nodes) {
            if (!Intrinsics.areEqual(((BeautyComposerInfo) obj).a, "EFFECT_ID_TYPE_FILTER")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
