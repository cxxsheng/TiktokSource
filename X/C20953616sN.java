package X;

import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.16sN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20953616sN {
    public final InterfaceC20896516jA LIZ;
    public final InterfaceC1487320ohL LIZIZ;
    public final InterfaceC20901816k1 LIZJ;

    public final String LIZ() {
        C17G4 roomContext;
        InterfaceC20946216rB interfaceC20946216rBNI;
        C630860Oi1 c630860Oi1LJII;
        InterfaceC631110OiQ interfaceC631110OiQLJLJJLL;
        C629610Og0 localOriginLayer;
        String name;
        InterfaceC1487320ohL interfaceC1487320ohL = this.LIZIZ;
        if (interfaceC1487320ohL == null || (roomContext = interfaceC1487320ohL.getRoomContext()) == null || (interfaceC20946216rBNI = roomContext.NI()) == null || (c630860Oi1LJII = interfaceC20946216rBNI.LJII()) == null || (interfaceC631110OiQLJLJJLL = c630860Oi1LJII.LJLJJLL()) == null || (localOriginLayer = interfaceC631110OiQLJLJJLL.getLocalOriginLayer()) == null || (name = localOriginLayer.getName()) == null) {
            return "";
        }
        return name;
    }

    public static C20888716hu LIZLLL() {
        int i;
        int iLJJI = C1621630sBy.LJJI();
        int iLJIL = (iLJJI * 16) / 9;
        if ((!PadConfigUtils.LIZ() || C21034117Cu.LIZIZ()) && !FoldScreenUtils.LJFF()) {
            i = 0;
        } else {
            iLJIL = C1621630sBy.LJIL();
            int i2 = (iLJIL * 9) / 16;
            i = (iLJJI - i2) / 2;
            iLJJI = i2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("obtainRenderP w-h:");
        sb.append(iLJJI);
        sb.append(' ');
        sb.append(iLJIL);
        C21223317um.LIZJ(4, "testSingle", StringBuilderCache.release(sb), null);
        return new C20888716hu(iLJJI, iLJIL, i, 0);
    }

    public static String LIZJ(Map regions) {
        Intrinsics.checkNotNullParameter(regions, "regions");
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator it = regions.entrySet().iterator();
        while (it.hasNext()) {
            C20953816sP c20953816sP = (C20953816sP) ((Map.Entry) it.next()).getValue();
            Intrinsics.checkNotNullParameter(c20953816sP, "<this>");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("areaKey", c20953816sP.LIZ);
            jSONObject2.put("x", Float.valueOf(c20953816sP.LIZIZ));
            jSONObject2.put("y", Float.valueOf(c20953816sP.LIZJ));
            jSONObject2.put("w", Float.valueOf(c20953816sP.LIZLLL));
            jSONObject2.put("h", Float.valueOf(c20953816sP.LJ));
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("LiveGrids", jSONArray);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final Pair<Integer, Integer> LIZIZ(AbstractC20975316vs uiLayout) throws Resources.NotFoundException {
        Pair<Integer, Integer> value;
        int iIntValue;
        int iIntValue2;
        int iLJIIL;
        NextLiveData<Pair<Integer, Integer>> nextLiveDataI40;
        Intrinsics.checkNotNullParameter(uiLayout, "uiLayout");
        boolean z = uiLayout instanceof C20976216w1;
        if (!z && C21000716zy.LIZ.LJFF()) {
            C20888716hu c20888716huLIZLLL = LIZLLL();
            return TuplesKt.to(Integer.valueOf(c20888716huLIZLLL.LIZ), Integer.valueOf(c20888716huLIZLLL.LIZIZ));
        }
        InterfaceC20896516jA interfaceC20896516jA = this.LIZ;
        if (interfaceC20896516jA != null && (nextLiveDataI40 = interfaceC20896516jA.i40()) != null) {
            value = nextLiveDataI40.getValue();
        } else {
            value = null;
        }
        int iLJIIL2 = 0;
        if (value != null) {
            iIntValue = value.getFirst().intValue();
            iIntValue2 = value.getSecond().intValue();
        } else {
            iIntValue = 0;
            iIntValue2 = 0;
        }
        C21000716zy c21000716zy = C21000716zy.LIZ;
        c21000716zy.getClass();
        if (((Boolean) C21000716zy.LJIILL.getValue(c21000716zy, C21000716zy.LIZIZ[13])).booleanValue()) {
            int iLIZIZ = C1641050shI.LIZIZ(52);
            boolean zLIZ = C1621630sBy.LIZ(C1621630sBy.LJI());
            if (C1621630sBy.LIZ(C1621630sBy.LJI())) {
                iLJIIL = C1621630sBy.LJIIL();
            } else {
                iLJIIL = 0;
            }
            int fullScreenHeight = (ScreenUtils.getFullScreenHeight(C1621630sBy.LJI()) - C1621630sBy.LJJII()) - iLIZIZ;
            if (zLIZ) {
                fullScreenHeight -= iLJIIL;
            }
            if (z && iIntValue > 0 && iIntValue2 < fullScreenHeight) {
                iIntValue2 = fullScreenHeight;
            }
        }
        if (iIntValue2 > 0 && iIntValue > 0) {
            return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        int iLIZIZ2 = C1641050shI.LIZIZ(52);
        boolean zLIZ2 = C1621630sBy.LIZ(C1621630sBy.LJI());
        if (C1621630sBy.LIZ(C1621630sBy.LJI())) {
            iLJIIL2 = C1621630sBy.LJIIL();
        }
        int fullScreenHeight2 = ScreenUtils.getFullScreenHeight(C1621630sBy.LJI()) - C1621630sBy.LJJII();
        if (zLIZ2) {
            fullScreenHeight2 -= iLJIIL2;
        }
        int iLJJI = C1621630sBy.LJJI();
        int i = iLJJI * 16;
        if (fullScreenHeight2 * 9 > i) {
            int i2 = i / 9;
            int i3 = fullScreenHeight2 - iLIZIZ2;
            if (i2 <= i3) {
                fullScreenHeight2 = i3;
            }
        }
        return TuplesKt.to(Integer.valueOf(iLJJI), Integer.valueOf(fullScreenHeight2));
    }

    public C20953616sN(InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, C20900616jp c20900616jp) {
        this.LIZ = interfaceC20896516jA;
        this.LIZIZ = interfaceC1487320ohL;
        this.LIZJ = c20900616jp;
    }
}
