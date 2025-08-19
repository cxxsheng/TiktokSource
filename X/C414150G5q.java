package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414150G5q extends C414130G5o {
    @Override // X.C414130G5o, X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.C414130G5o, X.AbstractC1023460cdB
    public final boolean needCheckEmptyForQueryType() {
        return false;
    }

    @Override // X.C414130G5o, X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        String str;
        boolean zBooleanValue;
        Boolean bool;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length < 4 || (str = (String) params[1]) == null) {
            return;
        }
        Object obj = params[3];
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.mListQueryType = 1;
        this.mIsLoading = true;
        LJIIJJI(20, 2, str, "", zBooleanValue, null, 0L, this.c, this.f1563m, this.b);
    }
}
