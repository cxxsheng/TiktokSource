package com.bytedance.android.livesdk.chatroom.replay.toolbar.widget;

import X.AbstractC18407072s;
import X.AnonymousClass0711;
import X.AnonymousClass0731;
import X.AnonymousClass0732;
import X.C073G;
import X.C1621630sBy;
import X.C1704406f9;
import X.C1704906fE;
import X.C1721806hx;
import X.C18406072r;
import X.C18408072t;
import X.C18410072v;
import X.C289910BHu;
import X.C907870Zck;
import X.InterfaceC1144304Sw;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import X.InterfaceC1734406jz;
import X.InterfaceC1739106kk;
import X.InterfaceC1819206xf;
import X.InterfaceC18409072u;
import X.ViewOnClickListenerC18405072q;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.cache.historyprogress.ReplayProgressUtil;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.mediaview.LayerHostMediaLayout;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes34.dex */
public final class ReplayResolutionServiceWidget extends LiveRecyclableWidget implements InterfaceC18409072u, Observer<KVData> {
    public ViewOnClickListenerC18405072q a;
    public Disposable b;
    public Disposable c;
    public boolean d;
    public ReplayResolutionServiceWidget$registerVideoListener$1 e;
    public VideoResolutionItem f;
    public VideoResolutionItem g;
    public VideoContext h;
    public VideoModel i;
    public TTVideoEngine j;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1144304Sw<AnonymousClass0711> f6323m;
    public final Map<Integer, Resolution> k = new LinkedHashMap();
    public long l = -1;
    public AbstractC18407072s n = C18410072v.LIZ;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC18409072u
    public final void u6() {
        Jg(0L);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        VideoContext.getVideoContext(this.context).unregisterVideoPlayListener(this.e);
        Jg(0L);
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = false;
        Disposable disposable2 = this.c;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.j = null;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.bytedance.android.livesdk.chatroom.replay.toolbar.widget.ReplayResolutionServiceWidget$registerVideoListener$1] */
    public final void Kg() {
        VideoResolutionItem videoResolutionItemLIZIZ;
        InterfaceC1162704Zy<Episode> episode;
        Episode value;
        VideoStateInquirer videoStateInquirer;
        Resolution resolution;
        String string;
        InterfaceC1162704Zy<VideoResolutionItem> interfaceC1162704ZyPl1;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        String playVideoModel = null;
        if (replayDataContextLIZIZ != null && (interfaceC1162704ZyPl1 = replayDataContextLIZIZ.pl1()) != null) {
            videoResolutionItemLIZIZ = interfaceC1162704ZyPl1.getValue();
        } else {
            videoResolutionItemLIZIZ = null;
        }
        VideoContext videoContext = this.h;
        if (videoContext != null && (videoStateInquirer = videoContext.getVideoStateInquirer()) != null && (resolution = videoStateInquirer.getResolution()) != null && (string = resolution.toString(VideoRef.TYPE_VIDEO)) != null) {
            videoResolutionItemLIZIZ = C907870Zck.LIZIZ(string);
        }
        this.g = videoResolutionItemLIZIZ;
        ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(this.dataCenter);
        if (replayDataContextLIZIZ2 != null && (episode = replayDataContextLIZIZ2.getEpisode()) != null && (value = episode.getValue()) != null) {
            playVideoModel = value.getPlayVideoModel();
        }
        VideoModel videoModelLJ = AnonymousClass0732.LJ(playVideoModel);
        if (videoModelLJ == null) {
            return;
        }
        this.i = videoModelLJ;
        if (this.e == null) {
            this.e = new IVideoPlayListener.Stub() { // from class: com.bytedance.android.livesdk.chatroom.replay.toolbar.widget.ReplayResolutionServiceWidget$registerVideoListener$1
                @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
                public final void onBufferEnd(VideoStateInquirer videoStateInquirer2, PlayEntity playEntity) {
                    ReplayResolutionServiceWidget replayResolutionServiceWidget = this.a;
                    if (replayResolutionServiceWidget.d) {
                        Disposable disposable = replayResolutionServiceWidget.c;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        this.a.Jg(0L);
                        this.a.d = false;
                    }
                }

                @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
                public final void onRenderStart(VideoStateInquirer videoStateInquirer2, PlayEntity playEntity) {
                    Resolution resolution2;
                    super.onRenderStart(videoStateInquirer2, playEntity);
                    ReplayResolutionServiceWidget replayResolutionServiceWidget = this.a;
                    if (videoStateInquirer2 != null) {
                        resolution2 = videoStateInquirer2.getResolution();
                    } else {
                        resolution2 = null;
                    }
                    replayResolutionServiceWidget.Ig(resolution2);
                }

                @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
                public final void onBufferStart(VideoStateInquirer videoStateInquirer2, PlayEntity playEntity) {
                    String key;
                    String name;
                    VideoResolutionItem videoResolutionItemLIZIZ2;
                    String string2;
                    String string3;
                    ReplayResolutionServiceWidget replayResolutionServiceWidget = this.a;
                    VideoResolutionItem videoResolutionItem = replayResolutionServiceWidget.g;
                    String str = "";
                    if (videoResolutionItem == null || (key = videoResolutionItem.getKey()) == null) {
                        key = "";
                    }
                    Iterator it = ((LinkedHashMap) replayResolutionServiceWidget.k).keySet().iterator();
                    while (true) {
                        name = null;
                        if (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            Resolution resolution2 = (Resolution) ((LinkedHashMap) replayResolutionServiceWidget.k).get(Integer.valueOf(iIntValue));
                            if (resolution2 != null) {
                                string2 = resolution2.toString(VideoRef.TYPE_VIDEO);
                            } else {
                                string2 = null;
                            }
                            if (TextUtils.equals(string2, key)) {
                                Resolution resolution3 = (Resolution) ((LinkedHashMap) replayResolutionServiceWidget.k).get(Integer.valueOf(iIntValue - 1));
                                if (resolution3 != null && (string3 = resolution3.toString(VideoRef.TYPE_VIDEO)) != null) {
                                    str = string3;
                                }
                                videoResolutionItemLIZIZ2 = C907870Zck.LIZIZ(str);
                            }
                        } else {
                            videoResolutionItemLIZIZ2 = null;
                            break;
                        }
                    }
                    if (!this.a.d) {
                        if (videoResolutionItemLIZIZ2 != null) {
                            name = videoResolutionItemLIZIZ2.getName();
                        }
                        if (!TextUtils.isEmpty(name)) {
                            AbstractC18407072s abstractC18407072s = this.a.n;
                            abstractC18407072s.getClass();
                            if (!(abstractC18407072s instanceof C18408072t)) {
                                this.a.c = Observable.timer(5000L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this.a, videoResolutionItemLIZIZ2, 53), CameraPositionSearchWaitTime.DEFAULT));
                                this.a.d = true;
                            }
                        }
                    }
                }

                @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
                public final void onStreamChanged(VideoStateInquirer videoStateInquirer2, PlayEntity playEntity, int i) {
                    Resolution resolution2;
                    String string2;
                    Resolution resolution3;
                    ReplayResolutionServiceWidget replayResolutionServiceWidget = this.a;
                    if (videoStateInquirer2 != null) {
                        resolution2 = videoStateInquirer2.getResolution();
                    } else {
                        resolution2 = null;
                    }
                    replayResolutionServiceWidget.Ig(resolution2);
                    if (this.a.l > 0) {
                        if (videoStateInquirer2 == null || (resolution3 = videoStateInquirer2.getResolution()) == null || (string2 = resolution3.toString(VideoRef.TYPE_VIDEO)) == null) {
                            string2 = "";
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ReplayResolutionServiceWidget replayResolutionServiceWidget2 = this.a;
                        replayResolutionServiceWidget2.Lg(1, jCurrentTimeMillis - replayResolutionServiceWidget2.l, string2);
                        this.a.l = -1L;
                    }
                }

                @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
                public final void onError(VideoStateInquirer videoStateInquirer2, PlayEntity playEntity, Error error) {
                    String string2;
                    Resolution resolution2;
                    boolean z;
                    ReplayResolutionServiceWidget replayResolutionServiceWidget;
                    DataCenter dataCenter2;
                    String key;
                    AbstractC18407072s abstractC18407072s = this.a.n;
                    abstractC18407072s.getClass();
                    if (abstractC18407072s instanceof C18408072t) {
                        DataCenter dataCenter3 = this.a.dataCenter;
                        if (dataCenter3 != null) {
                            dataCenter3.lambda$put$1("cmd_switch_resolution_fail", 0);
                        }
                        AbstractC18407072s abstractC18407072s2 = this.a.n;
                        abstractC18407072s2.getClass();
                        if ((abstractC18407072s2 instanceof C18408072t) && ((C18408072t) abstractC18407072s2).LIZ) {
                            z = true;
                        } else {
                            z = false;
                        }
                        String key2 = null;
                        if (z) {
                            this.a.uh(null, 4, 5000L);
                        }
                        AbstractC18407072s abstractC18407072s3 = this.a.n;
                        abstractC18407072s3.getClass();
                        if ((abstractC18407072s3 instanceof C18408072t) && (dataCenter2 = (replayResolutionServiceWidget = this.a).dataCenter) != null) {
                            VideoResolutionItem videoResolutionItem = replayResolutionServiceWidget.g;
                            if (videoResolutionItem != null) {
                                key = videoResolutionItem.getKey();
                            } else {
                                key = null;
                            }
                            VideoResolutionItem videoResolutionItem2 = this.a.f;
                            if (videoResolutionItem2 != null) {
                                key2 = videoResolutionItem2.getKey();
                            }
                            C18406072r.LIZ(dataCenter2, key, key2, false);
                        }
                        this.a.n = C18410072v.LIZ;
                    }
                    if (this.a.l > 0) {
                        if (videoStateInquirer2 == null || (resolution2 = videoStateInquirer2.getResolution()) == null || (string2 = resolution2.toString(VideoRef.TYPE_VIDEO)) == null) {
                            string2 = "";
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ReplayResolutionServiceWidget replayResolutionServiceWidget2 = this.a;
                        replayResolutionServiceWidget2.Lg(0, jCurrentTimeMillis - replayResolutionServiceWidget2.l, string2);
                        this.a.l = -1L;
                    }
                }
            };
        }
        VideoContext.getVideoContext(this.context).registerVideoPlayListener(this.e);
        VideoModel videoModel = this.i;
        if (videoModel != null) {
            for (int length = videoModel.getSupportResolutions().length - 1; -1 < length; length--) {
                this.k.put(Integer.valueOf(length), videoModel.getSupportResolutions()[length]);
            }
        }
    }

    @Override // X.InterfaceC18409072u
    public final void v9(VideoResolutionItem targetResolution) {
        Intrinsics.checkNotNullParameter(targetResolution, "targetResolution");
        if (!TextUtils.isEmpty(targetResolution.getName())) {
            th(targetResolution, true);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        VideoContext videoContext = VideoContext.getVideoContext(this.context);
        if (videoContext == null) {
            return;
        }
        this.h = videoContext;
        Kg();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_replay_target_resolution", this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("cmd_video_switch_resolution_show_success", this);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.observe("data_replay_target_resolution_quietly", this, true);
        }
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.a = new ViewOnClickListenerC18405072q(context, this);
    }

    public final void Jg(long j) {
        if (j > 0) {
            this.b = Observable.timer(j, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 384), CameraPositionSearchWaitTime.DEFAULT));
            return;
        }
        InterfaceC1734406jz interfaceC1734406jzProvideVSPlayerTipService = C1704906fE.LJ().provideVSPlayerTipService(this.dataCenter);
        if (interfaceC1734406jzProvideVSPlayerTipService == null) {
            return;
        }
        interfaceC1734406jzProvideVSPlayerTipService.hidePlayerTip("resolution");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        VideoResolutionItem videoResolutionItem;
        VideoResolutionItem videoResolutionItem2;
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != 311608503) {
                if (iHashCode != 748274066) {
                    if (iHashCode == 1984445241 && key.equals("data_replay_target_resolution_quietly") && (videoResolutionItem2 = (VideoResolutionItem) kVData.getData()) != null && !TextUtils.isEmpty(videoResolutionItem2.getName())) {
                        th(videoResolutionItem2, false);
                        return;
                    }
                    return;
                }
                if (!key.equals("cmd_video_switch_resolution_show_success")) {
                    return;
                }
                Ig(Resolution.HDR);
                return;
            }
            if (!key.equals("data_replay_target_resolution") || (videoResolutionItem = (VideoResolutionItem) kVData.getData()) == null) {
                return;
            }
            th(videoResolutionItem, true);
        }
    }

    public final void Ig(Resolution resolution) {
        String key;
        String key2;
        String key3;
        String name;
        String key4;
        String name2;
        String strMa;
        InterfaceC1702406ep<InterfaceC1739106kk> interfaceC1702406epGl1;
        InterfaceC1739106kk value;
        boolean zStartsWith$default;
        String name3;
        InterfaceC1144304Sw<AnonymousClass0711> interfaceC1144304Sw;
        AnonymousClass0711 anonymousClass0711;
        String key5;
        int i;
        String key6;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) replayDataContextLIZIZ.G.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[34])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("cmd_video_switch_resolution_success_wait", Boolean.FALSE);
                return;
            }
            return;
        }
        AbstractC18407072s abstractC18407072s = this.n;
        abstractC18407072s.getClass();
        if ((abstractC18407072s instanceof C18408072t) && resolution != null) {
            VideoResolutionItem videoResolutionItem = this.f;
            if (videoResolutionItem != null) {
                key = videoResolutionItem.getKey();
            } else {
                key = null;
            }
            if (!TextUtils.equals(key, resolution.toString(VideoRef.TYPE_VIDEO))) {
                VideoResolutionItem videoResolutionItem2 = this.f;
                if (videoResolutionItem2 != null && (key6 = videoResolutionItem2.getKey()) != null) {
                    String string = resolution.toString(VideoRef.TYPE_VIDEO);
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    if (!StringsKt__StringsJVMKt.startsWith$default(key6, string, false, 2, null)) {
                        return;
                    }
                } else {
                    return;
                }
            }
            DataCenter dataCenter3 = this.dataCenter;
            VideoResolutionItem videoResolutionItem3 = this.g;
            if (videoResolutionItem3 != null) {
                key2 = videoResolutionItem3.getKey();
            } else {
                key2 = null;
            }
            VideoResolutionItem videoResolutionItem4 = this.f;
            if (videoResolutionItem4 != null) {
                key3 = videoResolutionItem4.getKey();
            } else {
                key3 = null;
            }
            C18406072r.LIZ(dataCenter3, key2, key3, true);
            VideoResolutionItem videoResolutionItem5 = this.g;
            VideoResolutionItem videoResolutionItem6 = this.f;
            this.g = videoResolutionItem6;
            DataCenter dataCenter4 = this.dataCenter;
            if (dataCenter4 != null) {
                dataCenter4.lambda$put$1("replay_switch_resolution_success", videoResolutionItem6);
            }
            VideoResolutionItem videoResolutionItem7 = this.f;
            if (videoResolutionItem7 != null) {
                name = videoResolutionItem7.getName();
            } else {
                name = null;
            }
            if (!TextUtils.isEmpty(name)) {
                AbstractC18407072s abstractC18407072s2 = this.n;
                abstractC18407072s2.getClass();
                if ((abstractC18407072s2 instanceof C18408072t) && ((C18408072t) abstractC18407072s2).LIZ) {
                    VideoResolutionItem videoResolutionItem8 = this.g;
                    if (videoResolutionItem8 != null) {
                        key5 = videoResolutionItem8.getKey();
                    } else {
                        key5 = null;
                    }
                    if (C907870Zck.LIZJ(key5)) {
                        i = 7;
                    } else {
                        i = 2;
                    }
                    uh(this.g, i, 5000L);
                } else {
                    C1721806hx c1721806hxLIZ = C1721806hx.LIZ(this.dataCenter);
                    Pair[] pairArr = new Pair[3];
                    pairArr[0] = TuplesKt.to("vs_resolution", resolution.toString(VideoRef.TYPE_VIDEO));
                    pairArr[1] = TuplesKt.to("vs_resolution_change_status", ProfileManager.VERSION);
                    if (videoResolutionItem5 != null) {
                        key4 = videoResolutionItem5.getKey();
                    } else {
                        key4 = null;
                    }
                    pairArr[2] = TuplesKt.to("vs_pre_resolution", String.valueOf(key4));
                    c1721806hxLIZ.LIZLLL("enter_reconfig_resolution", MapsKt__MapsKt.mapOf(pairArr), IRoom.class);
                }
                DataCenter dataCenter5 = this.dataCenter;
                if (dataCenter5 != null) {
                    dataCenter5.lambda$put$1("data_switch_replay_resolution_by_resolution", this.g);
                }
                VideoResolutionItem videoResolutionItem9 = this.g;
                if (videoResolutionItem9 != null) {
                    name2 = videoResolutionItem9.getName();
                } else {
                    name2 = null;
                }
                InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
                if (interfaceC1819206xfLIZJ == null || (strMa = interfaceC1819206xfLIZJ.LJII(this.dataCenter)) == null) {
                    ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(this.dataCenter);
                    if (replayDataContextLIZIZ2 != null && (interfaceC1702406epGl1 = replayDataContextLIZIZ2.gl1()) != null && (value = interfaceC1702406epGl1.getValue()) != null) {
                        strMa = value.Ma();
                    } else {
                        strMa = null;
                    }
                }
                if (TextUtils.equals(name2, strMa) && (interfaceC1144304Sw = this.f6323m) != null && (anonymousClass0711 = interfaceC1144304Sw.get()) != null) {
                    anonymousClass0711.n4();
                }
                VideoResolutionItem videoResolutionItem10 = this.f;
                if (videoResolutionItem10 != null && (name3 = videoResolutionItem10.getName()) != null) {
                    zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(name3, "超高清", false, 2, null);
                } else {
                    zStartsWith$default = false;
                }
                AbstractC18407072s abstractC18407072s3 = this.n;
                abstractC18407072s3.getClass();
                if ((abstractC18407072s3 instanceof C18408072t) && ((C18408072t) abstractC18407072s3).LIZIZ && !zStartsWith$default) {
                    PluginProperty<VideoResolutionItem> pluginProperty = AnonymousClass0731.LIZIZ;
                    VideoResolutionItem videoResolutionItem11 = this.f;
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, videoResolutionItem11);
                }
            }
            this.f = null;
            this.n = C18410072v.LIZ;
        }
    }

    public final void th(VideoResolutionItem videoResolutionItem, boolean z) {
        Resolution resolution;
        LayerHostMediaLayout layerHostMediaLayout;
        SimpleMediaView simpleMediaView;
        SimpleMediaView simpleMediaView2;
        InterfaceC1162704Zy<Episode> episode;
        Episode value;
        int i;
        long j;
        Resolution[] supportResolutions;
        if (TextUtils.isEmpty(videoResolutionItem.getName())) {
            return;
        }
        this.f = videoResolutionItem;
        VideoModel videoModel = this.i;
        TTVideoEngine videoEngine = null;
        if (videoModel != null && (supportResolutions = videoModel.getSupportResolutions()) != null) {
            int length = supportResolutions.length;
            for (int i2 = 0; i2 < length; i2++) {
                resolution = supportResolutions[i2];
                if (Intrinsics.areEqual(resolution.toString(VideoRef.TYPE_VIDEO), videoResolutionItem.getKey())) {
                    break;
                }
                String key = videoResolutionItem.getKey();
                if (key != null) {
                    String string = resolution.toString(VideoRef.TYPE_VIDEO);
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    if (StringsKt__StringsJVMKt.startsWith$default(key, string, false, 2, null)) {
                        break;
                    }
                }
            }
            resolution = null;
        } else {
            resolution = null;
        }
        boolean zLIZJ = C907870Zck.LIZJ(videoResolutionItem.getKey());
        long id = 0;
        if (z) {
            if (zLIZJ) {
                i = 6;
                j = 0;
            } else {
                i = 1;
                j = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
            }
            uh(videoResolutionItem, i, j);
        }
        this.n = new C18408072t(z, z);
        VideoContext videoContext = this.h;
        if (videoContext != null) {
            videoContext.setResolution(resolution, true);
        }
        if (this.j == null) {
            VideoContext videoContext2 = this.h;
            if (videoContext2 != null) {
                videoEngine = videoContext2.getVideoEngine();
            }
            this.j = videoEngine;
        }
        this.l = System.currentTimeMillis();
        TTVideoEngine tTVideoEngine = this.j;
        if (tTVideoEngine != null && tTVideoEngine.getVideoModel() == null) {
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            DataCenter dataCenter = this.dataCenter;
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            if (replayDataContextLIZIZ != null && (episode = replayDataContextLIZIZ.getEpisode()) != null && (value = episode.getValue()) != null) {
                id = value.getId();
            }
            long j2 = ReplayProgressUtil.LIZ(id).LIZ;
            VideoContext videoContext3 = this.h;
            if (videoContext3 != null) {
                videoContext3.release();
            }
            PlayEntity playEntity = new PlayEntity();
            playEntity.setVideoModel(this.i);
            playEntity.setStartPosition(j2);
            playEntity.getPlaySettings().setKeepPosition(false);
            tTVideoEngine.setVideoModel(this.i);
            VideoContext videoContext4 = this.h;
            if (videoContext4 != null && (simpleMediaView2 = videoContext4.getSimpleMediaView()) != null) {
                simpleMediaView2.setPlayEntity(playEntity, true);
            }
            C073G c073g = new C073G();
            c073g.a = resolution;
            VideoContext videoContext5 = this.h;
            if (videoContext5 != null && (simpleMediaView = videoContext5.getSimpleMediaView()) != null) {
                simpleMediaView.setVideoPlayConfiger(c073g);
            }
            VideoContext videoContext6 = this.h;
            if (videoContext6 != null && (layerHostMediaLayout = videoContext6.getLayerHostMediaLayout()) != null) {
                layerHostMediaLayout.setVideoPlayConfiger(c073g);
            }
            VideoContext videoContext7 = this.h;
            if (videoContext7 != null) {
                videoContext7.play();
            }
        }
    }

    public final void Lg(int i, long j, String resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        C1721806hx c1721806hxLIZ = C1721806hx.LIZ(this.dataCenter);
        HashMap map = new HashMap();
        map.put("duration", String.valueOf(j));
        map.put("current_resolution", resolution);
        map.put("switch_status", String.valueOf(i));
        c1721806hxLIZ.LJ("livesdk_replay_switch_resolution_cost", map, new Object[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replaySwitchResolutionSuccess: reso = ");
        sb.append(resolution);
        sb.append(" cost = ");
        sb.append(j);
        sb.append("ms;");
        ALogger.d("ReplayResolutionServiceWidget", StringBuilderCache.release(sb));
    }

    public final void uh(VideoResolutionItem videoResolutionItem, int i, long j) {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        InterfaceC1734406jz interfaceC1734406jzProvideVSPlayerTipService = C1704906fE.LJ().provideVSPlayerTipService(this.dataCenter);
        if (interfaceC1734406jzProvideVSPlayerTipService != null) {
            interfaceC1734406jzProvideVSPlayerTipService.hidePlayerTip("resolution");
            ViewOnClickListenerC18405072q viewOnClickListenerC18405072q = this.a;
            if (viewOnClickListenerC18405072q != null) {
                viewOnClickListenerC18405072q.h = false;
                View view = viewOnClickListenerC18405072q.b;
                if (view != null) {
                    view.setVisibility(0);
                }
                TextView textView = viewOnClickListenerC18405072q.e;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = viewOnClickListenerC18405072q.c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                TextView textView2 = viewOnClickListenerC18405072q.f;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                View view2 = viewOnClickListenerC18405072q.g;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                TextView textView3 = viewOnClickListenerC18405072q.d;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
                View view3 = viewOnClickListenerC18405072q.g;
                String name = null;
                if (view3 != null) {
                    view3.setBackground(null);
                }
                TextView textView4 = viewOnClickListenerC18405072q.d;
                if (textView4 != null) {
                    textView4.setTextColor(C1621630sBy.LJ(R.color.white));
                }
                TextView textView5 = viewOnClickListenerC18405072q.e;
                if (textView5 != null) {
                    textView5.setTextColor(C1621630sBy.LJ(R.color.white));
                }
                TextView textView6 = viewOnClickListenerC18405072q.f;
                if (textView6 != null) {
                    textView6.setTextColor(C1621630sBy.LJ(R.color.white));
                }
                viewOnClickListenerC18405072q.i = videoResolutionItem;
                switch (i) {
                    case 1:
                        TextView textView7 = viewOnClickListenerC18405072q.e;
                        if (textView7 != null) {
                            textView7.setText(textView7.getContext().getText(R.string.__res_0x7f11addb));
                            textView7.setVisibility(0);
                        }
                        TextView textView8 = viewOnClickListenerC18405072q.f;
                        if (textView8 != null) {
                            if (videoResolutionItem != null) {
                                name = videoResolutionItem.getName();
                            }
                            textView8.setText(name);
                            textView8.setVisibility(0);
                        }
                        TextView textView9 = viewOnClickListenerC18405072q.d;
                        if (textView9 != null) {
                            textView9.setText(textView9.getContext().getText(R.string.__res_0x7f11adda));
                            textView9.setVisibility(0);
                            break;
                        }
                        break;
                    case 2:
                        TextView textView10 = viewOnClickListenerC18405072q.e;
                        if (textView10 != null) {
                            textView10.setText(textView10.getContext().getText(R.string.__res_0x7f11add9));
                            textView10.setVisibility(0);
                        }
                        TextView textView11 = viewOnClickListenerC18405072q.f;
                        if (textView11 != null) {
                            if (videoResolutionItem != null) {
                                name = videoResolutionItem.getName();
                            }
                            textView11.setText(name);
                            textView11.setVisibility(0);
                            break;
                        }
                        break;
                    case 3:
                        TextView textView12 = viewOnClickListenerC18405072q.e;
                        if (textView12 != null) {
                            textView12.setText(textView12.getContext().getText(R.string.__res_0x7f11add7));
                            textView12.setVisibility(0);
                        }
                        TextView textView13 = viewOnClickListenerC18405072q.f;
                        if (textView13 != null) {
                            if (videoResolutionItem != null) {
                                name = videoResolutionItem.getName();
                            }
                            textView13.setText(name);
                            textView13.setVisibility(0);
                        }
                        ImageView imageView2 = viewOnClickListenerC18405072q.c;
                        if (imageView2 != null) {
                            imageView2.setVisibility(0);
                        }
                        viewOnClickListenerC18405072q.h = true;
                        break;
                    case 4:
                        TextView textView14 = viewOnClickListenerC18405072q.e;
                        if (textView14 != null) {
                            textView14.setText(textView14.getContext().getText(R.string.__res_0x7f11add8));
                            textView14.setVisibility(0);
                            break;
                        }
                        break;
                    case 5:
                        TextView textView15 = viewOnClickListenerC18405072q.e;
                        if (textView15 != null) {
                            Object[] objArr = new Object[1];
                            if (videoResolutionItem != null) {
                                name = videoResolutionItem.getName();
                            }
                            objArr[0] = name;
                            textView15.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11adce, objArr));
                            textView15.setVisibility(0);
                        }
                        TextView textView16 = viewOnClickListenerC18405072q.f;
                        if (textView16 != null) {
                            textView16.setVisibility(8);
                        }
                        ImageView imageView3 = viewOnClickListenerC18405072q.c;
                        if (imageView3 != null) {
                            imageView3.setVisibility(0);
                        }
                        viewOnClickListenerC18405072q.h = true;
                        break;
                    case 6:
                        TextView textView17 = viewOnClickListenerC18405072q.e;
                        if (textView17 != null) {
                            textView17.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11addb));
                            textView17.setVisibility(0);
                            textView17.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06221b));
                        }
                        View view4 = viewOnClickListenerC18405072q.g;
                        if (view4 != null) {
                            view4.setBackgroundResource(R.drawable.__res_0x7f086b4d);
                            view4.setVisibility(0);
                        }
                        TextView textView18 = viewOnClickListenerC18405072q.d;
                        if (textView18 != null) {
                            textView18.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11adda));
                            textView18.setVisibility(0);
                            textView18.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06221b));
                            break;
                        }
                        break;
                    case 7:
                        TextView textView19 = viewOnClickListenerC18405072q.e;
                        if (textView19 != null) {
                            textView19.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11adaf));
                            textView19.setVisibility(0);
                            textView19.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06221b));
                        }
                        View view5 = viewOnClickListenerC18405072q.g;
                        if (view5 != null) {
                            view5.setBackgroundResource(R.drawable.__res_0x7f086b4d);
                            view5.setVisibility(0);
                        }
                        TextView textView20 = viewOnClickListenerC18405072q.d;
                        if (textView20 != null) {
                            textView20.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11adae));
                            textView20.setVisibility(0);
                            textView20.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06221b));
                            break;
                        }
                        break;
                }
                interfaceC1734406jzProvideVSPlayerTipService.showPlayerTipWithCustomView("resolution", viewOnClickListenerC18405072q);
            }
        }
        if (j > 0) {
            Jg(j);
        }
    }
}
