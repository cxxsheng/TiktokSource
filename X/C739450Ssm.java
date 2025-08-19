package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network.HashtagNetworkState;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ssm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739450Ssm {
    public final HashTagSticker LIZ;
    public final Boolean LIZIZ;
    public final List<C0U4F> LIZJ;
    public final HashtagNetworkState LIZLLL;
    public final int LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C739450Ssm)) {
            return false;
        }
        C739450Ssm c739450Ssm = (C739450Ssm) obj;
        return Intrinsics.areEqual(this.LIZ, c739450Ssm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c739450Ssm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c739450Ssm.LIZJ) && this.LIZLLL == c739450Ssm.LIZLLL && this.LJ == c739450Ssm.LJ && this.LJFF == c739450Ssm.LJFF;
    }

    public final int hashCode() {
        HashTagSticker hashTagSticker = this.LIZ;
        int iHashCode = (hashTagSticker == null ? 0 : hashTagSticker.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List<C0U4F> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        HashtagNetworkState hashtagNetworkState = this.LIZLLL;
        return ((((iHashCode3 + (hashtagNetworkState != null ? hashtagNetworkState.hashCode() : 0)) * 31) + this.LJ) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HashtagStickerEditStates(editSticker=");
        sb.append(this.LIZ);
        sb.append(", showState=");
        sb.append(this.LIZIZ);
        sb.append(", hashtagDataList=");
        sb.append(this.LIZJ);
        sb.append(", networkState=");
        sb.append(this.LIZLLL);
        sb.append(", exitOperationType=");
        sb.append(this.LJ);
        sb.append(", inRecordPage=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C739450Ssm(HashTagSticker hashTagSticker, Boolean bool, List<C0U4F> list, HashtagNetworkState hashtagNetworkState, int i, boolean z) {
        this.LIZ = hashTagSticker;
        this.LIZIZ = bool;
        this.LIZJ = list;
        this.LIZLLL = hashtagNetworkState;
        this.LJ = i;
        this.LJFF = z;
    }

    public static C739450Ssm LIZ(C739450Ssm c739450Ssm, HashTagSticker hashTagSticker, Boolean bool, List list, HashtagNetworkState hashtagNetworkState, int i, boolean z, int i2) {
        boolean z2 = z;
        int i3 = i;
        HashtagNetworkState hashtagNetworkState2 = hashtagNetworkState;
        List list2 = list;
        Boolean bool2 = bool;
        HashTagSticker hashTagSticker2 = hashTagSticker;
        if ((i2 & 1) != 0) {
            hashTagSticker2 = c739450Ssm.LIZ;
        }
        if ((i2 & 2) != 0) {
            bool2 = c739450Ssm.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            list2 = c739450Ssm.LIZJ;
        }
        if ((i2 & 8) != 0) {
            hashtagNetworkState2 = c739450Ssm.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            i3 = c739450Ssm.LJ;
        }
        if ((i2 & 32) != 0) {
            z2 = c739450Ssm.LJFF;
        }
        c739450Ssm.getClass();
        return new C739450Ssm(hashTagSticker2, bool2, list2, hashtagNetworkState2, i3, z2);
    }
}
