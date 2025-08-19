package X;

import android.content.Context;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tI1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1663820tI1 {
    public final HorizonStruct LIZ;
    public final HorizonParams LIZIZ;

    public abstract void LIZ(Context context, C1664020tIL c1664020tIL);

    public AbstractC1663820tI1(HorizonStruct data, HorizonParams params) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = data;
        this.LIZIZ = params;
    }
}
