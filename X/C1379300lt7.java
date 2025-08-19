package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.gamora.editor.sticker.panel.InfoStickerPanelMobKt$mobDownloadEffect$$inlined$mobOpti$1;
import com.ss.android.ugc.gamora.editor.sticker.panel.InfoStickerPanelMobKt$mobPanelLoad$$inlined$mobOpti$1;
import com.ss.android.ugc.gamora.editor.sticker.panel.InfoStickerPanelMobKt$mobStickerCoverLoad$$inlined$mobOpti$1;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0lt7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1379300lt7 {
    public static final ConcurrentHashMap<String, C1379310lt8> LIZ = new ConcurrentHashMap<>();

    public static void LIZJ(C1378960lsZ c1378960lsZ) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new InfoStickerPanelMobKt$mobPanelLoad$$inlined$mobOpti$1(null, "sticker_panel_load_duration_new", c1378960lsZ), 2, null);
    }

    public static final void LJ(C1379310lt8 downloadInfo) {
        String str;
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        if (TextUtils.isEmpty(downloadInfo.LIZIZ)) {
            str = downloadInfo.LIZJ;
        } else {
            str = downloadInfo.LIZIZ;
        }
        LIZ.put(str, downloadInfo);
    }

    public static final void LJFF(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        C1379310lt8 c1379310lt8 = LIZ.get(id);
        if (c1379310lt8 != null) {
            c1379310lt8.LJII = System.currentTimeMillis() - c1379310lt8.LJI;
        }
    }

    public static final void LIZIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        C1379310lt8 c1379310lt8Remove = LIZ.remove(id);
        if (c1379310lt8Remove != null) {
            c1379310lt8Remove.LIZLLL = true;
        } else {
            c1379310lt8Remove = null;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new InfoStickerPanelMobKt$mobDownloadEffect$$inlined$mobOpti$1(null, c1379310lt8Remove), 2, null);
    }

    public static final void LIZ(int i, String id, String errorMsg) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        C1379310lt8 c1379310lt8Remove = LIZ.remove(id);
        if (c1379310lt8Remove != null) {
            c1379310lt8Remove.LIZLLL = false;
            c1379310lt8Remove.LJ = i;
            c1379310lt8Remove.LJFF = errorMsg;
        } else {
            c1379310lt8Remove = null;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new InfoStickerPanelMobKt$mobDownloadEffect$$inlined$mobOpti$1(null, c1379310lt8Remove), 2, null);
    }

    public static final void LIZLLL(Long l, boolean z, String str, String str2) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new InfoStickerPanelMobKt$mobStickerCoverLoad$$inlined$mobOpti$1(null, z, str, l, str2), 2, null);
    }
}
