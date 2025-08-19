package com.bytedance.android.atm.impl.model;

import X.C21426018mN;
import X.C21426418mR;
import X.C21427318ma;
import X.C21428418ml;
import X.C373580Ee1;
import X.C463360HzX;
import android.content.Context;
import com.bytedance.android.atm.api.model.trackconfig.AtpConfigResponse;
import com.bytedance.android.atm.api.model.trackconfig.TrackConfig;
import com.bytedance.android.atm.impl.model.AtmTrackConfigHandler;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS110S0110000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes40.dex */
public final class AtmTrackConfigHandler {
    public static volatile String LIZ = "";
    public static final Object LIZIZ = new Object();
    public static final Set<String> LIZJ = new LinkedHashSet();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(27));
    public static int LJ;

    public static boolean LIZJ(String str) {
        synchronized (LIZIZ) {
            if (str != null) {
                if (str.length() != 0) {
                    if (LIZ.length() != 0 && str.compareTo(LIZ) <= 0) {
                        return false;
                    }
                    LIZ = str;
                    return true;
                }
            }
            return false;
        }
    }

    public static void LIZIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C21428418ml.LJIIIIZZ) {
            return;
        }
        if (!(!LIZJ.isEmpty()) && C21428418ml.LJII) {
            BuildersKt__Builders_commonKt.launch$default(C373580Ee1.LIZ(), null, null, new AtmTrackConfigHandler$loadLocalGeckoFile$1(context, null), 3, null).invokeOnCompletion(AFLambdaS403S0000000_44.get$arr$(0));
        }
        final String str = C21428418ml.LJ;
        if (str != null && str.length() != 0) {
            LIZ(context, str, true);
            GeckoGlobalManager.registerGeckoUpdateListener(new GeckoUpdateListener() { // from class: X.18mM
                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onActivateSuccess(UpdatePackage updatePackage) {
                    String channel;
                    super.onActivateSuccess(updatePackage);
                    if (updatePackage != null) {
                        channel = updatePackage.getChannel();
                    } else {
                        channel = null;
                    }
                    if (!Intrinsics.areEqual(channel, "spider_atp_track_rules")) {
                        return;
                    }
                    C21426418mR.LJIIIIZZ("success", "activate", null);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onDownloadSuccess(UpdatePackage updatePackage) {
                    String channel;
                    super.onDownloadSuccess(updatePackage);
                    if (updatePackage != null) {
                        channel = updatePackage.getChannel();
                    } else {
                        channel = null;
                    }
                    if (!Intrinsics.areEqual(channel, "spider_atp_track_rules")) {
                        return;
                    }
                    C21426418mR.LJIIIIZZ("success", "download", null);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onUpdateStart(UpdatePackage updatePackage) {
                    String channel;
                    super.onUpdateStart(updatePackage);
                    if (updatePackage != null) {
                        channel = updatePackage.getChannel();
                    } else {
                        channel = null;
                    }
                    if (!Intrinsics.areEqual(channel, "spider_atp_track_rules")) {
                        return;
                    }
                    C21426418mR.LJFF(Boolean.TRUE, null, true);
                    C21426418mR.LJIIIIZZ("start", null, null);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onActivateFail(UpdatePackage updatePackage, Throwable th) {
                    String channel;
                    String message;
                    super.onActivateFail(updatePackage, th);
                    if (updatePackage != null) {
                        channel = updatePackage.getChannel();
                    } else {
                        channel = null;
                    }
                    if (!Intrinsics.areEqual(channel, "spider_atp_track_rules")) {
                        return;
                    }
                    if (th == null || (message = th.getMessage()) == null) {
                        message = "";
                    }
                    C21426418mR.LJIIIIZZ("error", "activate", message);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onDownloadFail(UpdatePackage updatePackage, Throwable th) {
                    String channel;
                    String message;
                    super.onDownloadFail(updatePackage, th);
                    if (updatePackage != null) {
                        channel = updatePackage.getChannel();
                    } else {
                        channel = null;
                    }
                    if (!Intrinsics.areEqual(channel, "spider_atp_track_rules")) {
                        return;
                    }
                    if (th == null || (message = th.getMessage()) == null) {
                        message = "";
                    }
                    C21426418mR.LJIIIIZZ("error", "download", message);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
                    String channel;
                    String message;
                    super.onUpdateFailed(updatePackage, th);
                    if (updatePackage != null) {
                        channel = updatePackage.getChannel();
                    } else {
                        channel = null;
                    }
                    if (!Intrinsics.areEqual(channel, "spider_atp_track_rules")) {
                        return;
                    }
                    if (th == null || (message = th.getMessage()) == null) {
                        message = "";
                    }
                    C21426418mR.LJ(new AtpConfigResponse(null, -99, message), true, Boolean.TRUE, null, null);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                    String channel;
                    super.onUpdateSuccess(updatePackage, j);
                    if (updatePackage != null) {
                        channel = updatePackage.getChannel();
                    } else {
                        channel = null;
                    }
                    if (!Intrinsics.areEqual(channel, "spider_atp_track_rules")) {
                        return;
                    }
                    String str2 = AtmTrackConfigHandler.LIZ;
                    AtmTrackConfigHandler.LIZ(context, str, false);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZLLL(String str) {
        if (str != null) {
            LIZJ.clear();
            Map map = (Map) GsonProtectorUtils.fromJson(C463360HzX.LIZ, str, new TypeToken<Map<String, ? extends List<? extends TrackConfig>>>() { // from class: X.0Uvn
            }.getType());
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    LIZJ.add(entry.getKey());
                    C21426018mN c21426018mN = C21427318ma.LJ;
                    String str2 = (String) entry.getKey();
                    c21426018mN.getClass();
                    C21426018mN.LIZ(str2).LIZIZ((List) entry.getValue());
                }
            }
        }
    }

    public static void LIZ(Context context, String str, boolean z) {
        if (z) {
            C21426418mR.LJFF(Boolean.valueOf(!z), null, true);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        BuildersKt__Builders_commonKt.launch$default(C373580Ee1.LIZ(), null, null, new AtmTrackConfigHandler$readTrackConfigFromGecko$1(context, objectRef, str, z, null), 3, null).invokeOnCompletion(new ALambdaS110S0110000_44(z, objectRef, 0));
    }
}
