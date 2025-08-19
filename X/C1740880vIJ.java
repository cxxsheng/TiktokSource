package X;

import com.ss.android.ugc.aweme.emoji.clonex.fetcher.State;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiRawData;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXMultiEmojiRawData;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vIJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740880vIJ implements InterfaceC1743320vMF<CloneXMultiEmojiRawData> {
    public final InterfaceC1743320vMF<CloneXMultiEmojiRawData> LIZ;
    public final HashMap<String, CloneXMultiEmojiRawData> LIZIZ;
    public final HashMap<String, Boolean> LIZJ;
    public final HashMap<String, Boolean> LIZLLL;
    public final Map<String, Pair<C1743250vM8, C1743230vM6>> LJ;

    @Override // X.InterfaceC1743320vMF
    public final void LIZLLL(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC1743320vMF
    public final void LIZIZ(CloneXEmojiRawData data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC1743320vMF
    public final String LIZJ(String str) {
        String eTag;
        CloneXMultiEmojiRawData cloneXMultiEmojiRawDataLJ = LJ(str);
        if (cloneXMultiEmojiRawDataLJ == null || (eTag = cloneXMultiEmojiRawDataLJ.getETag()) == null) {
            return "";
        }
        return eTag;
    }

    @Override // X.InterfaceC1743320vMF
    /* renamed from: LJIIIZ, reason: merged with bridge method [inline-methods] */
    public final CloneXMultiEmojiRawData LJ(String str) {
        if (str != null && str.length() != 0 && LJII(str)) {
            return this.LIZIZ.get(str);
        }
        return null;
    }

    public C1740880vIJ(C1740910vIM dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.LIZ = dataProvider;
        this.LIZIZ = new HashMap<>();
        this.LIZJ = new HashMap<>();
        this.LIZLLL = new HashMap<>();
        this.LJ = new HashMap();
    }

    public final boolean LJII(String str) {
        if (str == null || str.length() == 0 || Intrinsics.areEqual(str, C1740940vIP.LIZIZ().getSecUid())) {
            return false;
        }
        Boolean bool = this.LIZJ.get(str);
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2) || !Intrinsics.areEqual(this.LIZLLL.get(str), bool2)) {
            return false;
        }
        return true;
    }

    public final void LJIIIIZZ(String str) {
        if (str == null || str.length() == 0 || Intrinsics.areEqual(str, C1740940vIP.LIZIZ().getSecUid()) || !LJII(str)) {
            return;
        }
        Pair<C1743250vM8, C1743230vM6> pairLJIIJ = LJIIJ(str);
        if (pairLJIIJ.getSecond().LIZLLL == State.RUNNING) {
            return;
        }
        pairLJIIJ.getSecond().LIZIZ();
    }

    public final Pair<C1743250vM8, C1743230vM6> LJIIJ(String str) {
        Pair<C1743250vM8, C1743230vM6> pair = (Pair) ((HashMap) this.LJ).get(str);
        if (pair == null) {
            C1743250vM8 c1743250vM8 = new C1743250vM8(this, str);
            C1743230vM6 c1743230vM6 = new C1743230vM6(this, c1743250vM8, str);
            c1743250vM8.LIZLLL = c1743230vM6;
            Pair<C1743250vM8, C1743230vM6> pair2 = new Pair<>(c1743250vM8, c1743230vM6);
            ((HashMap) this.LJ).put(str, pair2);
            return pair2;
        }
        return pair;
    }

    public final void LJFF(String str) {
        if (str == null) {
            for (Map.Entry entry : ((HashMap) this.LJ).entrySet()) {
                ((Pair) entry.getValue()).getFirst().getClass();
                ((C1743230vM6) ((Pair) entry.getValue()).getSecond()).LIZJ();
            }
            return;
        }
        Pair pair = (Pair) ((HashMap) this.LJ).get(str);
        if (pair != null) {
            pair.getFirst().getClass();
            ((C1743230vM6) pair.getSecond()).LIZJ();
        }
    }

    @Override // X.InterfaceC1743320vMF
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public final void LIZ(CloneXMultiEmojiRawData data, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (str != null && str.length() != 0) {
            this.LIZIZ.put(str, data);
            this.LIZ.LIZ(data, str);
        }
    }
}
