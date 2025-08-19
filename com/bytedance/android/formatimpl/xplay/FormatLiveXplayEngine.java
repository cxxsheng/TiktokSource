package com.bytedance.android.formatimpl.xplay;

import X.C12DG;
import X.C12DI;
import X.C1E02;
import X.C1E0M;
import X.InterfaceC789150Uqk;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.feedcard.cloudplay.FormatLiveCloudFeedCard$getXplayListener$1;
import com.bytedance.android.formatapi.FormatUtil;
import com.bytedance.android.formatimpl.xplay.FormatLiveXplayEngine;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.cloudplay.common.api.CloudPlayer;
import com.bytedance.cloudplay.common.model.VideoFrame;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameBizEvent;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameBizInterface;
import com.ss.android.ugc.aweme.plugin.xground.player.api.ITransfer$SendListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerEvent;
import com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplayManagerInterface;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplayStartParams;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplayViewInterface;
import com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class FormatLiveXplayEngine implements C1E02 {
    public Context LIZ;
    public final ArrayList<C12DI> LIZIZ = new ArrayList<>();
    public XplayViewInterface LIZJ;
    public XplayManagerInterface LIZLLL;
    public CloudGameBizInterface LJ;
    public boolean LJFF;
    public boolean LJI;
    public Bitmap LJII;

    public static void LJI(SurfaceView surfaceView, Bitmap bitmap, C12DG c12dg, TransmitHandler transmitHandler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(surfaceView, bitmap, c12dg, transmitHandler);
            return;
        }
        Object[] objArr = {surfaceView, bitmap, c12dg, transmitHandler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(surfaceView, bitmap, c12dg, transmitHandler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(-1417460491);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surfaceView, bitmap, c12dg, transmitHandler);
    }

    @Override // X.C1E02
    public final View LIZLLL() {
        View view = null;
        try {
            XplayViewInterface xplayViewInterface = this.LIZJ;
            if (xplayViewInterface == null) {
                return null;
            }
            view = xplayViewInterface.getView();
            return view;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for11.xpl.FormatLiveXplayEngine", "getPlayView", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return view;
        }
    }

    @Override // X.C1E02
    public final void mute() {
        Unit unit;
        if (this.LJI) {
            return;
        }
        this.LJI = true;
        try {
            XplayViewInterface xplayViewInterface = this.LIZJ;
            if (xplayViewInterface != null) {
                xplayViewInterface.enableAudio(false);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for11.xpl.FormatLiveXplayEngine", "mute", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C1E02
    public final void pause() {
        Unit unit;
        try {
            XplayViewInterface xplayViewInterface = this.LIZJ;
            if (xplayViewInterface != null) {
                xplayViewInterface.pausePlay();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for11.xpl.FormatLiveXplayEngine", "pau", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C1E02
    public final void play() {
        try {
            if (this.LJFF) {
                resume();
                return;
            }
            this.LJFF = true;
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS870S0100000_39(this, 21));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for11.xpl.FormatLiveXplayEngine", "pl", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C1E02
    public final void resume() {
        Unit unit;
        try {
            XplayViewInterface xplayViewInterface = this.LIZJ;
            if (xplayViewInterface != null) {
                xplayViewInterface.resumePlay();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for11.xpl.FormatLiveXplayEngine", "res3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C1E02
    public final void unMute() {
        Unit unit;
        if (!this.LJI) {
            return;
        }
        this.LJI = false;
        try {
            XplayViewInterface xplayViewInterface = this.LIZJ;
            if (xplayViewInterface != null) {
                xplayViewInterface.enableAudio(true);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for11.xpl.FormatLiveXplayEngine", "unMute", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C1E02
    public final void destroy() {
        Bitmap bitmap;
        try {
            CloudGameBizInterface cloudGameBizInterface = this.LJ;
            if (cloudGameBizInterface != null) {
                cloudGameBizInterface.release();
            }
            XplayViewInterface xplayViewInterface = this.LIZJ;
            if (xplayViewInterface != null) {
                xplayViewInterface.stop();
            }
            XplayManagerInterface xplayManagerInterface = this.LIZLLL;
            if (xplayManagerInterface != null) {
                xplayManagerInterface.release();
            }
            this.LIZIZ.clear();
            Bitmap bitmap2 = this.LJII;
            if (bitmap2 != null && !bitmap2.isRecycled() && (bitmap = this.LJII) != null) {
                bitmap.recycle();
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for11.xpl.FormatLiveXplayEngine", "des", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C1E02
    public final void LIZ(FormatLiveCloudFeedCard$getXplayListener$1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.add(listener);
    }

    @Override // X.C1E02
    public final void LIZIZ(C12DI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZIZ.contains(listener)) {
            this.LIZIZ.remove(listener);
        }
    }

    @Override // X.C1E02
    public final void LJ(Function1 onCaptureResult) {
        Intrinsics.checkNotNullParameter(onCaptureResult, "onCaptureResult");
        try {
            LJII(onCaptureResult);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for11.xpl.FormatLiveXplayEngine", "getNewScreenShot", "java/lang/Throwable", ProfileManager.VERSION);
            onCaptureResult.invoke(this.LJII);
        }
    }

    public static SurfaceView LJIIIZ(View view) {
        if (view instanceof SurfaceView) {
            return (SurfaceView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof SurfaceView) {
                    return (SurfaceView) childAt;
                }
                Intrinsics.checkNotNull(childAt);
                SurfaceView surfaceViewLJIIIZ = LJIIIZ(childAt);
                if (surfaceViewLJIIIZ != null) {
                    return surfaceViewLJIIIZ;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.12DG] */
    public final void LJII(final Function1 onCaptureResult) {
        Intrinsics.checkNotNullParameter(onCaptureResult, "onCaptureResult");
        XplayViewInterface xplayViewInterface = this.LIZJ;
        if (xplayViewInterface == null) {
            onCaptureResult.invoke(this.LJII);
            return;
        }
        View view = xplayViewInterface.getView();
        if (view == null) {
            onCaptureResult.invoke(this.LJII);
            return;
        }
        SurfaceView surfaceViewLJIIIZ = LJIIIZ(view);
        if (surfaceViewLJIIIZ != null && Build.VERSION.SDK_INT >= 24) {
            if (surfaceViewLJIIIZ.getHolder().getSurface().isValid()) {
                try {
                    final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(surfaceViewLJIIIZ.getWidth(), surfaceViewLJIIIZ.getHeight(), Bitmap.Config.RGB_565);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    ?? r2 = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.12DG
                        public final /* synthetic */ boolean LIZLLL = false;

                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i) {
                            if (i == 0) {
                                Bitmap bitmap = this.LIZ.LJII;
                                if (bitmap != null && !bitmap.isRecycled()) {
                                    bitmap.recycle();
                                }
                                FormatLiveXplayEngine formatLiveXplayEngine = this.LIZ;
                                Bitmap bitmap2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                formatLiveXplayEngine.LJII = bitmap2;
                                onCaptureResult.invoke(bitmap2);
                                return;
                            }
                            if (this.LIZLLL) {
                                final FormatLiveXplayEngine formatLiveXplayEngine2 = this.LIZ;
                                final Function1<Bitmap, Unit> function1 = onCaptureResult;
                                ThreadUtils.LIZJ(800L, new Runnable() { // from class: X.12DH
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        formatLiveXplayEngine2.LJII(function1);
                                    }
                                });
                                return;
                            }
                            onCaptureResult.invoke(this.LIZ.LJII);
                        }
                    };
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "FormatLiveXplayEngine_getGameScreenShot");
                    LJI(surfaceViewLJIIIZ, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, r2, transmitHandler);
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.for11.xpl.FormatLiveXplayEngine", "ggascrsho6", "java/lang/Throwable", ProfileManager.VERSION);
                    onCaptureResult.invoke(this.LJII);
                    return;
                }
            }
            onCaptureResult.invoke(this.LJII);
            return;
        }
        onCaptureResult.invoke(this.LJII);
    }

    public final void LJIIIIZZ(HashMap<String, String> map) {
        FragmentActivity fragmentActivity;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        XGroundPlayerService.Companion companion = XGroundPlayerService.Companion;
        this.LIZLLL = companion.get().createXplayManager();
        Context context = this.LIZ;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        this.LJ = companion.get().createCloudGameBusiness(fragmentActivity);
        this.LIZJ = companion.get().createXplayView(this.LJ);
        String str = map.get("user_id");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = map.get("device_id");
        if (str3 == null) {
            str3 = "";
        }
        XGroundPlayerService xGroundPlayerService = companion.get();
        Context context3 = this.LIZ;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        } else {
            context2 = context3;
        }
        xGroundPlayerService.initialize(context2, str, str3);
        String str4 = map.get("game_id");
        if (str4 == null) {
            str4 = "";
        }
        String str5 = map.get("game_channel");
        if (str5 == null) {
            str5 = "";
        }
        String str6 = map.get("display_width");
        String str7 = "0";
        if (str6 == null) {
            str6 = "0";
        }
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str6);
        int iIntValue4 = 0;
        if (intOrNull != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        String str8 = map.get("display_height");
        if (str8 != null) {
            str7 = str8;
        }
        Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str7);
        if (intOrNull2 != null) {
            iIntValue4 = intOrNull2.intValue();
        }
        String str9 = map.get("width_ratio");
        if (str9 == null) {
            str9 = GeckoXAdapter.DEFAULT_BUCKET_ID;
        }
        Integer intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(str9);
        if (intOrNull3 != null) {
            iIntValue2 = intOrNull3.intValue();
        } else {
            iIntValue2 = 9;
        }
        String str10 = map.get("height_ratio");
        if (str10 == null) {
            str10 = "16";
        }
        Integer intOrNull4 = StringsKt__StringNumberConversionsKt.toIntOrNull(str10);
        if (intOrNull4 != null) {
            iIntValue3 = intOrNull4.intValue();
        } else {
            iIntValue3 = 16;
        }
        XplayStartParams xplayStartParams = new XplayStartParams();
        xplayStartParams.LIZ = str4;
        xplayStartParams.LIZIZ = str5;
        xplayStartParams.LIZJ = iIntValue;
        xplayStartParams.LIZLLL = iIntValue4;
        xplayStartParams.LJFF = iIntValue2;
        xplayStartParams.LJI = iIntValue3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str11 = map.get("start_params");
        if (str11 != null) {
            str2 = str11;
        }
        linkedHashMap.put("StartAppParam", str2);
        linkedHashMap.put("start_app_param_inject", "true");
        xplayStartParams.LJII = linkedHashMap;
        xplayStartParams.LJIIJJI = true;
        PlayerListener playerListener = new PlayerListener() { // from class: X.12DD
            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
            public final void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
            public final void onInitReqSuccess() {
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
            public final void onSwitchResolution(Integer num, String str12) {
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
            public final void onVideoFrame(VideoFrame videoFrame) {
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
            public final void onInitSuccess() {
                Iterator<C12DI> it = this.LIZ.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onInitSuccess();
                }
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
            public final void onPlaySuccess() {
                Iterator<C12DI> it = this.LIZ.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPlaySuccess();
                }
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
            public final void onCloudPlayerList(List<? extends CloudPlayer> players) {
                Intrinsics.checkNotNullParameter(players, "players");
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
            public void onPlayEvent(PlayerEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                Iterator<C12DI> it = this.LIZ.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPlayEvent(event.LIZ, event.LIZIZ);
                }
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
            public final void onError(String str12, String str13) {
                Iterator<C12DI> it = this.LIZ.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onError();
                }
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
            public final void onInitFail(int i, String str12) {
                Iterator<C12DI> it = this.LIZ.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
            public final void onPlayFail(int i, String str12) {
                Iterator<C12DI> it = this.LIZ.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZJ();
                }
            }
        };
        XplayViewInterface xplayViewInterface = this.LIZJ;
        if (xplayViewInterface != null) {
            xplayViewInterface.init(xplayStartParams, playerListener);
        }
        BusinessListener businessListener = new BusinessListener() { // from class: X.0JL9
            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onReceiveExitGameRequest() {
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onReceiveAuthRequest() {
                BusinessListener.DefaultImpls.onReceiveAuthRequest(this);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onReceiveRealNameAuthRequest() {
                BusinessListener.DefaultImpls.onReceiveRealNameAuthRequest(this);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public void onCommonBizEvent(CloudGameBizEvent cloudGameBizEvent) {
                BusinessListener.DefaultImpls.onCommonBizEvent(this, cloudGameBizEvent);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onCommonNotify(Map<String, Object> map2) {
                BusinessListener.DefaultImpls.onCommonNotify(this, map2);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onReceiveMiddlewareCustomMsg(JSONObject jSONObject) {
                BusinessListener.DefaultImpls.onReceiveMiddlewareCustomMsg(this, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onReceivePodInfo(JSONObject jSONObject) {
                BusinessListener.DefaultImpls.onReceivePodInfo(this, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void onReceiveCustomMsg(String str12) {
                Iterator<C12DI> it = this.LIZ.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onReceiveCustomMsg(str12);
                }
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void showShareImageDialog(String str12, boolean z) {
                BusinessListener.DefaultImpls.showShareImageDialog(this, str12, z);
            }

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
            public final void cloudFileTransfer(String str12, String[] strArr, String str13, Function2<? super Boolean, ? super String, Unit> function2) {
                BusinessListener.DefaultImpls.cloudFileTransfer(this, str12, strArr, str13, function2);
            }
        };
        CloudGameBizInterface cloudGameBizInterface = this.LJ;
        if (cloudGameBizInterface != null) {
            cloudGameBizInterface.setBusinessListener(businessListener);
        }
    }

    @Override // X.C1E02
    public final void LIZJ(String content, final C1E0M c1e0m) {
        Intrinsics.checkNotNullParameter(content, "content");
        XplayViewInterface xplayViewInterface = this.LIZJ;
        if (xplayViewInterface != null) {
            xplayViewInterface.sendCustomMessage(content, new ITransfer$SendListener() { // from class: X.12DJ
                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.ITransfer$SendListener
                public final void onSendResult(boolean z, int i, String str, String str2) {
                    C12DK c12dk = c1e0m;
                    if (c12dk != null) {
                        c12dk.LIZ(z);
                    }
                }
            });
        }
    }

    @Override // X.C1E02
    public final void LJFF(Context context, final HashMap<String, String> params, C12DI c12di) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = context;
        if (c12di != null) {
            this.LIZIZ.add(c12di);
        }
        if (XGroundPlayerDependImpl.LJ().isPluginInstalled()) {
            Lazy lazy = FormatUtil.LIZ;
            LJIIIIZZ(params);
            Iterator<C12DI> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ();
            }
            return;
        }
        Lazy lazy2 = FormatUtil.LIZ;
        XGroundPlayerDependImpl.LJ().LIZ(true, new InterfaceC789150Uqk() { // from class: X.12DE
            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onFailed(String str, boolean z, int i) {
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onFailedInMainThread(String str, boolean z, int i) {
                C789140Uqj.LIZ(this, str, z, i);
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onSuccessInMainThread(String str, boolean z) {
                C789140Uqj.LIZIZ(this, str, z);
            }

            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String str, boolean z) {
                this.LIZ.getClass();
                Lazy lazy3 = FormatUtil.LIZ;
                Iterator<C12DI> it2 = this.LIZ.LIZIZ.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZLLL();
                }
            }

            @Override // X.InterfaceC789150Uqk
            public final void onSuccess(String str, boolean z) {
                this.LIZ.getClass();
                Lazy lazy3 = FormatUtil.LIZ;
                this.LIZ.LJIIIIZZ(params);
                Iterator<C12DI> it2 = this.LIZ.LIZIZ.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZIZ();
                }
            }
        });
    }
}
