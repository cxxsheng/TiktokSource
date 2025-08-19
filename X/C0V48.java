package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.legou.biz.api.material.ILegouLoginBtmService;
import com.ss.android.ugc.aweme.legou.biz.api.material.LegouLoginBtmServiceDefaultImpl;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V48, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V48 {
    public static final ILegouLoginBtmService LIZ;
    public static final HashMap<String, Pair<String, String>> LIZIZ;

    static {
        ILegouLoginBtmService iLegouLoginBtmServiceLJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILegouLoginBtmService.class, false);
        if (serviceFromMap != null) {
            iLegouLoginBtmServiceLJ = (ILegouLoginBtmService) serviceFromMap;
        } else {
            iLegouLoginBtmServiceLJ = LegouLoginBtmServiceDefaultImpl.LJ();
        }
        LIZ = iLegouLoginBtmServiceLJ;
        HashMap<String, Pair<String, String>> map = new HashMap<>();
        map.put(String.valueOf(Step.EMAIL_PASSWORD_LOGIN.getValue()), new Pair<>("a1.b010785", "a1.b87960"));
        map.put(String.valueOf(Step.PHONE_SMS_INPUT_SMS.getValue()), new Pair<>("a1.b075052", "a1.b713271"));
        map.put(String.valueOf(Step.PHONE_SMS_LOGIN.getValue()), new Pair<>("a1.b21038", "a1.b634995"));
        map.put(String.valueOf(Step.PHONE_PASSWORD_LOGIN.getValue()), new Pair<>("a1.b398652", "a1.b398652"));
        map.put(String.valueOf(Step.ONE_KEY_LOGIN.getValue()), new Pair<>("a1.b77382", "a1.b342852"));
        map.put(String.valueOf(Step.CHAIN_ONE_KEY_LOGIN.getValue()), new Pair<>("a1.b406258", "a1.b710923"));
        map.put(String.valueOf(Step.QR_CODE_LOGIN.getValue()), new Pair<>("a1.b80659", "a1.b23621"));
        map.put(String.valueOf(Step.INTEGRATED_LOGIN.getValue()), new Pair<>("a1.b406258", "a1.b710923"));
        map.put(String.valueOf(Step.FIND_PASSWORD.getValue()), new Pair<>("a1.b38751", "a1.b38751"));
        map.put(String.valueOf(Step.UPDATE_PASSWORD_PASSWORD.getValue()), new Pair<>("a1.b801611", "a1.b801611"));
        LIZIZ = map;
    }

    public static String LIZ(String str, String str2) {
        String second;
        String first;
        if (Intrinsics.areEqual(str2, "fullscreen")) {
            Pair<String, String> pair = LIZIZ.get(str);
            if (pair != null && (first = pair.getFirst()) != null) {
                return first;
            }
        } else {
            Pair<String, String> pair2 = LIZIZ.get(str);
            if (pair2 != null && (second = pair2.getSecond()) != null) {
                return second;
            }
        }
        return "";
    }
}
