package com.bytedance.android.format.live.rips.interaction.nocleanscreen.player;

import X.AbstractC1443570nYm;
import X.C1708080uRP;
import X.C1E01;
import X.C2268321Djf;
import X.C2277361DyF;
import X.C2277521DyV;
import X.C2277551DyY;
import X.C2277561DyZ;
import X.C2277581Dyb;
import X.C2277631Dyg;
import X.C2277641Dyh;
import X.C2277661Dyj;
import X.C2277701Dyn;
import X.C2277931DzA;
import X.C959380axp;
import X.C960280azH;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1322340kPF;
import X.InterfaceC1702306eo;
import X.InterfaceC2277611Dye;
import X.InterfaceC2278951E1y;
import Y.AConsumerS136S0100000_49;
import com.bytedance.android.format.live.FormatLiveEvent$FormatCommonEvent;
import com.bytedance.android.format.live.model.FormatLiveErrorStatus;
import com.bytedance.android.format.live.rips.api.IFormatLiveComponentContentPlayerApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveLoadingApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveVideoContentPlayerApi;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.FormatLiveConvContentPlayerLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveErrorLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.SingleSong;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes46.dex */
public final class FormatLiveConvContentPlayerLogic extends NestedRipsLogic<C1708080uRP> implements IFormatLiveConvContentPlayerApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final String TAG;
    public final ReadOnlyProperty componentService$delegate;
    public Disposable disposable;
    public final ReadOnlyProperty errorLogic$delegate;
    public final ReadOnlyProperty formatLiveLoadingApi$delegate;
    public boolean isMuteBgm;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public final ReadOnlyProperty loggerServiceLogic$delegate;
    public InterfaceC2277611Dye playerRef;
    public final ReadOnlyProperty videoService$delegate;
    public final C1E01 viewStubLogic;

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi
    public void dismissVolatileComponent() {
        InterfaceC2277611Dye interfaceC2277611Dye = this.playerRef;
        if (interfaceC2277611Dye != null) {
            interfaceC2277611Dye.dismissVolatileComponent();
        }
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi
    public void mute() {
        InterfaceC2277611Dye interfaceC2277611Dye = this.playerRef;
        if (interfaceC2277611Dye != null) {
            interfaceC2277611Dye.pause();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onPause() {
        InterfaceC2277611Dye interfaceC2277611Dye = this.playerRef;
        if (interfaceC2277611Dye != null) {
            interfaceC2277611Dye.pause();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        InterfaceC2277611Dye interfaceC2277611Dye = this.playerRef;
        if (interfaceC2277611Dye != null) {
            interfaceC2277611Dye.resume();
        }
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi
    public void unMute() {
        InterfaceC2277611Dye interfaceC2277611Dye = this.playerRef;
        if (interfaceC2277611Dye != null) {
            interfaceC2277611Dye.resume();
        }
    }

    private final IFormatLiveLoadingApi getFormatLiveLoadingApi() {
        return (IFormatLiveLoadingApi) this.formatLiveLoadingApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    private final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final IFormatLiveComponentContentPlayerApi getComponentService() {
        return (IFormatLiveComponentContentPlayerApi) this.componentService$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final FormatLiveErrorLogic getErrorLogic() {
        return (FormatLiveErrorLogic) this.errorLogic$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final C2277931DzA getFormatRoomContext() {
        FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic();
        if (liveServiceLogic != null) {
            return liveServiceLogic.c;
        }
        return null;
    }

    public final FormatLiveLogServiceLogic getLoggerServiceLogic() {
        return (FormatLiveLogServiceLogic) this.loggerServiceLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final IFormatLiveVideoContentPlayerApi getVideoService() {
        return (IFormatLiveVideoContentPlayerApi) this.videoService$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi
    public void switchToFeed() {
        InterfaceC2277611Dye interfaceC2277611Dye = this.playerRef;
        if (interfaceC2277611Dye != null) {
            interfaceC2277611Dye.LJIIIZ(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.1Dyk] */
    @Override // com.ss.android.ugc.aweme.rips.NestedRipsLogic
    public void onAllChildrenActive() {
        InterfaceC2277611Dye interfaceC2277611Dye = this.playerRef;
        if (interfaceC2277611Dye != null) {
            interfaceC2277611Dye.LJI(this.viewStubLogic);
        }
        InterfaceC2277611Dye interfaceC2277611Dye2 = this.playerRef;
        if (interfaceC2277611Dye2 != 0) {
            interfaceC2277611Dye2.LJFF(new Object() { // from class: X.1Dyk
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        InterfaceC2277611Dye interfaceC2277611Dye = this.playerRef;
        if (interfaceC2277611Dye != null) {
            interfaceC2277611Dye.LIZIZ(this.viewStubLogic);
            C2277631Dyg.LIZIZ(interfaceC2277611Dye);
        }
        this.playerRef = null;
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
        EventBusWrapper.unregister(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveConvContentPlayerLogic.class, "videoService", "getVideoService()Lcom/bytedance/android/format/live/rips/api/IFormatLiveVideoContentPlayerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveConvContentPlayerLogic.class, "componentService", "getComponentService()Lcom/bytedance/android/format/live/rips/api/IFormatLiveComponentContentPlayerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatLiveConvContentPlayerLogic.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FormatLiveConvContentPlayerLogic.class, "loggerServiceLogic", "getLoggerServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(FormatLiveConvContentPlayerLogic.class, "errorLogic", "getErrorLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveErrorLogic;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(FormatLiveConvContentPlayerLogic.class, "formatLiveLoadingApi", "getFormatLiveLoadingApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl1;
        Observable<AbstractC1443570nYm<FormatLivePlayInfo>> observableOnValueChanged;
        InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl12;
        FormatLivePlayInfo value;
        C2277581Dyb interactPlayData;
        super.onCreate();
        this.playerRef = C2277631Dyg.LIZ(getPlayId());
        C2277931DzA formatRoomContext = getFormatRoomContext();
        Disposable disposableSubscribe = null;
        if (formatRoomContext != null && (interfaceC1162704ZyOl12 = formatRoomContext.ol1()) != null && (value = interfaceC1162704ZyOl12.getValue()) != null && (interactPlayData = value.getInteractPlayData()) != null) {
            onCreate$transformPlayInfo(this, interactPlayData);
            InterfaceC2277611Dye interfaceC2277611Dye = this.playerRef;
            Intrinsics.checkNotNull(interfaceC2277611Dye);
            interfaceC2277611Dye.LJII(interactPlayData, 1);
            onCreate$updateContext(this, interactPlayData);
        } else {
            C2277931DzA formatRoomContext2 = getFormatRoomContext();
            if (formatRoomContext2 != null && (interfaceC1162704ZyOl1 = formatRoomContext2.ol1()) != null && (observableOnValueChanged = interfaceC1162704ZyOl1.onValueChanged()) != null) {
                disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 60), 25));
            }
            this.disposable = disposableSubscribe;
        }
        InterfaceC2277611Dye interfaceC2277611Dye2 = this.playerRef;
        if (interfaceC2277611Dye2 != null) {
            interfaceC2277611Dye2.LIZ(new InterfaceC1322340kPF() { // from class: X.1Dyi
                @Override // X.InterfaceC1322340kPF
                public final void LIZ() {
                    FormatLiveErrorLogic errorLogic = this.LIZ.getErrorLogic();
                    if (errorLogic != null) {
                        errorLogic.LJIJ(FormatLiveErrorStatus.NORMAL);
                    }
                }
            });
        }
        EventBusWrapper.register(this);
    }

    private final String getPlayId() {
        Integer value;
        String value2;
        InterfaceC1702306eo<String> interfaceC1702306eoMl1;
        InterfaceC1702306eo<String> interfaceC1702306eoZl1;
        InterfaceC1702306eo<Integer> interfaceC1702306eoBl1;
        C2277931DzA formatRoomContext = getFormatRoomContext();
        String value3 = null;
        if (formatRoomContext != null && (interfaceC1702306eoBl1 = formatRoomContext.Bl1()) != null) {
            value = interfaceC1702306eoBl1.getValue();
        } else {
            value = null;
        }
        C2277931DzA formatRoomContext2 = getFormatRoomContext();
        if (formatRoomContext2 != null && (interfaceC1702306eoZl1 = formatRoomContext2.zl1()) != null) {
            value2 = interfaceC1702306eoZl1.getValue();
        } else {
            value2 = null;
        }
        C2277931DzA formatRoomContext3 = getFormatRoomContext();
        if (formatRoomContext3 != null && (interfaceC1702306eoMl1 = formatRoomContext3.ml1()) != null) {
            value3 = interfaceC1702306eoMl1.getValue();
        }
        if (value2 == null) {
            return "ERROR_ID";
        }
        if (value != null) {
            if (value.intValue() == 0) {
                if (!Intrinsics.areEqual(value3, "homepage_hot")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(value2);
                    sb.append('-');
                    sb.append(value3);
                    return StringBuilderCache.release(sb);
                }
                return value2;
            }
            if (value.intValue() == 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(value2);
                sb2.append("-edit");
                return StringBuilderCache.release(sb2);
            }
            if (value.intValue() == 2) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(value2);
                sb3.append("-pub");
                return StringBuilderCache.release(sb3);
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(value2);
        sb4.append("-unknown");
        return StringBuilderCache.release(sb4);
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi
    public void changeBGMVolPercentage(float f) {
        InterfaceC2277611Dye interfaceC2277611Dye = this.playerRef;
        if (interfaceC2277611Dye != null) {
            interfaceC2277611Dye.LJIIJ(f);
        }
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi
    public void setPlayBackground(C2277641Dyh c2277641Dyh) {
        InterfaceC1162704Zy<C2277641Dyh> interfaceC1162704ZyFl1;
        InterfaceC2277611Dye interfaceC2277611Dye = this.playerRef;
        if (interfaceC2277611Dye != null) {
            interfaceC2277611Dye.LJIIIIZZ(c2277641Dyh);
        }
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && (interfaceC1162704ZyFl1 = formatRoomContext.fl1()) != null) {
            interfaceC1162704ZyFl1.setValue(c2277641Dyh);
        }
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi
    public void changeBGMVolume(float f) {
        InterfaceC1162704Zy<C2277641Dyh> interfaceC1162704ZyGl1;
        C2277641Dyh value;
        InterfaceC1162704Zy<C2277641Dyh> interfaceC1162704ZyGl12;
        InterfaceC2277611Dye interfaceC2277611Dye = this.playerRef;
        if (interfaceC2277611Dye != null) {
            interfaceC2277611Dye.changeBGMVolume(f);
        }
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && (interfaceC1162704ZyGl1 = formatRoomContext.gl1()) != null) {
            C2277931DzA formatRoomContext2 = getFormatRoomContext();
            if (formatRoomContext2 != null && (interfaceC1162704ZyGl12 = formatRoomContext2.gl1()) != null && (value = interfaceC1162704ZyGl12.getValue()) != null) {
                value.LJII(Double.valueOf(f));
            } else {
                value = null;
            }
            interfaceC1162704ZyGl1.setValue(value);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C959380axp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.isMuteBgm) {
            return;
        }
        if (event.LIZ) {
            InterfaceC2277611Dye interfaceC2277611Dye = this.playerRef;
            if (interfaceC2277611Dye != null) {
                interfaceC2277611Dye.LJIIJ(0.3f);
                return;
            }
            return;
        }
        InterfaceC2277611Dye interfaceC2277611Dye2 = this.playerRef;
        if (interfaceC2277611Dye2 == null) {
            return;
        }
        interfaceC2277611Dye2.LJIIJ(1.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.1E01] */
    public FormatLiveConvContentPlayerLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.TAG = "FormatLiveConvContentPlayer";
        this.videoService$delegate = getInjectionAware().LJIIIZ(this, IFormatLiveVideoContentPlayerApi.class, null);
        this.componentService$delegate = getInjectionAware().LJIIIZ(this, IFormatLiveComponentContentPlayerApi.class, null);
        this.liveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.loggerServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.errorLogic$delegate = getInjectionAware().LJI(this, FormatLiveErrorLogic.class, null);
        this.formatLiveLoadingApi$delegate = getInjectionAware().LJI(this, IFormatLiveLoadingApi.class, null);
        this.viewStubLogic = new InterfaceC2278951E1y() { // from class: X.1E01
            @Override // X.InterfaceC2278951E1y
            public final C1E22 getCover() {
                final FormatLiveConvContentPlayerLogic formatLiveConvContentPlayerLogic = this.LIZ;
                return new C1E22() { // from class: X.1E09
                    @Override // X.C1E22
                    public final boolean isVisible() {
                        return formatLiveConvContentPlayerLogic.getComponentService().isCoverLayerVisible();
                    }

                    @Override // X.C1E22
                    public final void LIZ(Map<String, ? extends Object> map) {
                        String str = formatLiveConvContentPlayerLogic.TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("apply player logic ");
                        sb.append(map);
                        C1322390kPK.LIZ(str, StringBuilderCache.release(sb));
                        formatLiveConvContentPlayerLogic.getComponentService().setCoverLayerContent(map);
                    }

                    @Override // X.C1E22
                    public final void setVisible(boolean z, boolean z2) {
                        if (z) {
                            formatLiveConvContentPlayerLogic.getComponentService().showCoverLayer(z2);
                        } else {
                            formatLiveConvContentPlayerLogic.getComponentService().dismissCoverLayer(z2);
                        }
                    }
                };
            }

            @Override // X.InterfaceC2278951E1y
            public final InterfaceC20091213cZ LIZ() {
                return this.LIZ.getVideoService().getPlayerHost();
            }

            @Override // X.InterfaceC2278951E1y
            public final C1E23 getOpeningChatView() {
                return this.LIZ.getComponentService().getOpeningChatView();
            }

            @Override // X.InterfaceC2278951E1y
            public final void LIZIZ() {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
                C2277931DzA formatRoomContext = this.LIZ.getFormatRoomContext();
                if (formatRoomContext != null && (interfaceC1162204ZtHl1 = formatRoomContext.Hl1()) != null) {
                    interfaceC1162204ZtHl1.setValue(Boolean.TRUE);
                }
            }

            @Override // X.InterfaceC2278951E1y
            public final void LIZJ(String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                C1E23 headLineView = this.LIZ.getComponentService().getHeadLineView();
                if (headLineView != null) {
                    headLineView.LJI(content);
                }
            }

            @Override // X.InterfaceC2278951E1y
            public final void updateBackground(String str, int i) {
                this.LIZ.getVideoService().updateBackground(str, i);
            }
        };
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C960280azH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            this.isMuteBgm = true;
            InterfaceC2277611Dye interfaceC2277611Dye = this.playerRef;
            if (interfaceC2277611Dye != null) {
                interfaceC2277611Dye.LJIIJ(0.0f);
                return;
            }
            return;
        }
        this.isMuteBgm = false;
        InterfaceC2277611Dye interfaceC2277611Dye2 = this.playerRef;
        if (interfaceC2277611Dye2 == null) {
            return;
        }
        interfaceC2277611Dye2.LJIIJ(1.0f);
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi
    public void setPlayMusic(SingleSong singleSong) {
        String songUrl;
        InterfaceC1162704Zy<C2277641Dyh> interfaceC1162704ZyGl1;
        C2277641Dyh c2277641Dyh;
        long jLongValue;
        Long songId;
        InterfaceC1162704Zy<C2277641Dyh> interfaceC1162704ZyGl12;
        if (singleSong != null) {
            songUrl = singleSong.getSongUrl();
        } else {
            songUrl = null;
        }
        InterfaceC2277611Dye interfaceC2277611Dye = this.playerRef;
        if (interfaceC2277611Dye != null) {
            interfaceC2277611Dye.LIZJ(songUrl);
        }
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && (interfaceC1162704ZyGl1 = formatRoomContext.gl1()) != null) {
            C2277931DzA formatRoomContext2 = getFormatRoomContext();
            if (formatRoomContext2 == null || (interfaceC1162704ZyGl12 = formatRoomContext2.gl1()) == null || (c2277641Dyh = interfaceC1162704ZyGl12.getValue()) == null) {
                c2277641Dyh = new C2277641Dyh();
                c2277641Dyh.LJII(Double.valueOf(1.0d));
            }
            c2277641Dyh.LJFF(songUrl);
            if (singleSong != null && (songId = singleSong.getSongId()) != null) {
                jLongValue = songId.longValue();
            } else {
                jLongValue = 0;
            }
            c2277641Dyh.LJI(jLongValue);
            interfaceC1162704ZyGl1.setValue(c2277641Dyh);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(FormatLiveEvent$FormatCommonEvent event) {
        FormatLiveErrorStatus value;
        InterfaceC1162204Zt<FormatLiveErrorStatus> interfaceC1162204ZtIl1;
        InterfaceC1162204Zt<FormatLiveErrorStatus> interfaceC1162204ZtIl12;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C2268321Djf.LIZ[event.LIZ.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            return;
        }
        switchToFeed();
        C2277931DzA formatRoomContext = getFormatRoomContext();
        FormatLiveErrorStatus value2 = null;
        if (formatRoomContext != null && (interfaceC1162204ZtIl12 = formatRoomContext.il1()) != null) {
            value = interfaceC1162204ZtIl12.getValue();
        } else {
            value = null;
        }
        if (value != FormatLiveErrorStatus.ERROR) {
            C2277931DzA formatRoomContext2 = getFormatRoomContext();
            if (formatRoomContext2 != null && (interfaceC1162204ZtIl1 = formatRoomContext2.il1()) != null) {
                value2 = interfaceC1162204ZtIl1.getValue();
            }
            if (value2 != FormatLiveErrorStatus.LOADING) {
                return;
            }
        }
        InterfaceC2277611Dye interfaceC2277611Dye = this.playerRef;
        if (interfaceC2277611Dye == null) {
            return;
        }
        interfaceC2277611Dye.LJIIJ(1.0f);
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi
    public void switchChapter(int i) {
        C2277661Dyj c2277661Dyj;
        Boolean boolValueOf;
        C2277641Dyh c2277641DyhLIZIZ;
        C2277641Dyh c2277641DyhLIZ;
        InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl1;
        FormatLivePlayInfo value;
        C2277581Dyb interactPlayData;
        C2277701Dyn c2277701DynLIZIZ;
        List<C2277661Dyj> listLIZJ;
        try {
            C2277931DzA formatRoomContext = getFormatRoomContext();
            String strLIZIZ = null;
            if (formatRoomContext != null && (interfaceC1162704ZyOl1 = formatRoomContext.ol1()) != null && (value = interfaceC1162704ZyOl1.getValue()) != null && (interactPlayData = value.getInteractPlayData()) != null && (c2277701DynLIZIZ = interactPlayData.LIZIZ()) != null && (listLIZJ = c2277701DynLIZIZ.LIZJ()) != null) {
                c2277661Dyj = listLIZJ.get(i);
            } else {
                c2277661Dyj = null;
            }
            InterfaceC2277611Dye interfaceC2277611Dye = this.playerRef;
            if (interfaceC2277611Dye != null) {
                if (c2277661Dyj == null) {
                    c2277641DyhLIZ = null;
                } else {
                    c2277641DyhLIZ = c2277661Dyj.LIZ();
                }
                boolValueOf = Boolean.valueOf(interfaceC2277611Dye.LJ(c2277641DyhLIZ, i));
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                InterfaceC2277611Dye interfaceC2277611Dye2 = this.playerRef;
                if (interfaceC2277611Dye2 != null) {
                    if (c2277661Dyj != null && (c2277641DyhLIZIZ = c2277661Dyj.LIZIZ()) != null) {
                        strLIZIZ = c2277641DyhLIZIZ.LIZIZ();
                    }
                    interfaceC2277611Dye2.LIZJ(strLIZIZ);
                }
                InterfaceC2277611Dye interfaceC2277611Dye3 = this.playerRef;
                if (interfaceC2277611Dye3 != null) {
                    interfaceC2277611Dye3.LIZLLL();
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for.l.ri.int1.nocleanscreen.pl.FormatLiveConvContentPlayerLogic", "switchChapter", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void onCreate$updateContext(FormatLiveConvContentPlayerLogic formatLiveConvContentPlayerLogic, C2277581Dyb c2277581Dyb) {
        InterfaceC1162704Zy<C2277641Dyh> interfaceC1162704ZyGl1;
        InterfaceC1162704Zy<C2277641Dyh> interfaceC1162704ZyFl1;
        C2277641Dyh c2277641DyhLIZ;
        C2277561DyZ c2277561DyZLIZIZ;
        C2277931DzA formatRoomContext = formatLiveConvContentPlayerLogic.getFormatRoomContext();
        C2277641Dyh c2277641DyhLIZ2 = null;
        if (formatRoomContext != null && (interfaceC1162704ZyFl1 = formatRoomContext.fl1()) != null) {
            C2277551DyY c2277551DyYLIZJ = c2277581Dyb.LIZJ();
            if (c2277551DyYLIZJ != null && (c2277561DyZLIZIZ = c2277551DyYLIZJ.LIZIZ()) != null) {
                c2277641DyhLIZ = c2277561DyZLIZIZ.LIZ();
            } else {
                c2277641DyhLIZ = null;
            }
            interfaceC1162704ZyFl1.setValue(c2277641DyhLIZ);
        }
        C2277931DzA formatRoomContext2 = formatLiveConvContentPlayerLogic.getFormatRoomContext();
        if (formatRoomContext2 != null && (interfaceC1162704ZyGl1 = formatRoomContext2.gl1()) != null) {
            C2277551DyY c2277551DyYLIZJ2 = c2277581Dyb.LIZJ();
            if (c2277551DyYLIZJ2 != null) {
                c2277641DyhLIZ2 = c2277551DyYLIZJ2.LIZ();
            }
            interfaceC1162704ZyGl1.setValue(c2277641DyhLIZ2);
        }
    }

    public static final C2277581Dyb onCreate$transformPlayInfo(FormatLiveConvContentPlayerLogic formatLiveConvContentPlayerLogic, C2277581Dyb c2277581Dyb) {
        C2277641Dyh c2277641DyhLIZ;
        C2277561DyZ c2277561DyZLIZIZ;
        C2277561DyZ c2277561DyZLIZJ;
        C2277521DyV c2277521DyVLIZLLL;
        List<C2277561DyZ> listLIZ;
        C2277561DyZ c2277561DyZ;
        C2277641Dyh c2277641DyhLIZ2;
        C2277561DyZ c2277561DyZLIZIZ2;
        C2277551DyY c2277551DyYLIZJ = c2277581Dyb.LIZJ();
        C2277641Dyh c2277641DyhLIZ3 = null;
        if (c2277551DyYLIZJ != null && (c2277561DyZLIZIZ2 = c2277551DyYLIZJ.LIZIZ()) != null) {
            c2277641DyhLIZ = c2277561DyZLIZIZ2.LIZ();
        } else {
            c2277641DyhLIZ = null;
        }
        C2277931DzA formatRoomContext = formatLiveConvContentPlayerLogic.getFormatRoomContext();
        if (formatRoomContext != null && C2277361DyF.LIZIZ(formatRoomContext)) {
            C2277551DyY c2277551DyYLIZJ2 = c2277581Dyb.LIZJ();
            if (c2277551DyYLIZJ2 != null && (c2277521DyVLIZLLL = c2277551DyYLIZJ2.LIZLLL()) != null && (listLIZ = c2277521DyVLIZLLL.LIZ()) != null && (c2277561DyZ = (C2277561DyZ) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null && (c2277641DyhLIZ2 = c2277561DyZ.LIZ()) != null) {
                c2277641DyhLIZ3 = c2277641DyhLIZ2;
            } else {
                C2277551DyY c2277551DyYLIZJ3 = c2277581Dyb.LIZJ();
                if (c2277551DyYLIZJ3 != null && (c2277561DyZLIZJ = c2277551DyYLIZJ3.LIZJ()) != null) {
                    c2277641DyhLIZ3 = c2277561DyZLIZJ.LIZ();
                }
            }
            c2277641DyhLIZ = c2277641DyhLIZ3;
        }
        C2277551DyY c2277551DyYLIZJ4 = c2277581Dyb.LIZJ();
        if (c2277551DyYLIZJ4 != null && (c2277561DyZLIZIZ = c2277551DyYLIZJ4.LIZIZ()) != null) {
            c2277561DyZLIZIZ.LIZIZ(c2277641DyhLIZ);
        }
        return c2277581Dyb;
    }
}
