package com.bytedance.android.livesdk.chatroom.widget;

import X.C04YG;
import X.C078V;
import X.C078W;
import X.C1125904Lu;
import X.C1617660s5Z;
import X.C1617670s5a;
import X.C1617680s5b;
import X.C1617770s5k;
import X.C1673506aA;
import X.C1819606xj;
import X.C20675715oe;
import X.C2133708Hk;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vs.model.VSRoomLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.ShareResource;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.MatchRoomImInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.MatchRoomInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SharePosterWidget extends RoomRecyclableWidget {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.a.clear();
        if (C1125904Lu.LIZ.getValue().booleanValue()) {
            C1617680s5b.LJIIL = null;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        long j;
        C1617680s5b c1617680s5b;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            long id = value.getId();
            C1617680s5b c1617680s5b2 = C1617680s5b.LJIIL;
            if (c1617680s5b2 != null) {
                j = c1617680s5b2.LJII;
            } else {
                j = -1;
            }
            if (id != j) {
                C1617680s5b c1617680s5b3 = new C1617680s5b();
                C1617680s5b.LJIIL = c1617680s5b3;
                c1617680s5b3.LJII = value.getId();
                User owner = value.getOwner();
                if (owner != null && (c1617680s5b = C1617680s5b.LJIIL) != null) {
                    c1617680s5b.LJIIIZ = owner.getAvatarThumb();
                    c1617680s5b.LJIIJ = owner.getNickName();
                    c1617680s5b.LJIIJJI = owner.displayId;
                }
            }
        }
        this.a.add(RxBus.LIZJ().LIZIZ(C1617660s5Z.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 249), 161)));
    }

    public final void onEvent(C1617660s5Z c1617660s5Z) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        String str;
        String str2;
        ImageModel imageModel;
        ImageModel toastBackground;
        String ugShareInfo;
        C1819606xj c1819606xj;
        View.OnClickListener onClickListenerLJIILIIL;
        Map<? extends String, ? extends String> mapLIZ;
        Map<? extends String, ? extends String> mapLIZ2;
        MatchRoomInfo matchRoomInfo;
        List<IImageModel> backgroundImageUrlList;
        Object objFirstOrNull;
        MatchRoomInfo matchRoomInfo2;
        MatchRoomImInfo imInfo;
        MatchRoomInfo matchRoomInfo3;
        MatchRoomImInfo imInfo2;
        IImageModel icon;
        C1617680s5b c1617680s5b;
        List<String> list;
        C1819606xj c1819606xj2 = null;
        if (c1617660s5Z != null && (c1617680s5b = C1617680s5b.LJIIL) != null && (list = c1617660s5Z.LIZIZ) != null) {
            ArrayList arrayList = new ArrayList();
            for (String str3 : list) {
                if (str3 != null) {
                    ImageModel imageModel2 = new ImageModel();
                    imageModel2.setUrls(CollectionsKt__CollectionsKt.arrayListOf(str3));
                    imageModel2.setUri(str3);
                    arrayList.add(imageModel2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(new C1617770s5k((ImageModel) it.next(), null));
            }
            c1617680s5b.LJIL(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2));
            c1617680s5b.LJIIIIZZ = c1617660s5Z.LIZ;
        }
        RoomContext dataContext = getDataContext();
        if (dataContext != null && (room = dataContext.getRoom()) != null && (value = room.getValue()) != null) {
            C20675715oe builder = ShareParams.buildUponRoom(value);
            Intrinsics.checkNotNull(builder);
            if (c1617660s5Z != null) {
                str = c1617660s5Z.LIZJ;
                str2 = c1617660s5Z.LIZLLL;
            } else {
                str = null;
                str2 = null;
            }
            Intrinsics.checkNotNullParameter(builder, "builder");
            C1617670s5a c1617670s5a = new C1617670s5a();
            EpisodeExtraInfo episodeExtraInfo = value.episodeExtra;
            if (episodeExtraInfo != null && (matchRoomInfo3 = episodeExtraInfo.matchRoomInfo) != null && (imInfo2 = matchRoomInfo3.getImInfo()) != null && (icon = imInfo2.getIcon()) != null) {
                ModelUtilsKt.LIZ(ImageModel.class, icon);
            }
            EpisodeExtraInfo episodeExtraInfo2 = value.episodeExtra;
            if (episodeExtraInfo2 != null && (matchRoomInfo2 = episodeExtraInfo2.matchRoomInfo) != null && (imInfo = matchRoomInfo2.getImInfo()) != null) {
                imInfo.getTitle();
            }
            EpisodeExtraInfo episodeExtraInfo3 = value.episodeExtra;
            if (episodeExtraInfo3 != null && (matchRoomInfo = episodeExtraInfo3.matchRoomInfo) != null && (backgroundImageUrlList = matchRoomInfo.getBackgroundImageUrlList()) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) backgroundImageUrlList)) != null) {
                imageModel = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, objFirstOrNull);
            } else {
                imageModel = null;
            }
            c1617670s5a.LIZIZ = imageModel;
            ShareResource shareResource = value.getShareResource();
            if (shareResource != null) {
                toastBackground = shareResource.getToastBackground();
            } else {
                toastBackground = null;
            }
            c1617670s5a.LIZJ = toastBackground;
            builder.LJJJJIZL = c1617670s5a;
            HashMap<String, String> map = new HashMap<>();
            Map<String, String> map2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap();
            if (map2 != null) {
                map.putAll(map2);
            }
            Map<String, String> map3 = C2359291HGy.LIZLLL().getFilter(Room.class).getMap();
            if (map3 != null) {
                map.putAll(map3);
            }
            map.putAll(VSRoomLog.LJJIL.buildVSRoomLog(value).LIZIZ());
            map.put("room_type", "live");
            C1617680s5b c1617680s5b2 = C1617680s5b.LJIIL;
            if (c1617680s5b2 != null) {
                c1617680s5b2.LJJ();
            }
            C1617680s5b c1617680s5b3 = C1617680s5b.LJIIL;
            if (c1617680s5b3 != null && c1617680s5b3.LJIIJ() > 0) {
                if (str != null) {
                    mapLIZ = C2133708Hk.LIZ(str);
                } else {
                    mapLIZ = null;
                }
                HashMap<String, String> map4 = new HashMap<>();
                map4.put("enable_replay", ProfileManager.VERSION);
                if (mapLIZ != null) {
                    map.putAll(mapLIZ);
                    map4.putAll(mapLIZ);
                }
                builder.LJJJ = map4;
                HashMap<String, String> map5 = new HashMap<>();
                if (str2 != null && (mapLIZ2 = C2133708Hk.LIZ(str2)) != null) {
                    map5.putAll(mapLIZ2);
                }
                builder.LJJJJI = map5;
            }
            builder.LJJJI = map;
            builder.LIZIZ().putBoolean("is_match_room", true);
            builder.LIZIZ().putInt("panel_type", 3);
            Bundle bundleLIZIZ = builder.LIZIZ();
            ShareResource shareResource2 = value.getShareResource();
            if (shareResource2 != null) {
                ugShareInfo = shareResource2.getUgShareInfo();
            } else {
                ugShareInfo = null;
            }
            bundleLIZIZ.putString("downgrade_share_info", ugShareInfo);
            InterfaceC1485280oe3 interfaceC1485280oe3 = (InterfaceC1485280oe3) this.dataCenter.get("data_user_center");
            C078W c078wLJIILIIL = C1673506aA.LIZJ().LJIILIIL(ToolbarButton.SHARE);
            if (c078wLJIILIIL instanceof C1819606xj) {
                c1819606xj = (C1819606xj) c078wLJIILIIL;
            } else {
                c1819606xj = null;
            }
            C078V c078vLJFF = C1673506aA.LJFF();
            if ((c078vLJFF instanceof C078V) && c078vLJFF != null) {
                onClickListenerLJIILIIL = c078vLJFF.LJIILIIL(ToolbarButton.SHARE);
            } else {
                onClickListenerLJIILIIL = null;
            }
            if (onClickListenerLJIILIIL instanceof C1819606xj) {
                c1819606xj2 = (C1819606xj) onClickListenerLJIILIIL;
            }
            if (c1819606xj != null) {
                c1819606xj.LJII(builder);
                return;
            }
            if (c1819606xj2 != null) {
                c1819606xj2.LJII(builder);
                return;
            }
            Context context = getContext();
            Context context2 = this.context;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            new C1819606xj(context, (FragmentActivity) context2, interfaceC1485280oe3, getDataContext(), this.dataCenter).LJII(builder);
        }
    }
}
