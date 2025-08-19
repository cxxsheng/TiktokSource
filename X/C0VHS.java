package X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.collection.RenamedArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.log.AccountLoginAlogHelper;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* renamed from: X.0VHS, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0VHS implements InterfaceC799360VHf {
    public final /* synthetic */ JSONObject LIZ;
    public final /* synthetic */ RenamedArrayMap LIZIZ;
    public final /* synthetic */ C0VHT LIZJ;

    public final void LIZ(C799310VHa c799310VHa) {
        int i = c799310VHa.LIZJ;
        if (c799310VHa.LIZIZ == -1 && (i == 1024 || i == 2048 || i == 3072 || i == 2049 || i == 3073)) {
            String strOptString = this.LIZ.optJSONObject("data").optString("profile_key");
            if (!TextUtils.isEmpty(strOptString)) {
                this.LIZIZ.put("profile_key", Uri.encode(strOptString));
            }
            if (this.LIZJ.a) {
                C800460VLl.LJ().LJIILIIL();
                this.LIZIZ.put("multi_login", Uri.encode(ProfileManager.VERSION));
            }
            C0VHT c0vht = this.LIZJ;
            RenamedArrayMap renamedArrayMap = this.LIZIZ;
            c0vht.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            sparseIntArray.put(1024, 2001);
            sparseIntArray.put(2048, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
            sparseIntArray.put(2049, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
            sparseIntArray.put(3072, 2002);
            sparseIntArray.put(3073, 2002);
            int i2 = c799310VHa.LIZJ;
            if (i2 == 1025 || i2 == 2049 || i2 == 3073) {
                AccountLoginAlogHelper.LJ(AccountLoginAlogHelper.ALogLoginPart.HIT_VERIFY_STRATEGY, AccountLoginAlogHelper.ALogLoginMethod.THIRD_PARTY, String.valueOf(i2));
            }
            String str = c799310VHa.LIZ;
            int i3 = sparseIntArray.get(c799310VHa.LIZJ);
            if (i3 != -1) {
                renamedArrayMap.put("verify_type", Uri.encode(String.valueOf(i3)));
            }
            if (!TextUtils.isEmpty(str)) {
                renamedArrayMap.put("verified_ticket", Uri.encode(str));
            }
            if (!TextUtils.isEmpty(c799310VHa.LIZLLL)) {
                renamedArrayMap.put("uid", Uri.encode(c799310VHa.LIZLLL));
            }
        }
        this.LIZJ.b.countDown();
    }

    public C0VHS(C0VHT c0vht, JSONObject jSONObject, RenamedArrayMap renamedArrayMap) {
        this.LIZJ = c0vht;
        this.LIZ = jSONObject;
        this.LIZIZ = renamedArrayMap;
    }
}
