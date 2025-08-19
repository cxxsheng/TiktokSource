package X;

import com.bytedance.android.ec.common.api.UpdateLocalViewArgument;
import com.bytedance.android.ec.common.api.UpdateLocalViewOriginArgument;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GjL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2344561GjL extends AbstractC2344901Gjt {
    public final List<UpdateLocalViewArgument> LIZ;
    public final List<UpdateLocalViewOriginArgument> LIZIZ;

    public C2344561GjL(List<UpdateLocalViewArgument> list, List<UpdateLocalViewOriginArgument> originList) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(originList, "originList");
        this.LIZ = list;
        this.LIZIZ = originList;
    }
}
