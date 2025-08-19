package X;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.locallife.model.poi.resp.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.Map;

/* renamed from: X.0pDU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1507250pDU extends InterfaceC1019070cW6 {
    boolean LIZJ();

    C166M LJFF(Context context, String str);

    void LJIILLIIL(C807580VfN c807580VfN);

    void LJIJ(FragmentActivity fragmentActivity, Intent intent, TokenCert tokenCert);

    void LJIJI(Context context, PoiStruct poiStruct, PoiBundle poiBundle);

    void LJJIIZ(Context context, int i, int i2, boolean z, boolean z2, boolean z3);

    void LJJIIZI(String str);

    void LJJJ(Context context, Map map);

    void LJJJJL(Context context, PoiBundle poiBundle, String str, String str2, boolean z);

    void openSchema(Context context, String str);
}
