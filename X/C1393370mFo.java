package X;

import com.google.gson.Gson;
import com.ss.android.ugc.aweme.tools.beauty.manager.BeautySource;
import com.ss.android.ugc.aweme.tools.beauty.manager.PrimaryPanelBeautySource;
import com.ss.android.ugc.aweme.tools.beauty.service.BeautyFilterConfig;
import com.ss.android.ugc.aweme.tools.beauty.utils.BeautyGsonUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mFo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393370mFo {
    public static final C1393390mFq LIZ(String key, BeautyFilterConfig beautyFilterConfig, InterfaceC1393400mFr manager, Function0<? extends C0GDR> provider) {
        InterfaceC1393240mFb beautySource;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(beautyFilterConfig, "beautyFilterConfig");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(provider, "provider");
        C1393590mGA c1393590mGA = new C1393590mGA();
        c1393590mGA.LIZIZ = key;
        c1393590mGA.LIZJ = beautyFilterConfig;
        c1393590mGA.LIZ = manager;
        c1393590mGA.LJ = provider;
        Gson gson = BeautyGsonUtils.LIZ();
        Intrinsics.checkNotNullParameter(gson, "gson");
        c1393590mGA.LIZLLL = gson;
        beautyFilterConfig.getDataConfig().getClass();
        BeautyFilterConfig beautyFilterConfig2 = c1393590mGA.LIZJ;
        if (beautyFilterConfig2 != null) {
            InterfaceC1393400mFr c1393020mFF = c1393590mGA.LIZ;
            if (c1393020mFF == null) {
                if (Intrinsics.areEqual(c1393590mGA.LIZIZ, "record")) {
                    str = "";
                } else {
                    str = c1393590mGA.LIZIZ;
                }
                c1393020mFF = new C1393020mFF(str);
                c1393590mGA.LIZ = c1393020mFF;
            }
            Gson gson2 = c1393590mGA.LIZLLL;
            if (gson2 != null) {
                Function0<? extends C0GDR> function0 = c1393590mGA.LJ;
                if (function0 != null) {
                    if (beautyFilterConfig2.getPrimaryBeautyPanelEnable()) {
                        beautySource = new PrimaryPanelBeautySource(c1393020mFF, beautyFilterConfig2, gson2, function0);
                    } else {
                        beautySource = new BeautySource(c1393020mFF, beautyFilterConfig2, gson2, function0);
                    }
                    beautySource.LJJIZ(c1393590mGA.LJFF);
                    return new C1393390mFq(c1393590mGA.LIZIZ, beautySource, c1393020mFF);
                }
                "effectPlatformProvider must be set".toString();
                throw new IllegalStateException("effectPlatformProvider must be set");
            }
            "gson must be set".toString();
            throw new IllegalStateException("gson must be set");
        }
        "beautyFilterConfig must be set".toString();
        throw new IllegalStateException("beautyFilterConfig must be set");
    }
}
