package com.bytedance.android.gamecp.business.gamedetail.page.root.effect;

import X.C1115860f2D;
import X.C19548811Tn;
import X.C19552811Vb;
import X.C19614611ht;
import X.C19617811iP;
import X.C19617911iQ;
import X.C19619311ie;
import X.C19619511ig;
import X.C19619711ii;
import X.C19619811ij;
import X.C19619911ik;
import X.C19620011il;
import X.C19621011iv;
import X.C19621211ix;
import X.C19622511jA;
import X.C19625711jg;
import X.C19626811jr;
import X.C19634111l2;
import X.C19647911nG;
import X.C19658411ox;
import X.C19658611oz;
import X.C19663611pn;
import X.C19681511sg;
import X.C674010QPc;
import X.InterfaceC19618211iT;
import X.InterfaceC19618411iV;
import com.bytedance.android.gamecp.business.GamePlatformType;
import com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2;
import com.bytedance.android.gamecp.common.model.GameStageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AudienceRootPageTrackEffect extends WidgetEffect {
    public String d;
    public String e;
    public String f;
    public Integer g;
    public String h;
    public String i;
    public Boolean j;
    public String k;
    public Boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f5480m;
    public String n;
    public GamePlatformType o;
    public boolean p;
    public final Lazy q;

    public final C19619511ig LJ() {
        return (C19619511ig) this.q.getValue();
    }

    @Override // com.bytedance.ies.sve_core.WidgetEffect
    public final void LIZJ() {
        Boolean boolValueOf;
        long j;
        String str;
        int type;
        if (this.p) {
            return;
        }
        this.p = true;
        C19647911nG c19647911nG = (C19647911nG) ((InterfaceC19618411iV) useState(C19625711jg.LIZ()).getFirst()).LIZIZ();
        String str2 = null;
        if (c19647911nG != null) {
            boolValueOf = Boolean.valueOf(c19647911nG.LIZIZ);
        } else {
            boolValueOf = null;
        }
        C19619511ig c19619511igLJ = LJ();
        if (c19619511igLJ != null) {
            j = c19619511igLJ.LJII;
        } else {
            j = 0;
        }
        Long lValueOf = Long.valueOf(j);
        C19617911iQ c19617911iQ = new C19617911iQ();
        C19619511ig c19619511igLJ2 = LJ();
        if (c19619511igLJ2 != null) {
            str = c19619511igLJ2.LIZIZ;
        } else {
            str = null;
        }
        c19617911iQ.LIZ = str;
        if (c19619511igLJ2 != null) {
            str2 = c19619511igLJ2.LJIIIIZZ;
        }
        c19617911iQ.LIZIZ = str2;
        C19621011iv c19621011iv = GameStageType.Companion;
        Integer num = this.g;
        c19621011iv.getClass();
        if (C19621011iv.LIZ(num) == GameStageType.RESERVATION) {
            c19617911iQ.LIZJ = "book_page";
        } else {
            c19617911iQ.LIZJ = "download_page";
        }
        Integer num2 = this.g;
        if (num2 != null) {
            type = num2.intValue();
        } else {
            type = GameStageType.DOWNLOAD.getType();
        }
        boolean zAreEqual = Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
        String str3 = this.n;
        if (str3 == null) {
            str3 = "";
        }
        C19617811iP.LIZ(lValueOf, c19617911iQ, type, zAreEqual, str3, this.d, this.o);
    }

    @Override // X.InterfaceC19675411rh
    public final void LIZ(InterfaceC19618211iT action) throws JSONException {
        String strLJIILLIIL;
        String strLJIJI;
        String strLJIJJLI;
        Integer numValueOf;
        String strLJI;
        String strLIZJ;
        Boolean boolLJII;
        String string;
        Boolean boolLIZIZ;
        String strLIZ;
        C19681511sg c19681511sgLJ;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        String string2;
        C19619311ie c19619311ieLIZLLL;
        C19619311ie c19619311ieLIZLLL2;
        C19619711ii c19619711ii;
        Long lLJFF;
        C19619711ii c19619711ii2;
        C19619711ii c19619711ii3;
        C19619711ii c19619711ii4;
        C19681511sg c19681511sgLJ2;
        Long lLJIIIZ;
        C19681511sg c19681511sgLJ3;
        C19681511sg c19681511sgLJ4;
        C19681511sg c19681511sgLJ5;
        String str;
        Boolean boolValueOf;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        Boolean boolValueOf2;
        boolean z;
        Object obj;
        String str10;
        Intrinsics.checkNotNullParameter(action, "action");
        boolean z2 = action instanceof C19620011il;
        String str11 = "0";
        String str12 = ProfileManager.VERSION;
        Long lLJI = null;
        String str13 = null;
        String strReplace$default = null;
        String strReplace$default2 = null;
        lLJI = null;
        String str14 = "";
        if (z2) {
            C19647911nG c19647911nG = (C19647911nG) ((InterfaceC19618411iV) useState(C19625711jg.LIZ()).getFirst()).LIZIZ();
            if (c19647911nG != null) {
                boolValueOf2 = Boolean.valueOf(c19647911nG.LIZIZ);
            } else {
                boolValueOf2 = null;
            }
            String tabId = ((C19620011il) action).LIZ;
            C19621011iv c19621011iv = GameStageType.Companion;
            Integer num = this.g;
            c19621011iv.getClass();
            if (C19621011iv.LIZ(num) != GameStageType.RESERVATION) {
                z = true;
            } else {
                z = false;
            }
            boolean zAreEqual = Intrinsics.areEqual(boolValueOf2, Boolean.TRUE);
            C19619511ig c19619511igLJ = LJ();
            if (c19619511igLJ != null && (str10 = c19619511igLJ.LIZIZ) != null) {
                str14 = str10;
            }
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("promote_detail_tab", tabId);
            pairArr[1] = TuplesKt.to("enter_from", str14);
            if (!zAreEqual) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[2] = TuplesKt.to("is_book", obj);
            if (z) {
                str11 = ProfileManager.VERSION;
            }
            pairArr[3] = TuplesKt.to("online_or_not", str11);
            GameDetailTrackV2.LJII("livesdk_game_promote_user_promote_tab_content_show", MapsKt__MapsKt.mutableMapOf(pairArr), null);
            return;
        }
        if (action instanceof C674010QPc) {
            C19621011iv c19621011iv2 = GameStageType.Companion;
            Integer num2 = this.g;
            c19621011iv2.getClass();
            if (C19619811ij.LIZ[C19621011iv.LIZ(num2).ordinal()] == 1) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            C19647911nG c19647911nG2 = (C19647911nG) ((InterfaceC19618411iV) useState(C19625711jg.LIZ()).getFirst()).LIZIZ();
            if (c19647911nG2 != null) {
                boolValueOf = Boolean.valueOf(c19647911nG2.LIZIZ);
            } else {
                boolValueOf = null;
            }
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(boolValueOf, bool)) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            C19619511ig c19619511igLJ2 = LJ();
            if (c19619511igLJ2 == null || (str3 = c19619511igLJ2.LIZIZ) == null) {
                str3 = "";
            }
            C19619511ig c19619511igLJ3 = LJ();
            if (c19619511igLJ3 == null || (str4 = c19619511igLJ3.LIZJ) == null) {
                str4 = "";
            }
            C19619511ig c19619511igLJ4 = LJ();
            if (c19619511igLJ4 == null || (str5 = c19619511igLJ4.LJIJI) == null) {
                str5 = "";
            }
            String str15 = this.h;
            if (str15 == null) {
                str15 = "";
            }
            String str16 = this.i;
            if (str16 == null) {
                str16 = "";
            }
            C19619511ig c19619511igLJ5 = LJ();
            if (c19619511igLJ5 == null || (str6 = c19619511igLJ5.LJIIIIZZ) == null) {
                str6 = "";
            }
            if (!Intrinsics.areEqual(this.j, bool)) {
                str7 = "0";
            } else {
                str7 = ProfileManager.VERSION;
            }
            String str17 = this.n;
            if (str17 == null) {
                str17 = "";
            }
            String str18 = this.k;
            if (str18 == null) {
                str18 = "";
            }
            if (!Intrinsics.areEqual(this.l, bool)) {
                str12 = "0";
            }
            if (C19621011iv.LIZ(this.g) == GameStageType.RESERVATION) {
                str8 = "book_page";
            } else {
                str8 = "download_page";
            }
            String str19 = this.f5480m;
            if (str19 != null) {
                str14 = str19;
            }
            C19619511ig c19619511igLJ6 = LJ();
            if (c19619511igLJ6 != null) {
                str9 = c19619511igLJ6.LIZLLL;
            } else {
                str9 = null;
            }
            C19619511ig c19619511igLJ7 = LJ();
            if (c19619511igLJ7 != null) {
                str13 = c19619511igLJ7.LJ;
            }
            String str20 = str16;
            String str21 = str15;
            String str22 = str5;
            String str23 = str4;
            String str24 = str3;
            GameDetailTrackV2.LJFF(str24, str23, str22, str21, str20, str6, str7, str17, str18, str12, str, str2, str8, str14, str9, str13, this.e, this.d, this.o, LJ());
            String str25 = this.d;
            String str26 = this.e;
            String str27 = this.f;
            if (!C19548811Tn.LIZJ()) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("game_id", str25);
            linkedHashMap.put("game_name", str26);
            linkedHashMap.put(Constants.PACKAGE_NAME, str27);
            if (C19548811Tn.LIZ != null && (!r0.isEmpty())) {
                Map<String, String> map = C19548811Tn.LIZ;
                Intrinsics.checkNotNull(map);
                linkedHashMap.putAll(map);
            }
            C19552811Vb.LJI("page_show", new String[0], linkedHashMap);
            return;
        }
        if (action instanceof C19658611oz) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("landing_page_new_");
            String str28 = ((C19658611oz) action).LIZ;
            if (str28 != null) {
                strReplace$default = StringsKt__StringsJVMKt.replace$default(str28, "tab_", "", false, 4, (Object) null);
            }
            sb.append(strReplace$default);
            LJFF("othershow", StringBuilderCache.release(sb));
            return;
        }
        if (action instanceof C19658411ox) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("landing_page_new_");
            String str29 = ((C19658411ox) action).LIZ;
            if (str29 != null) {
                strReplace$default2 = StringsKt__StringsJVMKt.replace$default(str29, "tab_", "", false, 4, (Object) null);
            }
            sb2.append(strReplace$default2);
            LJFF("otherclick", StringBuilderCache.release(sb2));
            return;
        }
        if (action instanceof C19619911ik) {
            C19619911ik c19619911ik = (C19619911ik) action;
            LJFF(c19619911ik.LIZ, c19619911ik.LIZIZ);
            return;
        }
        if (!(action instanceof C19621211ix)) {
            return;
        }
        C19621211ix c19621211ix = (C19621211ix) action;
        C19663611pn c19663611pn = c19621211ix.LIZ;
        JSONObject jSONObject = c19621211ix.LIZIZ;
        C19626811jr c19626811jr = (C19626811jr) C19622511jA.LIZIZ(this.c, C19634111l2.LIZIZ);
        if (c19626811jr != null && (c19681511sgLJ5 = c19626811jr.LJ()) != null) {
            strLJIILLIIL = c19681511sgLJ5.LJIILLIIL();
        } else {
            strLJIILLIIL = null;
        }
        this.d = strLJIILLIIL;
        if (c19626811jr != null && (c19681511sgLJ4 = c19626811jr.LJ()) != null) {
            strLJIJI = c19681511sgLJ4.LJIJI();
        } else {
            strLJIJI = null;
        }
        this.e = strLJIJI;
        if (c19626811jr != null && (c19681511sgLJ3 = c19626811jr.LJ()) != null) {
            strLJIJJLI = c19681511sgLJ3.LJIJJLI();
        } else {
            strLJIJJLI = null;
        }
        this.f = strLJIJJLI;
        if (c19626811jr != null && (c19681511sgLJ2 = c19626811jr.LJ()) != null && (lLJIIIZ = c19681511sgLJ2.LJIIIZ()) != null) {
            numValueOf = Integer.valueOf((int) lLJIIIZ.longValue());
        } else {
            numValueOf = null;
        }
        this.g = numValueOf;
        if (c19663611pn != null && (c19619711ii4 = c19663611pn.LIZIZ) != null) {
            strLJI = c19619711ii4.LJI();
        } else {
            strLJI = null;
        }
        this.h = strLJI;
        if (c19663611pn != null && (c19619711ii3 = c19663611pn.LIZIZ) != null) {
            strLIZJ = c19619711ii3.LIZJ();
        } else {
            strLIZJ = null;
        }
        this.i = strLIZJ;
        if (c19663611pn != null && (c19619711ii2 = c19663611pn.LIZIZ) != null) {
            boolLJII = c19619711ii2.LJII();
        } else {
            boolLJII = null;
        }
        this.j = boolLJII;
        if (c19663611pn != null && (c19619711ii = c19663611pn.LIZIZ) != null && (lLJFF = c19619711ii.LJFF()) != null) {
            string = lLJFF.toString();
        } else {
            string = null;
        }
        this.k = string;
        if (c19626811jr != null && (c19619311ieLIZLLL2 = c19626811jr.LIZLLL()) != null) {
            boolLIZIZ = c19619311ieLIZLLL2.LIZIZ();
        } else {
            boolLIZIZ = null;
        }
        this.l = boolLIZIZ;
        if (c19626811jr != null && (c19619311ieLIZLLL = c19626811jr.LIZLLL()) != null) {
            strLIZ = c19619311ieLIZLLL.LIZ();
        } else {
            strLIZ = null;
        }
        this.f5480m = C1115860f2D.LIZ(strLIZ);
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("structure")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("metadata")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("tab_list")) != null && (string2 = jSONArrayOptJSONArray.toString()) != null) {
            str14 = string2;
        }
        this.n = str14;
        C19614611ht c19614611ht = GamePlatformType.Companion;
        if (c19626811jr != null && (c19681511sgLJ = c19626811jr.LJ()) != null) {
            lLJI = c19681511sgLJ.LJI();
        }
        c19614611ht.getClass();
        this.o = C19614611ht.LIZ(lLJI);
    }

    public final void LJFF(String str, String str2) throws JSONException {
        long jLongValue;
        Long longOrNull;
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0 && LJ().LJIIJ == 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("anchor_id", LJ().LIZLLL);
            jSONObject.putOpt("room_id", LJ().LJ);
            jSONObject.putOpt("game_name", this.e);
            jSONObject.putOpt("game_id", this.d);
            String str3 = LJ().LJ;
            if (str3 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str3)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            C19552811Vb.LJFF(str, str2, Long.valueOf(jLongValue), jSONObject, true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceRootPageTrackEffect(Store store, String str, String str2, String str3, Integer num, String str4, String str5, Boolean bool, String str6, Boolean bool2, String str7, String str8, GamePlatformType gamePlatformType) {
        super(store);
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(gamePlatformType, "gamePlatformType");
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = num;
        this.h = str4;
        this.i = str5;
        this.j = bool;
        this.k = str6;
        this.l = bool2;
        this.f5480m = str7;
        this.n = str8;
        this.o = gamePlatformType;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 132));
    }
}
