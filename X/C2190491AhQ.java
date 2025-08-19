package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.DspMusicItemPlayParams;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.DspMusicItemStruct;
import com.ss.android.ugc.aweme.dsp.playlist.addtolist.AddToPlaylistActivity;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistSongChangeDispatcher;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.music.model.LunaUserInfo;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.player.player.PageContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AhQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190491AhQ {
    public static void LIZ(Context context, List dataSources, InterfaceC2193541AmL interfaceC2193541AmL, String str, String str2, String str3, Boolean bool, boolean z, PageContext pageContext) {
        int iHashCode;
        String mappingSongIdStr;
        String originalID;
        MDLunaDataSource mDLunaDataSource;
        MDLunaDataSource mDLunaDataSource2;
        IPlayable lunaOriginData;
        MDMusic music;
        LunaUserInfo lunaUserInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataSources, "dataSources");
        Intent intent = new Intent(context, (Class<?>) AddToPlaylistActivity.class);
        List<? extends C2194581Ao1> list = MusicPlaylistSongChangeDispatcher.LIZ;
        MusicPlaylistSongChangeDispatcher.LIZ = dataSources;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dataSources, 10));
        Iterator it = dataSources.iterator();
        while (it.hasNext()) {
            C2194521Anv c2194521Anv = (C2194521Anv) it.next();
            DspMusicItemStruct dspMusicItemStruct = new DspMusicItemStruct();
            dspMusicItemStruct.setMusicId(c2194521Anv.getOriginMusicId());
            dspMusicItemStruct.setVideoId(c2194521Anv.LJI);
            MDMediaStruct mDMediaStruct = c2194521Anv.LIZ;
            DspMusicItemPlayParams dspMusicItemPlayParams = null;
            if (mDMediaStruct != null && (music = mDMediaStruct.getMusic()) != null && (lunaUserInfo = music.getLunaUserInfo()) != null) {
                mappingSongIdStr = lunaUserInfo.getMappingSongIdStr();
            } else {
                mappingSongIdStr = null;
            }
            dspMusicItemStruct.setSongId(mappingSongIdStr);
            boolean z2 = c2194521Anv instanceof MDLunaDataSource;
            if (z2 && (mDLunaDataSource2 = (MDLunaDataSource) c2194521Anv) != null && (lunaOriginData = mDLunaDataSource2.getLunaOriginData()) != null) {
                originalID = lunaOriginData.getOriginalID();
            } else {
                originalID = null;
            }
            dspMusicItemStruct.setOriginalId(originalID);
            C2188471AeA c2188471AeA = NetMediaType.Companion;
            String str4 = c2194521Anv.LIZLLL;
            c2188471AeA.getClass();
            NetMediaType netMediaTypeLIZ = C2188471AeA.LIZ(str4);
            if (netMediaTypeLIZ == null) {
                netMediaTypeLIZ = NetMediaType.UGC_CLIP;
            }
            dspMusicItemStruct.setMediaType(netMediaTypeLIZ);
            if (z2 && (mDLunaDataSource = (MDLunaDataSource) c2194521Anv) != null) {
                IPlayable lunaOriginData2 = mDLunaDataSource.getLunaOriginData();
                dspMusicItemPlayParams = new DspMusicItemPlayParams(C2192061Ajx.LIZ(mDLunaDataSource, null, null, Boolean.valueOf(C2193501AmH.LIZIZ(lunaOriginData2)), null), C2194531Anw.LJI(lunaOriginData2), C2194531Anw.LJFF(lunaOriginData2), mDLunaDataSource.getLunaOriginData().getRequestId());
            }
            dspMusicItemStruct.setPlayEventParams(dspMusicItemPlayParams);
            arrayList.add(dspMusicItemStruct);
        }
        C2190501AhR.LIZ = arrayList;
        Bundle bundle = new Bundle();
        if (interfaceC2193541AmL != null) {
            bundle.putParcelable("PAGE_KEY", interfaceC2193541AmL.LJIILIIL().b);
            AbstractC2194381Anh abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL();
            if (abstractC2194381AnhLJLLLL != null) {
                iHashCode = abstractC2194381AnhLJLLLL.hashCode();
            } else {
                iHashCode = 0;
            }
            bundle.putInt("PLAYER_CONTROLLER_HASHCODE", iHashCode);
        }
        bundle.putString("queue_name", str2);
        bundle.putString("enter_method", str);
        bundle.putString("EXTRA_KEY_PLAYLIST_ID", str3);
        if (bool != null) {
            bundle.putBoolean("IS_ALL_SELECTED", bool.booleanValue());
        }
        bundle.putBoolean("mini_luna", z);
        if (pageContext != null) {
            PageContext.CREATOR.getClass();
            bundle.putParcelable("EXTRA_KEY_PAGE_CONTEXT", C2191591AjC.LIZ(pageContext));
        }
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
