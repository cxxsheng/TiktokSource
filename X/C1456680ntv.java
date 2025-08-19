package X;

import O.O;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0ntv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456680ntv extends C0QJM implements InterfaceC671050QDs {
    public C1456720ntz c;

    @Override // X.C0QJM
    public final void Ig() {
    }

    @Override // X.C0QJM, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0QJM, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LLJJIJIIJIL(this);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LLLLJ(this);
    }

    /* JADX WARN: Type inference failed for: r10v2, types: [T, X.0ntw] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.0ntx] */
    @Override // X.InterfaceC671050QDs
    public final void qg(final C638600OuV msg, final ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        int size;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
        if (msg.LIZ == 40 && msg.LIZIZ == 102) {
            ALogger.i("BroadcastDownLoadWidget", "onReceiverMsg,interaction effect msg");
            String str = msg.LIZLLL;
            if (str != null && str.length() != 0) {
                try {
                    C1456760nu3 c1456760nu3 = (C1456760nu3) GsonHelper.get().fromJson(msg.LIZLLL, C1456760nu3.class);
                    if (c1456760nu3 != null) {
                        if (c1456760nu3.LIZIZ().length() == 0) {
                            ALogger.i("BroadcastDownLoadWidget", O.C("effect type is empty,type:", c1456760nu3.LIZIZ()));
                            return;
                        }
                        if (c1456760nu3.LIZ() == null) {
                            ALogger.i("BroadcastDownLoadWidget", "effect.data is null");
                            return;
                        }
                        List<C0UYT> listLIZ = c1456760nu3.LIZ();
                        if (listLIZ != null) {
                            size = listLIZ.size();
                        } else {
                            size = 0;
                        }
                        final C1456770nu4 c1456770nu4 = new C1456770nu4(size);
                        List<C0UYT> listLIZ2 = c1456760nu3.LIZ();
                        if (listLIZ2 != null) {
                            for (final C0UYT c0uyt : listLIZ2) {
                                if (Intrinsics.areEqual(c1456760nu3.LIZIZ(), "download")) {
                                    ALogger.i("BroadcastDownLoadWidget", "handleInteractMessage,download msg");
                                    List<String> listLIZIZ = c0uyt.LIZIZ();
                                    if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                                        if (this.c == null) {
                                            this.c = new C1456720ntz();
                                        }
                                        final C1456720ntz c1456720ntz = this.c;
                                        if (c1456720ntz != null) {
                                            final List<String> listLIZIZ2 = c0uyt.LIZIZ();
                                            final ?? r5 = new InterfaceC1456780nu5() { // from class: X.0ntx
                                                @Override // X.InterfaceC1456780nu5
                                                public final void error(String message) {
                                                    Intrinsics.checkNotNullParameter(message, "message");
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("BroadcastDownLoadWidget download error,message:");
                                                    sb.append(message);
                                                    ALogger.i("BroadcastDownLoadWidget", StringBuilderCache.release(sb));
                                                    List<C1456730nu0> list = c1456770nu4.LIZIZ;
                                                    C1456730nu0 c1456730nu0 = new C1456730nu0();
                                                    c1456730nu0.LIZ(c0uyt.LIZ());
                                                    c1456730nu0.LIZJ(0);
                                                    ((ArrayList) list).add(c1456730nu0);
                                                    C1456680ntv c1456680ntv = this;
                                                    C1456770nu4 c1456770nu42 = c1456770nu4;
                                                    C638600OuV c638600OuV = msg;
                                                    ILiveEffectComposerManager.EffectInstanceType effectInstanceType2 = effectInstanceType;
                                                    c1456680ntv.getClass();
                                                    C1456680ntv.Jg(c1456770nu42, c638600OuV, effectInstanceType2);
                                                }

                                                @Override // X.InterfaceC1456780nu5
                                                public final void LIZ(String url, String filePath) {
                                                    Intrinsics.checkNotNullParameter(url, "url");
                                                    Intrinsics.checkNotNullParameter(filePath, "filePath");
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("BroadcastDownLoadWidget download success,url:");
                                                    sb.append(url);
                                                    sb.append(",path:");
                                                    sb.append(filePath);
                                                    ALogger.i("BroadcastDownLoadWidget", StringBuilderCache.release(sb));
                                                    List<C1456730nu0> list = c1456770nu4.LIZIZ;
                                                    C1456730nu0 c1456730nu0 = new C1456730nu0();
                                                    c1456730nu0.LIZ(c0uyt.LIZ());
                                                    c1456730nu0.LIZIZ(filePath);
                                                    c1456730nu0.LIZJ(1);
                                                    ((ArrayList) list).add(c1456730nu0);
                                                    C1456680ntv c1456680ntv = this;
                                                    C1456770nu4 c1456770nu42 = c1456770nu4;
                                                    C638600OuV c638600OuV = msg;
                                                    ILiveEffectComposerManager.EffectInstanceType effectInstanceType2 = effectInstanceType;
                                                    c1456680ntv.getClass();
                                                    C1456680ntv.Jg(c1456770nu42, c638600OuV, effectInstanceType2);
                                                }
                                            };
                                            if (listLIZIZ2 != null && !listLIZIZ2.isEmpty()) {
                                                final Ref.IntRef intRef = new Ref.IntRef();
                                                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                                objectRef.element = new InterfaceC1456780nu5() { // from class: X.0ntw
                                                    @Override // X.InterfaceC1456780nu5
                                                    public final void error(String message) {
                                                        Intrinsics.checkNotNullParameter(message, "message");
                                                        Ref.IntRef intRef2 = intRef;
                                                        int i = intRef2.element + 1;
                                                        intRef2.element = i;
                                                        if (i >= listLIZIZ2.size()) {
                                                            ALogger.i("BroadcastDownloadManager", "download error,return");
                                                            r5.error(message);
                                                            return;
                                                        }
                                                        ALogger.i("BroadcastDownloadManager", "download error,continue");
                                                        C1456720ntz c1456720ntz2 = c1456720ntz;
                                                        String str2 = listLIZIZ2.get(intRef.element);
                                                        InterfaceC1456780nu5 interfaceC1456780nu5 = objectRef.element;
                                                        Intrinsics.checkNotNull(interfaceC1456780nu5);
                                                        c1456720ntz2.LIZ(str2, interfaceC1456780nu5);
                                                    }

                                                    @Override // X.InterfaceC1456780nu5
                                                    public final void LIZ(String url, String filePath) {
                                                        Intrinsics.checkNotNullParameter(url, "url");
                                                        Intrinsics.checkNotNullParameter(filePath, "filePath");
                                                        r5.LIZ(url, filePath);
                                                    }
                                                };
                                                c1456720ntz.LIZ(listLIZIZ2.get(intRef.element), (InterfaceC1456780nu5) objectRef.element);
                                            } else {
                                                ALogger.i("BroadcastDownloadManager", "downloadArrayFirst fail,url size is zero");
                                            }
                                        }
                                    } else {
                                        ALogger.i("BroadcastDownLoadWidget", "urls is empty");
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.bro23", "hint4me", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("BroadcastDownLoadWidget", "EffectCommonData parse failed", e);
                }
                ALogger.i("BroadcastDownLoadWidget", "effectData is null");
                return;
            }
            ALogger.i("BroadcastDownLoadWidget", "onReceiverMsg,download msg arg3 is null");
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0nu1, java.lang.Object] */
    public static void Jg(C1456770nu4 c1456770nu4, C638600OuV c638600OuV, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        int i = c1456770nu4.LIZ;
        if (i <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleDownloadCallBack fail size less than zero,size:");
            sb.append(c1456770nu4.LIZ);
            ALogger.i("BroadcastDownLoadWidget", StringBuilderCache.release(sb));
            return;
        }
        if (i <= ((ArrayList) c1456770nu4.LIZIZ).size()) {
            ALogger.i("BroadcastDownLoadWidget", "handleDownloadCallBack,download done");
            ?? r6 = new Object() { // from class: X.0nu1

                @SerializedName("interface")
                public String LIZ = "";

                @SerializedName("file_paths")
                public List<C1456730nu0> LIZIZ;

                public final void LIZIZ() {
                    this.LIZ = "download";
                }

                public final void LIZ(List<C1456730nu0> list) {
                    this.LIZIZ = list;
                }
            };
            r6.LIZIZ();
            r6.LIZ(c1456770nu4.LIZIZ);
            C638600OuV c638600OuV2 = new C638600OuV(c638600OuV.LIZ, c638600OuV.LIZIZ, c638600OuV.LIZJ, GsonProtectorUtils.toJson(GsonHelper.get(), (Object) r6));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("msg:");
            sb2.append(GsonProtectorUtils.toJson(GsonHelper.get(), c638600OuV2));
            ALogger.i("BroadcastDownLoadWidget", StringBuilderCache.release(sb2));
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LLJILLL(c638600OuV2, effectInstanceType, "handleDownloadMsg success");
            return;
        }
        ALogger.i("BroadcastDownLoadWidget", "handleDownloadCallBack,download not done");
    }
}
