package X;

import Y.AComparatorS72S0000000_19;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.response.RoomInfo;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.utils.LiveRoomRedirectInfo;
import com.bytedance.android.livesdk.livecommerce.room.utils.LiveRoomRedirectPriority;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import dagger.internal.Preconditions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OV6, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OV6 extends C0OXR {
    public static final /* synthetic */ int h = 0;
    public InterfaceC621790OKg c;
    public final C0OTQ d;
    public final Map<String, Long> e;
    public RoomInfo f;
    public volatile LiveRoomRedirectInfo g;

    public final InterfaceC621790OKg LJJIJLIJ() {
        return this.c;
    }

    public final C0OTQ LJJIL() {
        return this.d;
    }

    public final Map<String, Long> LJJJ() {
        return this.e;
    }

    public final LiveRoomRedirectInfo LJJJJ() {
        return this.g;
    }

    public final RoomInfo LJJJJL() {
        return this.f;
    }

    @JvmStatic
    public static final C0OV6 LJJIJIL() {
        return ControllerCenter.LIZLLL(null, null);
    }

    public final LiveRoomParams LJJJIL() {
        return LJII();
    }

    public final String LJJJJI() {
        return LJJII();
    }

    public final String LJJJJIZL() {
        return LJJIII();
    }

    public final String LJJJJJ() {
        return LJIILIIL();
    }

    public final String LJJJJJL() {
        return LJJIIJZLJL();
    }

    public final boolean LJJL() {
        return LJIIZILJ();
    }

    public final Context LJJIJL() {
        if (!LJIJI()) {
            return null;
        }
        return LJIIIZ();
    }

    public final C0OWP LJJJI() {
        if (!LJIJJLI()) {
            return null;
        }
        return LJIILJJIL();
    }

    public final ECRoomState LJJJJZ() {
        if (!LJJ()) {
            return null;
        }
        return LJJIIZ();
    }

    public final boolean LJJJLZIJ() {
        return LJJIIJ().LJJIIJZLJL().LJLJL();
    }

    public final int LJJJJLI() {
        if (!LJJ()) {
            return 0;
        }
        return LJJIIZ().getItemType();
    }

    public final Map<String, String> LJJJJLL() {
        if (!LJJ()) {
            return new HashMap();
        }
        return LJJIIZ().getReportParams();
    }

    public final Map<String, String> LJJJJZI() {
        if (!LJJ()) {
            return new HashMap();
        }
        ECRoomState eCRoomStateLJJIIZ = LJJIIZ();
        Intrinsics.checkNotNullParameter(eCRoomStateLJJIIZ, "<this>");
        return new LinkedHashMap(eCRoomStateLJJIIZ.getReportParams());
    }

    public final boolean LJJJLIIL() {
        if (LJJ() && LJJIIZ().getExtra().getBoolean("EXTRA_BOOL_ROOM_HAS_COMMERCE")) {
            return true;
        }
        return false;
    }

    public final boolean LJJJLL() {
        if (!LJJ()) {
            return false;
        }
        return LJJIIZ().isFollowed();
    }

    public final boolean LJJJZ() {
        if (!LJJ()) {
            return false;
        }
        return LJJIIZ().isLogin();
    }

    public final String LJJIZ() {
        long jLJJJJZI = LJJIIJ().LJJIIJZLJL().LJJJJZI();
        if (jLJJJJZI > 0) {
            TransmitHandler transmitHandler = C0OP7.LIZ;
            return String.valueOf(SystemClock.elapsedRealtime() - jLJJJJZI);
        }
        return "0";
    }

    public final void LJJLIIIIJ(InterfaceC621790OKg interfaceC621790OKg) {
        this.c = interfaceC621790OKg;
    }

    public final void LJJLIIIJ(RoomInfo roomInfo) {
        this.f = roomInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OV6(InterfaceC625260OXp roomResources) {
        super(roomResources);
        Intrinsics.checkNotNullParameter(roomResources, "roomResources");
        this.d = new C0OTQ();
        this.e = new LinkedHashMap();
        C0OWM c0owmLIZ = C2400341Ir7.LIZ();
        Intrinsics.checkNotNullExpressionValue(c0owmLIZ, "create(...)");
        c0owmLIZ.LJII.LIZ.getClass();
        InterfaceC621790OKg interfaceC621790OKg = new InterfaceC621790OKg() { // from class: X.0Ur9
            public final Map<String, C789410UrA> LIZ = new LinkedHashMap();
            public final Map<String, C789410UrA> LIZIZ = new LinkedHashMap();
            public String LIZJ = "";
            public int LIZLLL;

            @Override // X.InterfaceC621790OKg
            public final void LJII() {
            }

            @Override // X.InterfaceC621790OKg
            public final void setRoomId(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
            }

            @Override // X.InterfaceC621790OKg
            public final String LJIIIIZZ() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC621790OKg
            public final void LIZLLL(boolean z) {
                this.LIZLLL = z ? 1 : 0;
            }

            @Override // X.InterfaceC621790OKg
            public final void LIZIZ(String str) {
                if (!AnchorV3ParamKt.isNotNullOrEmpty(str) || Intrinsics.areEqual(str, "0") || str == null) {
                    str = "";
                }
                this.LIZJ = str;
            }

            @Override // X.InterfaceC621790OKg
            public final void LIZJ(String str) {
                if (str != null && str.length() != 0) {
                    Map<String, C789410UrA> map = this.LIZIZ;
                    C789410UrA c789410UrA = (C789410UrA) ((LinkedHashMap) map).get(str);
                    if (c789410UrA == null) {
                        c789410UrA = new C789410UrA();
                    }
                    c789410UrA.LJIIIIZZ(str);
                    c789410UrA.LJIIJ(1);
                    c789410UrA.LJIIIZ(c789410UrA.LJ() + 1);
                    map.put(str, c789410UrA);
                }
            }

            @Override // X.InterfaceC621790OKg
            public final List<String> LJ(int i) {
                List list = CollectionsKt___CollectionsKt.toList(((LinkedHashMap) this.LIZIZ).values());
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C789410UrA) it.next()).LIZLLL());
                }
                return CollectionsKt___CollectionsKt.take(arrayList, i);
            }

            @Override // X.InterfaceC621790OKg
            public final void LJFF(String str) {
                if (str != null && str.length() != 0) {
                    Map<String, C789410UrA> map = this.LIZ;
                    C789410UrA c789410UrA = (C789410UrA) ((LinkedHashMap) map).get(str);
                    if (c789410UrA == null) {
                        c789410UrA = new C789410UrA();
                    }
                    c789410UrA.LJIIJ(0);
                    c789410UrA.LJI();
                    c789410UrA.LJFF(c789410UrA.LIZ() + 1);
                    c789410UrA.LJII(System.currentTimeMillis());
                    c789410UrA.LJIIIIZZ(str);
                    map.put(str, c789410UrA);
                }
            }

            @Override // X.InterfaceC621790OKg
            public final JSONObject LJI(int i) throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("live_explain_product", this.LIZJ);
                    jSONObject.put("live_is_shopping", this.LIZLLL);
                    jSONObject.put("live_show_products", LJ(i));
                    jSONObject.put("live_click_products", LIZ(i, null));
                    return jSONObject;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.liv206", "gdfootpag", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                    return null;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable] */
            /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
            @Override // X.InterfaceC621790OKg
            public final List<String> LIZ(int i, Integer num) {
                ?? list;
                if (num != null) {
                    Collection collectionValues = ((LinkedHashMap) this.LIZ).values();
                    list = new ArrayList();
                    for (Object obj : collectionValues) {
                        if (((C789410UrA) obj).LIZIZ() == num.intValue()) {
                            list.add(obj);
                        }
                    }
                } else {
                    list = CollectionsKt___CollectionsKt.toList(((LinkedHashMap) this.LIZ).values());
                }
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS72S0000000_19(8));
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
                Iterator it = listSortedWith.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C789410UrA) it.next()).LIZLLL());
                }
                return CollectionsKt___CollectionsKt.takeLast(arrayList, i);
            }
        };
        Preconditions.checkNotNullFromProvides(interfaceC621790OKg);
        LJJLIIIIJ(interfaceC621790OKg);
    }

    public final void LJJLIIIJILLIZJL(C2575009wH message) {
        Intrinsics.checkNotNullParameter(message, "message");
        int i = message.b;
        RoomInfo roomInfoCopy = null;
        if (i != 1) {
            if (i == 2) {
                RoomInfo roomInfo = this.f;
                if (roomInfo != null) {
                    roomInfoCopy = roomInfo.copy(null);
                }
                this.f = roomInfoCopy;
                return;
            }
            return;
        }
        RoomInfo roomInfo2 = this.f;
        if (roomInfo2 != null) {
            roomInfoCopy = roomInfo2.copy(message.d);
        }
        this.f = roomInfoCopy;
    }

    @JvmStatic
    public static final C0OV6 LJJLI(String str, String str2) {
        return ControllerCenter.LIZLLL(str, str2);
    }

    public final void LJJLIIIJJI(Map<String, String> map, LiveRoomRedirectPriority priority, long j) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(priority, "priority");
        this.g = new LiveRoomRedirectInfo(MapsKt__MapsKt.toMap(map), priority, j);
    }
}
