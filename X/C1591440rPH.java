package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rPH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591440rPH {
    public static final LiveTracingMonitor.EventModule LIZ = LiveTracingMonitor.EventModule.TEXT_RENDER_ENGINE;
    public static final C1590970rOW LIZIZ = new C1590970rOW();

    public static void LIZIZ(String str) {
        InterfaceC925620a5N interfaceC925620a5NLIZJ = C936980aNh.LIZJ();
        if (interfaceC925620a5NLIZJ != null) {
            interfaceC925620a5NLIZJ.e("RenderTracer", str);
        }
    }

    public static C944720aaB LIZ(IRoom iRoom, String str) {
        C944720aaB c944720aaB = new C944720aaB(str, LIZ);
        c944720aaB.LJFF = true;
        c944720aaB.LJI = true;
        if (iRoom != null) {
            c944720aaB.LIZJ(C0C7G.LIZ(iRoom.getStreamType()));
            c944720aaB.LJIIIIZZ(String.valueOf(iRoom.getRoomId()), "room_id");
            c944720aaB.LJIIIIZZ(iRoom.getAnchorId(), "anchor_id");
        }
        return c944720aaB;
    }

    public static void LIZLLL(IImageModel iImageModel, String loader) {
        Integer numValueOf;
        List<String> urls;
        Intrinsics.checkNotNullParameter(loader, "loader");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("image error, url is empty, loader is ");
        sb.append(loader);
        sb.append(", image type is ");
        String str = null;
        if (iImageModel != null) {
            numValueOf = Integer.valueOf(iImageModel.getImageType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", urls is ");
        if (iImageModel != null && (urls = iImageModel.getUrls()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
        }
        sb.append(str);
        LIZIZ(StringBuilderCache.release(sb));
        LIZIZ.LJI++;
    }

    public static void LIZJ(String loader, IImageModel iImageModel, Throwable th) {
        Integer numValueOf;
        InterfaceC925620a5N interfaceC925620a5NLIZJ;
        List<String> urls;
        Intrinsics.checkNotNullParameter(loader, "loader");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("image error, convert failed, loader is ");
        sb.append(loader);
        sb.append(", image type is ");
        String str = null;
        if (iImageModel != null) {
            numValueOf = Integer.valueOf(iImageModel.getImageType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", urls is ");
        if (iImageModel != null && (urls = iImageModel.getUrls()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
        }
        sb.append(str);
        LIZIZ(StringBuilderCache.release(sb));
        if (th != null && (interfaceC925620a5NLIZJ = C936980aNh.LIZJ()) != null) {
            interfaceC925620a5NLIZJ.e("RenderTracer", th);
        }
        LIZIZ.LJII++;
    }
}
