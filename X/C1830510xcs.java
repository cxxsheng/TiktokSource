package X;

import X.C1830510xcs;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xcs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830510xcs implements InterfaceC1815200xEB {
    public final String LIZ;
    public final int LIZIZ;
    public final Lazy LIZJ;

    @Override // X.InterfaceC1815200xEB
    public final boolean LIZIZ() {
        return LIZLLL().contains("VIDEO_VOLUME");
    }

    public final Keva LIZLLL() {
        return (Keva) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC1815200xEB
    public final float getFloat(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZLLL().getFloat(key, 1.0f);
    }

    public C1830510xcs(String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        this.LIZ = repoName;
        this.LIZIZ = 0;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<Keva>() { // from class: com.bytedance.android.xrtc.host.storage.XQKevaImpl$keva$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Keva invoke() {
                C1830510xcs c1830510xcs = this.this$0;
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(c1830510xcs.LIZ, c1830510xcs.LIZIZ);
                Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
                return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
            }
        });
    }

    @Override // X.InterfaceC1815200xEB
    public final List LIZJ(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        String string = LIZLLL().getString("xrRecentEmojiList", "");
        if (!TextUtils.isEmpty(string)) {
            List listLIZIZ = JsonParseUtils.LIZIZ(string, clazz);
            Intrinsics.checkNotNullExpressionValue(listLIZIZ, "parseArray(...)");
            return listLIZIZ;
        }
        return new ArrayList();
    }

    @Override // X.InterfaceC1815200xEB
    public final boolean getBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZLLL().getBoolean(key, z);
    }

    @Override // X.InterfaceC1815200xEB
    public final int getInt(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZLLL().getInt(key, i);
    }

    @Override // X.InterfaceC1815200xEB
    public final long getLong(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZLLL().getLong(key, j);
    }

    @Override // X.InterfaceC1815200xEB
    public final String getString(String key, String defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        return LIZLLL().getString(key, defValue);
    }

    @Override // X.InterfaceC1815200xEB
    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj instanceof String) {
            LIZLLL().storeString(key, (String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            LIZLLL().storeBoolean(key, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Long) {
            LIZLLL().storeLong(key, ((Number) obj).longValue());
            return;
        }
        if (obj instanceof Integer) {
            LIZLLL().storeInt(key, ((Number) obj).intValue());
        } else if (obj instanceof Float) {
            LIZLLL().storeFloat(key, ((Number) obj).floatValue());
        } else {
            LIZLLL().storeString(key, JsonParseUtils.LIZLLL(obj));
        }
    }
}
