package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.music.OriginMusicListNewStyleFragment;
import com.ss.android.ugc.aweme.music.OriginalMusician;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Avn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199401Avn {
    @JvmStatic
    public static void LIZ(OriginMusicListNewStyleFragment originMusicListNewStyleFragment, String str, String str2, boolean z, JSONObject jSONObject, OriginalMusician originalMusician, int i) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(originMusicListNewStyleFragment, "originMusicListNewStyleFragment");
        Bundle bundle = new Bundle();
        bundle.putString("user_id", str);
        bundle.putString("sec_user_id", str2);
        bundle.putBoolean("is_me", z);
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        bundle.putString("event_map_json", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        bundle.putSerializable("original_musiciain", originalMusician);
        bundle.putInt("extra_show_music_card_lynx", i);
        originMusicListNewStyleFragment.setArguments(bundle);
    }
}
