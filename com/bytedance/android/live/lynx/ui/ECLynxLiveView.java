package com.bytedance.android.live.lynx.ui;

import X.C0ZP4;
import X.C0ZP5;
import X.C0ZP6;
import X.C1365805Gb;
import X.C903750ZQs;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.roomplayer.PlayerClientType;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.google.gson.reflect.TypeToken;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.ExceptionHandler;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.ui.image.FrescoImageView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class ECLynxLiveView extends LynxUI<C1365805Gb> implements View.OnAttachStateChangeListener, ByteXGenericLifecycleObserver {
    public static PipelineDraweeControllerBuilder j;
    public static long k = 1;
    public FrescoImageView a;
    public volatile String b;
    public volatile String c;
    public volatile String d;
    public volatile boolean e;
    public volatile String f;
    public volatile boolean g;
    public volatile boolean h;
    public volatile Room i;

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onHostResume() {
        this.g = true;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onHostDestroy();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onHostResume();
        }
    }

    @LynxUIMethod
    public final void sharePlayerToInner() {
        this.g = false;
        this.h = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onHostDestroy() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        ExceptionHandler lynxContext = getLynxContext();
        if ((lynxContext instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) lynxContext) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        getView().removeOnAttachStateChangeListener(this);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onDetach() {
        C1365805Gb view;
        LivePlayerView playerView$livehybrid_impl_release;
        ILivePlayerClient client;
        super.onDetach();
        this.b = null;
        if (this.g && (view = getView()) != null && (playerView$livehybrid_impl_release = view.getPlayerView$livehybrid_impl_release()) != null && (client = playerView$livehybrid_impl_release.getClient()) != null) {
            client.release();
        }
    }

    @LynxUIMethod
    public final void play(ReadableMap readableMap) {
        LIZJ(this.b);
    }

    public ECLynxLiveView(LynxContext lynxContext) {
        super(lynxContext);
        this.f = "0";
        this.g = true;
        this.h = true;
    }

    @LynxProp(name = "room-id")
    public final void setRoomId(String str) {
        if (str == null) {
            long j2 = k;
            k = 1 + j2;
            str = String.valueOf(j2);
        }
        this.f = str;
    }

    @LynxProp(name = "share-player")
    public final void setSharePlayer(Boolean bool) {
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            this.g = !zBooleanValue;
            this.h = zBooleanValue;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.g = true;
        if (this.b != null) {
            LIZIZ(false);
            LIZJ(this.b);
        }
    }

    @LynxUIMethod
    public final void pause(ReadableMap readableMap) {
        LivePlayerView playerView$livehybrid_impl_release;
        ILivePlayerClient client;
        C1365805Gb view = getView();
        if (view != null && (playerView$livehybrid_impl_release = view.getPlayerView$livehybrid_impl_release()) != null && (client = playerView$livehybrid_impl_release.getClient()) != null) {
            client.stop();
        }
        LIZIZ(false);
    }

    @LynxProp(name = "objectfit")
    public final void setObjectfit(final String str) {
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            C1365805Gb view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0aYx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ(str);
                    }
                });
                return;
            }
            return;
        }
        LIZ(str);
    }

    @LynxProp(name = "poster")
    public final void setPoster(String str) {
        this.c = str;
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            C1365805Gb view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0aYy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZIZ(false);
                    }
                });
                return;
            }
            return;
        }
        LIZIZ(false);
    }

    @LynxProp(name = "streamData")
    public final void setStreamData(final String str) {
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            C1365805Gb view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0aYz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZJ(str);
                    }
                });
                return;
            }
            return;
        }
        LIZJ(str);
    }

    @LynxUIMethod
    public final void stop(ReadableMap readableMap) {
        LivePlayerView playerView$livehybrid_impl_release;
        ILivePlayerClient client;
        C1365805Gb view = getView();
        if (view != null && (playerView$livehybrid_impl_release = view.getPlayerView$livehybrid_impl_release()) != null && (client = playerView$livehybrid_impl_release.getClient()) != null) {
            client.stop();
        }
        LIZIZ(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(context, "context");
        if (j == null) {
            j = Fresco.newDraweeControllerBuilder();
        }
        this.a = new FrescoImageView(context, j, null, null);
        C1365805Gb c1365805Gb = new C1365805Gb(context);
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        c1365805Gb.addOnAttachStateChangeListener(this);
        c1365805Gb.addView(this.a, new ViewGroup.LayoutParams(-1, -1));
        return c1365805Gb;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        C1365805Gb view;
        LivePlayerView playerView$livehybrid_impl_release;
        ILivePlayerClient client;
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.g && (view = getView()) != null && (playerView$livehybrid_impl_release = view.getPlayerView$livehybrid_impl_release()) != null && (client = playerView$livehybrid_impl_release.getClient()) != null) {
            client.release();
        }
    }

    @LynxProp(name = "liveData")
    public final void setLiveData(String str) {
        if (str != null && str.length() != 0) {
            String multiStreamData = null;
            if (0 == 0) {
                Room room = (Room) GsonProtectorUtils.fromJson(GsonHelper.get(), str, new TypeToken<Room>() { // from class: X.0aZ1
                }.getType());
                if (room != null) {
                    this.i = room;
                    StreamUrl streamUrl = room.getStreamUrl();
                    if (streamUrl != null) {
                        multiStreamData = streamUrl.getMultiStreamData();
                    }
                    setStreamData(multiStreamData);
                    setRoomId(String.valueOf(room.getRoomId()));
                }
            }
        }
    }

    @LynxProp(name = "qualities")
    public final void setQualities(final String str) {
        LivePlayerView playerView$livehybrid_impl_release;
        ILivePlayerClient client;
        this.d = str;
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            C1365805Gb view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0aYu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LivePlayerView playerView$livehybrid_impl_release2;
                        ILivePlayerClient client2;
                        C1365805Gb view2 = this.a.getView();
                        if (view2 != null && (playerView$livehybrid_impl_release2 = view2.getPlayerView$livehybrid_impl_release()) != null && (client2 = playerView$livehybrid_impl_release2.getClient()) != null) {
                            String str2 = str;
                            if (str2 == null) {
                                str2 = "";
                            }
                            client2.switchResolution(str2, "ec_lynx_change_resolution", MapsKt__MapsKt.emptyMap());
                        }
                    }
                });
                return;
            }
            return;
        }
        C1365805Gb view2 = getView();
        if (view2 == null || (playerView$livehybrid_impl_release = view2.getPlayerView$livehybrid_impl_release()) == null || (client = playerView$livehybrid_impl_release.getClient()) == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        client.switchResolution(str, "ec_lynx_change_resolution", MapsKt__MapsKt.emptyMap());
    }

    @LynxProp(defaultDouble = 0.0d, name = "volume")
    public final void setVolume(final float f) {
        LivePlayerView playerView$livehybrid_impl_release;
        ILivePlayerClient client;
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            C1365805Gb view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0aYw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LivePlayerView playerView$livehybrid_impl_release2;
                        ILivePlayerClient client2;
                        C1365805Gb view2 = this.a.getView();
                        if (view2 != null && (playerView$livehybrid_impl_release2 = view2.getPlayerView$livehybrid_impl_release()) != null && (client2 = playerView$livehybrid_impl_release2.getClient()) != null) {
                            client2.setPlayerVolume(f);
                        }
                    }
                });
                return;
            }
            return;
        }
        C1365805Gb view2 = getView();
        if (view2 == null || (playerView$livehybrid_impl_release = view2.getPlayerView$livehybrid_impl_release()) == null || (client = playerView$livehybrid_impl_release.getClient()) == null) {
            return;
        }
        client.setPlayerVolume(f);
    }

    public final void LIZIZ(boolean z) {
        C1365805Gb view;
        LivePlayerView playerView$livehybrid_impl_release;
        ILivePlayerClient client;
        if (z) {
            FrescoImageView frescoImageView = this.a;
            if (frescoImageView != null) {
                frescoImageView.setVisibility(8);
                return;
            }
            return;
        }
        FrescoImageView frescoImageView2 = this.a;
        if (frescoImageView2 != null) {
            frescoImageView2.setSrc(this.c);
        }
        if (!TextUtils.isEmpty(this.c) && (view = getView()) != null && (playerView$livehybrid_impl_release = view.getPlayerView$livehybrid_impl_release()) != null && (client = playerView$livehybrid_impl_release.getClient()) != null && !client.isPlaying()) {
            FrescoImageView frescoImageView3 = this.a;
            if (frescoImageView3 != null) {
                frescoImageView3.setVisibility(0);
                return;
            }
            return;
        }
        FrescoImageView frescoImageView4 = this.a;
        if (frescoImageView4 != null) {
            frescoImageView4.setVisibility(8);
        }
    }

    @LynxProp(name = "mute")
    public final void setMute(final Boolean bool) {
        LivePlayerView playerView$livehybrid_impl_release;
        ILivePlayerClient client;
        LivePlayerView playerView$livehybrid_impl_release2;
        ILivePlayerClient client2;
        boolean zBooleanValue;
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            C1365805Gb view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0aYv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LivePlayerView playerView$livehybrid_impl_release3;
                        ILivePlayerClient client3;
                        LivePlayerView playerView$livehybrid_impl_release4;
                        ILivePlayerClient client4;
                        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                            C1365805Gb view2 = this.getView();
                            if (view2 != null && (playerView$livehybrid_impl_release4 = view2.getPlayerView$livehybrid_impl_release()) != null && (client4 = playerView$livehybrid_impl_release4.getClient()) != null) {
                                client4.mute("ECLynxLiveView.setMute1");
                                return;
                            }
                            return;
                        }
                        C1365805Gb view3 = this.getView();
                        if (view3 == null || (playerView$livehybrid_impl_release3 = view3.getPlayerView$livehybrid_impl_release()) == null || (client3 = playerView$livehybrid_impl_release3.getClient()) == null) {
                            return;
                        }
                        client3.unmute("ECLynxLiveView.setMute1");
                    }
                });
            }
        } else if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            C1365805Gb view2 = getView();
            if (view2 != null && (playerView$livehybrid_impl_release2 = view2.getPlayerView$livehybrid_impl_release()) != null && (client2 = playerView$livehybrid_impl_release2.getClient()) != null) {
                client2.mute("ECLynxLiveView.setMute");
            }
        } else {
            C1365805Gb view3 = getView();
            if (view3 != null && (playerView$livehybrid_impl_release = view3.getPlayerView$livehybrid_impl_release()) != null && (client = playerView$livehybrid_impl_release.getClient()) != null) {
                client.unmute("ECLynxLiveView.setMute");
            }
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.e = zBooleanValue;
    }

    public final void LIZ(String str) {
        LivePlayerView playerView$livehybrid_impl_release;
        LivePlayerView playerView$livehybrid_impl_release2;
        LivePlayerView playerView$livehybrid_impl_release3;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1183789060) {
                if (iHashCode != 94852023) {
                    if (iHashCode == 951526612 && str.equals("contain")) {
                        C1365805Gb view = getView();
                        if (view != null && (playerView$livehybrid_impl_release3 = view.getPlayerView$livehybrid_impl_release()) != null) {
                            playerView$livehybrid_impl_release3.setScaleType(1);
                        }
                        FrescoImageView frescoImageView = this.a;
                        if (frescoImageView != null) {
                            frescoImageView.setScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                        }
                    }
                } else if (str.equals("cover")) {
                    C1365805Gb view2 = getView();
                    if (view2 != null && (playerView$livehybrid_impl_release2 = view2.getPlayerView$livehybrid_impl_release()) != null) {
                        playerView$livehybrid_impl_release2.setScaleType(2);
                    }
                    FrescoImageView frescoImageView2 = this.a;
                    if (frescoImageView2 != null) {
                        frescoImageView2.setScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                    }
                }
            } else if (str.equals("inside")) {
                C1365805Gb view3 = getView();
                if (view3 != null && (playerView$livehybrid_impl_release = view3.getPlayerView$livehybrid_impl_release()) != null) {
                    playerView$livehybrid_impl_release.setScaleType(0);
                }
                FrescoImageView frescoImageView3 = this.a;
                if (frescoImageView3 != null) {
                    frescoImageView3.setScaleType(ScalingUtils.ScaleType.CENTER_INSIDE);
                }
            }
        }
        LIZIZ(false);
    }

    public final void LIZJ(String str) {
        LivePlayerView playerView$livehybrid_impl_release;
        IRenderView renderView;
        C1365805Gb view;
        LivePlayerView playerView$livehybrid_impl_release2;
        ILivePlayerClient client;
        LivePlayerView playerView$livehybrid_impl_release3;
        ILivePlayerClient client2;
        ViewParent parent;
        ViewGroup viewGroup;
        ILivePlayerClient client3;
        C1365805Gb view2 = getView();
        if (view2 != null) {
            String roomId = this.f;
            boolean z = this.h;
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            if (roomId.length() != 0 && !Intrinsics.areEqual("0", roomId)) {
                LivePlayerView livePlayerView = view2.a;
                if (livePlayerView != null && (client3 = livePlayerView.getClient()) != null) {
                    client3.release();
                }
                LivePlayerView livePlayerView2 = view2.a;
                if (livePlayerView2 != null) {
                    parent = livePlayerView2.getParent();
                } else {
                    parent = null;
                }
                if (parent instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent;
                } else {
                    viewGroup = null;
                }
                if (Intrinsics.areEqual(viewGroup, view2) && viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view2.a);
                }
                Context context = view2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C0ZP5 c0zp5 = C0ZP4.LIZ;
                LivePlayerView livePlayerView3 = new LivePlayerView(context, new C903750ZQs(C0ZP6.LIZ("ec_immersive_preview"), roomId, PlayerClientType.NORMAL, z, false, true, IRenderView.RenderViewType.KEEP_TEXTURE_RENDER_VIEW, false, 1840));
                view2.a = livePlayerView3;
                view2.addView(livePlayerView3, -1, -1);
            }
        }
        if (str != null && str.length() != 0) {
            this.b = str;
            LiveRequest.Builder builder = new LiveRequest.Builder();
            builder.mute(this.e);
            builder.streamData(str);
            String str2 = this.d;
            if (str2 == null) {
                str2 = "";
            }
            builder.getClass();
            builder.LIZIZ = str2;
            LiveRequest liveRequestBuild = builder.build();
            C1365805Gb view3 = getView();
            if (view3 != null && (playerView$livehybrid_impl_release3 = view3.getPlayerView$livehybrid_impl_release()) != null && (client2 = playerView$livehybrid_impl_release3.getClient()) != null) {
                client2.stream(liveRequestBuild, new ALambdaS906S0100000_22(this, 86));
            }
            C1365805Gb view4 = getView();
            if (view4 != null && (playerView$livehybrid_impl_release = view4.getPlayerView$livehybrid_impl_release()) != null && (renderView = playerView$livehybrid_impl_release.getRenderView()) != null && (view = getView()) != null && (playerView$livehybrid_impl_release2 = view.getPlayerView$livehybrid_impl_release()) != null && (client = playerView$livehybrid_impl_release2.getClient()) != null) {
                client.bindRenderView(renderView);
            }
        }
    }

    @LynxUIMethod
    public final void enterRoom(ReadableMap readableMap) {
        String string;
        LinkedHashMap<String, String> linkedHashMap;
        LivePlayerView playerView$livehybrid_impl_release;
        ILivePlayerClient client;
        if (this.i == null) {
            return;
        }
        C1365805Gb view = getView();
        if (view != null && (playerView$livehybrid_impl_release = view.getPlayerView$livehybrid_impl_release()) != null && (client = playerView$livehybrid_impl_release.getClient()) != null) {
            client.setShouldDestroy(false);
        }
        Bundle bundle = new Bundle();
        Room room = this.i;
        if (room != null) {
            if (room.getCompoundStreamData() != null) {
                String compoundStreamData = room.getCompoundStreamData();
                Intrinsics.checkNotNullExpressionValue(compoundStreamData, "getCompoundStreamData(...)");
                LiveBundleOptUtils.putStringBinderData(bundle, "live.intent.extra.PULL_STREAM_DATA", compoundStreamData);
                String compoundStreamData2 = room.getCompoundStreamData();
                Intrinsics.checkNotNullExpressionValue(compoundStreamData2, "getCompoundStreamData(...)");
                LiveBundleOptUtils.putStringBinderData(bundle, "live.intent.extra.PULL_SHARE_URL", compoundStreamData2);
            }
            StreamUrl streamUrl = room.getStreamUrl();
            if (streamUrl == null || (linkedHashMap = streamUrl.sdkParamsMap) == null || (string = linkedHashMap.toString()) == null) {
                string = "";
            }
            bundle.putString("live.intent.extra.PULL_SDK_PARAMS", string);
            bundle.putString("live.intent.extra.PULL_DEFAULT_RESOLUTION", room.getMultiStreamDefaultQualitySdkKey());
            bundle.putBoolean("enter_preview_smooth", true);
            bundle.putLong("live.intent.extra.ROOM_ID", room.getId());
            if (readableMap != null) {
                HashMap<String, Object> hashMap = readableMap.toHashMap();
                Intrinsics.checkNotNullExpressionValue(hashMap, "toHashMap(...)");
                for (Map.Entry<String, Object> entry : hashMap.entrySet()) {
                    if (entry.getValue() instanceof JavaOnlyMap) {
                        bundle.putString(entry.getKey(), GsonProtectorUtils.toJson(GsonHelper.get(), entry.getValue()));
                    } else {
                        bundle.putString(entry.getKey(), String.valueOf(entry.getValue()));
                    }
                }
            }
            sharePlayerToInner();
            ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).enterRoom(getLynxContext(), bundle, this.i);
        }
    }

    public final void sendCustomEvents(String str, Map<String, ? extends Object> map) {
        EventEmitter eventEmitter;
        int sign = getSign();
        if (map == null) {
            map = new LinkedHashMap<>();
        }
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(sign, str, map);
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }
}
