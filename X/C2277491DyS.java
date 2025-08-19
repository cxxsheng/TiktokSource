package X;

import com.bytedance.android.format.model.SingleSong;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DyS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277491DyS implements State {
    public final Boolean a;
    public final SingleSong b;
    public final Float c;
    public final List<SingleSong> d;
    public final Long e;

    public C2277491DyS() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2277491DyS)) {
            return false;
        }
        C2277491DyS c2277491DyS = (C2277491DyS) obj;
        return Intrinsics.areEqual(this.a, c2277491DyS.a) && Intrinsics.areEqual(this.b, c2277491DyS.b) && Intrinsics.areEqual((Object) this.c, (Object) c2277491DyS.c) && Intrinsics.areEqual(this.d, c2277491DyS.d) && Intrinsics.areEqual(this.e, c2277491DyS.e);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        SingleSong singleSong = this.b;
        int iHashCode2 = (iHashCode + (singleSong == null ? 0 : singleSong.hashCode())) * 31;
        Float f = this.c;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        List<SingleSong> list = this.d;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.e;
        return iHashCode4 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatLiveMusicPanelState(showMusicPanel=");
        sb.append(this.a);
        sb.append(", currentSelectedMusic=");
        sb.append(this.b);
        sb.append(", currentVolume=");
        sb.append(this.c);
        sb.append(", songList=");
        sb.append(this.d);
        sb.append(", firstSongId=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C2277491DyS(int i) {
        this(Boolean.FALSE, null, Float.valueOf(1.0f), null, null);
    }

    public C2277491DyS(Boolean bool, SingleSong singleSong, Float f, List<SingleSong> list, Long l) {
        this.a = bool;
        this.b = singleSong;
        this.c = f;
        this.d = list;
        this.e = l;
    }

    public static C2277491DyS LIZ(C2277491DyS c2277491DyS, Boolean bool, SingleSong singleSong, Float f, List list, Long l, int i) {
        Long l2 = l;
        List list2 = list;
        Float f2 = f;
        SingleSong singleSong2 = singleSong;
        Boolean bool2 = bool;
        if ((i & 1) != 0) {
            bool2 = c2277491DyS.a;
        }
        if ((i & 2) != 0) {
            singleSong2 = c2277491DyS.b;
        }
        if ((i & 4) != 0) {
            f2 = c2277491DyS.c;
        }
        if ((i & 8) != 0) {
            list2 = c2277491DyS.d;
        }
        if ((i & 16) != 0) {
            l2 = c2277491DyS.e;
        }
        c2277491DyS.getClass();
        return new C2277491DyS(bool2, singleSong2, f2, list2, l2);
    }
}
