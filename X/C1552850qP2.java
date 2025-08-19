package X;

import android.os.Bundle;
import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import com.ss.android.ugc.aweme.commercialize.ab.FeedAdLynxRenderStrategyAB;
import com.ss.android.ugc.aweme.commercialize.utils.FeedAdLynxOptScene;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0qP2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552850qP2 {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public final Bundle LIZIZ;
    public final FeedAdLynxOptScene LIZJ;
    public final AtomicBoolean LIZLLL;
    public final AtomicBoolean LJ;

    public final void LIZLLL() {
        this.LJ.set(true);
    }

    public final void LIZ() {
        this.LIZLLL.set(true);
        this.LJ.set(true);
    }

    public final Bundle LIZIZ() {
        boolean zLIZ;
        boolean z;
        boolean zLIZ2;
        boolean z2;
        Bundle bundle = this.LIZIZ;
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (this.LIZ == null) {
            return bundle;
        }
        if (this.LIZLLL.get()) {
            String str = this.LIZ;
            FeedAdLynxOptScene feedAdLynxOptScene = this.LIZJ;
            Bundle bundle2 = new Bundle();
            if (str != null && (StringsKt__StringsJVMKt.startsWith$default(str, "aweme://lynxview", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://lynxview", false, 2, null))) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 || NetworkUtils.LIZJ(str)) {
                bundle2.putBoolean("use_xbridge3", LIZJ(feedAdLynxOptScene));
            }
            bundle.putAll(bundle2);
        }
        if (this.LJ.get()) {
            String str2 = this.LIZ;
            FeedAdLynxOptScene feedAdLynxOptScene2 = this.LIZJ;
            Bundle bundle3 = new Bundle();
            int[] iArr = C1557010qVk.LIZ;
            int i = iArr[feedAdLynxOptScene2.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 4) {
                        zLIZ = FeedAdLynxRenderStrategyAB.LIZ(3, 1);
                    } else {
                        switch (i) {
                            case 9:
                                zLIZ = FeedAdLynxRenderStrategyAB.LIZ(6, 1);
                                break;
                            case 10:
                                zLIZ = FeedAdLynxRenderStrategyAB.LIZ(9, 1);
                                break;
                            case 11:
                                zLIZ = FeedAdLynxRenderStrategyAB.LIZ(12, 1);
                                break;
                            case 12:
                                zLIZ = FeedAdLynxRenderStrategyAB.LIZ(15, 1);
                                break;
                        }
                    }
                } else {
                    zLIZ = FeedAdLynxRenderStrategyAB.LIZ(18, 1);
                }
            } else {
                zLIZ = FeedAdLynxRenderStrategyAB.LIZ(0, 1);
            }
            if (zLIZ && !bundle3.containsKey("thread_strategy")) {
                bundle3.putInt("thread_strategy", ThreadStrategyForRendering.MULTI_THREADS.id());
                bundle3.putInt("enable_sync_flush", 1);
            }
            int i2 = iArr[feedAdLynxOptScene2.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        zLIZ2 = FeedAdLynxRenderStrategyAB.LIZ(3, 2);
                    } else {
                        switch (i2) {
                            case 9:
                                zLIZ2 = FeedAdLynxRenderStrategyAB.LIZ(6, 2);
                                break;
                            case 10:
                                zLIZ2 = FeedAdLynxRenderStrategyAB.LIZ(9, 2);
                                break;
                            case 11:
                                zLIZ2 = FeedAdLynxRenderStrategyAB.LIZ(12, 2);
                                break;
                            case 12:
                                zLIZ2 = FeedAdLynxRenderStrategyAB.LIZ(15, 2);
                                break;
                        }
                    }
                } else {
                    zLIZ2 = FeedAdLynxRenderStrategyAB.LIZ(18, 2);
                }
                z = false;
            } else {
                z = false;
                zLIZ2 = FeedAdLynxRenderStrategyAB.LIZ(0, 2);
            }
            if (zLIZ2) {
                if (!bundle3.containsKey("render_temp_in_main")) {
                    bundle3.putBoolean("render_temp_in_main", z);
                }
                if (!bundle3.containsKey("read_res_info_in_main")) {
                    bundle3.putBoolean("read_res_info_in_main", z);
                }
            }
            if (C1550810qLk.LIZ(str2, feedAdLynxOptScene2)) {
                bundle3.putBoolean("force_lifecycle_on_ui", true);
            }
            bundle.putAll(bundle3);
        }
        return bundle;
    }

    public static boolean LIZJ(FeedAdLynxOptScene feedAdLynxOptScene) {
        switch (C1557010qVk.LIZ[feedAdLynxOptScene.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    public C1552850qP2(String str, Bundle bundle, FeedAdLynxOptScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = str;
        this.LIZIZ = bundle;
        this.LIZJ = scene;
        this.LIZLLL = new AtomicBoolean(false);
        this.LJ = new AtomicBoolean(false);
    }
}
