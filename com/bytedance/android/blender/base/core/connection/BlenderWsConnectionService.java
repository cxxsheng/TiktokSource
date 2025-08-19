package com.bytedance.android.blender.base.core.connection;

import X.C029E;
import X.C0O6V;
import X.C0OXE;
import X.C1EGP;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ec.core.frontier.ContentWrapper;
import com.bytedance.android.ec.core.frontier.OnECMessageReceiveListener;
import com.bytedance.android.ec.core.frontier.SceneInfo;
import com.bytedance.android.ec.core.frontier.WsConnectionManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.WsChannel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class BlenderWsConnectionService extends C029E implements C0O6V {
    public final WeakReference<C1EGP> LIZIZ;
    public final String LIZJ;
    public final Lazy LIZLLL;

    public final ConcurrentHashMap<String, OnECMessageReceiveListener> LJJLIIIJILLIZJL() {
        return (ConcurrentHashMap) this.LIZLLL.getValue();
    }

    @Override // X.C0O6V
    public final boolean isConnected() {
        WsConnectionManager.INSTANCE.getClass();
        WsChannel wsChannel = WsConnectionManager.LIZ;
        if (wsChannel != null && wsChannel.isConnected()) {
            return true;
        }
        return false;
    }

    @Override // X.C029E, X.C0OLA
    public final void destory() {
        Pair pair;
        Set<String> setKeySet = LJJLIIIJILLIZJL().keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (String str : setKeySet) {
            Intrinsics.checkNotNull(str);
            try {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{this.LIZJ}, false, 0, 6, (Object) null);
                pair = new Pair(listSplit$default.get(0), listSplit$default.get(1));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.con86.ble17", "pak", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.LIZJ(th);
                pair = null;
            }
            OnECMessageReceiveListener onECMessageReceiveListener = LJJLIIIJILLIZJL().get(str);
            if (pair != null && onECMessageReceiveListener != null) {
                WsConnectionManager.INSTANCE.unregister(new SceneInfo((String) pair.getSecond(), (String) pair.getFirst()), onECMessageReceiveListener);
            }
        }
        LJJLIIIJILLIZJL().clear();
        this.LIZIZ.clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlenderWsConnectionService(WeakReference<C1EGP> blenderContext) {
        super(blenderContext);
        Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
        this.LIZIZ = blenderContext;
        this.LIZJ = "*";
        new ArrayList();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(2));
    }

    @Override // X.C0O6V
    public final void LJJJJZ(SceneInfo sceneInfo) {
        String str;
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        String str2 = sceneInfo.LIZIZ;
        if (str2 != null && str2.length() != 0 && (str = sceneInfo.LIZ) != null && str.length() != 0) {
            String str3 = sceneInfo.LIZIZ;
            Intrinsics.checkNotNull(str3);
            SceneInfo sceneInfo2 = new SceneInfo(sceneInfo.LIZ, str3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(sceneInfo2.LIZIZ);
            sb.append(this.LIZJ);
            sb.append(sceneInfo2.LIZ);
            String strRelease = StringBuilderCache.release(sb);
            OnECMessageReceiveListener onECMessageReceiveListener = LJJLIIIJILLIZJL().get(strRelease);
            if (onECMessageReceiveListener != null) {
                WsConnectionManager.INSTANCE.unregister(sceneInfo2, onECMessageReceiveListener);
                LJJLIIIJILLIZJL().remove(strRelease);
            }
        }
    }

    @Override // X.C0O6V
    public final void LJJJJLL(SceneInfo sceneInfo, final C0OXE receiver) {
        String str;
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        String str2 = sceneInfo.LIZIZ;
        if (str2 != null && str2.length() != 0 && (str = sceneInfo.LIZ) != null && str.length() != 0) {
            OnECMessageReceiveListener onECMessageReceiveListener = new OnECMessageReceiveListener() { // from class: X.1DFM
                @Override // com.bytedance.android.ec.core.frontier.OnECMessageReceiveListener
                public final void onReceiveMsg(ContentWrapper content) {
                    Intrinsics.checkNotNullParameter(content, "content");
                    receiver.LIZ(content, this.LIZIZ.get());
                }
            };
            String str3 = sceneInfo.LIZIZ;
            Intrinsics.checkNotNull(str3);
            SceneInfo sceneInfo2 = new SceneInfo(sceneInfo.LIZ, str3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(sceneInfo2.LIZIZ);
            sb.append(this.LIZJ);
            sb.append(sceneInfo2.LIZ);
            String strRelease = StringBuilderCache.release(sb);
            if (LJJLIIIJILLIZJL().get(strRelease) == null) {
                LJJLIIIJILLIZJL().put(strRelease, onECMessageReceiveListener);
                WsConnectionManager.INSTANCE.register(sceneInfo2, onECMessageReceiveListener);
            }
        }
    }
}
