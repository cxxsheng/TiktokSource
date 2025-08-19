package X;

import androidx.lifecycle.Observer;
import com.bytedance.android.ad.rewarded.api.IHostBehaviorsProvider;
import com.bytedance.ies.xelement.live.ILynxLiveLight;
import com.bytedance.ies.xelement.live.ILynxLiveLightExitRoomListener;
import com.bytedance.ies.xelement.live.ILynxLiveLightPlayer;
import com.bytedance.ies.xelement.live.LynxLiveLight;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aYd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C943760aYd implements IHostBehaviorsProvider {
    public static WeakReference<LynxLiveLight> LIZ;

    @Override // com.bytedance.android.ad.rewarded.api.IHostBehaviorsProvider
    public final List<Object> provide() {
        return CollectionsKt__CollectionsJVMKt.listOf(new Behavior() { // from class: X.0aYc
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                LynxLiveLight lynxLiveLight = new LynxLiveLight(context);
                C943760aYd.LIZ = new WeakReference<>(lynxLiveLight);
                lynxLiveLight.setMILynxLiveLight(new ILynxLiveLight() { // from class: X.0aYX
                    @Override // com.bytedance.ies.xelement.live.ILynxLiveLight
                    public final ILynxLiveLightPlayer customPlayer() {
                        return null;
                    }

                    @Override // com.bytedance.ies.xelement.live.ILynxLiveLight
                    public final boolean isShared(InterfaceC943840aYl interfaceC943840aYl) {
                        return false;
                    }

                    @Override // com.bytedance.ies.xelement.live.ILynxLiveLight
                    public final void xLiveEnterRoom(HashMap<String, Object> params, Object obj, ILynxLiveLightExitRoomListener iLynxLiveLightExitRoomListener) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // com.bytedance.ies.xelement.live.ILynxLiveLight
                    public final void resumePlay(InterfaceC943840aYl interfaceC943840aYl) {
                        ILynxLiveLight.DefaultImpls.resumePlay(this, interfaceC943840aYl);
                    }

                    @Override // com.bytedance.ies.xelement.live.ILynxLiveLight
                    public final void addSceneObserve(InterfaceC943840aYl interfaceC943840aYl, Observer<C0ZP4> observer) {
                        ILynxLiveLight.DefaultImpls.addSceneObserve(this, interfaceC943840aYl, observer);
                    }

                    @Override // com.bytedance.ies.xelement.live.ILynxLiveLight
                    public final void removeSceneObserve(InterfaceC943840aYl interfaceC943840aYl, Observer<C0ZP4> observer) {
                        ILynxLiveLight.DefaultImpls.removeSceneObserve(this, interfaceC943840aYl, observer);
                    }
                });
                return lynxLiveLight;
            }
        });
    }
}
