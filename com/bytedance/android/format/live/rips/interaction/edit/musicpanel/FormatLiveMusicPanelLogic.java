package com.bytedance.android.format.live.rips.interaction.edit.musicpanel;

import X.C1637570sbg;
import X.C2277491DyS;
import X.C2277551DyY;
import X.C2277581Dyb;
import X.C2277641Dyh;
import X.C2277701Dyn;
import X.C2277901Dz7;
import X.C2277931DzA;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC827340WQv;
import Y.AConsumerS136S0100000_49;
import com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveMusicPanelApi;
import com.bytedance.android.format.live.rips.interaction.edit.musicpanel.FormatLiveMusicPanelLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.SingleSong;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS14S0000001_49;
import kotlin.jvm.internal.ALambdaS70S0100100_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes46.dex */
public final class FormatLiveMusicPanelLogic extends BasicRipsLogic<C2277491DyS> implements IFormatLiveMusicPanelApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final CompositeDisposable cd;
    public long curFirstSongId;
    public final ReadOnlyProperty formatLiveServiceLogic$delegate;
    public final ReadOnlyProperty logServiceLogic$delegate;
    public final InterfaceC827340WQv musicItemListener;
    public final Function0<Unit> muteListener;
    public final ReadOnlyProperty playerService$delegate;

    public final InterfaceC827340WQv getMusicItemListener() {
        return this.musicItemListener;
    }

    public final Function0<Unit> getMuteListener() {
        return this.muteListener;
    }

    public final IFormatLiveConvContentPlayerApi getCurPlayerService() {
        return getPlayerService();
    }

    private final FormatLiveServiceLogic getFormatLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.formatLiveServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final FormatLiveLogServiceLogic getLogServiceLogic() {
        return (FormatLiveLogServiceLogic) this.logServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final IFormatLiveConvContentPlayerApi getPlayerService() {
        return (IFormatLiveConvContentPlayerApi) this.playerService$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveMusicPanelApi
    public void closeMusicPanel() {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS880S0100000_49(this, 44));
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveMusicPanelApi
    public SingleSong getCurSelectMusic() {
        C2277491DyS state = getState();
        if (state != null) {
            return state.b;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        this.cd.clear();
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveMusicPanelApi
    public void openMusicPanel() {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS880S0100000_49(this, 46));
    }

    public final float getCurrentSongVolume() {
        Float f;
        C2277491DyS state = getState();
        if (state != null && (f = state.c) != null) {
            return f.floatValue();
        }
        return 1.0f;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveMusicPanelLogic.class, "playerService", "getPlayerService()Lcom/bytedance/android/format/live/rips/api/IFormatLiveConvContentPlayerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveMusicPanelLogic.class, "formatLiveServiceLogic", "getFormatLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatLiveMusicPanelLogic.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void checkFirstSongId() {
        FormatLivePlayInfo value;
        Integer numValueOf;
        long jLIZJ;
        String value2;
        C2277931DzA c2277931DzA;
        InterfaceC1702306eo<String> interfaceC1702306eoZl1;
        C2277551DyY c2277551DyYLIZJ;
        C2277641Dyh c2277641DyhLIZ;
        C2277581Dyb interactPlayData;
        C2277551DyY c2277551DyYLIZJ2;
        C2277641Dyh c2277641DyhLIZ2;
        C2277931DzA c2277931DzA2;
        InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl1;
        FormatLiveServiceLogic formatLiveServiceLogic = getFormatLiveServiceLogic();
        Long lValueOf = null;
        if (formatLiveServiceLogic != null && (c2277931DzA2 = formatLiveServiceLogic.c) != null && (interfaceC1162704ZyOl1 = c2277931DzA2.ol1()) != null) {
            value = interfaceC1162704ZyOl1.getValue();
        } else {
            value = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playInfo:");
        if (value != null) {
            numValueOf = Integer.valueOf(value.getTaskType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",songid:");
        if (value != null && (interactPlayData = value.getInteractPlayData()) != null && (c2277551DyYLIZJ2 = interactPlayData.LIZJ()) != null && (c2277641DyhLIZ2 = c2277551DyYLIZJ2.LIZ()) != null) {
            lValueOf = Long.valueOf(c2277641DyhLIZ2.LIZJ());
        }
        sb.append(lValueOf);
        ALogger.d("FormatLiveMusicChooseDialog", StringBuilderCache.release(sb));
        if (value != null && value.getTaskType() == 4) {
            C2277581Dyb interactPlayData2 = value.getInteractPlayData();
            if (interactPlayData2 != null && (c2277551DyYLIZJ = interactPlayData2.LIZJ()) != null && (c2277641DyhLIZ = c2277551DyYLIZJ.LIZ()) != null) {
                jLIZJ = c2277641DyhLIZ.LIZJ();
            } else {
                jLIZJ = 0;
            }
            this.curFirstSongId = jLIZJ;
            FormatLiveServiceLogic formatLiveServiceLogic2 = getFormatLiveServiceLogic();
            if (formatLiveServiceLogic2 == null || (c2277931DzA = formatLiveServiceLogic2.c) == null || (interfaceC1702306eoZl1 = c2277931DzA.zl1()) == null || (value2 = interfaceC1702306eoZl1.getValue()) == null) {
                value2 = "";
            }
            getSongList(value2, value.getTaskType(), value.getAvatarUid(), this.curFirstSongId);
        }
    }

    public final void setCurSongList(List<SingleSong> list) {
        setState(new ALambdaS933S0100000_49(list, (List<SingleSong>) 48));
    }

    public final void setFirstSongId(Long l) {
        setState(new ALambdaS933S0100000_49(l, 49));
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveMusicPanelApi
    public void changeVolume(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeVolume:");
        sb.append(f);
        ALogger.d("FormatLiveMusicChooseDialog", StringBuilderCache.release(sb));
        setState(new ALambdaS14S0000001_49(f, 0));
        IFormatLiveConvContentPlayerApi playerService = getPlayerService();
        if (playerService != null) {
            playerService.changeBGMVolume(f);
        }
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveMusicPanelApi
    public void selectMusic(SingleSong singleSong) {
        Long songId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectMusic:");
        if (singleSong != null) {
            songId = singleSong.getSongId();
        } else {
            songId = null;
        }
        sb.append(songId);
        ALogger.d("FormatLiveMusicChooseDialog", StringBuilderCache.release(sb));
        setState(new ALambdaS933S0100000_49(singleSong, 47));
        IFormatLiveConvContentPlayerApi playerService = getPlayerService();
        if (playerService != null) {
            playerService.setPlayMusic(singleSong);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveMusicPanelLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.playerService$delegate = getInjectionAware().LJI(this, IFormatLiveConvContentPlayerApi.class, null);
        this.formatLiveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.logServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLiveLogServiceLogic.class, null);
        this.cd = new CompositeDisposable();
        this.curFirstSongId = -1L;
        this.muteListener = new ALambdaS880S0100000_49(this, 45);
        this.musicItemListener = new InterfaceC827340WQv() { // from class: X.1DyT
            @Override // X.InterfaceC827340WQv
            public final void LIZIZ() {
                this.LIZ.closeMusicPanel();
            }

            @Override // X.InterfaceC827340WQv
            public final void LIZJ() {
                this.LIZ.openMusicPanel();
            }

            @Override // X.InterfaceC827340WQv
            public final void onStop() {
                Float f;
                this.LIZ.selectMusic(null);
                C2277491DyS state = this.LIZ.getState();
                if (state != null && (f = state.c) != null) {
                    this.LIZ.changeVolume(f.floatValue());
                }
            }

            @Override // X.InterfaceC827340WQv
            public final void LIZ(float f) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMusicVolumeChanged:");
                sb.append(f);
                ALogger.d("FormatLiveMusicChooseDialog", StringBuilderCache.release(sb));
                this.LIZ.changeVolume(f);
            }

            @Override // X.InterfaceC827340WQv
            public final void LIZLLL(SingleSong singleSong) {
                Long songId;
                this.LIZ.selectMusic(singleSong);
                FormatLiveMusicPanelLogic formatLiveMusicPanelLogic = this.LIZ;
                if (singleSong != null) {
                    songId = singleSong.getSongId();
                } else {
                    songId = null;
                }
                formatLiveMusicPanelLogic.mobMusicPanelSelect(songId);
            }
        };
    }

    public final void mobMusicPanelSelect(Long l) {
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl1;
        FormatLivePlayInfo value;
        C2277701Dyn c2277701DynLIZIZ;
        FormatLiveServiceLogic formatLiveServiceLogic = getFormatLiveServiceLogic();
        if (formatLiveServiceLogic != null && (c2277931DzA = formatLiveServiceLogic.c) != null && (interfaceC1162704ZyOl1 = c2277931DzA.ol1()) != null && (value = interfaceC1162704ZyOl1.getValue()) != null) {
            FormatLiveLogServiceLogic logServiceLogic = getLogServiceLogic();
            HashMap map = new HashMap();
            TransmitHandler transmitHandler = FormatUtil.LIZ;
            map.put("production_type", FormatUtil.LJII(value.getTaskType()));
            map.put("production_name", FormatUtil.LJIIIZ(value));
            C2277581Dyb interactPlayData = value.getInteractPlayData();
            if (interactPlayData != null && (c2277701DynLIZIZ = interactPlayData.LIZIZ()) != null) {
                map.put("play_script_id", String.valueOf(c2277701DynLIZIZ.LJFF()));
            }
            map.put("scene_tab_name", "avatar_interactive");
            map.put("song_id", String.valueOf(l));
            logServiceLogic.LJIIZILJ("format_music_change_page_click", map);
        }
    }

    public final void checkAndPlaySong(List<SingleSong> list, long j) {
        Object next;
        if (list != null && (!list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Long songId = ((SingleSong) next).getSongId();
                    if (songId != null && songId.longValue() == j) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SingleSong singleSong = (SingleSong) next;
            if (j > 0 && singleSong != null) {
                list.remove(singleSong);
                list.add(0, singleSong);
                selectMusic(singleSong);
            }
            setCurSongList(list);
        }
    }

    private final void getSongList(String str, int i, long j, long j2) {
        FormatUtil.LJIIZILJ("请求");
        Observable observableLIZLLL = C2277901Dz7.LIZLLL(i, j, str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableLIZLLL.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS70S0100100_49(this, j2, 0), 22), new AConsumerS136S0100000_49((Function1) AFLambdaS378S0000000_20.get$arr$(2), 22)), this.cd);
    }
}
