package X;

import android.content.Context;
import android.net.Uri;
import com.ss.android.ugc.aweme.backflow.IShareShoppingDialog;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.share.command.Schema;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.15nA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20666515nA {
    Map<String, String> LIZ(String str, String str2);

    void LIZIZ(IMContact iMContact, String str, String str2, String str3);

    void LIZJ(String str, String str2, boolean z, JSONObject jSONObject);

    String LIZLLL(Object obj, String str, String str2);

    boolean LJ();

    boolean LJFF();

    void LJI(int i, String str, String str2, String str3, String str4);

    void LJII(Schema schema, String str, String str2, Map<String, String> map, String str3);

    void LJIIIIZZ(String str, String str2, String str3, String str4, String str5, List<? extends IMContact> list);

    String LJIIIZ(int i, Long l, String str, String str2, String str3);

    boolean LJIIJ();

    Uri LJIIJJI(Uri uri);

    String LJIIL(Schema schema, String str, String str2);

    String LJIILIIL(Schema schema, String str, String str2, String str3);

    void LJIILJJIL(Schema schema, String str, String str2, Map<String, String> map);

    IShareShoppingDialog LJIILL(Context context, Schema schema, String str, String str2, String str3);

    void LJIILLIIL(String str);

    void LJIIZILJ(Schema schema, String str, String str2, Map<String, String> map);

    String LJIJ(int i);

    boolean LJIJI();

    void LJIJJ(String str, Map<String, String> map);

    void LJIJJLI(int i, String str, String str2, String str3, String str4);

    void LJIL(int i, String str, Map map);

    String LJJ(int i, String str);

    JSONObject LJJI(Schema schema, String str, String str2);

    String LJJIFFI(int i, String str, String str2, Long l);

    String LJJII(int i, String str);

    void reportAnchorV4ShareClick(Object obj, String str, String str2, Boolean bool);

    void reportECShareClick(Object obj, String str, String str2);
}
