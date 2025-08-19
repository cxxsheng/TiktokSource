package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0dmc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067750dmc {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC1042510d7u LIZ(Context context) {
        ConcurrentHashMap concurrentHashMap;
        Object obj = null;
        if (context == null) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        if (applicationContext != null && InterfaceC1042510d7u.class.isInterface() && InterfaceC1042510d7u.class.equals(InterfaceC1042510d7u.class) && ((obj = (concurrentHashMap = (ConcurrentHashMap) C782102um.LIZ).get(InterfaceC1042510d7u.class)) == null || !(obj instanceof C1067760dmd))) {
            obj = new InterfaceC1042510d7u(applicationContext) { // from class: X.0dmd
                public final SharedPreferences LIZ;
                public final Keva LIZIZ;

                @Override // X.InterfaceC1042510d7u
                public final String LIZJ() {
                    return this.LIZIZ.getString("shoppingDesc", "");
                }

                @Override // X.InterfaceC1042510d7u
                public final boolean LJFF() {
                    return this.LIZIZ.getBoolean("history_live_replay_flag", true);
                }

                @Override // X.InterfaceC1042510d7u
                public final void LJI() {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putBoolean("history_live_replay_flag", false);
                    editorEdit.apply();
                    this.LIZIZ.storeBoolean("history_live_replay_flag", false);
                }

                @Override // X.InterfaceC1042510d7u
                public final boolean LIZIZ(boolean z) {
                    return this.LIZIZ.getBoolean("live_window_guide_visited", z);
                }

                @Override // X.InterfaceC1042510d7u
                public final boolean getAnchorV3FirstLiveGuide(boolean z) {
                    return this.LIZIZ.getBoolean("anchor_v3_first_live_guide", z);
                }

                @Override // X.InterfaceC1042510d7u
                public final String getJump2ThirdPermissionDateMap(String str) {
                    return this.LIZIZ.getString("jump_2_third_permission_date_map", str);
                }

                @Override // X.InterfaceC1042510d7u
                public final String getShouldShowLawHintMap(String str) {
                    return this.LIZIZ.getString("law_hint_map", str);
                }

                {
                    this.LIZ = KevaSpAopHook.getSharedPreferences(applicationContext, "CommercePreferences", 0);
                    this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(applicationContext, "CommercePreferences", 0);
                }

                @Override // X.InterfaceC1042510d7u
                public final void LIZ(String str) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putString("law_hint_map", str);
                    editorEdit.apply();
                    this.LIZIZ.storeString("law_hint_map", str);
                }

                @Override // X.InterfaceC1042510d7u
                public final void LIZLLL(String str) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putString("shoppingDesc", str);
                    editorEdit.apply();
                    this.LIZIZ.storeString("shoppingDesc", str);
                }

                @Override // X.InterfaceC1042510d7u
                public final void LJ(String str) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putString("jump_2_third_permission_date_map", str);
                    editorEdit.apply();
                    this.LIZIZ.storeString("jump_2_third_permission_date_map", str);
                }

                @Override // X.InterfaceC1042510d7u
                public final void LJII(String str) {
                    SharedPreferences.Editor editorEdit = this.LIZ.edit();
                    editorEdit.putString("shop_manual_settings", str);
                    editorEdit.apply();
                    this.LIZIZ.storeString("shop_manual_settings", str);
                }
            };
            concurrentHashMap.put(InterfaceC1042510d7u.class, obj);
        }
        return (InterfaceC1042510d7u) obj;
    }
}
