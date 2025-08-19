package com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast;

import X.AnonymousClass0732;
import com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideoModelContainer;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayByteCastHelper {
    public static Pair<? extends Episode, String> LIZIZ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(97));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(96));
    public static final CompositeDisposable LIZLLL = new CompositeDisposable();

    public static boolean LIZJ() {
        Boolean bool;
        ILiveCastSourceUIManager iLiveCastSourceUIManager = (ILiveCastSourceUIManager) LIZ.getValue();
        Object options = null;
        if (iLiveCastSourceUIManager != null) {
            options = iLiveCastSourceUIManager.getOptions(300000);
        }
        if ((options instanceof Boolean) && (bool = (Boolean) options) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static long LIZIZ(Episode episode) {
        if (episode != null) {
            return episode.getId();
        }
        return 0L;
    }

    public static boolean LIZLLL(DataCenter dataCenter) {
        Episode episodeLIZ;
        IRoomAuthStatus roomAuthStatus;
        if (dataCenter != null && (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) != null && (roomAuthStatus = episodeLIZ.getRoomAuthStatus()) != null && roomAuthStatus.getCastScreenExplicit() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(DataCenter dataCenter) {
        if (dataCenter != null) {
            Boolean bool = Boolean.TRUE;
            return Intrinsics.areEqual(dataCenter.get("data_is_portrait", (String) bool), bool);
        }
        return false;
    }

    public static boolean LJI(DataCenter dataCenter) {
        Episode episodeLIZ;
        IRoomAuthStatus roomAuthStatus;
        if (dataCenter != null && (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) != null && (roomAuthStatus = episodeLIZ.getRoomAuthStatus()) != null && roomAuthStatus.getCastScreen() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(DataCenter dataCenter) {
        Episode episodeLIZ;
        IRoomAuthStatus roomAuthStatus;
        IRoomAuthStatus.IRoomAuthSpecialStyle roomAuthSpecialStyle;
        IRoomAuthStatusStyle castScreenAuth;
        if (dataCenter != null && (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) != null && (roomAuthStatus = episodeLIZ.getRoomAuthStatus()) != null && (roomAuthSpecialStyle = roomAuthStatus.getRoomAuthSpecialStyle()) != null && (castScreenAuth = roomAuthSpecialStyle.getCastScreenAuth()) != null && castScreenAuth.getUnableStyle() == 2) {
            if (LIZLLL(dataCenter) || LJI(dataCenter)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static List LJ(Episode episode) {
        String str;
        List<VideoInfo> videoInfoList;
        EpisodeVideo episodeVideo;
        EpisodeVideoModelContainer episodeVideoModelContainer;
        ArrayList arrayList = new ArrayList();
        if (episode != null && (episodeVideo = episode.video) != null && (episodeVideoModelContainer = episodeVideo.castInfo) != null) {
            str = episodeVideoModelContainer.json;
        } else {
            str = null;
        }
        VideoModel videoModelLJ = AnonymousClass0732.LJ(str);
        if (videoModelLJ != null && (videoInfoList = videoModelLJ.getVideoInfoList()) != null) {
            for (Object obj : videoInfoList) {
                Intrinsics.checkNotNull(obj);
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
