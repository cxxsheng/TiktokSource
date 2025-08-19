package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.abtest.bean.DownloadComplianceKeysButtonTextChange;
import com.ss.android.ugc.aweme.external.ShowFeedDiversionBottomBarScene;

/* renamed from: X.1AqO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196051AqO {

    @SerializedName("follow_musician")
    public C2196041AqN LIZ = new C2196041AqN();

    @SerializedName("promotion")
    public C2196041AqN LIZIZ = new C2196041AqN();

    @SerializedName("recommend")
    public C2196041AqN LIZJ = new C2196041AqN();

    @SerializedName("daily_playlist")
    public C2196041AqN LIZLLL;

    @SerializedName("friend_playlist")
    public C2196041AqN LJ;

    public C2196051AqO() {
        String str;
        C2196041AqN c2196041AqN = new C2196041AqN();
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            str = "下载汽水听今日完整歌单";
        } else if (DownloadComplianceKeysButtonTextChange.LIZIZ()) {
            str = "去听今日完整歌单";
        } else {
            str = "去汽水听今日完整歌单";
        }
        c2196041AqN.LJIIJ(str);
        c2196041AqN.LJIILJJIL(str);
        c2196041AqN.LJIIIIZZ(str);
        c2196041AqN.LJIIL(str);
        c2196041AqN.LJIIJJI("听完整版今日歌单");
        c2196041AqN.LJIILL("听完整版今日歌单");
        c2196041AqN.LJIIIZ("听完整版今日歌单");
        c2196041AqN.LJIILIIL("听完整版今日歌单");
        this.LIZLLL = c2196041AqN;
        C2196041AqN c2196041AqN2 = new C2196041AqN();
        c2196041AqN2.LJIIJ("去汽水听 TA 喜欢的音乐");
        c2196041AqN2.LJIILJJIL("去汽水听 TA 喜欢的音乐");
        c2196041AqN2.LJIIIIZZ("去汽水听 TA 喜欢的音乐");
        c2196041AqN2.LJIIL("去汽水听 TA 喜欢的音乐");
        c2196041AqN2.LJIIJJI("去听TA喜欢的音乐");
        c2196041AqN2.LJIILL("去听TA喜欢的音乐");
        c2196041AqN2.LJIIIZ("去听TA喜欢的音乐");
        c2196041AqN2.LJIILIIL("去听TA喜欢的音乐");
        this.LJ = c2196041AqN2;
    }

    public final C2196041AqN LIZ(ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarScene) {
        if (showFeedDiversionBottomBarScene != null) {
            int i = C2192481Akd.LIZ[showFeedDiversionBottomBarScene.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return this.LJ;
                            }
                            return null;
                        }
                        return this.LIZLLL;
                    }
                    return this.LIZ;
                }
                return this.LIZJ;
            }
            return this.LIZIZ;
        }
        return null;
    }
}
