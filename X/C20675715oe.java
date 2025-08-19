package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.commerce.DouPlusEntry;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareScene;
import com.bytedance.android.livehostapi.business.depend.share.ShareSubScene;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeCorrelationSeasonInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeShare;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.SeasonBriefInfo;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.15oe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20675715oe {
    public String LIZ;
    public long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public long LJ;
    public String LJFF;
    public final long LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final IImageModel LJIIIZ;
    public final IImageModel LJIIJ;
    public final IImageModel LJIIJJI;
    public IImageModel LJIIL;
    public final String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public final String LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public boolean LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public final long LJJ;
    public final long LJJI;
    public final String LJJIFFI;
    public final String LJJII;
    public DouPlusEntry LJJIII;
    public final String LJJIIJ;
    public final IRoom LJJIIJZLJL;
    public Map<String, String> LJJIIZ;
    public boolean LJJIIZI;
    public long LJJIJ;
    public boolean LJJIJIIJI;
    public String LJJIJIIJIL;
    public boolean LJJIJIL;
    public ShareScene LJJIJL;
    public ShareSubScene LJJIJLIJ;
    public String LJJIL;
    public String LJJIZ;
    public HashMap<String, String> LJJJ;
    public HashMap<String, String> LJJJI;
    public HashMap<String, String> LJJJIL;
    public Map<String, Map<String, Object>> LJJJJ;
    public HashMap<String, String> LJJJJI;
    public C1617670s5a LJJJJIZL;
    public C0LDV LJJJJJ;
    public boolean LJJJJJL;
    public String LJJJJL;
    public boolean LJJJJLI;
    public LiveWebShareParams LJJJJLL;
    public InterfaceC1093570eSG LJJJJZ;
    public boolean LJJJJZI;
    public List LJJJLIIL;
    public boolean LJJJLL;
    public Bundle LJJJLZIJ;
    public boolean LJJJZ;
    public String LJJL;
    public String LJJLI;
    public String LJJLIIIIJ;
    public String LJJLIIIJ;
    public String LJJLIIIJILLIZJL;
    public String LJJLIIIJJI;
    public boolean LJJLIIIJJIZ;
    public long LJJLIIIJL;
    public String LJJLIIIJLJLI;
    public long LJJLIIIJLLLLLLLZ;
    public long LJJLIIJ;
    public final Episode LJJLIL;
    public final long LJJLJ;
    public final int LJJLJLI;
    public final int LJJLL;
    public final int LJJZ;
    public final int LJJZZI;
    public String LJJZZIII;
    public final boolean LJL;
    public final String LJLI;
    public final int LJLIIIL;
    public final String LJLIIL;
    public boolean LJLIL;
    public boolean LJLILLLLZI;
    public String LJLJI;
    public String LJLJJI;
    public String LJLJJL;
    public String LJLJJLL;
    public String LJLJL;
    public String LJLJLJ;
    public String LJLJLLL;
    public String LJLL;
    public String LJLLI;
    public String LJLLILLLL;
    public boolean LJLLJ;
    public boolean LJLLL;
    public final int LJLLLL;
    public final boolean LJLLLLLL;
    public final int LJLZ;
    public final String LJZ;
    public boolean LJZI;
    public boolean LJZL;
    public HashMap<String, String> LL;
    public ArrayList<String> LLD;
    public int LLF;
    public String LLFF;
    public C1484740odB LLFFF;
    public boolean LLFII;
    public boolean LLFZ;
    public WeakReference<ILivePlayerClient> LLI;
    public Bundle LLIFFJFJJ;
    public String LLII;
    public boolean LLIIII;
    public IVSCameraInfo LLIIIILZ;
    public boolean LLIIIJ;
    public boolean LLIIIL;
    public long LLIIIZ;
    public final String LLIIJI;

    public C20675715oe() {
        this.LJIILJJIL = "";
        this.LJIILL = "";
        this.LJIILLIIL = "";
        this.LJIIZILJ = "";
        this.LJIJ = "";
        this.LJIJI = "";
        this.LJJIJLIJ = ShareSubScene.Unknown;
        this.LJJL = "";
        this.LJJLI = "";
        this.LJJLIIIIJ = "";
        this.LJJLIIIJ = "";
        this.LJJLIIIJILLIZJL = "";
        this.LJJLIIIJJI = "";
        this.LJLLL = true;
        this.LLF = -1;
        this.LLFF = "";
        this.LLIIII = true;
    }

    public C20675715oe(String str, String str2) {
        this.LJIILJJIL = "";
        this.LJIILL = "";
        this.LJIILLIIL = "";
        this.LJIIZILJ = "";
        this.LJIJ = "";
        this.LJIJI = "";
        this.LJJIJLIJ = ShareSubScene.Unknown;
        this.LJJL = "";
        this.LJJLI = "";
        this.LJJLIIIIJ = "";
        this.LJJLIIIJ = "";
        this.LJJLIIIJILLIZJL = "";
        this.LJJLIIIJJI = "";
        this.LJLLL = true;
        this.LLF = -1;
        this.LLFF = "";
        this.LLIIII = true;
        this.LJJ = C918490Zts.LJFF(str);
        this.LJJI = UserIdCompat.CC.toAwemeUserId(str2);
        this.LJJIFFI = String.valueOf(str);
        this.LJJII = String.valueOf(str2);
    }

    public final ShareParams LIZ() {
        return new ShareParams(this);
    }

    public final Bundle LIZIZ() {
        if (this.LJJJLZIJ == null) {
            this.LJJJLZIJ = new Bundle();
        }
        return this.LJJJLZIJ;
    }

    public final void LIZJ(String str) {
        this.LJ = UserIdCompat.CC.toAwemeUserId(str);
        this.LJFF = str;
    }

    public C20675715oe(IBaseUser iBaseUser) {
        this.LJIILJJIL = "";
        this.LJIILL = "";
        this.LJIILLIIL = "";
        this.LJIIZILJ = "";
        this.LJIJ = "";
        this.LJIJI = "";
        this.LJJIJLIJ = ShareSubScene.Unknown;
        this.LJJL = "";
        this.LJJLI = "";
        this.LJJLIIIIJ = "";
        this.LJJLIIIJ = "";
        this.LJJLIIIJILLIZJL = "";
        this.LJJLIIIJJI = "";
        this.LJLLL = true;
        this.LLF = -1;
        this.LLFF = "";
        this.LLIIII = true;
        if (iBaseUser != null) {
            this.LIZJ = iBaseUser.getIdString();
            this.LJIIIIZZ = iBaseUser.getIdString();
            this.LIZLLL = iBaseUser.getEncryptedId();
            this.LJI = iBaseUser.getShortId();
            this.LJII = iBaseUser.getDisplayId();
            this.LJIIIZ = iBaseUser.getAvatarThumb();
            this.LJIIJ = iBaseUser.getAvatarMedium();
            this.LJIIJJI = iBaseUser.getAvatarLarge();
            this.LJIILIIL = iBaseUser.getNickName();
            this.LJII = iBaseUser.getDisplayId();
            this.LJJIIJ = iBaseUser.getSecUid();
        }
    }

    public C20675715oe(Episode episode) {
        SeasonBriefInfo seasonBriefInfo;
        this.LJIILJJIL = "";
        this.LJIILL = "";
        this.LJIILLIIL = "";
        this.LJIIZILJ = "";
        this.LJIJ = "";
        this.LJIJI = "";
        this.LJJIJLIJ = ShareSubScene.Unknown;
        this.LJJL = "";
        this.LJJLI = "";
        this.LJJLIIIIJ = "";
        this.LJJLIIIJ = "";
        this.LJJLIIIJILLIZJL = "";
        this.LJJLIIIJJI = "";
        this.LJLLL = true;
        this.LLF = -1;
        this.LLFF = "";
        this.LLIIII = true;
        this.LJJLIL = episode;
        this.LJJLJ = episode.getIdExt();
        this.LJIIL = episode.cover();
        this.LJIJJLI = episode.getRequestId();
        EpisodeShare episodeShare = episode.share;
        if (episodeShare != null) {
            this.LJIILJJIL = episodeShare.shareUrl;
        }
        this.LJIILL = episode.title();
        EpisodeMod episodeMod = episode.episodeMod;
        if (episodeMod != null) {
            this.LJLI = episode.currentPeriod;
            this.LJJLJLI = episodeMod.episodeStage;
            this.LJJLL = episodeMod.episodeRecordType;
            this.LJJZZI = episodeMod.episodeType;
            this.LJJZ = episodeMod.episodeSubType;
        }
        EpisodeCorrelationSeasonInfo episodeCorrelationSeasonInfo = episode.episodeCorrelationSeasonInfo;
        if (episodeCorrelationSeasonInfo != null && (seasonBriefInfo = episodeCorrelationSeasonInfo.seasonBriefInfo) != null) {
            this.LJLIIL = seasonBriefInfo.getPreviewText();
        }
        if (episode.getPeriod() == ((int) episode.getLatestPeriod()) && episode.getSeasonUpdateStatus() == 1) {
            this.LJLIIIL = 3;
        } else {
            this.LJLIIIL = episode.seasonUpdateStatus;
        }
        IBaseUser owner = episode.getOwner();
        if (owner != null) {
            this.LIZJ = owner.getIdString();
            this.LJIIIIZZ = owner.getIdString();
            this.LIZLLL = owner.getEncryptedId();
            this.LJI = owner.getShortId();
            this.LJII = owner.getDisplayId();
            this.LJIIIZ = owner.getAvatarThumb();
            this.LJIIJ = owner.getAvatarMedium();
            this.LJIIJJI = owner.getAvatarLarge();
            this.LJIILIIL = owner.getNickName();
            this.LJII = owner.getDisplayId();
            this.LJJIIJ = owner.getSecUid();
        }
    }

    public C20675715oe(IRoom iRoom) {
        this.LJIILJJIL = "";
        this.LJIILL = "";
        this.LJIILLIIL = "";
        this.LJIIZILJ = "";
        this.LJIJ = "";
        this.LJIJI = "";
        this.LJJIJLIJ = ShareSubScene.Unknown;
        this.LJJL = "";
        this.LJJLI = "";
        this.LJJLIIIIJ = "";
        this.LJJLIIIJ = "";
        this.LJJLIIIJILLIZJL = "";
        this.LJJLIIIJJI = "";
        this.LJLLL = true;
        this.LLF = -1;
        this.LLFF = "";
        this.LLIIII = true;
        this.LIZIZ = iRoom.getId();
        this.LJIIL = iRoom.getCover();
        this.LJIJJLI = iRoom.getRequestId();
        this.LJIILJJIL = iRoom.getShareUrl();
        this.LJIILL = iRoom.getTitle();
        this.LJJIIJZLJL = iRoom;
        this.LJIILLIIL = iRoom.getTitle();
        IPaidLiveData paidLiveData = iRoom.getPaidLiveData();
        if (paidLiveData != null) {
            this.LJLLLL = paidLiveData.getPaidType();
            this.LJLZ = paidLiveData.getViewRight();
            this.LJLLLLLL = iRoom.isPaidSubscribeRoom();
            this.LJZ = paidLiveData.getSubscribeRoomWatchStatus();
        }
        this.LJL = iRoom.isMergeVSRoom();
        if (iRoom.getEpisodeExtra() != null && iRoom.getEpisodeExtra().getEpisodeMod() != null) {
            this.LJJLJLI = iRoom.getEpisodeExtra().getEpisodeMod().episodeStage;
        }
        IBaseUser owner = iRoom.getOwner();
        if (owner != null) {
            this.LIZJ = owner.getIdString();
            this.LJIIIIZZ = owner.getIdString();
            this.LIZLLL = owner.getEncryptedId();
            this.LJI = owner.getShortId();
            this.LJII = owner.getDisplayId();
            this.LJIIIZ = owner.getAvatarThumb();
            this.LJIIJ = owner.getAvatarMedium();
            this.LJIIJJI = owner.getAvatarLarge();
            this.LJIILIIL = owner.getNickName();
            this.LJII = owner.getDisplayId();
            this.LJJIIJ = owner.getSecUid();
        }
        String lifeShareId = iRoom.getLifeShareId();
        this.LLIIJI = lifeShareId;
        if (!TextUtils.isEmpty(lifeShareId)) {
            if (this.LJJJJI == null) {
                this.LJJJJI = new HashMap<>();
            }
            this.LJJJJI.put("life_share_id", lifeShareId);
        }
    }

    public C20675715oe(ShareScene shareScene) {
        this.LJIILJJIL = "";
        this.LJIILL = "";
        this.LJIILLIIL = "";
        this.LJIIZILJ = "";
        this.LJIJ = "";
        this.LJIJI = "";
        this.LJJIJLIJ = ShareSubScene.Unknown;
        this.LJJL = "";
        this.LJJLI = "";
        this.LJJLIIIIJ = "";
        this.LJJLIIIJ = "";
        this.LJJLIIIJILLIZJL = "";
        this.LJJLIIIJJI = "";
        this.LJLLL = true;
        this.LLF = -1;
        this.LLFF = "";
        this.LLIIII = true;
        this.LJJIJL = shareScene;
    }

    public C20675715oe(long j, long j2) {
        this.LJIILJJIL = "";
        this.LJIILL = "";
        this.LJIILLIIL = "";
        this.LJIIZILJ = "";
        this.LJIJ = "";
        this.LJIJI = "";
        this.LJJIJLIJ = ShareSubScene.Unknown;
        this.LJJL = "";
        this.LJJLI = "";
        this.LJJLIIIIJ = "";
        this.LJJLIIIJ = "";
        this.LJJLIIIJILLIZJL = "";
        this.LJJLIIIJJI = "";
        this.LJLLL = true;
        this.LLF = -1;
        this.LLFF = "";
        this.LLIIII = true;
        this.LJJ = j;
        this.LJJI = j2;
        this.LJJIFFI = String.valueOf(j);
        this.LJJII = String.valueOf(j2);
    }

    public C20675715oe(Episode episode, int i) {
        SeasonBriefInfo seasonBriefInfo;
        this.LJIILJJIL = "";
        this.LJIILL = "";
        this.LJIILLIIL = "";
        this.LJIIZILJ = "";
        this.LJIJ = "";
        this.LJIJI = "";
        this.LJJIJLIJ = ShareSubScene.Unknown;
        this.LJJL = "";
        this.LJJLI = "";
        this.LJJLIIIIJ = "";
        this.LJJLIIIJ = "";
        this.LJJLIIIJILLIZJL = "";
        this.LJJLIIIJJI = "";
        this.LJLLL = true;
        this.LLF = -1;
        this.LLFF = "";
        this.LLIIII = true;
        if (episode != null) {
            this.LJJLIL = episode;
            this.LJJLJ = episode.getIdExt();
            this.LJIIL = episode.cover();
            this.LIZIZ = episode.roomId;
            this.LJIJJLI = episode.getRequestId();
            EpisodeShare episodeShare = episode.share;
            if (episodeShare != null) {
                this.LJIILJJIL = episodeShare.shareUrl;
                this.LJIIZILJ = episodeShare.userShareText;
            }
            this.LJLJJI = "match_episode_room";
            this.LJIILL = episode.title();
            EpisodeMod episodeMod = episode.episodeMod;
            if (episodeMod != null) {
                this.LJLI = episode.currentPeriod;
                int i2 = episodeMod.episodeStage;
                this.LJJLJLI = i2;
                if (i2 == 4) {
                    this.LJJIJL = ShareScene.REPLAY;
                    this.LJJIZ = "15820";
                }
                this.LJJLL = episodeMod.episodeRecordType;
                this.LJJZZI = episodeMod.episodeType;
                this.LJJZ = episodeMod.episodeSubType;
            }
            EpisodeCorrelationSeasonInfo episodeCorrelationSeasonInfo = episode.episodeCorrelationSeasonInfo;
            if (episodeCorrelationSeasonInfo != null && (seasonBriefInfo = episodeCorrelationSeasonInfo.seasonBriefInfo) != null) {
                this.LJLIIL = seasonBriefInfo.getPreviewText();
            }
            if (episode.period == ((int) episode.latestPeriod) && episode.seasonUpdateStatus == 1) {
                this.LJLIIIL = 3;
            } else {
                this.LJLIIIL = episode.seasonUpdateStatus;
            }
            IBaseUser owner = episode.getOwner();
            if (owner != null) {
                this.LIZJ = owner.getIdString();
                this.LJIIIIZZ = owner.getIdString();
                this.LIZLLL = owner.getEncryptedId();
                this.LJI = owner.getShortId();
                this.LJII = owner.getDisplayId();
                this.LJIIIZ = owner.getAvatarThumb();
                this.LJIIJ = owner.getAvatarMedium();
                this.LJIIJJI = owner.getAvatarLarge();
                this.LJIILIIL = owner.getNickName();
                this.LJII = owner.getDisplayId();
                this.LJJIIJ = owner.getSecUid();
            }
        }
    }
}
