package X;

import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nTd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1440380nTd implements InterfaceC1463210o4S {
    public final Set<String> LIZ = new LinkedHashSet();
    public String LIZIZ = "null";

    @Override // X.InterfaceC1463210o4S
    public final void clear() {
        this.LIZ.clear();
    }

    @Override // X.InterfaceC1463210o4S
    public final void LIZJ() {
        C1424950n4k c1424950n4kJ;
        String str;
        if (C1424180n3V.LIZ.getValue().LIZIZ()) {
            this.LIZIZ = "null";
            InterfaceC1424960n4l interfaceC1424960n4l = (InterfaceC1424960n4l) C1486650ogG.LIZLLL(InterfaceC1424960n4l.class);
            if (interfaceC1424960n4l != null && (c1424950n4kJ = interfaceC1424960n4l.j()) != null && (str = c1424950n4kJ.LIZJ) != null) {
                try {
                    String strOptString = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str).optString("MiniAppID");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    this.LIZIZ = strOptString;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.bu.ope124", "uplurun1sta1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // X.InterfaceC1463210o4S
    public final void LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ.remove(id);
    }

    @Override // X.InterfaceC1463210o4S
    public final void LIZIZ(String id, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (!z) {
            this.LIZ.clear();
        }
        if (this.LIZ.contains(id)) {
            return;
        }
        this.LIZ.add(id);
    }

    @Override // X.InterfaceC1463210o4S
    public final boolean LIZLLL(String id, boolean z) {
        C1462200o2p c1462200o2pLIZ;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk12;
        ShelfInfo value2;
        ShelfMicroAppInfo shelfMicroAppInfo;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk13;
        ShelfInfo value3;
        ShelfMicroAppInfo shelfMicroAppInfo2;
        String effectId;
        boolean z2;
        InterfaceC1424960n4l interfaceC1424960n4l;
        C1424950n4k c1424950n4kJ;
        boolean zContains;
        String str;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk14;
        ShelfInfo value4;
        ShelfMicroAppInfo shelfMicroAppInfo3;
        InterfaceC1162704Zy<C1467750oBm> interfaceC1162704ZyAl1;
        C1467750oBm value5;
        List<String> runningInteractPluginIds;
        IBroadcastService iBroadcastService;
        Intrinsics.checkNotNullParameter(id, "id");
        String str2 = null;
        if (z) {
            if (C1424180n3V.LIZ.getValue().LIZIZ()) {
                List<String> list = LiveEffectContext.LJII;
                Sticker sticker = (Sticker) CollectionsKt___CollectionsKt.firstOrNull((List) C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker(C1431860nFt.LIZLLL));
                if (sticker != null) {
                    effectId = sticker.getEffectId();
                } else {
                    effectId = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(effectId, id);
                if ((C1424720n4N.LIZ.getValue().booleanValue() && (iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)) != null && iBroadcastService.isPluginRunning(id)) || (Intrinsics.areEqual(this.LIZIZ, id) && (interfaceC1424960n4l = (InterfaceC1424960n4l) C1486650ogG.LIZLLL(InterfaceC1424960n4l.class)) != null && (c1424950n4kJ = interfaceC1424960n4l.j()) != null && c1424950n4kJ.LIZ)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                IBroadcastService iBroadcastService2 = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
                if (iBroadcastService2 != null && (runningInteractPluginIds = iBroadcastService2.getRunningInteractPluginIds()) != null) {
                    zContains = runningInteractPluginIds.contains(id);
                } else {
                    zContains = false;
                }
                C1461850o2G.o.getClass();
                C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                if (c1461850o2GLIZ != null && (interfaceC1162704ZyAl1 = c1461850o2GLIZ.al1()) != null && (value5 = interfaceC1162704ZyAl1.getValue()) != null) {
                    str = value5.LIZ;
                } else {
                    str = null;
                }
                boolean zAreEqual2 = Intrinsics.areEqual(str, id);
                if (this.LIZ.contains(id)) {
                    return true;
                }
                C1462200o2p.o.getClass();
                C1462200o2p c1462200o2pLIZ2 = C1461930o2O.LIZ();
                if (c1462200o2pLIZ2 != null && (interfaceC1162704ZyZk14 = c1462200o2pLIZ2.Zk1()) != null && (value4 = interfaceC1162704ZyZk14.getValue()) != null && (shelfMicroAppInfo3 = value4.a) != null) {
                    str2 = shelfMicroAppInfo3.a;
                }
                if (Intrinsics.areEqual(str2, id) || zAreEqual || z2 || zContains || zAreEqual2) {
                    return true;
                }
                return false;
            }
            if (this.LIZ.contains(id)) {
                return true;
            }
            C1462200o2p.o.getClass();
            C1462200o2p c1462200o2pLIZ3 = C1461930o2O.LIZ();
            if (c1462200o2pLIZ3 != null && (interfaceC1162704ZyZk13 = c1462200o2pLIZ3.Zk1()) != null && (value3 = interfaceC1162704ZyZk13.getValue()) != null && (shelfMicroAppInfo2 = value3.a) != null) {
                str2 = shelfMicroAppInfo2.a;
            }
            if (Intrinsics.areEqual(str2, id)) {
                return true;
            }
            return false;
        }
        if (this.LIZ.contains(id)) {
            return true;
        }
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ4 = C1461930o2O.LIZ();
        if (c1462200o2pLIZ4 != null && (interfaceC1162704ZyZk12 = c1462200o2pLIZ4.Zk1()) != null && (value2 = interfaceC1162704ZyZk12.getValue()) != null && (shelfMicroAppInfo = value2.a) != null) {
            str2 = shelfMicroAppInfo.a;
        }
        if (Intrinsics.areEqual(str2, id) && ((c1462200o2pLIZ = C1461930o2O.LIZ()) == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || !value.LJ())) {
            return true;
        }
        return false;
    }
}
