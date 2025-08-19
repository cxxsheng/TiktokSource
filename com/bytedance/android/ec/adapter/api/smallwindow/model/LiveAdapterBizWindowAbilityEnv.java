package com.bytedance.android.ec.adapter.api.smallwindow.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class LiveAdapterBizWindowAbilityEnv {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Function1<Integer, Boolean> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveAdapterBizWindowAbilityEnv)) {
            return false;
        }
        LiveAdapterBizWindowAbilityEnv liveAdapterBizWindowAbilityEnv = (LiveAdapterBizWindowAbilityEnv) obj;
        return Intrinsics.areEqual(this.LIZ, liveAdapterBizWindowAbilityEnv.LIZ) && Intrinsics.areEqual(this.LIZIZ, liveAdapterBizWindowAbilityEnv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, liveAdapterBizWindowAbilityEnv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, liveAdapterBizWindowAbilityEnv.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Function1<Integer, Boolean> function1 = this.LIZLLL;
        return iHashCode3 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveAdapterBizWindowAbilityEnv(roomId=");
        sb.append(this.LIZ);
        sb.append(", anchorId=");
        sb.append(this.LIZIZ);
        sb.append(", requestId=");
        sb.append(this.LIZJ);
        sb.append(", isShowingOnToolbar=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAnchorId() {
        return this.LIZIZ;
    }

    public final String getRequestId() {
        return this.LIZJ;
    }

    public final String getRoomId() {
        return this.LIZ;
    }

    public final Function1<Integer, Boolean> isShowingOnToolbar() {
        return this.LIZLLL;
    }

    public LiveAdapterBizWindowAbilityEnv() {
        this(null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LiveAdapterBizWindowAbilityEnv(String str, String str2, String str3, Function1<? super Integer, Boolean> function1) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = function1;
    }
}
