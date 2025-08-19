package X;

import com.bytedance.ieslivestreamsdk.manager.IESScene;
import com.bytedance.live.pipenode.VeLivePipeNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.engine.VeLivePusherNode;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Oby, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C627110Oby {
    public C627140Oc1 LIZ;
    public LiveStreamBuilder LIZIZ;

    public final void LIZ(IESScene scene) {
        long nativeNode;
        C627130Oc0 c627130Oc0;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C627140Oc1 c627140Oc1 = this.LIZ;
        if (c627140Oc1 != null && c627140Oc1.LJIIJJI != scene) {
            int i = C627200Oc7.LIZ[scene.ordinal()];
            if (i != 1) {
                if (i == 2 && (c627130Oc0 = c627140Oc1.LJIIJ) != null) {
                    c627140Oc1.LIZ.remove(C627210Oc8.LIZ(c627130Oc0));
                    c627140Oc1.nativeRemoveNode(c627140Oc1.LIZIZ, c627130Oc0.getNativeNode());
                    c627130Oc0.release();
                    c627140Oc1.LJIIJ = null;
                }
            } else if (c627140Oc1.LJIIJ == null && c627140Oc1.LJIIIIZZ != null && c627140Oc1.LJIIIZ != null) {
                C627130Oc0 c627130Oc02 = new C627130Oc0();
                c627140Oc1.LIZJ(c627130Oc02);
                c627130Oc02.a = c627140Oc1.LIZLLL.LJIIIZ;
                long j = c627140Oc1.LIZIZ;
                long nativeNode2 = c627130Oc02.getNativeNode();
                C627120Obz c627120Obz = c627140Oc1.LJIIIIZZ;
                long nativeNode3 = -1;
                if (c627120Obz != null) {
                    nativeNode = c627120Obz.getNativeNode();
                } else {
                    nativeNode = -1;
                }
                VeLivePusherNode veLivePusherNode = c627140Oc1.LJIIIZ;
                if (veLivePusherNode != null) {
                    nativeNode3 = veLivePusherNode.getNativeNode();
                }
                c627140Oc1.nativeInsertBetweenByNodes(j, nativeNode2, nativeNode, nativeNode3);
                c627140Oc1.LJIIJ = c627130Oc02;
            }
            c627140Oc1.LJIIJJI = scene;
        }
    }

    public final VeLivePipeNode LIZIZ(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C627140Oc1 c627140Oc1 = this.LIZ;
        if (c627140Oc1 != null) {
            Map<String, VeLivePipeNode> map = c627140Oc1.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(clazz.getSimpleName());
            sb.append("");
            VeLivePipeNode veLivePipeNode = (VeLivePipeNode) ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
            if (veLivePipeNode != null) {
                if (!Intrinsics.areEqual(veLivePipeNode.getClass(), clazz)) {
                    Class<?>[] interfaces = veLivePipeNode.getClass().getInterfaces();
                    Intrinsics.checkNotNullExpressionValue(interfaces, "it.javaClass.interfaces");
                    if (!ArraysKt___ArraysKt.contains(interfaces, clazz)) {
                        return null;
                    }
                }
                return veLivePipeNode;
            }
            return null;
        }
        return null;
    }
}
