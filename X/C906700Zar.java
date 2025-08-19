package X;

import com.bytedance.android.livesdk.player.monitor.ScreenJumpRenderChecker;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906700Zar implements Observer<C0ZP4> {
    public C0ZP4 a;
    public final /* synthetic */ ScreenJumpRenderChecker b;

    public C906700Zar(ScreenJumpRenderChecker screenJumpRenderChecker) {
        this.b = screenJumpRenderChecker;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        String strLIZ4;
        C906690Zaq c906690ZaqLIZIZ;
        IRenderView iRenderView;
        IRenderView iRenderView2;
        C0ZP4 c0zp4 = (C0ZP4) obj;
        Map<String, C906690Zaq> map = this.b.LIZJ;
        if (c0zp4 == null || (strLIZ = c0zp4.LIZ()) == null) {
            strLIZ = "";
        }
        if (!map.containsKey(strLIZ)) {
            Iterator it = ((LinkedHashMap) this.b.LIZJ).entrySet().iterator();
            while (it.hasNext()) {
                ((C906690Zaq) ((Map.Entry) it.next()).getValue()).LIZ();
            }
        } else {
            C0ZP4 c0zp42 = this.a;
            Integer numValueOf = null;
            if (c0zp42 != null) {
                strLIZ2 = c0zp42.LIZ();
            } else {
                strLIZ2 = null;
            }
            if (c0zp4 != null) {
                strLIZ3 = c0zp4.LIZ();
            } else {
                strLIZ3 = null;
            }
            if (!Intrinsics.areEqual(strLIZ2, strLIZ3) && this.b.LIZ.isPlaying()) {
                Map<String, C906690Zaq> map2 = this.b.LIZJ;
                if (c0zp4 != null) {
                    strLIZ4 = c0zp4.LIZ();
                } else {
                    strLIZ4 = null;
                }
                C906690Zaq c906690Zaq = (C906690Zaq) ((LinkedHashMap) map2).get(strLIZ4);
                if (c906690Zaq != null && (c906690ZaqLIZIZ = c906690Zaq.LIZIZ()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("update: ");
                    sb.append(c906690ZaqLIZIZ.hashCode());
                    sb.append("  ");
                    WeakReference<IRenderView> weakReference = c906690ZaqLIZIZ.LIZJ;
                    if (weakReference != null && (iRenderView2 = weakReference.get()) != null) {
                        numValueOf = Integer.valueOf(iRenderView2.hashCode());
                    }
                    sb.append(numValueOf);
                    StringBuilderCache.release(sb);
                    WeakReference<IRenderView> weakReference2 = c906690ZaqLIZIZ.LIZJ;
                    if (weakReference2 != null && (iRenderView = weakReference2.get()) != null) {
                        c906690ZaqLIZIZ.LIZLLL(iRenderView);
                    }
                }
            }
        }
        this.a = c0zp4;
    }
}
