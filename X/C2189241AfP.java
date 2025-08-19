package X;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AfP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2189241AfP {
    public static final C2189241AfP LIZJ = new C2189241AfP("dsp_recommend", "dsp_recommend");
    public static final C2189241AfP LIZLLL = new C2189241AfP("my_music", "my_music");
    public static final C2189241AfP LJ = new C2189241AfP("collection_recommend", "collection_recommend");
    public static final C2189241AfP LJFF = new C2189241AfP("others_music", "others_music");
    public static final C2189241AfP LJI = new C2189241AfP("song_list", "song_list");
    public static final C2189241AfP LJII = new C2189241AfP("origin_list", "origin_music_list");
    public static final C2189241AfP LJIIIIZZ = new C2189241AfP("_empty", "_empty_queue");
    public static final C2189241AfP LJIIIZ = new C2189241AfP("playlist_anchor", "playlist_anchor");
    public static final C2189241AfP LJIIJ = new C2189241AfP("luna_daily_mix", "luna_daily_mix");
    public static final C2189241AfP LJIIJJI = new C2189241AfP("luna_search_recommend", "luna_search_recommend");
    public final String LIZ;
    public final String LIZIZ;

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public final boolean LIZ() {
        if (!Intrinsics.areEqual(this, LIZLLL) && !Intrinsics.areEqual(this, LJFF) && !Intrinsics.areEqual(this, LJ) && !Intrinsics.areEqual(this, LJI)) {
            return false;
        }
        return true;
    }

    public final boolean LIZIZ() {
        if (!Intrinsics.areEqual(this, LIZLLL) && !Intrinsics.areEqual(this, LJFF) && !Intrinsics.areEqual(this, LJ) && !Intrinsics.areEqual(this, LJI) && !Intrinsics.areEqual(this, LJII)) {
            return false;
        }
        return true;
    }

    public final boolean LIZJ(C2189241AfP c2189241AfP) {
        String str;
        String str2 = this.LIZ;
        if (c2189241AfP != null) {
            str = c2189241AfP.LIZ;
        } else {
            str = null;
        }
        return TextUtils.equals(str2, str);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C2189241AfP.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playerservice.api.PlaylistType");
        C2189241AfP c2189241AfP = (C2189241AfP) obj;
        if (Intrinsics.areEqual(this.LIZ, c2189241AfP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2189241AfP.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C2189241AfP(String name, String eventValue) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(eventValue, "eventValue");
        this.LIZ = name;
        this.LIZIZ = eventValue;
    }
}
