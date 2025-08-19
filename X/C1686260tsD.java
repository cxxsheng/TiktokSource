package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.EpisodeHighlight;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tsD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686260tsD implements QModel, InterfaceC945440abL, C09CC, InterfaceC2178808Yt {
    public final Aweme a;
    public final C1666720tMh b;

    @Override // X.C09CC
    public final InterfaceC1399020mOv getSeekbarPlayerModel() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    @Override // X.InterfaceC2178808Yt
    public final InterfaceC2178708Ys LIZLLL() {
        return this.b;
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
        return new InterfaceC1366030lXi() { // from class: X.1IEd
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
                return C1IEU.LJFF(this);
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
                String uid;
                User author;
                Map<String, String> mapLJFF = MLVideoCommonMobExtentionsKt.LJFF(this.LIZ.a, "homepage_mediumvideo");
                C2327008xN c2327008xN = new C2327008xN();
                C1686260tsD c1686260tsD = this.LIZ;
                C2326908xM c2326908xM = new C2326908xM();
                c2326908xM.LIZ = "click_progress_bar";
                Pair[] pairArr = new Pair[12];
                pairArr[0] = TuplesKt.to("enter_from", "homepage_mediumvideo");
                String aid = c1686260tsD.a.getAid();
                Object obj = "";
                if (aid == null) {
                    aid = "";
                }
                pairArr[1] = TuplesKt.to("group_id", aid);
                pairArr[2] = TuplesKt.to("is_clear", "0");
                pairArr[3] = TuplesKt.to("is_landscape_status", "0");
                pairArr[4] = TuplesKt.to("aweme_type", String.valueOf(c1686260tsD.a.getAwemeType()));
                pairArr[5] = TuplesKt.to("is_medium_video_page", ProfileManager.VERSION);
                Aweme aweme = c1686260tsD.a;
                if (aweme == null || (author = aweme.getAuthor()) == null || (uid = author.getUid()) == null) {
                    uid = "";
                }
                pairArr[6] = TuplesKt.to("author_id", uid);
                LinkedHashMap linkedHashMap = (LinkedHashMap) mapLJFF;
                Object obj2 = linkedHashMap.get("data_type");
                if (obj2 == null) {
                    obj2 = "";
                }
                pairArr[7] = TuplesKt.to("data_type", obj2);
                Object obj3 = linkedHashMap.get("id");
                if (obj3 == null) {
                    obj3 = "";
                }
                pairArr[8] = TuplesKt.to("id", obj3);
                Object obj4 = linkedHashMap.get("recommend_type");
                if (obj4 == null) {
                    obj4 = "";
                }
                pairArr[9] = TuplesKt.to("recommend_type", obj4);
                Object obj5 = linkedHashMap.get("item_duration");
                if (obj5 == null) {
                    obj5 = "";
                }
                pairArr[10] = TuplesKt.to("item_duration", obj5);
                Object obj6 = linkedHashMap.get("card_type");
                if (obj6 != null) {
                    obj = obj6;
                }
                pairArr[11] = TuplesKt.to("card_type", obj);
                c2326908xM.LIZIZ = MapsKt__MapsKt.mutableMapOf(pairArr);
                c2327008xN.LIZ = c2326908xM;
                return c2327008xN;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0tMh] */
    public C1686260tsD(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = aweme;
        this.b = new InterfaceC1666690tMe() { // from class: X.0tMh
            @Override // X.InterfaceC2178708Ys
            public final String getEnterFrom() {
                return "homepage_mediumvideo";
            }

            @Override // X.InterfaceC2178708Ys
            public final int getPageType() {
                return 0;
            }

            @Override // X.InterfaceC2178708Ys
            public final Aweme getAweme() {
                return this.LIZ.a;
            }
        };
    }
}
