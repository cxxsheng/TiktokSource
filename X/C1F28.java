package X;

import android.app.Activity;
import android.util.AndroidRuntimeException;
import android.view.View;
import com.bytedance.android.bst.api.BaseBstModel;
import com.bytedance.android.bst.api.BstBindItem;
import com.bytedance.android.bst.api.BstItem;
import com.bytedance.android.bst.api.click.AutoClickFrom;
import com.bytedance.android.bst.api.config.IBstConfigProvider;
import com.bytedance.android.bst.api.config.PageConfig;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.bst.api.lynx.JsBridgeExposureData;
import com.bytedance.android.bst.api.lynx.LynxInjectData;
import com.bytedance.android.bst.api.saas.SaasService;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F28, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F28 implements C1F2E {
    public static final C1F28 LIZIZ = new C1F28();
    public static final SaasService LIZ = new SaasService();

    @Override // X.C1F2E
    public final void bindView(View view, String str, BaseBstModel baseBstModel, BstBindItem bstBindItem, Object obj) {
    }

    @Override // X.C1F2E
    public final void configPage(Activity activity, PageConfig pageConfig) {
    }

    @Override // X.C1F2E
    public final LynxInjectData createLynxInjectRawData(Object obj) {
        return null;
    }

    @Override // X.C1F2E
    public final void forbidBubble(View view) {
    }

    @Override // X.C1F2E
    public final String getBstTag(String str) {
        return null;
    }

    @Override // X.C1F2E
    public final void init(C1257660iiv c1257660iiv) {
    }

    @Override // X.C1F2E
    public final void initOpt(IBstConfigProvider iBstConfigProvider) {
    }

    @Override // X.C1F2E
    public final void initOptBySpi() {
    }

    @Override // X.C1F2E
    public final void sendBstExposureByJsBridge(View view, JsBridgeExposureData jsBridgeExposureData) {
    }

    @Override // X.C1F2E
    public final void sendEvent(View view, String str, Map<String, ? extends Object> map, boolean z, String str2, BaseBstModel baseBstModel) {
    }

    @Override // X.C1F2E
    public final void trackClick(BtmItemBuilder btmItemBuilder, BaseBstModel baseBstModel) {
    }

    @Override // X.C1F2E
    public final void updateSettings() {
    }

    @Override // X.C1F2E
    public final InterfaceC823740WCz getClickCatchGlue() {
        return new InterfaceC823740WCz() { // from class: X.0WG8
            @Override // X.InterfaceC823740WCz
            public final void LIZ(View view, AutoClickFrom autoClickFrom) {
            }

            @Override // X.InterfaceC823740WCz
            public final void onItemClick() {
            }
        };
    }

    @Override // X.C1F2E
    public final void clickTrack(BstItem bstItem) {
        SaasService saasService = LIZ;
        saasService.getClass();
        saasService.LIZIZ(bstItem.LJIIIIZZ);
        bstItem.LIZIZ().report(bstItem.LIZ(), new LinkedHashMap());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(bstItem.LIZ);
        sb.append(" emit");
        ExtKt.LIZIZ("SaasService", "clickTrack", StringBuilderCache.release(sb));
    }

    @Override // X.C1F2E
    public final void autoShowTrack(BstItem bstItem) {
        String strValueOf;
        SaasService saasService = LIZ;
        saasService.getClass();
        saasService.LIZIZ(bstItem.LJIIIIZZ);
        Activity activity = ExtKt.getActivity(bstItem.LJIIIIZZ);
        if (activity == null) {
            bstItem.LIZIZ().report(bstItem.LIZ(), new LinkedHashMap());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(bstItem.LIZ);
            sb.append(" emit for activity is null");
            ExtKt.LIZIZ("SaasService", "autoShowTrack", StringBuilderCache.release(sb));
            return;
        }
        String str = bstItem.LJ;
        if (str != null && str.length() != 0) {
            Object obj = bstItem.LJIIIIZZ;
            Object obj2 = bstItem.LIZLLL;
            if (obj2 instanceof String) {
                strValueOf = (String) obj2;
            } else {
                if (obj2 != null) {
                    obj = obj2;
                }
                strValueOf = String.valueOf(System.identityHashCode(obj));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append('_');
            sb2.append(strValueOf);
            String strRelease = StringBuilderCache.release(sb2);
            List<C1758700vl3> arrayList = (List) ((LinkedHashMap) saasService.LIZIZ).get(new C04SC(activity));
            if (arrayList != null) {
                Iterator<T> it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((C1758700vl3) next).LIZ, strRelease)) {
                        if (next != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(bstItem.LIZ);
                            sb3.append(" intercept,for exposure repeat");
                            ExtKt.LIZIZ("SaasService", "autoShowTrack", StringBuilderCache.release(sb3));
                            return;
                        }
                    }
                }
            } else {
                arrayList = new ArrayList<>();
            }
            arrayList.add(new C1758700vl3(strRelease, bstItem.LJI));
            saasService.LIZIZ.put(new C04SC<>(activity), arrayList);
            bstItem.LIZIZ().report(bstItem.LIZ(), new LinkedHashMap());
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(bstItem.LIZ);
            sb4.append(" emit");
            ExtKt.LIZIZ("SaasService", "autoShowTrack", StringBuilderCache.release(sb4));
            return;
        }
        throw new AndroidRuntimeException("rule key is null");
    }

    @Override // X.C1F2E
    public final void clearViewStatusCache(View view, int i) {
        LIZ.LIZ(view, i);
    }
}
