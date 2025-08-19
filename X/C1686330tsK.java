package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.IDanDataProvider;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.EpisodeHighlight;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tsK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686330tsK implements QModel, InterfaceC945440abL, C09CC, IDanDataProvider, InterfaceC1684670tpe {
    public Aweme a;
    public Aweme b;
    public boolean g;
    public final String c = "";
    public final String d = "related_video_page";
    public final String e = "";
    public String f = "bottom_bar";
    public final String h = "";

    @Override // X.C09CC
    public final InterfaceC1399020mOv getSeekbarPlayerModel() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    @Override // X.InterfaceC1684670tpe
    public final Aweme LIZ() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.feed.model.IDanDataProvider
    public final String LIZIZ() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.feed.model.IDanDataProvider
    public final Aweme LJII() {
        return this.a;
    }

    @Override // X.InterfaceC1686310tsI
    public final C2372809Bj getAwemeInfo() {
        return new C2372809Bj(this.a);
    }

    @Override // X.C0Y56
    public final InterfaceC1684060tof getPlayModel() {
        return new C1686240tsB(this);
    }

    @Override // X.C09CC
    public final OISeekbarModel getSeekbarModel() {
        return new InterfaceC1366030lXi() { // from class: X.1IEb
            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final boolean LJI() {
                return true;
            }

            @Override // X.InterfaceC1366030lXi, com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final Pair<Integer, Integer> LIZ() {
                return C1IEU.LJII(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final long LIZIZ() {
                return C1IEU.LIZIZ(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final long LIZLLL() {
                return C1IEU.LJ(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final List<EpisodeHighlight> LJ() {
                return C1IEU.LIZLLL(this);
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final boolean LJFF() {
                return C1IEU.LJI(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final Aweme LJII() {
                return this.LIZ.a;
            }

            @Override // X.InterfaceC1366030lXi
            public final List<ChapterInfo> LJIIIIZZ() {
                return C1IEU.LIZ(this);
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final long duration() {
                return C1IEU.LIZIZ(this);
            }

            @Override // X.InterfaceC1366030lXi, com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final String getSourceId() {
                return C1IEU.LIZJ(this);
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final C2327008xN LIZJ() {
                String authorUid;
                String aid;
                C2327008xN c2327008xN = new C2327008xN();
                C1686330tsK c1686330tsK = this.LIZ;
                C2326908xM c2326908xM = new C2326908xM();
                c2326908xM.LIZ = "click_progress_bar";
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("ancestor_enter_method", c1686330tsK.e);
                linkedHashMap.put("enter_from", c1686330tsK.d);
                Aweme aweme = c1686330tsK.a;
                String str = "";
                if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
                    authorUid = "";
                }
                linkedHashMap.put("author_id", authorUid);
                Aweme aweme2 = c1686330tsK.a;
                if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                    str = aid;
                }
                linkedHashMap.put("group_id", str);
                String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(c1686330tsK.a));
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAwemeLogPb(...)");
                linkedHashMap.put("log_pb", strLIZIZ);
                linkedHashMap.put("is_landscape_status", "0");
                linkedHashMap.putAll(C2379609Dz.LJ(c1686330tsK.a));
                c2326908xM.LIZIZ = linkedHashMap;
                c2327008xN.LIZ = c2326908xM;
                return c2327008xN;
            }
        };
    }
}
