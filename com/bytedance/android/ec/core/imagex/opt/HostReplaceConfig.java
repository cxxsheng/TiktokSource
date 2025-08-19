package com.bytedance.android.ec.core.imagex.opt;

import X.C1886380z4z;
import X.C1886440z55;
import X.C648602Yf;
import X.C8221032y;
import X.C974050bLU;
import X.C974060bLV;
import X.C974080bLX;
import com.bytedance.android.ec.core.imagex.common.ImageUrlParser;
import com.bytedance.android.ec.core.opt.ab.LazyHostSettingsKt$lazyOptHostSettingsOrNull$1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class HostReplaceConfig {
    public static final C648602Yf LIZIZ = new C648602Yf();
    public static final C974050bLU LIZJ;

    @SerializedName("rules")
    public final List<C8221032y> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HostReplaceConfig) && Intrinsics.areEqual(this.LIZ, ((HostReplaceConfig) obj).LIZ);
    }

    public final int hashCode() {
        List<C8221032y> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HostReplaceConfig(rules=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public HostReplaceConfig() {
        this(null);
    }

    static {
        C974080bLX c974080bLX = null;
        HostReplaceConfig hostReplaceConfig = new HostReplaceConfig(null);
        try {
            c974080bLX = C974080bLX.LJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.op.HostReplaceConfig", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        final C648602Yf c648602Yf = LIZIZ;
        LIZJ = C974060bLV.LIZ("ec_image_host_replace_opt_config", hostReplaceConfig, c974080bLX, new PropertyReference0Impl(c648602Yf) { // from class: com.bytedance.android.ec.core.imagex.opt.HostReplaceConfig$Companion$config$2
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                this.receiver.getClass();
                return Boolean.valueOf(C648602Yf.LIZ());
            }
        }, new LazyHostSettingsKt$lazyOptHostSettingsOrNull$1(null));
    }

    public HostReplaceConfig(List<C8221032y> list) {
        this.LIZ = list;
    }

    public final String LIZ(C1886380z4z c1886380z4z, ImageUrlParser imageUrlParser) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(imageUrlParser, "imageUrlParser");
        List<C8221032y> list = this.LIZ;
        if (list == null) {
            return null;
        }
        for (C8221032y c8221032y : list) {
            List<C1886440z55> listLIZ = c8221032y.LIZ();
            if (listLIZ != null) {
                for (Object obj : listLIZ) {
                    C1886440z55 c1886440z55 = (C1886440z55) obj;
                    if (imageUrlParser.LJII(c1886440z55.LIZIZ(), c1886440z55.LIZJ())) {
                        String strLIZ = c1886440z55.LIZ();
                        if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
                            String strLIZ2 = c1886440z55.LIZ();
                            if (c1886380z4z != null) {
                                str2 = c1886380z4z.LIZ;
                            } else {
                                str2 = null;
                            }
                            if (!Intrinsics.areEqual(strLIZ2, str2)) {
                                continue;
                            }
                        }
                        String strLIZLLL = c1886440z55.LIZLLL();
                        if (strLIZLLL != null && !StringsKt__StringsKt.isBlank(strLIZLLL)) {
                            String strLIZLLL2 = c1886440z55.LIZLLL();
                            if (c1886380z4z != null) {
                                str = c1886380z4z.LIZIZ;
                            } else {
                                str = null;
                            }
                            if (!Intrinsics.areEqual(strLIZLLL2, str)) {
                            }
                        }
                        if (obj != null) {
                            return c8221032y.LIZIZ();
                        }
                    }
                }
            }
        }
        return null;
    }
}
