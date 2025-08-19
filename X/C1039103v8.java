package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03v8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1039103v8 {

    @SerializedName("app_white_list")
    public final List<Integer> LIZ;

    @SerializedName("popup_ai_pet_elf_setting")
    public final C1039003v7 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1039103v8)) {
            return false;
        }
        C1039103v8 c1039103v8 = (C1039103v8) obj;
        return Intrinsics.areEqual(this.LIZ, c1039103v8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1039103v8.LIZIZ);
    }

    public final int hashCode() {
        List<Integer> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C1039003v7 c1039003v7 = this.LIZIZ;
        return iHashCode + (c1039003v7 != null ? c1039003v7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PetAIFEConfigSettingConfig(appWhiteList=");
        sb.append(this.LIZ);
        sb.append(", popupAiPetElfSetting=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LIZ;
    }

    public final C1039003v7 LIZIZ() {
        return this.LIZIZ;
    }

    public C1039103v8() {
        this(null, null);
    }

    public C1039103v8(List<Integer> list, C1039003v7 c1039003v7) {
        this.LIZ = list;
        this.LIZIZ = c1039003v7;
    }
}
