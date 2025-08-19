package X;

import com.bytedance.android.livesdkapi.depend.model.wallet.DetailChargeDeal;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.17lq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21167917lq {
    public long LIZ;
    public long LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public long LJIIJ;
    public int LJIIJJI;
    public HashMap<String, String> LJIIL;
    public JSONObject LJIILIIL;
    public long LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public String LJIJJ;
    public boolean LJIJJLI;
    public String LJIL;
    public boolean LJJ;
    public String LJJI;
    public int LJJIFFI;
    public Map<String, String> LJJII;
    public Map<String, String> LJJIII;

    public final DetailChargeDeal LIZ() {
        DetailChargeDeal detailChargeDeal = new DetailChargeDeal();
        detailChargeDeal.setCustomPrice(this.LJIIJ);
        detailChargeDeal.setDiamondId(this.LJIILJJIL);
        detailChargeDeal.setExtra(this.LJIIL);
        detailChargeDeal.setBizExtra(this.LJIILIIL);
        detailChargeDeal.setHideStatusBar(false);
        detailChargeDeal.setRechargeDialogHeight(this.LJII);
        detailChargeDeal.setChargeOrderBusinessScene(this.LJIIIIZZ);
        detailChargeDeal.setChargeOrderSource(this.LJIIIZ);
        detailChargeDeal.setShowFastPay(this.LIZLLL);
        detailChargeDeal.setCombineAmount(this.LJI);
        detailChargeDeal.setOpenCombinePay(this.LJ);
        detailChargeDeal.setSelectCombinePay(this.LJFF);
        detailChargeDeal.setPrice(this.LJIILL);
        detailChargeDeal.setRequestPage(this.LIZJ);
        detailChargeDeal.setRoomId(this.LIZ);
        detailChargeDeal.setOwnerUserId(this.LIZIZ);
        detailChargeDeal.setIdStr(null);
        detailChargeDeal.setTradeName(null);
        detailChargeDeal.setTradeType(this.LJIIJJI);
        detailChargeDeal.setTotalDiamond(this.LJIILLIIL);
        detailChargeDeal.setChargeReason(this.LJIIZILJ);
        detailChargeDeal.setChargeStyle(null);
        detailChargeDeal.setChargeScene(this.LJIJ);
        detailChargeDeal.setLiveType(this.LJIJI);
        detailChargeDeal.setFunctionType(this.LJIJJ);
        detailChargeDeal.setIsFirstCharge(this.LJIJJLI);
        detailChargeDeal.setIapProductId(this.LJIL);
        detailChargeDeal.setIapPay(this.LJJ);
        detailChargeDeal.setOneStepScene(this.LJJI);
        detailChargeDeal.setNoPasswordType(this.LJJIFFI);
        detailChargeDeal.setQueriesMap(this.LJJII);
        detailChargeDeal.setExtraMap(this.LJJIII);
        return detailChargeDeal;
    }
}
