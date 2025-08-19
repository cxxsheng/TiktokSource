package com.bytedance.android.live.effect.view;

import X.C1427460n8n;
import X.C1431860nFt;
import X.C1432260nGX;
import X.C1433180nI1;
import X.C1433300nID;
import X.C1433330nIG;
import X.C1433640nIl;
import X.C1435400nLb;
import X.InterfaceC1425160n55;
import X.InterfaceC1433430nIQ;
import X.InterfaceC1433650nIm;
import android.content.DialogInterface;
import android.os.Message;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.android.live.broadcast.preview.v2.mediacore.VideoAudioEffectCoreManager$effectLivePreviewProxy$2$2;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.sticker.PermeateStickerStrategyManager;
import com.bytedance.android.live.effect.utils.LiveBeautyLogger;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class EffectLivePreviewActivityProxy extends C1433640nIl implements WeakHandler.IHandler, MessageCenter.Listener {
    public static final /* synthetic */ int r = 0;
    public boolean b;
    public boolean c;
    public Effect d;
    public InterfaceC1433430nIQ e;
    public DialogInterface.OnDismissListener f;
    public Disposable g;
    public final Lazy h;
    public Disposable i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5796m;
    public final Lazy n;
    public final C1433180nI1 o;
    public final C1433330nIG p;
    public final Lazy q;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // X.C1433640nIl, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C1433300nID LIZ() {
        return (C1433300nID) this.j.getValue();
    }

    public final InterfaceC1433430nIQ LIZIZ() {
        InterfaceC1433430nIQ interfaceC1433430nIQ = this.e;
        if (interfaceC1433430nIQ != null) {
            return interfaceC1433430nIQ;
        }
        Intrinsics.throwUninitializedPropertyAccessException("startLiveParamsListener");
        return null;
    }

    public final void LIZLLL() {
        List<String> list = LiveEffectContext.LJII;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LJII().LJ().LIZJ();
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().refresh(true, "onReceiveEffectInitEvent");
    }

    @Override // X.C1433640nIl
    public final void onDestroy() {
        super.onDestroy();
        if (LiveEffectSettings.LIVE_EFFECT_REPORT_FIRST_FRAME_RENDER_LOG.getValue().booleanValue()) {
            MessageCenter.removeListener(this);
        }
        if (!this.b) {
            ALogger.i("EffectLivePreviewActivityProxy", "onDestroy release");
            LIZ().LIZLLL();
            List<String> list = LiveEffectContext.LJII;
            LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
            C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().removeCurrentPanelSticker(C1431860nFt.LIZJ, "EffectLivePreviewActivityProxy_onDestroy");
            C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZIZ().LJ(Boolean.FALSE);
            C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().release(false);
            LiveBeautyLogger.LIZJ();
            Disposable disposable = this.g;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = this.i;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            ((CompositeDisposable) this.h.getValue()).clear();
            C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZJ().LJFF(false);
        } else {
            ALogger.i("EffectLivePreviewActivityProxy", "onDestroy no release");
            this.b = false;
        }
        if (LiveEffectSettings.LIVE_ANCHOR_PREVIEW_ENABLE_CAMPAIGN_EFFECT_INSERT.getValue().booleanValue()) {
            ((List) ((PermeateStickerStrategyManager) this.l.getValue()).LJIIIZ.getValue()).clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x033e  */
    @Override // X.C1433640nIl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 937
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.view.EffectLivePreviewActivityProxy.onCreate():void");
    }

    public final void LIZJ(boolean z) {
        PermeateStickerStrategyManager permeateStickerStrategyManager;
        C1427460n8n c1427460n8n;
        ALogger.i("EffectLivePreviewActivityProxy", "jumpToLive release effect");
        this.b = true;
        if (!this.c && (c1427460n8n = (permeateStickerStrategyManager = (PermeateStickerStrategyManager) this.l.getValue()).LJI) != null) {
            C1432260nGX.LJI("livesdk_live_permeate_effect", permeateStickerStrategyManager.LIZLLL, MapsKt__MapsKt.hashMapOf(TuplesKt.to("status", String.valueOf(PermeateStickerStrategyManager.Companion.PermeateResult.HasStartLive.ordinal())), TuplesKt.to("type", c1427460n8n.LIZIZ.getTypeName()), TuplesKt.to("duration", "0")));
        }
        List<String> list = LiveEffectContext.LJII;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZIZ().LJI().LJ = null;
        LIZ().LIZLLL();
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZIZ().LJ(Boolean.TRUE);
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().release(true);
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.i;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        ((CompositeDisposable) this.h.getValue()).clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0nI1] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0nIG] */
    public EffectLivePreviewActivityProxy(FragmentActivity activity, Fragment fragment, VideoAudioEffectCoreManager$effectLivePreviewProxy$2$2 startLiveParamsListener) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(startLiveParamsListener, "startLiveParamsListener");
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(292));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(291));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(293));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 564));
        this.f5796m = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 566));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 565));
        this.o = new InterfaceC1425160n55() { // from class: X.0nI1
            @Override // X.InterfaceC1435890nMO
            public final void beforeAdd(String str, Sticker sticker) {
                LIZJ(str, sticker, null);
            }

            @Override // X.InterfaceC1425150n54
            public final void LIZ(List<C1435700nM5> sortList, Map<String, ? extends List<Sticker>> allStickerList) {
                Intrinsics.checkNotNullParameter(sortList, "sortList");
                Intrinsics.checkNotNullParameter(allStickerList, "allStickerList");
            }

            @Override // X.InterfaceC1435890nMO
            public final void onChange(boolean z, String str, Sticker sticker) {
                LIZIZ(sticker, str, null, z);
            }

            @Override // X.InterfaceC1425160n55
            public final void LIZJ(String str, Sticker sticker, HashMap<String, String> map) {
                if (str != null && map != null && map.containsKey("add_sticker_use")) {
                    List<String> list = LiveEffectContext.LJII;
                    InterfaceC1434040nJP interfaceC1434040nJPLJIIJJI = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIIJJI();
                    String str2 = map.get("add_sticker_event_page");
                    if (str2 == null) {
                        str2 = "";
                    }
                    interfaceC1434040nJPLJIIJJI.LJII(sticker, str, str2);
                }
                C1433300nID c1433300nIDLIZ = this.a.LIZ();
                c1433300nIDLIZ.getClass();
                c1433300nIDLIZ.LIZJ(str, sticker, null);
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x0076 A[PHI: r9
              0x0076: PHI (r9v4 boolean) = (r9v0 boolean), (r9v5 boolean) binds: [B:99:0x021a, B:26:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0079 A[PHI: r7 r9
              0x0079: PHI (r7v3 java.lang.String) = (r7v7 java.lang.String), (r7v9 java.lang.String) binds: [B:28:0x0077, B:26:0x0074] A[DONT_GENERATE, DONT_INLINE]
              0x0079: PHI (r9v1 boolean) = (r9v4 boolean), (r9v5 boolean) binds: [B:28:0x0077, B:26:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0083 A[PHI: r7 r9
              0x0083: PHI (r7v6 java.lang.String) = (r7v3 java.lang.String), (r7v7 java.lang.String) binds: [B:30:0x0081, B:28:0x0077] A[DONT_GENERATE, DONT_INLINE]
              0x0083: PHI (r9v3 boolean) = (r9v1 boolean), (r9v4 boolean) binds: [B:30:0x0081, B:28:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC1425160n55
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(final com.bytedance.android.livesdkapi.depend.model.Sticker r11, java.lang.String r12, java.util.HashMap r13, boolean r14) {
                /*
                    Method dump skipped, instructions count: 548
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1433180nI1.LIZIZ(com.bytedance.android.livesdkapi.depend.model.Sticker, java.lang.String, java.util.HashMap, boolean):void");
            }
        };
        this.p = new InterfaceC1433650nIm() { // from class: X.0nIG
            @Override // X.InterfaceC1433670nIo
            public final void LLILLL(String str, Sticker sticker, String str2, float f) {
                C1433660nIn.LIZ(this, str, sticker, str2, f);
            }

            @Override // X.InterfaceC1433650nIm
            public final void LLIILII(String str, Sticker sticker, String str2, float f, HashMap<String, String> map) {
                if (Intrinsics.areEqual(str, "") || Intrinsics.areEqual("beauty", str) || Intrinsics.areEqual(C1431860nFt.LJIIIIZZ, str) || Intrinsics.areEqual(C1431860nFt.LIZJ, str) || Intrinsics.areEqual(C1431860nFt.LJIIJ, str)) {
                    List<String> list = LiveEffectContext.LJII;
                    C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LJII().LIZ(false);
                }
                this.a.LIZ().LLIILII(str, sticker, str2, f, map);
            }
        };
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(290));
        this.e = startLiveParamsListener;
        fragment.getLifecycle().addObserver(this);
    }

    @Override // com.bef.effectsdk.message.MessageCenter.Listener
    public final void onMessageReceived(final int i, final int i2, final int i3, final String str) {
        if (LiveEffectSettings.LIVE_EFFECT_REPORT_FIRST_FRAME_RENDER_LOG.getValue().booleanValue() && LIZIZ().M8()) {
            MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0OuU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<String> list = LiveEffectContext.LJII;
                    ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ();
                    int i4 = i;
                    int i5 = i2;
                    int i6 = i3;
                    String str2 = str;
                    if (str2 == null) {
                        str2 = "";
                    }
                    iLiveEffectComposerManagerLIZ.LLLLLIL(new C638600OuV(i4, i5, i6, str2), ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
                }
            });
        }
    }
}
