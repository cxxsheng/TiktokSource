package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedContainerAbility;
import com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendantManager;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.0Ms2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public interface InterfaceC586110Ms2 extends IECMallFeedContainerAbility {
    void CD(int i, int i2, String str);

    C588940Mwb D7();

    String EF(boolean z, BcmParams bcmParams);

    Map<String, Object> EP();

    C582400Mm3 Fh();

    void Gi(String str, Map map);

    View J0(String str, String str2);

    Map<String, Object> KG();

    void L1();

    void LJJJJZ(String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map);

    void LJJLIIIIJ(String str, List<String> list, Long l, String str2, JSONObject jSONObject);

    C587220Mtp LLIIIL();

    void LLJJIJIL(Object obj);

    Fragment LLLIIL();

    View LLLLII();

    void Lr();

    void O2(Object obj);

    boolean Rj(String str);

    String Sj();

    InterfaceC588430Mvm Sl();

    AnchorPendantManager Sz(boolean z);

    InterfaceC590070MyQ Up();

    boolean VA();

    Map<String, String> Wi();

    boolean Xb();

    String Xi(String str, boolean z);

    void Yf();

    View af(String str, String str2, String str3);

    boolean bO();

    void closePage();

    void cn(Boolean bool);

    boolean dE();

    boolean dS();

    void f2(boolean z, String str, String str2, String str3, int i, int i2, int i3, Function0<Unit> function0, Function1<? super String, Unit> function1);

    void f6(int i, int i2);

    void fT(String str, Map<String, ? extends Object> map);

    String fv(Map<String, ? extends Object> map);

    Map<String, Object> getPageInfo();

    Map<String, Object> iK(Map<String, ? extends Object> map, boolean z);

    boolean isAttached();

    Map<String, Object> k0(Map<String, ? extends Object> map, boolean z);

    void kS(int i, int i2);

    void lF(InterfaceC582780Mmf interfaceC582780Mmf);

    boolean mK();

    boolean nq();

    ViewGroup oF();

    void og();

    Map<String, Object> p0(String str);

    void pu(int i);

    void qu(String str, String str2, Function0<Unit> function0, Function1<? super String, Unit> function1);

    PageFinder rV(ECHybridRecyclerView eCHybridRecyclerView);

    InterfaceC588170MvM rh();

    void xo();
}
