package X;

import com.ss.android.ugc.aweme.RefreshTrigger;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13x9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20218813x9 implements InterfaceC1020390cYE {
    public static final C20220113xM LJJIJLIJ = new Object() { // from class: X.13xM
    };
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public long LIZLLL;
    public int LJ;
    public int LJI;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public long LJIILIIL;
    public int LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public int LJIIZILJ;
    public C454030HkU LJIJ;
    public String LJIJJ;
    public Integer LJJI;
    public Integer LJJIFFI;
    public Integer LJJII;
    public int LJJIII;
    public Long LJJIIJZLJL;
    public Long LJJIIZ;
    public int LJJIJ;
    public boolean LJJIJIIJI;
    public String LJJIJIL;
    public String LJJIJL;
    public int LJFF = 1;
    public String LJII = "";
    public String LJIIIIZZ = "";
    public String LJIIJJI = "";
    public List<Long> LJIIL = CollectionsKt__CollectionsKt.emptyList();
    public final String LJIJI = "";
    public String LJIJJLI = "null_null";
    public String LJIL = "";
    public String LJJ = "";
    public final int[] LJJIIJ = C10K4.LIZ(101);
    public StringBuilder LJJIIZI = new StringBuilder();
    public RefreshTrigger LJJIJIIJIL = RefreshTrigger.DEFAULT;

    @Override // X.InterfaceC1020390cYE
    public final int LIZ() {
        return this.LIZ;
    }

    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder("FollowFeedParams(listQueryType=");
        sb.append(this.LIZ);
        sb.append(", pullType=");
        sb.append(this.LIZIZ);
        sb.append(", followFeedStyle=");
        sb.append(this.LIZJ);
        sb.append(", cursor=");
        sb.append(this.LIZLLL);
        sb.append(", rerank_type=");
        sb.append(this.LJ);
        sb.append(", level=");
        sb.append(this.LJFF);
        sb.append(", refreshAfterVcdAuthorize=");
        sb.append(this.LJI);
        sb.append(", insertAwemeId=");
        sb.append(this.LJII);
        sb.append(", aids=");
        sb.append(this.LJIIIIZZ);
        sb.append(", pushParams=");
        sb.append(this.LJIIJJI);
        sb.append(", insertRoomIds=");
        sb.append(this.LJIIL);
        sb.append(", followGroupId=");
        sb.append(this.LJIILIIL);
        sb.append(", liveTagShow=");
        sb.append(this.LJIILJJIL);
        sb.append(", coldStart=");
        sb.append(this.LJIILL);
        sb.append(", canRefreshByCache=");
        sb.append(this.LJIILLIIL);
        sb.append(", realPullType=");
        sb.append(this.LJIIZILJ);
        sb.append(", pushDislikeBarParam=");
        sb.append(this.LJIJ);
        sb.append(", isMask='");
        sb.append(this.LJIJI);
        sb.append("', noticeCountLogId=");
        sb.append(this.LJIJJ);
        sb.append(", userAvatarShrink='");
        sb.append(this.LJIJJLI);
        sb.append("', initAwemeId='");
        sb.append(this.LJIL);
        sb.append("', initAwemeCreateTime='");
        sb.append(this.LJJ);
        sb.append("', noticeItemCount=");
        sb.append(this.LJJI);
        sb.append(", noticeLiveCount=");
        sb.append(this.LJJIFFI);
        sb.append(", noticeCountType=");
        sb.append(this.LJJII);
        sb.append(", initRefresh=");
        sb.append(this.LJJIII);
        sb.append(", imageSize=");
        int[] iArr = this.LJJIIJ;
        if (iArr != null) {
            string = Arrays.toString(iArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", noticeLinkAuthorId=");
        sb.append(this.LJJIIJZLJL);
        sb.append(", noticeLinkItemId=");
        sb.append(this.LJJIIZ);
        sb.append(", insertRoomIdsString=");
        sb.append((Object) this.LJJIIZI);
        sb.append(", alreadyLastView=");
        sb.append(this.LJJIJ);
        sb.append(")useBackup=");
        sb.append(this.LJJIJIIJI);
        sb.append("feedEnterAuthorId=");
        sb.append(this.LJJIJIL);
        sb.append("feedEnterGroupId=");
        sb.append(this.LJJIJL);
        sb.append("showCollectIdsStr=null");
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.13x9, X.13xL] */
    @JvmStatic
    public static final C20220013xL LIZIZ(FollowFeedList followFeedList) {
        int i;
        long cursor;
        LJJIJLIJ.getClass();
        final int level = 1;
        ?? r4 = new C20218813x9(level) { // from class: X.13xL
        };
        boolean zIsUseBackup = false;
        if (followFeedList != null) {
            i = followFeedList.nextRerankType;
        } else {
            i = 0;
        }
        r4.LJ = i;
        if (followFeedList != null) {
            cursor = followFeedList.getCursor();
        } else {
            cursor = 0;
        }
        r4.LIZLLL = cursor;
        if (followFeedList != null) {
            level = followFeedList.getLevel();
        }
        r4.LJFF = level;
        r4.LJIIJJI = null;
        r4.LJIIIIZZ = null;
        r4.LJIIIZ = false;
        r4.LJII = null;
        if (followFeedList != null) {
            zIsUseBackup = followFeedList.isUseBackup();
        }
        r4.LJJIJIIJI = zIsUseBackup;
        return r4;
    }

    public C20218813x9(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
