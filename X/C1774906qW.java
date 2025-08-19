package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.vs.model.VSDataCenterScope;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.06qW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1774906qW {
    public static final ConcurrentHashMap<Integer, VSDataCenterScope> LIZ = new ConcurrentHashMap<>();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.bytedance.android.livesdk.vs.model.VSDataCenterScope$__ScopeImpl] */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, X.05s7] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public static VSDataCenterScope LIZ(DataCenter dataCenter) {
        LifecycleOwner lifecycleOwner;
        if (dataCenter.isCleared() || (lifecycleOwner = dataCenter.lifecycleOwner) == null) {
            return null;
        }
        final int iHashCode = lifecycleOwner.hashCode();
        ConcurrentHashMap<Integer, VSDataCenterScope> concurrentHashMap = LIZ;
        if (concurrentHashMap.containsKey(Integer.valueOf(iHashCode))) {
            return concurrentHashMap.get(Integer.valueOf(iHashCode));
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? __scopeimpl = new VSDataCenterScope.__ScopeImpl(VSScopeUtil.INSTANCE.getScope());
        __scopeimpl.setDataCenter(dataCenter);
        __scopeimpl.__buildScope();
        objectRef.element = __scopeimpl;
        VSDataCenterScope vSDataCenterScopePutIfAbsent = concurrentHashMap.putIfAbsent(Integer.valueOf(iHashCode), objectRef.element);
        ?? r2 = vSDataCenterScopePutIfAbsent;
        if (vSDataCenterScopePutIfAbsent == null) {
            r2 = (InterfaceC1530005s7) objectRef.element;
        }
        objectRef.element = r2;
        if ((!C21234017wV.LIZIZ(r2)) && r2 != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enter:");
            sb.append(iHashCode);
            ALogger.d("VSDataCenterScopeUtil", StringBuilderCache.release(sb));
            C21234017wV.LIZ(r2);
            dataCenter.lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.06qX
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    VSDataCenterScope vSDataCenterScope = objectRef.element;
                    if (!C21234017wV.LIZIZ(vSDataCenterScope)) {
                        vSDataCenterScope = null;
                    }
                    VSDataCenterScope vSDataCenterScope2 = vSDataCenterScope;
                    if (vSDataCenterScope2 != null) {
                        int i = iHashCode;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("leave:");
                        sb2.append(i);
                        ALogger.d("VSDataCenterScopeUtil", StringBuilderCache.release(sb2));
                        C21234017wV.LIZJ(vSDataCenterScope2);
                        C1774906qW.LIZ.remove(Integer.valueOf(i));
                    }
                }
            });
        }
        return (VSDataCenterScope) objectRef.element;
    }

    public static VSDataCenterScope LIZIZ(DataCenter dataCenter, Widget widget) {
        if (dataCenter != null) {
            return LIZ(dataCenter);
        }
        if (widget != null && widget.dataCenter != null) {
            DataCenter dataCenter2 = widget.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            return LIZ(dataCenter2);
        }
        DataCenter dataCenterLJJIFFI = AnonymousClass0701.LIZLLL().LJJIFFI(0L, null);
        if (dataCenterLJJIFFI == null) {
            return null;
        }
        return LIZ(dataCenterLJJIFFI);
    }
}
