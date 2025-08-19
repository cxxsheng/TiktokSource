package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.utils.SkinLoader;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarBizSkin;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentSkin;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.07Lf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1888807Lf {
    @JvmStatic
    public static boolean LIZIZ() {
        Boolean value = C07HU.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @JvmStatic
    public static void LJ() {
        InterfaceC1889007Lh next;
        C1888907Lg factory = new InterfaceC1889007Lh() { // from class: X.07Lg
            @Override // X.InterfaceC1889007Lh
            public final void getName() {
            }
        };
        Intrinsics.checkNotNullParameter(factory, "factory");
        Iterator<InterfaceC1889007Lh> it = SkinLoader.LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                next.getName();
                if (Intrinsics.areEqual("SkinAnimHandlerFactory", "SkinAnimHandlerFactory")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ArrayList<InterfaceC1889007Lh> arrayList = SkinLoader.LIZIZ;
        TypeIntrinsics.asMutableCollection(arrayList).remove(next);
        arrayList.add(factory);
    }

    public static SkinLoader LIZLLL(C1888507Lc c1888507Lc) {
        Map<String, C07BE> map;
        if (c1888507Lc != null) {
            map = c1888507Lc.LJIIIIZZ;
        } else {
            map = null;
        }
        return new SkinLoader(map);
    }

    public static HashMap LIZ(boolean z, IToolbarComponentSkin skinComponent) {
        Map<String, IToolbarBizSkin> landscape;
        Intrinsics.checkNotNullParameter(skinComponent, "skinComponent");
        HashMap map = new HashMap();
        Map<String, IToolbarBizSkin> general = skinComponent.getGeneral();
        if (general != null) {
            for (Map.Entry<String, IToolbarBizSkin> entry : general.entrySet()) {
                String key = entry.getKey();
                IImageModel skinImg = entry.getValue().getSkinImg();
                if (key != null && skinImg != null) {
                    map.put(key, new C07BE(skinImg));
                }
            }
        }
        if (z) {
            landscape = skinComponent.getVertical();
        } else {
            landscape = skinComponent.getLandscape();
        }
        if (landscape != null) {
            for (Map.Entry<String, IToolbarBizSkin> entry2 : landscape.entrySet()) {
                String key2 = entry2.getKey();
                IImageModel skinImg2 = entry2.getValue().getSkinImg();
                if (key2 != null && skinImg2 != null) {
                    map.put(key2, new C07BE(skinImg2));
                }
            }
        }
        return map;
    }

    public static SkinLoader LIZJ(int i, Room room, boolean z) {
        HashMap mapLIZ;
        ILiveToolbarData toolbarData;
        Map<Integer, IToolbarComponentSkin> skinResource;
        IToolbarComponentSkin iToolbarComponentSkin;
        if (room != null && (toolbarData = room.getToolbarData()) != null && (skinResource = toolbarData.getSkinResource()) != null && (iToolbarComponentSkin = skinResource.get(Integer.valueOf(i))) != null) {
            mapLIZ = LIZ(z, iToolbarComponentSkin);
        } else {
            mapLIZ = null;
        }
        return new SkinLoader(mapLIZ);
    }
}
