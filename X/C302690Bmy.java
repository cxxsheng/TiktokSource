package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bmy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302690Bmy {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZIZ() {
        if (((Boolean) C0Q6W.s2.getValue(null, C0Q6W.LIZ[406])).booleanValue()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ(boolean z) {
        if (z) {
            return ((Boolean) C0Q6W.LLILII.getValue(null, C0Q6W.LIZ[119])).booleanValue();
        }
        return ((Boolean) C0Q6W.LLILIL.getValue(null, C0Q6W.LIZ[120])).booleanValue();
    }

    @JvmStatic
    public static final boolean LIZLLL(DataCenter dataCenter) {
        IRoom iRoom;
        int uiLayout;
        if (dataCenter == null || (iRoom = (IRoom) dataCenter.get("data_room")) == null) {
            return false;
        }
        ILinkInitResult linkInitResult = iRoom.getLinkInitResult();
        if (linkInitResult != null) {
            uiLayout = linkInitResult.getUiLayout();
        } else {
            uiLayout = 0;
        }
        ILinkInitResult linkInitResult2 = iRoom.getLinkInitResult();
        if (linkInitResult2 == null || linkInitResult2.getScene() != 8) {
            return false;
        }
        if (uiLayout != 102 && uiLayout != 103) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJ(DataCenter dataCenter) {
        IRoom iRoom;
        if (dataCenter == null || (iRoom = (IRoom) dataCenter.get("data_room")) == null || !Intrinsics.areEqual(dataCenter.get("data_is_anchor"), Boolean.TRUE) || iRoom.isLiveTypeAudio() || !C0Q6W.LJLJJL()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJFF(DataCenter dataCenter) {
        IRoom iRoom;
        if (dataCenter == null || (iRoom = (IRoom) dataCenter.get("data_room")) == null || !Intrinsics.areEqual(dataCenter.get("data_is_anchor"), Boolean.TRUE) || iRoom.isLiveTypeAudio() || !C0Q6W.LJLJJL()) {
            return false;
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience() && !LIZLLL(dataCenter)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJI(IRoom iRoom) {
        String anchorAbValue;
        if (iRoom == null) {
            iRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        }
        if (iRoom != null) {
            anchorAbValue = iRoom.getAnchorAbValue("linkmic_order_sing_upgrade");
        } else {
            anchorAbValue = null;
        }
        if (!Intrinsics.areEqual(anchorAbValue, ProfileManager.VERSION) && !((Boolean) C668970Q5s.LJLILLLLZI.getValue(null, C668970Q5s.LIZ[79])).booleanValue()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJII(DataCenter dataCenter) {
        IRoom iRoom;
        ILinkInitResult linkInitResult;
        if (!new SSettingKey<Boolean>() { // from class: X.0Bmz
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() || dataCenter == null || (iRoom = (IRoom) dataCenter.get("data_room")) == null || (linkInitResult = iRoom.getLinkInitResult()) == null || linkInitResult.getUiLayout() != 7) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(com.bytedance.android.livesdkapi.depend.model.live.IRoom r6) {
        /*
            java.lang.String r0 = "room"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = X.C0BST.LIZ
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            r5 = 0
            r2 = 1
            if (r0 == 0) goto L6f
            int r1 = r0.getCurrentScene()
            r0 = 4
            if (r1 != r0) goto L6f
            r0 = 1
        L1b:
            r4 = 0
            r3 = 438(0x1b6, float:6.14E-43)
            if (r0 == 0) goto L5c
            kotlin.properties.ReadOnlyProperty r1 = X.C0Q6W.Z2
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C0Q6W.LIZ
            r0 = r0[r3]
            java.lang.Object r0 = r1.getValue(r4, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != r2) goto L4a
            boolean r0 = X.C294890BaO.LJI(r6)
            if (r0 == 0) goto L4b
            X.0BZ6 r0 = X.C297730Bey.h
            r0.getClass()
            X.0BaQ r0 = X.C0BZ6.LIZIZ()
            if (r0 == 0) goto L4b
            boolean r0 = r0.He()
            if (r0 != r2) goto L4b
        L49:
            r5 = 1
        L4a:
            return r5
        L4b:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r0 = X.C0C07.LLILZ
            java.lang.Object r0 = r0.LIZ()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L49
            int r0 = r0.intValue()
            if (r0 == 0) goto L4a
            goto L49
        L5c:
            kotlin.properties.ReadOnlyProperty r1 = X.C0Q6W.Z2
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C0Q6W.LIZ
            r0 = r0[r3]
            java.lang.Object r0 = r1.getValue(r4, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != r2) goto L4a
            goto L49
        L6f:
            r0 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C302690Bmy.LIZ(com.bytedance.android.livesdkapi.depend.model.live.IRoom):boolean");
    }
}
