package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.internal.C$Gson$Types;
import com.ss.android.ugc.aweme.music.choosemusic.history.MusicSearchHistory;
import com.ss.android.ugc.aweme.music.util.KevaUtils;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cen, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2239821Cen extends AbstractC2239811Cem {
    public static volatile C2239821Cen LJI;

    public C2239821Cen() {
        this.LIZ = 10;
    }

    public static C2239821Cen LJII() {
        if (LJI == null) {
            synchronized (C2239821Cen.class) {
                if (LJI == null) {
                    LJI = new C2239821Cen();
                }
            }
        }
        return LJI;
    }

    @Override // X.AbstractC2239811Cem
    public final String LIZIZ() {
        Gson gson = KevaUtils.LIZ;
        String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(IMusicExternalServiceKt.LIZ().LIZIZ().getApplication(), "music_sp", 0).getString("music_search_history_v2", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC2239811Cem
    public final List<MusicSearchHistory> LIZJ() {
        Gson gson = KevaUtils.LIZ;
        String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(IMusicExternalServiceKt.LIZ().LIZIZ().getApplication(), "music_sp", 0).getString("music_search_history", "");
        if (!TextUtils.isEmpty(string)) {
            try {
                ParameterizedType parameterizedTypeNewParameterizedTypeWithOwner = C$Gson$Types.newParameterizedTypeWithOwner(null, ArrayList.class, MusicSearchHistory.class);
                Intrinsics.checkNotNullExpressionValue(parameterizedTypeNewParameterizedTypeWithOwner, "newParameterizedTypeWithOwner(...)");
                Object objFromJson = GsonProtectorUtils.fromJson(KevaUtils.LIZ, string, parameterizedTypeNewParameterizedTypeWithOwner);
                Intrinsics.checkNotNull(objFromJson);
                return (List) objFromJson;
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uti.kev18", "paar", "java/lang/NullPointerException", ProfileManager.VERSION);
                return new ArrayList();
            }
        }
        return new ArrayList();
    }

    @Override // X.AbstractC2239811Cem
    public final void LJFF(String str) {
        Gson gson = KevaUtils.LIZ;
        C1337250knI.LIZLLL(str, "music_search_history_v2", "music_sp");
    }
}
