package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonClickType;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonName;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.payment.trackevent.CeWatchStatus;
import com.ss.android.ugc.aweme.payment.trackevent.FeedBottomRightButtonStatus;
import com.ss.ugc.aweme.PreviewConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u0T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691380u0T {
    public static final C03O8 LJII(Aweme aweme, FeedParam feedParam, final boolean z, final FeedBottomRightButtonStatus buttonStatus) {
        Intrinsics.checkNotNullParameter(buttonStatus, "buttonStatus");
        C03O8 c03o8 = new C03O8();
        c03o8.LIZ(new C1691120u03("PlayletRightBottomVIPPresenter", feedParam, aweme));
        c03o8.LIZ(new C1692870u2s(aweme, "PlayletRightBottomVIPPresenter"));
        c03o8.LIZ(new C03O2(z, buttonStatus) { // from class: X.0u0V
            public final boolean LIZJ;
            public final FeedBottomRightButtonStatus LIZLLL;

            @Override // X.C03O2
            public final Map<String, String> LIZIZ() {
                String str;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (this.LIZJ) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                linkedHashMap.put("is_vmember", str);
                linkedHashMap.put("button_status", this.LIZLLL.getValue());
                return linkedHashMap;
            }

            {
                Intrinsics.checkNotNullParameter(buttonStatus, "buttonStatus");
                C03O3[] c03o3Arr = new C03O3[3];
                c03o3Arr[0] = new C03O5(SetsKt__SetsKt.setOf((Object[]) new String[]{"is_vmember", "button_status"}));
                c03o3Arr[1] = new C03O4("is_vmember", SetsKt__SetsKt.setOf((Object[]) new String[]{"0", ProfileManager.VERSION}));
                FeedBottomRightButtonStatus[] feedBottomRightButtonStatusArrValues = FeedBottomRightButtonStatus.values();
                ArrayList arrayList = new ArrayList(feedBottomRightButtonStatusArrValues.length);
                for (FeedBottomRightButtonStatus feedBottomRightButtonStatus : feedBottomRightButtonStatusArrValues) {
                    arrayList.add(feedBottomRightButtonStatus.getValue());
                }
                c03o3Arr[2] = new C03O4("button_status", CollectionsKt___CollectionsKt.toSet(arrayList));
                super("PlayletRightBottomVIPPresenter", CollectionsKt__CollectionsKt.listOf((Object[]) c03o3Arr));
                this.LIZJ = z;
                this.LIZLLL = buttonStatus;
            }
        });
        c03o8.LIZ(new C1691490u0e(feedParam, "PlayletRightBottomVIPPresenter"));
        c03o8.LIZ(new C8206032j("PlayletRightBottomVIPPresenter", feedParam, aweme));
        return c03o8;
    }

    public static C03O8 LIZJ(Aweme aweme, FeedParam feedParam, final CeButtonName buttonName, final CeWatchStatus ceWatchStatus) {
        Intrinsics.checkNotNullParameter(buttonName, "buttonName");
        final String str = "SeriesPlayAheadBottomActionAbility";
        C03O8 c03o8 = new C03O8();
        c03o8.LIZ(new C1691120u03("SeriesPlayAheadBottomActionAbility", feedParam, aweme));
        c03o8.LIZ(new C1692870u2s(aweme, "SeriesPlayAheadBottomActionAbility"));
        c03o8.LIZ(new C1692920u2x(aweme, "SeriesPlayAheadBottomActionAbility"));
        c03o8.LIZ(new C03O2(str, buttonName, ceWatchStatus) { // from class: X.0u04
            public final CeButtonName LIZJ;
            public final CeWatchStatus LIZLLL;

            @Override // X.C03O2
            public final Map<String, String> LIZIZ() {
                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ce_button_name", this.LIZJ.getValue()));
                CeWatchStatus ceWatchStatus2 = this.LIZLLL;
                if (ceWatchStatus2 != null) {
                    mapMutableMapOf.put("ce_watch_status", ceWatchStatus2.getValue());
                }
                return mapMutableMapOf;
            }

            {
                Intrinsics.checkNotNullParameter(str, "scene");
                Intrinsics.checkNotNullParameter(buttonName, "buttonName");
                C03O3[] c03o3Arr = new C03O3[2];
                c03o3Arr[0] = new C03O5(SetsKt__SetsJVMKt.setOf("ce_button_name"));
                CeButtonName[] ceButtonNameArrValues = CeButtonName.values();
                ArrayList arrayList = new ArrayList(ceButtonNameArrValues.length);
                for (CeButtonName ceButtonName : ceButtonNameArrValues) {
                    arrayList.add(ceButtonName.getValue());
                }
                c03o3Arr[1] = new C03O4("ce_button_name", CollectionsKt___CollectionsKt.toSet(arrayList));
                super(str, CollectionsKt__CollectionsKt.listOf((Object[]) c03o3Arr));
                this.LIZJ = buttonName;
                this.LIZLLL = ceWatchStatus;
            }
        });
        c03o8.LIZ(new C8203032g("SeriesPlayAheadBottomActionAbility"));
        c03o8.LIZ(new C1691490u0e(feedParam, "SeriesPlayAheadBottomActionAbility"));
        c03o8.LIZ(new C8206032j("SeriesPlayAheadBottomActionAbility", feedParam, aweme));
        return c03o8;
    }

    public static C03O8 LJ(Aweme aweme, FeedParam feedParam, final TicketEntrance ticketEntrance, final String scene) {
        Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C03O8 c03o8 = new C03O8();
        c03o8.LIZ(new C1691120u03(scene, feedParam, aweme));
        c03o8.LIZ(new C03O2(scene, ticketEntrance) { // from class: X.0u0W
            public final TicketEntrance LIZJ;

            @Override // X.C03O2
            public final Map<String, String> LIZIZ() {
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ticket_entrance", this.LIZJ.getType()));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(scene, CollectionsKt__CollectionsKt.emptyList());
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
                this.LIZJ = ticketEntrance;
            }
        });
        c03o8.LIZ(new C1692870u2s(aweme, scene));
        c03o8.LIZ(new C1692920u2x(aweme, scene));
        c03o8.LIZ(new C8203032g(scene));
        c03o8.LIZ(new C1691490u0e(feedParam, scene));
        c03o8.LIZ(new C8206032j(scene, feedParam, aweme));
        return c03o8;
    }

    public static C03O8 LJFF(Aweme aweme, FeedParam feedParam, final CePaidEntrance paidEntrance, final String scene) {
        Intrinsics.checkNotNullParameter(paidEntrance, "paidEntrance");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C03O8 c03o8 = new C03O8();
        c03o8.LIZ(new C1691120u03(scene, feedParam, aweme));
        c03o8.LIZ(new C03O2(scene, paidEntrance) { // from class: X.0u05
            public final CePaidEntrance LIZJ;

            @Override // X.C03O2
            public final Map<String, String> LIZIZ() {
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ce_paid_entrance", this.LIZJ.getValue()));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(scene, CollectionsKt__CollectionsKt.listOf((Object[]) new C03O3[]{new C03O5(SetsKt__SetsJVMKt.setOf("ce_paid_entrance")), new C03O4("ce_paid_entrance", SetsKt__SetsKt.setOf((Object[]) new String[]{CePaidEntrance.BACKGROUND_FREE.getValue(), CePaidEntrance.FEED_FREEBTN.getValue()}))}));
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(paidEntrance, "paidEntrance");
                this.LIZJ = paidEntrance;
            }
        });
        c03o8.LIZ(new C1692870u2s(aweme, scene));
        c03o8.LIZ(new C1692920u2x(aweme, scene));
        c03o8.LIZ(new C8203032g(scene));
        c03o8.LIZ(new C1691490u0e(feedParam, scene));
        c03o8.LIZ(new C8206032j(scene, feedParam, aweme));
        return c03o8;
    }

    public static C03O8 LIZ(Aweme aweme, FeedParam feedParam, CeButtonClickType clickType, C1691350u0Q buttonInfo, String scene) {
        Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C03O8 c03o8 = new C03O8();
        c03o8.LIZ(new C1692920u2x(aweme, scene));
        c03o8.LIZ(new C1691370u0S(scene, buttonInfo, clickType));
        c03o8.LIZ(new C1692870u2s(aweme, scene));
        c03o8.LIZ(new C1691120u03(scene, feedParam, aweme));
        c03o8.LIZ(new C1691490u0e(feedParam, scene));
        c03o8.LIZ(new C8206032j(scene, feedParam, aweme));
        return c03o8;
    }

    public static C03O8 LJI(final Aweme aweme, final FeedParam feedParam, boolean z, final String scene, C1689110two c1689110two, int i) {
        C03O2 c1691120u03;
        if ((i & 1) != 0) {
            aweme = null;
        }
        if ((i & 2) != 0) {
            feedParam = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            scene = "";
        }
        if ((i & 16) != 0) {
            c1689110two = null;
        }
        Intrinsics.checkNotNullParameter(scene, "scene");
        C03O8 c03o8 = new C03O8();
        if (z) {
            c1691120u03 = new C1691110u02(scene, c1689110two);
        } else {
            c1691120u03 = new C1691120u03(scene, feedParam, aweme);
        }
        c03o8.LIZ(c1691120u03);
        c03o8.LIZ(new C1692870u2s(aweme, scene));
        c03o8.LIZ(new C1692920u2x(aweme, scene));
        c03o8.LIZ(new C03O2(scene, feedParam, aweme) { // from class: X.0u0Y
            public final Aweme LIZJ;
            public final FeedParam LIZLLL;

            public final long LIZLLL() {
                PreviewConfig previewConfigLIZIZ;
                Aweme aweme2 = this.LIZJ;
                if (aweme2 != null && (previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme2)) != null) {
                    return previewConfigLIZIZ.endTime;
                }
                return -1L;
            }

            public final long LJ() {
                PreviewConfig previewConfigLIZIZ;
                Aweme aweme2 = this.LIZJ;
                if (aweme2 != null && (previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme2)) != null) {
                    return previewConfigLIZIZ.startTime;
                }
                return -2L;
            }

            /* JADX WARN: Removed duplicated region for block: B:61:0x012f  */
            @Override // X.C03O2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> LIZIZ() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 479
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1691430u0Y.LIZIZ():java.util.Map");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(scene, CollectionsKt__CollectionsKt.emptyList());
                Intrinsics.checkNotNullParameter(scene, "scene");
                this.LIZJ = aweme;
                this.LIZLLL = feedParam;
            }
        });
        c03o8.LIZ(new C1691490u0e(feedParam, scene));
        c03o8.LIZ(new C1691480u0d(scene, feedParam, aweme));
        return c03o8;
    }

    public static C03O8 LJIIIZ(Aweme aweme, FeedParam feedParam, boolean z, String scene, C1689110two c1689110two, int i) {
        C03O2 c1691120u03;
        if ((i & 1) != 0) {
            aweme = null;
        }
        if ((i & 2) != 0) {
            feedParam = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            scene = "";
        }
        if ((i & 16) != 0) {
            c1689110two = null;
        }
        Intrinsics.checkNotNullParameter(scene, "scene");
        C03O8 c03o8 = new C03O8();
        if (z) {
            c1691120u03 = new C1691110u02(scene, c1689110two);
        } else {
            c1691120u03 = new C1691120u03(scene, feedParam, aweme);
        }
        c03o8.LIZ(c1691120u03);
        c03o8.LIZ(new C1692870u2s(aweme, scene));
        c03o8.LIZ(new C8203032g(scene));
        c03o8.LIZ(new C1692920u2x(aweme, scene));
        c03o8.LIZ(new C1692960u31(scene, aweme));
        return c03o8;
    }

    public static C03O8 LIZLLL(Aweme aweme, FeedParam feedParam, boolean z, C1691350u0Q buttonInfo, String scene, C1689110two c1689110two, int i) {
        C03O2 c1691120u03;
        if ((i & 1) != 0) {
            aweme = null;
        }
        if ((i & 2) != 0) {
            feedParam = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            scene = "";
        }
        if ((i & 32) != 0) {
            c1689110two = null;
        }
        Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C03O8 c03o8 = new C03O8();
        if (z) {
            c1691120u03 = new C1691110u02(scene, c1689110two);
        } else {
            c1691120u03 = new C1691120u03(scene, feedParam, aweme);
        }
        c03o8.LIZ(c1691120u03);
        c03o8.LIZ(new C1692870u2s(aweme, scene));
        c03o8.LIZ(new C1692920u2x(aweme, scene));
        c03o8.LIZ(new C1691360u0R(scene, buttonInfo));
        c03o8.LIZ(new C8203032g(scene));
        c03o8.LIZ(new C1691490u0e(feedParam, scene));
        c03o8.LIZ(new C8206032j(scene, feedParam, aweme));
        return c03o8;
    }

    public static C03O8 LJIIIIZZ(Aweme aweme, FeedParam feedParam, boolean z, C1691350u0Q buttonInfo, String scene, C1689110two c1689110two, int i) {
        C03O2 c1691120u03;
        if ((i & 1) != 0) {
            aweme = null;
        }
        if ((i & 2) != 0) {
            feedParam = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            scene = "";
        }
        if ((i & 32) != 0) {
            c1689110two = null;
        }
        Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C03O8 c03o8 = new C03O8();
        if (z) {
            c1691120u03 = new C1691110u02(scene, c1689110two);
        } else {
            c1691120u03 = new C1691120u03(scene, feedParam, aweme);
        }
        c03o8.LIZ(c1691120u03);
        c03o8.LIZ(new C1692870u2s(aweme, scene));
        c03o8.LIZ(new C1691360u0R(scene, buttonInfo));
        c03o8.LIZ(new C8203032g(scene));
        c03o8.LIZ(new C1692920u2x(aweme, scene));
        c03o8.LIZ(new C1692960u31(scene, aweme));
        return c03o8;
    }

    public static C03O8 LJIIJ(Aweme aweme, FeedParam feedParam, boolean z, C1691350u0Q buttonInfo, String scene, C1689110two c1689110two, int i) {
        C03O2 c1691120u03;
        if ((i & 1) != 0) {
            aweme = null;
        }
        if ((i & 2) != 0) {
            feedParam = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            scene = "";
        }
        if ((i & 32) != 0) {
            c1689110two = null;
        }
        Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C03O8 c03o8 = new C03O8();
        if (z) {
            c1691120u03 = new C1691110u02(scene, c1689110two);
        } else {
            c1691120u03 = new C1691120u03(scene, feedParam, aweme);
        }
        c03o8.LIZ(c1691120u03);
        c03o8.LIZ(new C1692870u2s(aweme, scene));
        c03o8.LIZ(new C1691360u0R(scene, buttonInfo));
        c03o8.LIZ(new C8203032g(scene));
        c03o8.LIZ(new C1691490u0e(feedParam, scene));
        c03o8.LIZ(new C8206032j(scene, feedParam, aweme));
        return c03o8;
    }

    public static C03O8 LIZIZ(int i, Aweme aweme, FeedParam feedParam, CeButtonClickType clickType, C1691350u0Q buttonInfo, C1689110two c1689110two, String scene, boolean z) {
        C03O2 c1691120u03;
        if ((i & 1) != 0) {
            aweme = null;
        }
        if ((i & 2) != 0) {
            feedParam = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            scene = "";
        }
        if ((i & 64) != 0) {
            c1689110two = null;
        }
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C03O8 c03o8 = new C03O8();
        if (z) {
            c1691120u03 = new C1691110u02(scene, c1689110two);
        } else {
            c1691120u03 = new C1691120u03(scene, feedParam, aweme);
        }
        c03o8.LIZ(c1691120u03);
        c03o8.LIZ(new C1692870u2s(aweme, scene));
        c03o8.LIZ(new C1692920u2x(aweme, scene));
        c03o8.LIZ(new C1691370u0S(scene, buttonInfo, clickType));
        c03o8.LIZ(new C8203032g(scene));
        c03o8.LIZ(new C1691490u0e(feedParam, scene));
        c03o8.LIZ(new C8206032j(scene, feedParam, aweme));
        return c03o8;
    }
}
