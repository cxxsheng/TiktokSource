package X;

import com.bytedance.android.livesdk.arch.data.TbRoomDataPsContext;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentSkin;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sEL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1623100sEL extends AbstractC1623410sEq<AbstractC1622840sDv> {
    public final Map<Integer, IToolbarComponentSkin> LIZ;

    public C1623100sEL(Map<Integer, IToolbarComponentSkin> toolbarSkinResourceRaw) {
        Intrinsics.checkNotNullParameter(toolbarSkinResourceRaw, "toolbarSkinResourceRaw");
        this.LIZ = toolbarSkinResourceRaw;
    }

    @Override // X.AbstractC1623410sEq
    public final AbstractC1622840sDv LIZ(AbstractC1622840sDv context) {
        C1888507Lc c1888507Lc;
        Map<Integer, IToolbarComponentSkin> map;
        IToolbarComponentSkin iToolbarComponentSkin;
        HashMap mapLIZ;
        Map<Integer, IToolbarComponentSkin> skinResource;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof TbRoomDataPsContext) {
            TbRoomDataPsContext tbRoomDataPsContext = (TbRoomDataPsContext) context;
            ILiveToolbarData iLiveToolbarData = tbRoomDataPsContext.LJFF;
            if (iLiveToolbarData != null && (skinResource = iLiveToolbarData.getSkinResource()) != null) {
                this.LIZ.clear();
                this.LIZ.putAll(skinResource);
            }
            Iterator it = ((ArrayList) tbRoomDataPsContext.LJIIIIZZ).iterator();
            while (it.hasNext()) {
                C1888507Lc c1888507Lc2 = (C1888507Lc) it.next();
                IToolbarComponentSkin iToolbarComponentSkin2 = this.LIZ.get(Integer.valueOf(c1888507Lc2.LIZ));
                c1888507Lc2.LJII = iToolbarComponentSkin2;
                boolean zLIZLLL = context.LIZLLL();
                if (iToolbarComponentSkin2 == null) {
                    mapLIZ = null;
                } else {
                    mapLIZ = C1888807Lf.LIZ(zLIZLLL, iToolbarComponentSkin2);
                }
                c1888507Lc2.LJIIIIZZ = mapLIZ;
            }
        } else if ((context instanceof C1622850sDw) && (c1888507Lc = ((C1622850sDw) context).LJI) != null && (map = this.LIZ) != null && (iToolbarComponentSkin = map.get(Integer.valueOf(c1888507Lc.LIZ))) != null) {
            c1888507Lc.LJII = iToolbarComponentSkin;
            c1888507Lc.LJIIIIZZ = C1888807Lf.LIZ(context.LIZLLL(), iToolbarComponentSkin);
        }
        return context;
    }
}
