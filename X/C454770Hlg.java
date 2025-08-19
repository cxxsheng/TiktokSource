package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.UUID;

/* renamed from: X.0Hlg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C454770Hlg extends AbstractC442360HGd<String> {
    @Override // X.AbstractC442360HGd
    public final String LIZ(Object[] objArr) {
        if (objArr[0] == null) {
            return null;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences((Context) objArr[0], C454760Hlf.LIZJ(), 0);
        String string = sharedPreferences.getString("cdid", "");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        sharedPreferences.edit().putString("cdid", string2).apply();
        return string2;
    }
}
