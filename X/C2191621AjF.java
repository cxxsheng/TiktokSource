package X;

import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.AutoPlaylistDetailResponse;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AjF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2191621AjF {
    public static AbstractC2194381Anh LIZIZ() {
        AbstractC2194381Anh abstractC2194381AnhLIZ;
        HashMap<MDPageKey, C2191641AjH> map = C2191641AjH.LJFF;
        if (map != null) {
            Iterator<Map.Entry<MDPageKey, C2191641AjH>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                C2191221Aib c2191221Aib = it.next().getValue().LIZIZ;
                if (c2191221Aib != null && (abstractC2194381AnhLIZ = c2191221Aib.LIZ()) != null) {
                    return abstractC2194381AnhLIZ;
                }
            }
        }
        return null;
    }

    public static C2189451Afk LIZJ(MDPageKey pageKey) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        return LIZ(pageKey).LIZ;
    }

    public static C2191221Aib LIZLLL(MDPageKey pageKey) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        return LIZ(pageKey).LIZIZ;
    }

    public static C2191641AjH LIZ(MDPageKey mDPageKey) {
        if (C2191641AjH.LJFF == null) {
            C2191641AjH.LJFF = new HashMap<>();
        }
        HashMap<MDPageKey, C2191641AjH> map = C2191641AjH.LJFF;
        Intrinsics.checkNotNull(map);
        C2191641AjH c2191641AjH = map.get(mDPageKey);
        if (c2191641AjH == null) {
            c2191641AjH = new C2191641AjH(mDPageKey);
            map.put(mDPageKey, c2191641AjH);
        }
        return c2191641AjH;
    }

    public static void LJ(MDPageKey pageKey) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        C2191641AjH c2191641AjHLIZ = LIZ(pageKey);
        C2189451Afk c2189451Afk = c2191641AjHLIZ.LIZ;
        ArrayList<MDMediaStruct> arrayList = c2189451Afk.LIZ;
        if (arrayList != null) {
            arrayList.clear();
        }
        c2189451Afk.LIZIZ.clear();
        c2189451Afk.LIZJ.clear();
        c2189451Afk.LJ = null;
        c2189451Afk.LJFF = null;
        BehaviorSubject<List<MDMediaStruct>> behaviorSubject = c2189451Afk.LJI;
        if (behaviorSubject != null) {
            Intrinsics.checkNotNull(behaviorSubject);
            behaviorSubject.onComplete();
            c2189451Afk.LJI = null;
        }
        BehaviorSubject<List<IPlayable>> behaviorSubject2 = c2189451Afk.LJII;
        if (behaviorSubject2 != null) {
            behaviorSubject2.onComplete();
        }
        c2189451Afk.LJII = null;
        BehaviorSubject<AutoPlaylistDetailResponse> behaviorSubject3 = c2189451Afk.LJIIIIZZ;
        if (behaviorSubject3 != null) {
            behaviorSubject3.onComplete();
        }
        c2189451Afk.LJIIIIZZ = null;
        C2193241Alr.g = null;
        c2191641AjHLIZ.LIZIZ = null;
        c2191641AjHLIZ.LIZJ = null;
        c2191641AjHLIZ.LIZLLL = null;
        c2191641AjHLIZ.LJ = null;
    }
}
