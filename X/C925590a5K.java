package X;

import com.bytedance.android.livesdkapi.depend.model.live.ClientComponent;
import com.bytedance.android.livesdkapi.depend.model.live.ClientComponentInfo;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import java.util.Map;
import kotlin.Lazy;

/* renamed from: X.0a5K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925590a5K {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Room room) {
        PreviewExposeData previewExposeData;
        ClientComponent clientComponent;
        Map<String, ClientComponentInfo> portraitComponentMap;
        if (room == null || (previewExposeData = room.exposeData) == null || (clientComponent = previewExposeData.getClientComponent()) == null || (portraitComponentMap = clientComponent.getPortraitComponentMap()) == null || portraitComponentMap.size() <= 0) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(Room room, String str, boolean z, boolean z2) {
        ClientComponentInfo clientComponentInfo;
        Boolean boolIsOpen;
        PreviewExposeData previewExposeData;
        ClientComponent clientComponent;
        PreviewExposeData previewExposeData2;
        ClientComponent clientComponent2;
        Lazy lazy = ServiceCache.LIZ;
        if (!((InterfaceC925580a5J) ServiceCache.LIZIZ(InterfaceC925580a5J.class)).getViewHolderHostAb().LIZIZ) {
            return z2;
        }
        Map<String, ClientComponentInfo> previewDefaultComponentMap = null;
        if (room != null && (previewExposeData2 = room.exposeData) != null && (clientComponent2 = previewExposeData2.getClientComponent()) != null) {
            previewDefaultComponentMap = clientComponent2.getPortraitComponentMap();
        }
        if (z) {
            if (room != null && (previewExposeData = room.exposeData) != null && (clientComponent = previewExposeData.getClientComponent()) != null) {
                previewDefaultComponentMap = clientComponent.getPreviewDefaultComponentMap();
            } else {
                return z2;
            }
        }
        if (previewDefaultComponentMap != null && !previewDefaultComponentMap.isEmpty() && previewDefaultComponentMap.containsKey(str) && (clientComponentInfo = previewDefaultComponentMap.get(str)) != null && (boolIsOpen = clientComponentInfo.isOpen()) != null) {
            return boolIsOpen.booleanValue();
        }
        return z2;
    }
}
