package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.PlaylistPicURLStruct;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateResponse;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AdQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188011AdQ {
    public static MusicPlaylistCreateResponse LIZIZ;
    public static String LIZ = "";
    public static final MutableLiveData<SongListInfo> LIZJ = new MutableLiveData<>();
    public static final MutableLiveData<List<C2187861AdB>> LIZLLL = new MutableLiveData<>();

    public static boolean LIZ() {
        boolean z;
        Integer picUrlSource;
        SongListInfo value = LIZJ.getValue();
        if (value != null && (picUrlSource = value.getPicUrlSource()) != null && picUrlSource.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public static String LIZIZ() {
        List<C2187861AdB> value = LIZLLL.getValue();
        if (value != null && !value.isEmpty()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static SongListInfo LIZLLL() {
        User curUser = AccountProxyService.userService().getCurUser();
        SongListInfo songListInfo = new SongListInfo(null, null, new PlaylistPicURLStruct(CollectionsKt__CollectionsKt.arrayListOf(""), null), 0L, null, 0, null, 0L, 0, false, null, false, false, 1, 2, null, null, null, null, null, null);
        songListInfo.setId("kTempMusicPlaylistID");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(curUser.getNickname());
        sb.append("推荐的音乐");
        songListInfo.setTitle(StringBuilderCache.release(sb));
        songListInfo.setOwnerInfo(new SongListOwnerInfo(curUser.getUid(), curUser.getNickname(), curUser.avatar168x168, curUser.getSecUid()));
        return songListInfo;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static HashMap LIZJ() {
        int i;
        int i2;
        int i3;
        int i4;
        List<C2187861AdB> value = LIZLLL.getValue();
        int i5 = 0;
        if (value != null) {
            Iterator<T> it = value.iterator();
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            while (it.hasNext()) {
                i5++;
                String str = ((C2187861AdB) it.next()).LIZLLL;
                if (str != null) {
                    switch (str.hashCode()) {
                        case -2056298263:
                            if (!str.equals("dsp_collect_recommend")) {
                                break;
                            } else {
                                i3++;
                                break;
                            }
                        case -1505684546:
                            if (!str.equals("dsp_recommend")) {
                                break;
                            } else {
                                i2++;
                                break;
                            }
                        case -469406254:
                            if (!str.equals("my_music")) {
                                break;
                            } else {
                                i++;
                                break;
                            }
                        case 1515777767:
                            if (!str.equals("playlist_search_result")) {
                                break;
                            } else {
                                i4++;
                                break;
                            }
                    }
                }
            }
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
        }
        HashMap map = new HashMap();
        map.put("add_song_num", String.valueOf(i5));
        map.put("my_music_song_num", String.valueOf(i));
        map.put("dsp_recommend_song_num", String.valueOf(i2));
        map.put("dsp_collect_recommend_song_num", String.valueOf(i3));
        map.put("search_song_num", String.valueOf(i4));
        return map;
    }

    public static void LJ(List data) {
        Object mid;
        String mid2;
        MDMediaStruct mDMediaStruct;
        MDMusic music;
        MDMediaStruct mDMediaStruct2;
        MDMusic music2;
        Intrinsics.checkNotNullParameter(data, "data");
        List<C2187861AdB> value = LIZLLL.getValue();
        if (value != null) {
            for (C2187861AdB c2187861AdB : value) {
                Iterator it = data.iterator();
                while (true) {
                    mid = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    C2187861AdB c2187861AdB2 = (C2187861AdB) next;
                    C2194521Anv c2194521Anv = c2187861AdB.LIZIZ;
                    if (c2194521Anv != null && (mDMediaStruct2 = c2194521Anv.LIZ) != null && (music2 = mDMediaStruct2.getMusic()) != null) {
                        mid2 = music2.getMid();
                    } else {
                        mid2 = null;
                    }
                    C2194521Anv c2194521Anv2 = c2187861AdB2.LIZIZ;
                    if (c2194521Anv2 != null && (mDMediaStruct = c2194521Anv2.LIZ) != null && (music = mDMediaStruct.getMusic()) != null) {
                        mid = music.getMid();
                    }
                    if (Intrinsics.areEqual(mid2, mid)) {
                        mid = next;
                        break;
                    }
                }
                C2187861AdB c2187861AdB3 = (C2187861AdB) mid;
                if (c2187861AdB3 != null) {
                    c2187861AdB3.LIZ = true;
                }
            }
        }
    }
}
