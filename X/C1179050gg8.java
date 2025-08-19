package X;

import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gg8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1179050gg8 {
    public static final /* synthetic */ int LIZ = 0;

    public static SearchEnterParam LIZ(FragmentActivity fragmentActivity, String str, String enterFrom, String enterFromSecond, CharSequence charSequence, CharSequence charSequence2) throws JSONException {
        String string;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterFromSecond, "enterFromSecond");
        C1179030gg6 c1179030gg6NewBuilder = SearchEnterParam.Companion.newBuilder();
        if (str != null) {
            c1179030gg6NewBuilder.getClass();
            c1179030gg6NewBuilder.LLIIIJ = str;
        }
        if (fragmentActivity != null && (string = fragmentActivity.getString(R.string.__res_0x7f1161e8)) != null) {
            c1179030gg6NewBuilder.LJIILL = string;
        }
        c1179030gg6NewBuilder.LIZIZ = enterFrom;
        c1179030gg6NewBuilder.LIZ = enterFromSecond;
        c1179030gg6NewBuilder.LJJIJIIJIL = "life_mall_search";
        c1179030gg6NewBuilder.LJJI = String.valueOf(charSequence);
        c1179030gg6NewBuilder.LJJII = true;
        if (charSequence2 != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("special_type", charSequence2);
            if (charSequence != null) {
                jSONObject.put("word", charSequence.toString());
            }
            c1179030gg6NewBuilder.LJJIFFI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        return c1179030gg6NewBuilder.LJ();
    }
}
