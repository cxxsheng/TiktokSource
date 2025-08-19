package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.btm.api.model.BtmItem;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.EnterpriseMarketingToolsChannel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0uoM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1722310uoM {
    boolean LIZ(User user, String str);

    boolean LIZIZ(User user);

    String LIZJ(User user);

    void LIZLLL();

    int LJ();

    boolean LJFF(String str);

    boolean LJI(Context context, String str);

    void LJII(Context context, String str, String str2, HashMap<String, String> map);

    boolean LJIIIIZZ(User user);

    void LJIIIZ();

    void LJIIJ(OfflineInfo.Phone phone);

    void LJIIJJI(Activity activity, List list, HashMap map);

    void LJIIL(String str, String str2);

    EnterpriseMarketingToolsChannel LJIILIIL(InputPanelParams inputPanelParams);

    void LJIILJJIL();

    String LJIILL(String str, JSONObject jSONObject);

    void LJIILLIIL(Activity activity, List list, HashMap map, BtmItem btmItem);

    void LJIIZILJ();

    void LJIJ();

    void LJIJI();

    int LJIJJ();

    void LJIJJLI();

    void LJIL();

    void LJJ();

    void LJJI(String str, String str2);

    void LJJIFFI();

    void LJJII();

    JSONObject LJJIII();

    boolean LJJIIJ(AbstractC1722200uoB abstractC1722200uoB);

    boolean LJJIIJZLJL();

    void LJJIIZ();

    boolean isEnterpriseVerified(User user);

    boolean startAdsAppActivity(Context context, String str);
}
