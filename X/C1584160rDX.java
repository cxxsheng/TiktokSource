package X;

import com.bytedance.android.live.profit.vip.IEmoji;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rDX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1584160rDX {
    public final List<IEmoji> LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final C0AY7 LJI;
    public final boolean LJII;
    public final int LJIIIIZZ;
    public final C262300A9p LJIIIZ;
    public final long LJIIJ;
    public final int LJIIJJI;

    public C1584160rDX() {
        this(null, 0, false, 0, false, false, null, false, 0, 0L, 0, 4095);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1584160rDX)) {
            return false;
        }
        C1584160rDX c1584160rDX = (C1584160rDX) obj;
        return Intrinsics.areEqual(this.LIZ, c1584160rDX.LIZ) && this.LIZIZ == c1584160rDX.LIZIZ && this.LIZJ == c1584160rDX.LIZJ && this.LIZLLL == c1584160rDX.LIZLLL && this.LJ == c1584160rDX.LJ && this.LJFF == c1584160rDX.LJFF && Intrinsics.areEqual(this.LJI, c1584160rDX.LJI) && this.LJII == c1584160rDX.LJII && this.LJIIIIZZ == c1584160rDX.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1584160rDX.LJIIIZ) && this.LJIIJ == c1584160rDX.LJIIJ && this.LJIIJJI == c1584160rDX.LJIIJJI;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        C0AY7 c0ay7 = this.LJI;
        int iHashCode2 = (((((((iHashCode + (c0ay7 == null ? 0 : c0ay7.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ) * 31) + hashCode()) * 31;
        long j = this.LJIIJ;
        return ((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.LJIIJJI;
    }

    public final String toString() {
        return "SubscribeInfo(emojiList=" + this.LIZ + ", status=" + this.LIZIZ + ", isMember=" + this.LIZJ + ", memberType=" + this.LIZLLL + ", entrance=" + this.LJ + ", entranceTab=" + this.LJFF + ", emojiTabInfo=" + this.LJI + ", isVsRoom=" + this.LJII + ", level=" + this.LJIIIIZZ + ", subscribeGiftInfo=" + this.LJIIIZ + ", expiredTime=" + this.LJIIJ + ", initStatus=" + this.LJIIJJI + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1584160rDX(List emojiList, int i, boolean z, int i2, boolean z2, boolean z3, C0AY7 c0ay7, boolean z4, int i3, long j, int i4, int i5) {
        emojiList = (i5 & 1) != 0 ? new ArrayList() : emojiList;
        i = (i5 & 2) != 0 ? 0 : i;
        z = (i5 & 4) != 0 ? false : z;
        i2 = (i5 & 8) != 0 ? -1 : i2;
        z2 = (i5 & 16) != 0 ? false : z2;
        z3 = (i5 & 32) != 0 ? false : z3;
        c0ay7 = (i5 & 64) != 0 ? null : c0ay7;
        z4 = (i5 & 128) != 0 ? false : z4;
        int i6 = (i5 & 256) == 0 ? i3 : 0;
        C262300A9p subscribeGiftInfo = (i5 & 512) != 0 ? new Object() { // from class: X.0A9p

            @SerializedName("use_advanced_effect")
            public boolean LIZ;

            @SerializedName("gift_id")
            public long LIZIZ;

            @SerializedName("effect_config")
            public String LIZJ = "";

            @SerializedName("effect_schema")
            public String LIZLLL = "";

            @SerializedName("effect_resource")
            public Map<String, String> LJ = new LinkedHashMap();
        } : null;
        j = (i5 & 1024) != 0 ? 0L : j;
        int i7 = (i5 & 2048) == 0 ? i4 : -1;
        Intrinsics.checkNotNullParameter(emojiList, "emojiList");
        Intrinsics.checkNotNullParameter(subscribeGiftInfo, "subscribeGiftInfo");
        this.LIZ = emojiList;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = i2;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = c0ay7;
        this.LJII = z4;
        this.LJIIIIZZ = i6;
        this.LJIIIZ = subscribeGiftInfo;
        this.LJIIJ = j;
        this.LJIIJJI = i7;
    }
}
