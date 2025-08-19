package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem;
import com.bytedance.android.livesdkapi.depend.model.live.episode.BaseEpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.profile.utils.VSItemType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aDe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930750aDe {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        new SimpleDateFormat("mm:ss", Locale.getDefault()).setTimeZone(TimeZone.getTimeZone("GMT"));
    }

    public static VSItemType LJ(AlbumItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return LJFF(LIZ(item));
    }

    public static EpisodeMod LIZ(AlbumItem albumItem) {
        Integer numValueOf;
        IRoom iRoom;
        IEpisodeExtraInfo episodeExtra;
        BaseEpisodeMod episodeMod;
        if (albumItem == null || (numValueOf = Integer.valueOf(albumItem.type)) == null) {
            return null;
        }
        if (numValueOf.intValue() == 1) {
            Episode episode = albumItem.episode;
            if (episode == null) {
                return null;
            }
            return episode.episodeMod;
        }
        if (numValueOf.intValue() != 2 || (iRoom = albumItem.room) == null || (episodeExtra = iRoom.getEpisodeExtra()) == null || (episodeMod = episodeExtra.getEpisodeMod()) == null) {
            return null;
        }
        return (EpisodeMod) ModelUtilsKt.LIZ(EpisodeMod.class, episodeMod);
    }

    public static long LIZIZ(AlbumItem item) {
        IRoom iRoom;
        Intrinsics.checkNotNullParameter(item, "item");
        VSItemType vSItemTypeLJ = LJ(item);
        if ((vSItemTypeLJ == VSItemType.VS_LIVE || vSItemTypeLJ == VSItemType.FIRST_SHOW) && (iRoom = item.room) != null) {
            Intrinsics.checkNotNull(iRoom);
            return iRoom.getId();
        }
        Episode episode = item.episode;
        if (episode != null) {
            Intrinsics.checkNotNull(episode);
            return episode.getId();
        }
        return 0L;
    }

    public static VSItemType LJFF(EpisodeMod episodeMod) {
        Integer numValueOf;
        if (episodeMod != null && (numValueOf = Integer.valueOf(episodeMod.episodeStage)) != null) {
            if (numValueOf.intValue() == 1) {
                return VSItemType.VS_LIVE;
            }
            if (numValueOf.intValue() == 2) {
                return VSItemType.FIRST_SHOW;
            }
            if (numValueOf.intValue() == 4) {
                return VSItemType.REPLAY;
            }
        }
        return VSItemType.UNKNOWN;
    }

    public static long LIZJ(String str) {
        EpisodeMod episodeMod;
        Episode episode;
        Episode episode2;
        Episode episode3;
        EpisodeMod episodeMod2;
        Episode episode4;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            AlbumItem albumItem = (AlbumItem) new Gson().fromJson(str, AlbumItem.class);
            if (albumItem != null && (episode4 = albumItem.episode) != null) {
                episodeMod = episode4.episodeMod;
            } else {
                episodeMod = null;
            }
            VSItemType vSItemTypeLJFF = LJFF(episodeMod);
            if (vSItemTypeLJFF != VSItemType.VS_LIVE && vSItemTypeLJFF != VSItemType.FIRST_SHOW) {
                if (albumItem != null && (((episode2 = albumItem.episode) == null || (episodeMod2 = episode2.episodeMod) == null || episodeMod2.episodeType != 2) && (episode3 = albumItem.episode) != null)) {
                    return episode3.getId();
                }
            } else if (albumItem != null && (episode = albumItem.episode) != null) {
                return episode.attachRoomId;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.li.pr.ut.vsp3", "getItemIdFromEnterAwemeVsBar", "java/lang/Exception", ProfileManager.VERSION);
        }
        return 0L;
    }

    public static int LIZLLL(long j, List list) {
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (LIZIZ((AlbumItem) obj) == j) {
                    return i;
                }
                i = i2;
            }
            return -1;
        }
        return -1;
    }
}
