package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.0kuy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1342010kuy {
    void LIZ(Music music);

    void LIZIZ(String str);

    void LIZJ(ArrayList arrayList, String str, String str2, boolean z, int i, Bundle bundle, InterfaceC1343580kxV interfaceC1343580kxV);

    void LIZLLL(String str);

    void LJ(InterfaceC1343610kxY interfaceC1343610kxY);

    void LJFF(boolean z);

    void LJI(String str);

    void LJII(boolean z);

    void LJIIIIZZ(String str);

    void LJIIIZ(InterfaceC1343590kxW interfaceC1343590kxW);

    void LJIIJ(boolean z);

    void LJIIJJI(String str);

    void LJIIL();

    void LJIILIIL(ReuseMobParamModel reuseMobParamModel);

    void LJIILJJIL(C1344410kyq c1344410kyq);

    void LJIILL(String str);

    void LJIILLIIL(boolean z);

    void LJIIZILJ(ArrayList arrayList, Map map);

    void LJIJ(String str);

    void LJIJI(AiPortraitModelListResponse aiPortraitModelListResponse);

    void LJIJJ(String str);

    void LJIJJLI();

    void LJIL(RecordConfig recordConfig);

    void LJJ(boolean z, boolean z2, LoraUgcPrompt loraUgcPrompt, String str, String str2, String str3);

    void LJJI(String str);

    void LJJIFFI(String str);

    void LJJII(AIGCUgcFusionToolsData aIGCUgcFusionToolsData);

    void LJJIII(ArrayList<String> arrayList, String str, boolean z, boolean z2, boolean z3, boolean z4, InterfaceC1343580kxV interfaceC1343580kxV, String str2);

    void release();

    void setAweme(Aweme aweme);

    void setCreationId(String str);

    C1343360kx9 setEnterFrom(String str);
}
