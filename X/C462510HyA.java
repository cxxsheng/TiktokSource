package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONObject;

/* renamed from: X.0HyA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462510HyA {
    public InterfaceC462550HyE LIZ;
    public boolean LIZJ;
    public InterfaceC462620HyL LJFF;
    public String LIZIZ = "";
    public String LIZLLL = "";
    public String LJ = "";

    public final String LIZJ() {
        InterfaceC462550HyE interfaceC462550HyE = this.LIZ;
        if (interfaceC462550HyE != null) {
            return interfaceC462550HyE.getPackageName();
        }
        return null;
    }

    public final Activity LIZLLL() {
        InterfaceC462550HyE interfaceC462550HyE = this.LIZ;
        if (interfaceC462550HyE != null) {
            return interfaceC462550HyE.getTopActivity();
        }
        return null;
    }

    public final ArrayList<String> LIZ() {
        if (TextUtils.isEmpty(this.LIZLLL)) {
            return null;
        }
        String[] strArrSplit = this.LIZLLL.split("\\|");
        if (strArrSplit.length <= 0) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, strArrSplit);
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public final ArrayList<String> LIZIZ() {
        if (TextUtils.isEmpty(this.LJ)) {
            return null;
        }
        String[] strArrSplit = this.LJ.split("\\|");
        if (strArrSplit.length <= 0) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, strArrSplit);
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public final void LJ(Context context, Intent intent) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    public void onEvent(String str, JSONObject jSONObject) {
        InterfaceC462550HyE interfaceC462550HyE = this.LIZ;
        if (interfaceC462550HyE != null) {
            interfaceC462550HyE.onEvent(str, jSONObject);
        }
    }
}
