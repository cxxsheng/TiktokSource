package com.bytedance.android.gamecp.business.download.custommade;

import X.C637502Ty;
import X.C826900WPd;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.custommade.bean.CustomInstallInfo;
import com.bytedance.android.gamecp.business.download.custommade.bean.InInstallGuide;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

/* loaded from: classes35.dex */
public final class CustomInstallManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS337S0000000_39.get$arr$(41));
    public static final Map<String, BeforeInstallGuide> LIZIZ = new LinkedHashMap();
    public static final Map<String, String> LIZJ = new LinkedHashMap();
    public static final Map<String, InInstallGuide> LIZLLL = new LinkedHashMap();
    public static final Map<String, CustomInstallInfo> LJ = new LinkedHashMap();

    public static Keva LIZJ() {
        return (Keva) LIZ.getValue();
    }

    public static BeforeInstallGuide LIZ(long j) {
        GameCPLogger.LIZ("CustomInstallManager", "getBeforeInstallGuideDefault");
        BeforeInstallGuide beforeInstallGuide = new BeforeInstallGuide();
        if (j < 300) {
            beforeInstallGuide.packageGuideText = "";
        } else if (j < 500) {
            beforeInstallGuide.packageGuideText = C826900WPd.LJIIJ(R.string.__res_0x7f113517);
        } else if (j < 1024) {
            beforeInstallGuide.packageGuideText = C826900WPd.LJIIJ(R.string.__res_0x7f113518);
        } else {
            beforeInstallGuide.packageGuideText = C826900WPd.LJIIJ(R.string.__res_0x7f113516);
        }
        beforeInstallGuide.stayDuration = 3;
        beforeInstallGuide.guideDesc = CollectionsKt__CollectionsKt.mutableListOf(new BeforeInstallGuideDesc(C826900WPd.LJIIJ(R.string.__res_0x7f11351d), "https://p3-webcast-material.byteimg.com/tos-cn-i-nvpupgq6uj/16443f56d635289571946fa6344930d8.png~tplv-nvpupgq6uj-png-compress:0:0.png"), new BeforeInstallGuideDesc(C826900WPd.LJIIJ(R.string.__res_0x7f11351d), "https://p3-webcast-material.byteimg.com/tos-cn-i-nvpupgq6uj/21cfc73169ab2b366c1e56d1e9ae5707.png~tplv-nvpupgq6uj-png-compress:0:0.png"));
        return beforeInstallGuide;
    }

    public static InInstallGuide LIZIZ(long j) {
        InInstallGuide inInstallGuide = new InInstallGuide();
        if (j < 300) {
            inInstallGuide.packageGuideText = "";
        } else if (j < 500) {
            inInstallGuide.packageGuideText = C826900WPd.LJIIJ(R.string.__res_0x7f11351b);
        } else if (j < 1024) {
            inInstallGuide.packageGuideText = C826900WPd.LJIIJ(R.string.__res_0x7f11351c);
        } else {
            inInstallGuide.packageGuideText = C826900WPd.LJIIJ(R.string.__res_0x7f11351a);
        }
        inInstallGuide.stayDuration = 3;
        inInstallGuide.attractUserInstallText = C826900WPd.LJIIJ(R.string.__res_0x7f113519);
        return inInstallGuide;
    }

    public static void LIZLLL(String str, BeforeInstallGuide beforeInstallGuide) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBeforeInstallGuide gameId = ");
        sb.append(str);
        GameCPLogger.LIZ("CustomInstallManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_before_install_guide_data");
        sb2.append(str);
        String strRelease = StringBuilderCache.release(sb2);
        LIZIZ.put(strRelease, beforeInstallGuide);
        LIZJ().storeString(strRelease, C637502Ty.LJIIIIZZ(beforeInstallGuide));
    }

    public static void LJ(String str, InInstallGuide inInstallGuide) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setInInstallGuide gameId = ");
        sb.append(str);
        GameCPLogger.LIZ("CustomInstallManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_in_install_guide_data");
        sb2.append(str);
        String strRelease = StringBuilderCache.release(sb2);
        LIZLLL.put(strRelease, inInstallGuide);
        LIZJ().storeString(strRelease, C637502Ty.LJIIIIZZ(inInstallGuide));
    }
}
