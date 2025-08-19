package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.dito.core.DitoCommonDialogFragment;
import com.bytedance.locallife.poi.fragment.PoiDetailBizContainerFragment;
import com.bytedance.locallife.poi.newdetail.PoiDetailNewPageManager;
import com.bytedance.locallife.poi.utils.backtopage.PageStackLifecycle;
import com.bytedance.locallife.poi.utils.backtopage.PoiPageControl;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchType;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zf0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1908710zf0 implements C16IU {
    @Override // X.C16IU
    public final void initialize() {
    }

    public final void LJIIIZ() {
        DitoCommonDialogFragment ditoCommonDialogFragment;
        WeakReference<DitoCommonDialogFragment> weakReference = PoiDetailNewPageManager.LJI;
        if (weakReference != null) {
            ditoCommonDialogFragment = weakReference.get();
        } else {
            ditoCommonDialogFragment = null;
        }
        PoiDetailNewPageManager.LIZ(ditoCommonDialogFragment);
    }

    public final void LIZ(final Function3<? super String, Object, ? super Map<String, String>, Boolean> interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Cube.LIZIZ = new InterfaceC1533840puN() { // from class: X.01p1
            @Override // X.InterfaceC1533840puN
            public final boolean intercept(String schema) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                return interceptor.invoke(schema, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", "cube_saas"))).booleanValue();
            }
        };
    }

    public final boolean LJIIIIZZ(String str) {
        Activity activity;
        boolean z;
        if (TextUtils.isEmpty(PoiDetailNewPageManager.LIZLLL)) {
            return PoiDetailNewPageManager.LIZJ;
        }
        Activity currentActivity = HostServiceUtilsKt.LJJII().getCurrentActivity();
        WeakReference<Activity> weakReference = PoiDetailNewPageManager.LJ;
        if (weakReference != null) {
            activity = weakReference.get();
        } else {
            activity = null;
        }
        if (currentActivity != null && activity != null && Intrinsics.areEqual(currentActivity, activity)) {
            z = true;
        } else {
            z = false;
        }
        if (PoiDetailNewPageManager.LIZJ && TextUtils.equals(PoiDetailNewPageManager.LIZLLL, str) && z) {
            return true;
        }
        return false;
    }

    public final PoiBundle LIZJ(PoiBundle poiBundle, Intent intent) {
        if (intent == null) {
            return null;
        }
        if (poiBundle == null) {
            return C207646167d.LIZ(intent);
        }
        C207646167d.LIZJ(poiBundle, intent);
        return poiBundle;
    }

    public final void LIZLLL(String str, String str2) {
        Lazy<Integer> lazy = PoiPageControl.b;
        if (C028N.LIZ(str)) {
            PageStackLifecycle pageStackLifecycleLIZ = C1908740zf3.LIZ();
            if (!pageStackLifecycleLIZ.LIZ().isEmpty() && str != null && str.length() != 0) {
                if (Intrinsics.areEqual(str2, "clear_top")) {
                    pageStackLifecycleLIZ.LIZIZ(str);
                    return;
                } else {
                    pageStackLifecycleLIZ.LIZIZ(str);
                    return;
                }
            }
            Activity currentActivity = HostServiceUtilsKt.LJJII().getCurrentActivity();
            if (currentActivity == null) {
                return;
            }
            currentActivity.finish();
        }
    }

    public boolean LJFF(FragmentActivity activity, PoiBundle poiBundle, C1913900znN pageParams, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        return PoiDetailNewPageManager.LJII(activity, poiBundle, pageParams, str);
    }

    public PoiDetailBizContainerFragment LIZIZ(FragmentActivity activity, PoiBundle poiBundle, C1913900znN pageParams, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        return PoiDetailNewPageManager.LIZ.LIZLLL(poiBundle, pageParams, str, SystemClock.elapsedRealtime(), null, null, null);
    }

    public final void LJII(PoiBundle poiBundle, String uuid, C1913900znN params, PrefetchType prefetchType) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(prefetchType, "prefetchType");
        C1903320zWJ.LIZLLL(uuid);
        PoiDetailNewPageManager.LIZJ(PoiDetailNewPageManager.LIZ, poiBundle, uuid, params, null, prefetchType, 8);
    }

    public final String LJI(String uuid, Intent intent, PoiBundle poiBundle, String poiEnterId, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(poiEnterId, "poiEnterId");
        return C1908410zeW.LIZ(uuid, intent, poiBundle, poiEnterId, bundle);
    }

    public boolean LJ(FragmentActivity activity, PoiBundle poiBundle, String str, Intent intent, String uuid, long j) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(poiBundle, "poiBundle");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        String str2 = poiBundle.from;
        C1908750zf4.LIZIZ = poiBundle.enterMethod;
        C1908750zf4.LIZJ = str2;
        C1908750zf4.LIZ = j;
        return PoiDetailNewPageManager.LJI(activity, poiBundle, str, intent, uuid);
    }
}
