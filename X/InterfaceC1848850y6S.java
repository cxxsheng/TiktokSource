package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bd.im.model.IIMShareCallback;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.0y6S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1848850y6S {
    String LIZ(Context context);

    boolean LIZIZ();

    void LIZJ();

    boolean LIZLLL(Aweme aweme);

    void LJ(FragmentActivity fragmentActivity, boolean z);

    boolean LJFF(Aweme aweme, String str);

    void LJI();

    String LJII(Aweme aweme);

    boolean LJIIIIZZ(Aweme aweme, String str);

    String LJIIIZ(Context context, String str, boolean z);

    void LJIIJ(Context context, Aweme aweme, boolean z, boolean z2);

    void LJIIJJI(Context context, C0LT2 c0lt2, C0LVD c0lvd);

    boolean LJIIL(Aweme aweme, String str, String str2, String str3);

    void LJIILIIL(InterfaceC559030LpS interfaceC559030LpS, Object obj);

    C19DI LJIILJJIL();

    boolean LJIILL(Aweme aweme);

    String LJIILLIIL();

    String LJIIZILJ(Aweme aweme, String str);

    void LJIJ(Context context, String str, String str2, JSONObject jSONObject);

    void LJIJI(Function1<? super Boolean, Unit> function1);

    C1229620hzh LJIJJ(FragmentActivity fragmentActivity);

    boolean LJIJJLI(Message message, String str);

    void LJIL(Intent intent, Context context, Aweme aweme, String str, View view, String str2, String str3, String str4, String str5, Message message, String str6, String str7, boolean z, boolean z2, Object obj, Bundle bundle);

    String LJJ();

    void LJJI(Object obj, JSONObject jSONObject);

    C934170aJA LJJIFFI();

    int LJJII();

    void LJJIII(Context context, String str);

    void LJJIIJ(IMContact iMContact, Context context, SharePackage sharePackage);

    void LJJIIJZLJL();

    void LJJIIZ();

    void LJJIIZI();

    void LJJIJ(String str, C2250871Cwc c2250871Cwc, String str2);

    void LJJIJIIJI();

    String LJJIJIIJIL();

    void LJJIJIL();

    void LJJIJL(List<IMContact> list, String str, Context context, SharePackage sharePackage, IIMShareCallback iIMShareCallback, ITipParams iTipParams, Function1<? super Boolean, Unit> function1);
}
