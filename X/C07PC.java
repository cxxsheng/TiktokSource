package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.ISubscribe;
import com.bytedance.android.live.commonui.LIVE_PAID_SCOPE_LAZY_INIT;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.PaidScopeUtil$createLiveFragmentScope$scope$1$1$scopeDataContext$1;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07PC, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07PC {
    public static final LinkedHashMap<String, IPaidScope> LIZ;
    public static final Map<String, IPaidScope> LIZIZ;
    public static IPaidScope LIZJ;
    public static long LIZLLL;

    static {
        VSScopeUtil.INSTANCE.getClass();
        LIZ = new LinkedHashMap<>();
        LIZIZ = new LinkedHashMap();
    }

    public static C07PA LJII() {
        C07PA c07pa;
        IPaidScope iPaidScope = LIZJ;
        if (iPaidScope != null) {
            ScopeManager.LIZ.getClass();
            c07pa = (C07PA) ScopeManager.LJFF(iPaidScope, C07PA.class);
        } else {
            c07pa = null;
        }
        if (c07pa != null) {
            ALogger.v("PaidScopeUtil", new InterfaceC212618182j() { // from class: X.07PD
                @Override // X.InterfaceC212618182j
                public final String generate() {
                    Integer numValueOf;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getPaidManagerService no param return active scope:");
                    IPaidScope iPaidScope2 = C07PC.LIZJ;
                    if (iPaidScope2 != null) {
                        numValueOf = Integer.valueOf(iPaidScope2.getFragmentHashCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    return StringBuilderCache.release(sb);
                }
            });
            return c07pa;
        }
        if (!C07NO.LIZ.getValue().booleanValue()) {
            ALogger.d("PaidScopeUtil", "getPaidManagerService return default service");
        }
        return LJI(null);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.07NP] */
    public static C07NP LJI(final IRoom iRoom) {
        Long lValueOf;
        if (!C07NO.LIZ.getValue().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("defaultService init roomid:");
            if (iRoom != null) {
                lValueOf = Long.valueOf(iRoom.getId());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            ALogger.d("PaidScopeUtil", StringBuilderCache.release(sb));
        }
        return new C07PA(iRoom) { // from class: X.07NP
            public final IRoom a;

            @Override // X.C07PA
            public final boolean Ag() {
                return false;
            }

            @Override // X.C07PA
            public final void Cg(IRoom iRoom2, InterfaceC1732806jj error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // X.C07PA
            public final boolean Dg(PaidSceneEnum scene, List<? extends PaidSceneEnum> list) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                return true;
            }

            @Override // X.C07PA
            public final void Eg() {
            }

            @Override // X.C07PA
            public final long Fg(long j, boolean z) {
                return 0L;
            }

            @Override // X.C07PA
            public final boolean Gg(PaidSceneEnum scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                return false;
            }

            @Override // X.C07PA
            public final boolean Hg(PaidSceneEnum scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                return true;
            }

            @Override // X.C07PA
            public final void Ig(Map<String, String> map) {
            }

            @Override // X.C07PA
            public final String Jg(PaidSceneEnum scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                return "";
            }

            @Override // X.C07PA
            public final <T extends InterfaceC16035069m> T Kg(Class<? extends InterfaceC16035069m> clazz) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                return null;
            }

            @Override // X.C07PA
            public final void LIZ(String str, Function0<Unit> onSuccess) {
                Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            }

            @Override // X.C07PA
            public final void LIZIZ(IRoom iRoom2, EnterExtra enterExtra) {
                Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
            }

            @Override // X.C07PA
            public final void LIZLLL(PaidSceneViewEntry scene, boolean z) {
                Intrinsics.checkNotNullParameter(scene, "scene");
            }

            @Override // X.C07PA
            public final void LLIFFJFJJ(Function0<Unit> action) {
                Intrinsics.checkNotNullParameter(action, "action");
            }

            @Override // X.C07PA
            public final void Lg(Class<? extends InterfaceC16035069m> clazz, InterfaceC16035069m interfaceC16035069m) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
            }

            @Override // X.C07PA
            public final <T extends InterfaceC1910407Tn> T Pg(PaidSceneEnum scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                return null;
            }

            @Override // X.C07PA
            public final C07PH Rg() {
                return null;
            }

            @Override // X.C07PA
            public final void Ze(long j) {
            }

            @Override // X.C07PA
            public final boolean hg(PaidInteractEntry entry) {
                Intrinsics.checkNotNullParameter(entry, "entry");
                return true;
            }

            @Override // X.C07PA
            public final boolean isDefault() {
                return true;
            }

            @Override // X.C07PA
            public final boolean isPaidCamera() {
                return false;
            }

            @Override // X.C07PA
            public final boolean isPaidReplay() {
                return false;
            }

            @Override // X.C07PA
            public final int jg(PaidSceneEnum sceneEnum) {
                Intrinsics.checkNotNullParameter(sceneEnum, "sceneEnum");
                return -1;
            }

            @Override // X.C07PA
            public final void kg(C1912007Ud listener, Room room) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // X.C07PA
            public final C1876507Gm lg() {
                return null;
            }

            @Override // X.C07PA
            public final void logTempMaskShow() {
            }

            @Override // X.C07PA
            public final boolean mg(PaidSceneEnum scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                return false;
            }

            @Override // X.C07PA
            public final InterfaceC1162204Zt<PaidSceneState> ng(PaidSceneEnum scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                return null;
            }

            @Override // X.C07PA
            public final void og(boolean z) {
            }

            @Override // X.C07PA
            public final String pg(PaidSceneEnum scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                return null;
            }

            @Override // X.C07PA
            public final void qg(Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(extra, "extra");
            }

            @Override // X.C07PA
            public final C07U5 rg(PaidSceneEnum scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                return null;
            }

            @Override // X.C07PA
            public final boolean sg() {
                return false;
            }

            @Override // X.C07PA
            public final boolean ug() {
                return false;
            }

            @Override // X.C07PA
            public final void vg(Function0 onSuccess) {
                Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            }

            @Override // X.C07PA
            public final boolean wg(long j) {
                return true;
            }

            @Override // X.C07PA
            public final String xg(PaidSceneEnum scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                return null;
            }

            @Override // X.C07PA
            public final void yg(PaidSceneEnum scene, Map<String, String> map, boolean z, Episode episode) {
                Intrinsics.checkNotNullParameter(scene, "scene");
            }

            @Override // X.C07PA
            public final void zg(boolean z) {
            }

            @Override // X.C07PA
            public final PaidSceneViewEntry getPaidSceneViewEntry() {
                return PaidSceneViewEntry.UNKNOWN;
            }

            @Override // X.C07PA
            public final Map<PaidSceneEnum, InterfaceC1910407Tn> Bg() {
                return new LinkedHashMap();
            }

            @Override // X.C07PA
            public final Map<PaidSceneEnum, InterfaceC1910407Tn> Og() {
                return new LinkedHashMap();
            }

            @Override // X.C07PA
            public final boolean ch() {
                IRoom iRoom2 = this.a;
                if (iRoom2 == null || !iRoom2.isPaidRoom()) {
                    return false;
                }
                return true;
            }

            @Override // X.C07PA
            public final C07P7 LIZJ() {
                C07P7 c07p7PaidLiveUtils;
                InterfaceC18559078o interfaceC18559078o = (InterfaceC18559078o) ServiceManager.getService(InterfaceC18559078o.class);
                if (interfaceC18559078o == null || (c07p7PaidLiveUtils = interfaceC18559078o.paidLiveUtils()) == null) {
                    return new C07H3();
                }
                return c07p7PaidLiveUtils;
            }

            {
                this.a = iRoom;
            }

            @Override // X.C07PA
            public final Map<String, String> Ng(PaidSceneEnum scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                return new LinkedHashMap();
            }

            @Override // X.C07PA
            public final Map<String, String> Qg(PaidSceneEnum scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                return new LinkedHashMap();
            }
        };
    }

    public static boolean LIZ(Room room) {
        IBaseUser owner;
        ISubscribe subscribe;
        boolean z;
        boolean z2;
        IBaseUser owner2;
        ISubscribe subscribe2;
        IEpisodeExtraInfo episodeExtra;
        Map<String, C2556109tE> privilegeInfo;
        IVSCameraInfo priorityCameraInfo;
        if (LIVE_PAID_SCOPE_LAZY_INIT.INSTANCE.getValue().booleanValue()) {
            if (room == null) {
                return false;
            }
            if (C07PF.LIZ.getValue().booleanValue()) {
                IEpisodeExtraInfo episodeExtra2 = room.getEpisodeExtra();
                if (episodeExtra2 != null && (priorityCameraInfo = episodeExtra2.getPriorityCameraInfo()) != null && priorityCameraInfo.isPaidCamera()) {
                    z = true;
                } else {
                    z = false;
                }
                IEpisodeExtraInfo episodeExtra3 = room.getEpisodeExtra();
                if (episodeExtra3 != null && episodeExtra3.getPriorityCameraInfo() != null && (episodeExtra = room.getEpisodeExtra()) != null && (privilegeInfo = episodeExtra.getPrivilegeInfo()) != null && privilegeInfo.get("6") != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z || z2 || room.isPaidRoom() || room.isPaidSubscribeRoom() || ((owner2 = room.getOwner()) != null && (subscribe2 = owner2.getSubscribe()) != null && subscribe2.getOpen() == 1)) {
                    return true;
                }
                return false;
            }
            if (!room.isPaidRoom() && !room.isPaidSubscribeRoom() && ((owner = room.getOwner()) == null || (subscribe = owner.getSubscribe()) == null || subscribe.getOpen() != 1)) {
                return false;
            }
        }
        return true;
    }

    public static boolean LIZIZ(IRoom iRoom) {
        boolean z;
        boolean z2;
        ISubscribe subscribe;
        Map<String, C2556109tE> privilegeInfo;
        boolean z3 = false;
        if (iRoom == null) {
            ALogger.e("PaidScopeUtil", "canInitPaidScopeInRoom check result = false, room==null");
            return false;
        }
        if (C1732906jk.LIZ(iRoom, "PaidScope")) {
            return false;
        }
        boolean zIsPaidRoom = iRoom.isPaidRoom();
        boolean zIsPaidSubscribeRoom = iRoom.isPaidSubscribeRoom();
        boolean zLIZJ = C1883907Ji.LIZJ(iRoom);
        IEpisodeExtraInfo episodeExtra = iRoom.getEpisodeExtra();
        if (episodeExtra != null && (privilegeInfo = episodeExtra.getPrivilegeInfo()) != null && (!privilegeInfo.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        IBaseUser owner = iRoom.getOwner();
        if (owner != null && (subscribe = owner.getSubscribe()) != null && subscribe.getOpen() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (zIsPaidRoom || zIsPaidSubscribeRoom || zLIZJ || z || z2) {
            z3 = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canInitPaidScopeInRoom check result = ");
        sb.append(z3);
        sb.append(", isPaidRoom=");
        sb.append(zIsPaidRoom);
        sb.append(", isPaidSubscribeRoom=");
        sb.append(zIsPaidSubscribeRoom);
        sb.append(", isPaidCamera=");
        sb.append(zLIZJ);
        sb.append(", isPaidPrivilege=");
        sb.append(z);
        sb.append(",canRoomChangePaidType=");
        sb.append(z2);
        ALogger.i("PaidScopeUtil", StringBuilderCache.release(sb));
        return z3;
    }

    public static boolean LIZJ(int i, long j) {
        return LIZLLL(j, i, PaidSceneViewEntry.IN_ROOM);
    }

    public static void LJIIIZ(IPaidScope scope, PaidSceneViewEntry entry) {
        IPaidScope iPaidScopeRemove;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (entry.isPreview()) {
            Map<String, IPaidScope> map = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(scope.getId());
            sb.append('_');
            sb.append(scope.getPaidSceneViewEntry());
            iPaidScopeRemove = map.remove(StringBuilderCache.release(sb));
        } else {
            LinkedHashMap<String, IPaidScope> linkedHashMap = LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(scope.getId());
            sb2.append('_');
            sb2.append(scope.getFragmentHashCode());
            iPaidScopeRemove = linkedHashMap.remove(StringBuilderCache.release(sb2));
        }
        if (iPaidScopeRemove == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("leaveScopeByInstance id:");
            sb3.append(scope.getId());
            sb3.append(" entry = ");
            sb3.append(scope.getPaidSceneViewEntry().getDesc());
            sb3.append(", has already remove");
            ALogger.e("PaidScopeUtil", StringBuilderCache.release(sb3));
            return;
        }
        if (C21234017wV.LIZIZ(scope)) {
            C21234017wV.LIZJ(scope);
        }
        if (Intrinsics.areEqual(LIZJ, scope)) {
            LIZJ = null;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("leaveScopeByInstance id:");
        sb4.append(scope.getId());
        sb4.append(" entry = ");
        sb4.append(scope.getPaidSceneViewEntry().getDesc());
        sb4.append(", scopeMap:");
        sb4.append(LIZ.size());
        sb4.append(", previewScopeMap:");
        sb4.append(LIZIZ);
        sb4.append(", activeScope=");
        Object obj = LIZJ;
        if (obj == null) {
            obj = "null";
        }
        sb4.append(obj);
        ALogger.e("PaidScopeUtil", StringBuilderCache.release(sb4));
    }

    public static boolean LIZLLL(long j, int i, PaidSceneViewEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (!entry.isInRoom() && !entry.isAnchor()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append('_');
            sb.append(entry);
            String strRelease = StringBuilderCache.release(sb);
            IPaidScope iPaidScope = (IPaidScope) ((LinkedHashMap) LIZIZ).get(strRelease);
            if (iPaidScope == null) {
                return false;
            }
            if (iPaidScope.getFragmentHashCode() != i) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkfragment[preview]:id:");
                sb2.append(strRelease);
                sb2.append(", ");
                sb2.append(i);
                sb2.append(",scope:");
                sb2.append(iPaidScope.getFragmentHashCode());
                sb2.append(" fragment scope与当前fragment不匹配");
                ALogger.e("PaidScopeUtil", StringBuilderCache.release(sb2));
                return false;
            }
            if (!C21234017wV.LIZIZ(iPaidScope)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C21234017wV.LIZ(iPaidScope);
                LIZLLL = System.currentTimeMillis() - jCurrentTimeMillis;
                LIZJ = iPaidScope;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("enter[preview]: id:");
                sb3.append(strRelease);
                sb3.append(", fragmentHash:");
                sb3.append(i);
                sb3.append(", active scope");
                ALogger.e("PaidScopeUtil", StringBuilderCache.release(sb3));
                return true;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("enter[preview]: id:");
            sb4.append(strRelease);
            sb4.append(", fragmentHash:");
            sb4.append(i);
            sb4.append(", has enter,skip");
            ALogger.e("PaidScopeUtil", StringBuilderCache.release(sb4));
            return true;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(j);
        sb5.append('_');
        sb5.append(i);
        IPaidScope iPaidScope2 = LIZ.get(StringBuilderCache.release(sb5));
        if (iPaidScope2 == null) {
            return false;
        }
        if (iPaidScope2.getFragmentHashCode() != i) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("checkfragment[");
            sb6.append(entry);
            sb6.append("]:id:");
            sb6.append(j);
            sb6.append(", ");
            sb6.append(i);
            sb6.append(",scope:");
            sb6.append(iPaidScope2.getFragmentHashCode());
            sb6.append(" fragment scope与当前fragment不匹配");
            ALogger.e("PaidScopeUtil", StringBuilderCache.release(sb6));
            return false;
        }
        if (!C21234017wV.LIZIZ(iPaidScope2)) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C21234017wV.LIZ(iPaidScope2);
            LIZLLL = System.currentTimeMillis() - jCurrentTimeMillis2;
            LIZJ = iPaidScope2;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("enter[");
            sb7.append(entry);
            sb7.append("]: id:");
            sb7.append(j);
            sb7.append(", fragmentHash:");
            sb7.append(i);
            sb7.append(", active scope");
            ALogger.e("PaidScopeUtil", StringBuilderCache.release(sb7));
            return true;
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("enter[");
        sb8.append(entry);
        sb8.append("]: id:");
        sb8.append(j);
        sb8.append(", fragmentHash:");
        sb8.append(i);
        sb8.append(", has enter,skip");
        ALogger.e("PaidScopeUtil", StringBuilderCache.release(sb8));
        return true;
    }

    public static void LJIIIIZZ(long j, int i, PaidSceneViewEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start leaveFragmentScope: id:");
        sb.append(j);
        sb.append(", fragmentHash:");
        sb.append(i);
        sb.append(", entry:");
        sb.append(entry.name());
        ALogger.e("PaidScopeUtil", StringBuilderCache.release(sb));
        String string = null;
        if (!entry.isInRoom() && !entry.isAnchor()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j);
            sb2.append('_');
            sb2.append(entry);
            String strRelease = StringBuilderCache.release(sb2);
            Map<String, IPaidScope> map = LIZIZ;
            IPaidScope iPaidScope = (IPaidScope) ((LinkedHashMap) map).get(strRelease);
            if (iPaidScope != null) {
                if (C21234017wV.LIZIZ(iPaidScope)) {
                    C21234017wV.LIZJ(iPaidScope);
                }
                map.remove(strRelease);
                if (Intrinsics.areEqual(LIZJ, iPaidScope)) {
                    LIZJ = null;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("leaveFragmentScope from previewScopeMap :");
                sb3.append(i);
                sb3.append(",entry = ");
                sb3.append(iPaidScope.getPaidSceneViewEntry().getDesc());
                sb3.append(", currentPreviewScopeMapSize:");
                sb3.append(map.size());
                sb3.append(", active=");
                IPaidScope iPaidScope2 = LIZJ;
                if (iPaidScope2 != null) {
                    string = iPaidScope2.toString();
                }
                sb3.append(string);
                ALogger.e("PaidScopeUtil", StringBuilderCache.release(sb3));
                if (!map.isEmpty()) {
                    StringBuilder sb4 = new StringBuilder("leaveFragmentScope remain id:");
                    ArrayList arrayList = new ArrayList(map.size());
                    Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Map.Entry) it.next()).getKey());
                    }
                    sb4.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
                    ALogger.e("PaidScopeUtil", sb4.toString());
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(j);
        sb5.append('_');
        sb5.append(i);
        String strRelease2 = StringBuilderCache.release(sb5);
        LinkedHashMap<String, IPaidScope> linkedHashMap = LIZ;
        IPaidScope iPaidScope3 = linkedHashMap.get(strRelease2);
        if (iPaidScope3 != null && iPaidScope3.getFragmentHashCode() == i) {
            if (C21234017wV.LIZIZ(iPaidScope3) && iPaidScope3 != null) {
                C21234017wV.LIZJ(iPaidScope3);
            }
            linkedHashMap.remove(strRelease2);
            if (Intrinsics.areEqual(LIZJ, iPaidScope3)) {
                LIZJ = null;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("leaveFragmentScope from scopeMap :");
            sb6.append(i);
            sb6.append(",entry = ");
            sb6.append(iPaidScope3.getPaidSceneViewEntry().getDesc());
            sb6.append(", currentScopeMapSize:");
            sb6.append(linkedHashMap.size());
            sb6.append(", active=");
            IPaidScope iPaidScope4 = LIZJ;
            if (iPaidScope4 != null) {
                string = iPaidScope4.toString();
            }
            sb6.append(string);
            ALogger.e("PaidScopeUtil", StringBuilderCache.release(sb6));
        }
    }

    public static void LJFF(long j, int i, FragmentActivity activity, LifecycleOwner fragmentLifecycle, DataCenter dataCenter, C1640506Ns roomContext, Function0 iPaidLiveBusiness, Function0 playerClient) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragmentLifecycle, "fragmentLifecycle");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(iPaidLiveBusiness, "iPaidLiveBusiness");
        Intrinsics.checkNotNullParameter(playerClient, "playerClient");
        LJ(j, i, activity, fragmentLifecycle, dataCenter, roomContext, iPaidLiveBusiness, playerClient, PaidSceneViewEntry.IN_ROOM);
    }

    public static IPaidScope LJ(long j, int i, final FragmentActivity activity, final LifecycleOwner fragmentLifecycle, final DataCenter dataCenter, final C1640506Ns roomContext, final Function0 iPaidLiveBusiness, final Function0 playerClient, PaidSceneViewEntry entry) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragmentLifecycle, "fragmentLifecycle");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(iPaidLiveBusiness, "iPaidLiveBusiness");
        Intrinsics.checkNotNullParameter(playerClient, "playerClient");
        Intrinsics.checkNotNullParameter(entry, "entry");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create: id:");
        sb.append(j);
        sb.append(", fragmentHash:");
        sb.append(i);
        sb.append(", entry:");
        sb.append(entry.name());
        ALogger.e("PaidScopeUtil", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(j);
        sb2.append('_');
        sb2.append(i);
        String strRelease = StringBuilderCache.release(sb2);
        if (entry.isInRoom() || entry.isAnchor()) {
            LinkedHashMap<String, IPaidScope> linkedHashMap = LIZ;
            if (linkedHashMap.containsKey(strRelease)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("create[in_room]: id:");
                sb3.append(strRelease);
                sb3.append(", duplicated");
                ALogger.e("PaidScopeUtil", StringBuilderCache.release(sb3));
                return linkedHashMap.get(strRelease);
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(j);
        sb4.append('_');
        sb4.append(entry);
        String strRelease2 = StringBuilderCache.release(sb4);
        if (entry.isPreview()) {
            Map<String, IPaidScope> map = LIZIZ;
            if (map.containsKey(strRelease2)) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("create[preview]: id:");
                sb5.append(strRelease2);
                sb5.append(", duplicated");
                ALogger.e("PaidScopeUtil", StringBuilderCache.release(sb5));
                return (IPaidScope) ((LinkedHashMap) map).get(strRelease2);
            }
        }
        ScopeManager.LIZ.getClass();
        IPaidScope.__ScopeImpl __scopeimpl = new IPaidScope.__ScopeImpl(ScopeManager.LJ);
        __scopeimpl.setFragmentHashCode(i);
        __scopeimpl.setId(j);
        __scopeimpl.setPaidSceneViewEntry(entry);
        __scopeimpl.setPaidScopeDataProvider(new C07PO(fragmentLifecycle, activity, dataCenter, roomContext, iPaidLiveBusiness, playerClient) { // from class: X.07PN
            public final LifecycleOwner LIZLLL;
            public final FragmentActivity LJ;
            public final DataCenter LJFF;
            public final Pair<C1876507Gm, Disposable> LJI = C183P.LIZ(PaidScopeUtil$createLiveFragmentScope$scope$1$1$scopeDataContext$1.INSTANCE);
            public final C07OB LJII;
            public final Function0<C07V2> LJIIIIZZ;
            public final Function0<ILivePlayerClient> LJIIIZ;

            @Override // X.C07PT
            public final LifecycleOwner LIZ() {
                return this.LIZLLL;
            }

            @Override // X.C07PT
            public final Pair<C1876507Gm, Disposable> LIZIZ() {
                return this.LJI;
            }

            @Override // X.C07PT
            public final Function0<C07V2> LIZLLL() {
                return this.LJIIIIZZ;
            }

            @Override // X.C07PT
            public final FragmentActivity getActivityContext() {
                return this.LJ;
            }

            @Override // X.C07PT
            public final DataCenter getDataCenter() {
                return this.LJFF;
            }

            @Override // X.C07PT
            public final Function0<ILivePlayerClient> getPlayerClient() {
                return this.LJIIIZ;
            }

            @Override // X.C07PT
            public final C07OB getRoomContext() {
                return this.LJII;
            }

            {
                this.LIZLLL = fragmentLifecycle;
                this.LJ = activity;
                this.LJFF = dataCenter;
                this.LJII = roomContext;
                this.LJIIIIZZ = iPaidLiveBusiness;
                this.LJIIIZ = playerClient;
            }
        });
        __scopeimpl.__buildScope();
        if (entry.isPreview()) {
            LIZIZ.put(strRelease2, __scopeimpl);
            return __scopeimpl;
        }
        LIZ.put(strRelease, __scopeimpl);
        return __scopeimpl;
    }
}
