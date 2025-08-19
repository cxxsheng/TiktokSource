package com.bytedance.android.live.room.discovery.inspector;

import X.C06AF;
import X.C1263404qD;
import X.C1481430oXq;
import X.C1567205y7;
import X.C1596160rWt;
import X.C1618306Fe;
import X.C1621630sBy;
import X.C1872707Fa;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS416S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class OfficialInspectorManager {
    public static final /* synthetic */ int LIZIZ = 0;
    public DataCenter LIZ;

    public static final class Companion {
        public static boolean LIZIZ() {
            return Intrinsics.areEqual(new SSettingKey<Boolean>() { // from class: X.06Kc
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue(), Boolean.TRUE);
        }

        public static void LIZ(Context context, C1567205y7 liveLayerContext, C1481430oXq c1481430oXq) {
            boolean z;
            String string;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(liveLayerContext, "liveLayerContext");
            if (c1481430oXq == null) {
                return;
            }
            if (C06AF.LIZ(liveLayerContext) && C1618306Fe.LJIILLIIL(liveLayerContext) == LiveMode.VIDEO) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("show official inspector dialog failed: isAnchor is ");
                sb.append(C06AF.LIZ(liveLayerContext));
                sb.append(". LiveMode is ");
                LiveMode liveModeLJIILLIIL = C1618306Fe.LJIILLIIL(liveLayerContext);
                if (liveModeLJIILLIIL != null) {
                    string = liveModeLJIILLIIL.toString();
                } else {
                    string = null;
                }
                sb.append(string);
                ALogger.e("OfficialInspectorManager", StringBuilderCache.release(sb));
                return;
            }
            if (!LIZIZ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("show official inspector dialog failed: setting enable is ");
                sb2.append(LIZIZ());
                ALogger.e("OfficialInspectorManager", StringBuilderCache.release(sb2));
                return;
            }
            C1263404qD c1263404qD = new C1263404qD();
            c1263404qD.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f115354);
            ArrayList arrayList = new ArrayList();
            arrayList.add(c1263404qD);
            C1872707Fa c1872707Fa = new C1872707Fa(context);
            c1872707Fa.LIZIZ = C1596160rWt.LJII(c1481430oXq.f3393m, "", false).toString();
            c1872707Fa.LIZJ = C1596160rWt.LJII(c1481430oXq.n, "", false).toString();
            c1872707Fa.LIZLLL = c1481430oXq.h;
            AFLambdaS416S0000000_3 imageLoader = AFLambdaS416S0000000_3.get$arr$(5);
            Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
            c1872707Fa.LJIIL = imageLoader;
            c1872707Fa.LJIIIZ = true;
            c1872707Fa.LJFF = arrayList;
            c1872707Fa.LIZ().setCanceledOnTouchOutside(false);
        }
    }
}
