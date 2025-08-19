package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.experiment.ProfileTabLongPressPanelExp;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryIdStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.PostLayoutType;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1DXT, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DXT extends AbstractC19264310Ic {
    public static final /* synthetic */ int LJJI = 0;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public Aweme LJIIZILJ;
    public Aweme LJIJ;
    public String LJIJI;
    public String LJIJJ;
    public JSONObject LJIJJLI;
    public AbstractC1331840keZ<Aweme> LJIL;
    public Fragment LJJ;
    public final String LJII = "AwemeViewHolder2_User";
    public PostLayoutType LJIIJ = PostLayoutType.triplex;

    public final boolean LJJIFFI() {
        if (this.LJIIJ == PostLayoutType.waterfall) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    public final boolean LJJIJ(Aweme aweme) {
        return C21316618Nl.LIZ(this.LJIIIIZZ, aweme, LJJIFFI());
    }

    public final boolean LJJIIZI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (this.LJIIIZ && this.LJIIIIZZ == 0) {
            return C1DXD.LJI(this.LJIIIIZZ, LJIIIZ(), aweme, false);
        }
        return true;
    }

    public final boolean LJJIJIIJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LJJIIZI(aweme) && this.LJIIIZ) {
            return true;
        }
        return false;
    }

    public static boolean LJJII(Aweme aweme) {
        if (C10HR.LIZ(aweme)) {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (privacyPermissionService.LJIIJ()) {
                if (privacyPermissionService.LJJJJLI(aweme) || privacyPermissionService.LJJL(aweme) || privacyPermissionService.LJIJI(aweme)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean LJJ(Aweme aweme) {
        boolean z;
        if (ProfileTabLongPressPanelExp.LIZ()) {
            return LJJI(aweme);
        }
        if (!LJJI(aweme)) {
            return false;
        }
        int i = this.LJIIIIZZ;
        if (i == 0) {
            if (!this.LJIIIZ) {
                return false;
            }
        } else {
            if (i != 16) {
                if (i == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (0 == 0 && !z) {
                    return false;
                }
            }
            if (!this.LJIIIZ) {
                return false;
            }
        }
        return true;
    }

    public final boolean LJJI(Aweme aweme) {
        C1DXG c1dxg = C1DXG.LIZ;
        int i = this.LJIIIIZZ;
        boolean z = this.LJIIIZ;
        c1dxg.getClass();
        boolean zLIZ = C1DXG.LIZ(i, aweme, z);
        if (aweme != null && !aweme.isInReviewing() && !zLIZ && NetworkUtils.isNetworkAvailable(LJIIIZ()) && !MusicCardExtKt.LIZIZ(aweme)) {
            return true;
        }
        return false;
    }

    public final void LJJIIJZLJL(int i) {
        String aid;
        Aweme aweme;
        Fragment fragment = this.LJJ;
        if (fragment != null) {
            C19361110i6 c19361110i6LIZ = C19293210Tf.LIZ(fragment, this.LJIIIZ);
            c19361110i6LIZ.LIZIZ(i, this.LJIIIIZZ);
            c19361110i6LIZ.LJIJJ.getClass();
            C19264210Ib c19264210Ib = (C19264210Ib) this.LIZLLL;
            if (c19264210Ib == null || (aweme = c19264210Ib.LIZ) == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            c19361110i6LIZ.LJIIJJI(i, this.LJIIIIZZ, aid, false);
            C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(this.LJIIIZ);
            if (c19361010i5LIZ != null) {
                c19361010i5LIZ.LIZIZ(this.LJIIIIZZ);
            }
        }
    }

    public final void LJJIIZ(int i) {
        String aid;
        Aweme aweme;
        Fragment fragment = this.LJJ;
        if (fragment != null) {
            C19361110i6 c19361110i6LIZ = C19293210Tf.LIZ(fragment, this.LJIIIZ);
            c19361110i6LIZ.LIZIZ(i, this.LJIIIIZZ);
            c19361110i6LIZ.LJIJJ.getClass();
            C19264210Ib c19264210Ib = (C19264210Ib) this.LIZLLL;
            if (c19264210Ib == null || (aweme = c19264210Ib.LIZ) == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            c19361110i6LIZ.LJIIJJI(i, this.LJIIIIZZ, aid, true);
            C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(this.LJIIIZ);
            if (c19361010i5LIZ != null) {
                c19361010i5LIZ.LIZIZ(this.LJIIIIZZ);
            }
        }
    }

    public final boolean LJJIII(Aweme aweme) {
        Aweme aweme2;
        StoryGroupStruct storyGroup;
        List<StoryIdStruct> storyIdList;
        if (aweme == null || (aweme2 = this.LJIIZILJ) == null) {
            return false;
        }
        String aid = aweme2.getAid();
        VideoHighLightIds videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(aweme2);
        if (videoHighLightIdsLIZ != null) {
            aid = videoHighLightIdsLIZ.getParentAid();
        }
        if (!TextUtils.equals(aid, C21629519e6.LJFF(aweme))) {
            if (!C2319041FjH.LIZIZ.LJIIJ() || aweme2.getAid() == null || !C21629519e6.LJIJI(aweme2) || !C21629519e6.LJIJI(aweme) || (storyGroup = aweme.getStoryGroup()) == null || (storyIdList = storyGroup.getStoryIdList()) == null) {
                return false;
            }
            int size = storyIdList.size();
            for (int i = 0; i < size; i++) {
                if (!TextUtils.equals(aweme2.getAid(), storyIdList.get(i).getStoryId())) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.Boolean] */
    public final boolean LJJIIJ(Aweme aweme) {
        int size;
        boolean z;
        boolean z2;
        int i;
        int i2;
        List<StoryStruct> storyList;
        if (aweme != null && aweme.getStatus() != null) {
            Boolean cache = SharePrefCache.inst().getIsPrivateAvailable().getCache();
            StoryGroupStruct storyGroup = aweme.getStoryGroup();
            if (storyGroup != null && (storyList = storyGroup.getStoryList()) != null) {
                size = storyList.size();
            } else {
                size = 0;
            }
            if (size <= 1 && !FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIIIZZ(this.LJIILJJIL)) {
                z = false;
            } else {
                z = true;
            }
            if (aweme.isStory() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (cache.booleanValue() && ((this.LJIIIZ && this.LJIIIIZZ == 0) || C10HR.LIZ(aweme) || ((C10HR.LIZ(aweme) && ((i2 = this.LJIIIIZZ) == 0 || i2 == 2 || i2 == 16 || i2 == 38)) || (!C10HR.LIZ(aweme) && ((i = this.LJIIIIZZ) == 0 || i == 2 || i == 16 || i == 38))))) {
                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                if ((!privacyPermissionService.LJJJIL(aweme) || LJJII(aweme)) && !privacyPermissionService.LJIILL(aweme) && (!z2 || C21629519e6.LJJJZ(aweme))) {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Boolean.TRUE;
                    }
                    if (((Boolean) callScope.getCallResult().value).booleanValue()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
