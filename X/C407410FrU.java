package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FrU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407410FrU {

    @SerializedName("mix_info")
    public final MixStruct LIZ;

    @SerializedName("aweme_list")
    public final List<Aweme> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407410FrU)) {
            return false;
        }
        C407410FrU c407410FrU = (C407410FrU) obj;
        return Intrinsics.areEqual(this.LIZ, c407410FrU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c407410FrU.LIZIZ);
    }

    public final int hashCode() {
        MixStruct mixStruct = this.LIZ;
        int iHashCode = (mixStruct == null ? 0 : mixStruct.hashCode()) * 31;
        List<Aweme> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecCompilationCard(mixInfo=");
        sb.append(this.LIZ);
        sb.append(", awemeList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> LIZ() {
        return this.LIZIZ;
    }

    public final MixStruct LIZIZ() {
        return this.LIZ;
    }

    public C407410FrU() {
        this(new MixStruct(), new ArrayList());
    }

    public C407410FrU(MixStruct mixStruct, List<Aweme> list) {
        this.LIZ = mixStruct;
        this.LIZIZ = list;
    }
}
