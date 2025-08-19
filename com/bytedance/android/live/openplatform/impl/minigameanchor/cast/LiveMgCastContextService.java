package com.bytedance.android.live.openplatform.impl.minigameanchor.cast;

import X.AbstractC1465370o7w;
import X.AbstractC1587520rIx;
import X.C1457470nvC;
import X.C1467610oBY;
import X.C1467830oBu;
import X.C1H0I;
import X.C268930AZc;
import X.InterfaceC1456300ntJ;
import X.InterfaceC639450Ovs;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.view.Surface;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.minigameanchor.cast.LiveMgCastContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.cast.MiniGameSingleCastStream;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.model.RoomStatsMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.data.LimitedSizeHashMap;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class LiveMgCastContextService extends AbstractC1465370o7w implements Observer<KVData>, OnMessageListener {
    public static final /* synthetic */ int j = 0;
    public MiniGameSingleCastStream a;
    public Disposable b;
    public LiveMgCastFloatDialog c;
    public C1H0I d;
    public final Set<Long> e;
    public View f;
    public boolean g;
    public boolean h;
    public final LimitedSizeHashMap<Long, Object> i;

    @Override // X.AbstractC1465370o7w
    public final void onDestroy() {
        LJI();
        super.onDestroy();
    }

    public final boolean LJIIIIZZ() {
        return ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).isCasting();
    }

    public final void LJI() {
        Context context;
        LiveMgCastFloatDialog liveMgCastFloatDialog = this.c;
        if (liveMgCastFloatDialog != null) {
            context = liveMgCastFloatDialog.getContext();
        } else {
            context = null;
        }
        if (C1467610oBY.LIZIZ(context)) {
            LiveMgCastFloatDialog liveMgCastFloatDialog2 = this.c;
            if (liveMgCastFloatDialog2 != null) {
                liveMgCastFloatDialog2.dismiss();
            }
            this.c = null;
        }
    }

    public final void LJIIL() {
        MiniGameSingleCastStream miniGameSingleCastStream;
        InterfaceC639450Ovs interfaceC639450Ovs;
        if (this.h && (miniGameSingleCastStream = this.a) != null && (interfaceC639450Ovs = miniGameSingleCastStream.LJIIJ) != null) {
            interfaceC639450Ovs.LLF(0);
        }
        final C1H0I c1h0i = this.d;
        if (c1h0i != null) {
            InterfaceC639450Ovs interfaceC639450Ovs2 = c1h0i.LIZLLL;
            if (interfaceC639450Ovs2 != null) {
                interfaceC639450Ovs2.Y(c1h0i.LJ);
            }
            c1h0i.LIZLLL = null;
            TransmitHandler transmitHandler = c1h0i.LIZJ;
            if (transmitHandler != null) {
                transmitHandler.post(new Runnable() { // from class: X.1H0J
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Looper looper;
                        try {
                            C1H0I c1h0i2 = c1h0i;
                            EGL10 egl10 = c1h0i2.LJFF;
                            if (egl10 != null) {
                                EGLDisplay eGLDisplay = c1h0i2.LJI;
                                EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
                                egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
                            }
                            C1H0I c1h0i3 = c1h0i;
                            EGL10 egl102 = c1h0i3.LJFF;
                            if (egl102 != null) {
                                egl102.eglDestroySurface(c1h0i3.LJI, c1h0i3.LJIIIIZZ);
                            }
                            C1H0I c1h0i4 = c1h0i;
                            EGL10 egl103 = c1h0i4.LJFF;
                            if (egl103 != null) {
                                egl103.eglDestroyContext(c1h0i4.LJI, c1h0i4.LJII);
                            }
                            C1H0I c1h0i5 = c1h0i;
                            EGL10 egl104 = c1h0i5.LJFF;
                            if (egl104 != null) {
                                egl104.eglTerminate(c1h0i5.LJI);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min61.cas.CameraPreviewRenderer$stopRender$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            C268930AZc.LIZIZ(c1h0i.LIZIZ, "stopRender exception", e);
                        }
                        C1H0I c1h0i6 = c1h0i;
                        c1h0i6.LJII = EGL10.EGL_NO_CONTEXT;
                        c1h0i6.LJIIIIZZ = EGL10.EGL_NO_SURFACE;
                        c1h0i6.LJI = EGL10.EGL_NO_DISPLAY;
                        c1h0i6.LJFF = null;
                        c1h0i6.LJIIIZ = null;
                        c1h0i6.LJIIJ = 0;
                        TransmitHandler transmitHandler2 = c1h0i6.LIZJ;
                        if (transmitHandler2 != null && (looper = transmitHandler2.getLooper()) != null) {
                            ThreadMethodProxy.quitSafely(looper);
                        }
                        c1h0i.LIZJ = null;
                    }
                });
            }
        }
        this.d = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveMgCastContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.e = new LinkedHashSet();
        this.i = new LimitedSizeHashMap<>(C1457470nvC.LIZ.getValue().LJFF() * 2);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        InterfaceC1456300ntJ interfaceC1456300ntJ;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -1677062600) {
                if (iHashCode == 1633140397 && key.equals("data_room_text_message_presenter") && (interfaceC1456300ntJ = (InterfaceC1456300ntJ) kVData.getData(null)) != null) {
                    LJIIJJI(interfaceC1456300ntJ);
                    return;
                }
                return;
            }
            if (!key.equals("cmd_anchor_broadcast_end")) {
                return;
            }
            LJI();
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        RoomStatsMessage roomStatsMessage;
        if (iMessage != null && Intrinsics.areEqual(iMessage.getMessageMethod(), "WebcastRoomStatsMessage") && (iMessage instanceof RoomStatsMessage) && (roomStatsMessage = (RoomStatsMessage) iMessage) != null) {
            C1467830oBu c1467830oBu = (C1467830oBu) getOpenPlatformContext().LIZIZ(C1467830oBu.class);
            Bundle bundle = new Bundle();
            bundle.putString("key_live_audience_message", roomStatsMessage.getDisplayMiddle());
            c1467830oBu.LJII(bundle, "command_live_cast_audience_message");
        }
    }

    public final List<AbstractC1587520rIx<?>> LJII(List<? extends AbstractC1587520rIx<?>> list) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            AbstractC1587520rIx abstractC1587520rIx = (AbstractC1587520rIx) obj;
            if (!this.i.containsKey(Long.valueOf(abstractC1587520rIx.LJIILLIIL()))) {
                this.i.put(Long.valueOf(abstractC1587520rIx.LJIILLIIL()), null);
                String messageMethod = abstractC1587520rIx.LIZIZ.getMessageMethod();
                boolean zAreEqual = Intrinsics.areEqual(messageMethod, "WebcastChatMessage");
                if (!Intrinsics.areEqual(messageMethod, "WebcastGiftMessage") && !Intrinsics.areEqual(messageMethod, "WebcastDoodleGiftMessage") && !Intrinsics.areEqual(messageMethod, "GiftGroupMessage")) {
                    z = false;
                } else {
                    z = true;
                }
                boolean zAreEqual2 = Intrinsics.areEqual(messageMethod, "WebcastRoomMessage");
                boolean zAreEqual3 = Intrinsics.areEqual(messageMethod, "WebcastMemberMessage");
                if (zAreEqual || z || zAreEqual3 || zAreEqual2) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public final void LJIIJJI(InterfaceC1456300ntJ interfaceC1456300ntJ) {
        Disposable disposableSubscribe;
        Observable<R> map;
        Observable observableObserveOn;
        if (interfaceC1456300ntJ == null) {
            return;
        }
        List<AbstractC1587520rIx<?>> messageList = interfaceC1456300ntJ.getMessageList();
        Intrinsics.checkNotNullExpressionValue(messageList, "getMessageList(...)");
        LJIILIIL(LJII(messageList));
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        PublishSubject publishSubjectLJFF = interfaceC1456300ntJ.LJFF();
        if (publishSubjectLJFF != null && (map = publishSubjectLJFF.map(new AFunctionS463S0100000_30((Function1) new ALambdaS914S0100000_30(this, 961), 34))) != 0 && (observableObserveOn = map.observeOn(AndroidSchedulers.mainThread())) != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 962), 420));
        } else {
            disposableSubscribe = null;
        }
        this.b = disposableSubscribe;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c2 A[Catch: JSONException -> 0x0182, TryCatch #0 {JSONException -> 0x0182, blocks: (B:2:0x0000, B:3:0x0009, B:5:0x000f, B:6:0x0021, B:8:0x002a, B:10:0x003b, B:12:0x003f, B:14:0x0045, B:16:0x004b, B:17:0x004f, B:20:0x0057, B:22:0x0065, B:24:0x006d, B:26:0x0075, B:28:0x0088, B:30:0x008c, B:32:0x0090, B:37:0x009a, B:43:0x00aa, B:45:0x00b0, B:47:0x00b6, B:48:0x00ba, B:50:0x00c2, B:60:0x00ea, B:62:0x00f0, B:64:0x0101, B:66:0x0105, B:68:0x010d, B:72:0x0117, B:74:0x0125, B:54:0x00d8, B:56:0x00de, B:75:0x0147, B:77:0x014d, B:78:0x0156, B:82:0x0166), top: B:87:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f0 A[Catch: JSONException -> 0x0182, TryCatch #0 {JSONException -> 0x0182, blocks: (B:2:0x0000, B:3:0x0009, B:5:0x000f, B:6:0x0021, B:8:0x002a, B:10:0x003b, B:12:0x003f, B:14:0x0045, B:16:0x004b, B:17:0x004f, B:20:0x0057, B:22:0x0065, B:24:0x006d, B:26:0x0075, B:28:0x0088, B:30:0x008c, B:32:0x0090, B:37:0x009a, B:43:0x00aa, B:45:0x00b0, B:47:0x00b6, B:48:0x00ba, B:50:0x00c2, B:60:0x00ea, B:62:0x00f0, B:64:0x0101, B:66:0x0105, B:68:0x010d, B:72:0x0117, B:74:0x0125, B:54:0x00d8, B:56:0x00de, B:75:0x0147, B:77:0x014d, B:78:0x0156, B:82:0x0166), top: B:87:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0147 A[Catch: JSONException -> 0x0182, TryCatch #0 {JSONException -> 0x0182, blocks: (B:2:0x0000, B:3:0x0009, B:5:0x000f, B:6:0x0021, B:8:0x002a, B:10:0x003b, B:12:0x003f, B:14:0x0045, B:16:0x004b, B:17:0x004f, B:20:0x0057, B:22:0x0065, B:24:0x006d, B:26:0x0075, B:28:0x0088, B:30:0x008c, B:32:0x0090, B:37:0x009a, B:43:0x00aa, B:45:0x00b0, B:47:0x00b6, B:48:0x00ba, B:50:0x00c2, B:60:0x00ea, B:62:0x00f0, B:64:0x0101, B:66:0x0105, B:68:0x010d, B:72:0x0117, B:74:0x0125, B:54:0x00d8, B:56:0x00de, B:75:0x0147, B:77:0x014d, B:78:0x0156, B:82:0x0166), top: B:87:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0009 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(java.util.List<? extends X.AbstractC1587520rIx<?>> r15) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.minigameanchor.cast.LiveMgCastContextService.LJIILIIL(java.util.List):void");
    }

    public final void LJIIJ(String str, boolean z) throws JSONException {
        C1467830oBu c1467830oBu = (C1467830oBu) getOpenPlatformContext().LIZIZ(C1467830oBu.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_is_success", z);
        if (str != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
            bundle.putString("key_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        c1467830oBu.LJII(bundle, "command_live_cast_stop");
    }

    public final void LJIILJJIL(String appId, String str) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopLiveCast appId: ");
        sb.append(appId);
        sb.append(" source:");
        sb.append(str);
        C268930AZc.LIZJ("LiveMgCastContextService", StringBuilderCache.release(sb));
        GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0o2Q
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
                this.a.LJIIL();
                ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).stopCast(0);
                LiveMgCastContextService liveMgCastContextService = this.a;
                MiniGameSingleCastStream miniGameSingleCastStream = liveMgCastContextService.a;
                if (miniGameSingleCastStream != null) {
                    miniGameSingleCastStream.LJ(false);
                }
                liveMgCastContextService.a = null;
                GlobalHandler.LIZIZ().post(new RunnableC652620Pc1(false, liveMgCastContextService));
                liveMgCastContextService.dispose();
                Disposable disposable = liveMgCastContextService.b;
                if (disposable != null) {
                    disposable.dispose();
                }
                liveMgCastContextService.b = null;
                liveMgCastContextService.i.clear();
                liveMgCastContextService.h = false;
                liveMgCastContextService.g = false;
                C1461850o2G.o.getClass();
                C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                if (c1461850o2GLIZ != null && (interfaceC1162204ZtBl1 = c1461850o2GLIZ.bl1()) != null) {
                    interfaceC1162204ZtBl1.setValue(C1461860o2H.LIZ.getValue());
                }
                C16003068g.LIZ(false);
                DataCenter dataCenter = this.a.getOpenPlatformContext().c;
                if (dataCenter != null) {
                    dataCenter.removeObserver(this.a);
                }
            }
        });
    }

    public final void LJIIIZ(String str, Surface surface) throws JSONException {
        boolean z;
        C1467830oBu c1467830oBu = (C1467830oBu) getOpenPlatformContext().LIZIZ(C1467830oBu.class);
        Bundle bundle = new Bundle();
        if (surface != null) {
            z = true;
        } else {
            z = false;
        }
        bundle.putBoolean("key_is_success", z);
        if (z) {
            bundle.putParcelable("key_surface", surface);
        }
        if (!z) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("err_msg", "start liveCast error");
            bundle.putString("key_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        if (str != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("err_msg", str);
            bundle.putString("key_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        }
        c1467830oBu.LJII(bundle, "command_live_cast_start");
    }
}
