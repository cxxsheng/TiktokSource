package X;

import android.content.Context;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pFY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508530pFY {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String str, Map map, final InterfaceC1508510pFW interfaceC1508510pFW) {
        Map<String, Object> mutableMap;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openSchemaWithSearchQueue: ");
        sb.append(str);
        C1181120gjT.LIZ("SearchPopupManager", StringBuilderCache.release(sb));
        if (context == null) {
            interfaceC1508510pFW.onFailed("context is null");
            return;
        }
        if (str != null && str.length() != 0) {
            if (!interfaceC1508510pFW.LIZ()) {
                interfaceC1508510pFW.onFailed("canOpenSchema is false");
                return;
            }
            IBulletService iBulletServiceCreateIBulletServicebyMonsterPlugin = BulletService.createIBulletServicebyMonsterPlugin(false);
            if (map != null) {
                mutableMap = MapsKt__MapsKt.toMutableMap(map);
            } else {
                mutableMap = null;
            }
            if (!iBulletServiceCreateIBulletServicebyMonsterPlugin.open(context, str, null, null, null, mutableMap, new IBulletUILifecycleListener() { // from class: X.0pFX
                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onClose(IBulletUIComponent component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    InterfaceC1508510pFW interfaceC1508510pFW2 = interfaceC1508510pFW;
                    if (interfaceC1508510pFW2 != null) {
                        interfaceC1508510pFW2.onClose();
                    }
                }

                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onLoadSuccess(IBulletUIComponent component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    InterfaceC1508510pFW interfaceC1508510pFW2 = interfaceC1508510pFW;
                    if (interfaceC1508510pFW2 != null) {
                        interfaceC1508510pFW2.onLoadSuccess();
                    }
                }

                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onOpen(IBulletUIComponent component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    InterfaceC1508510pFW interfaceC1508510pFW2 = interfaceC1508510pFW;
                    if (interfaceC1508510pFW2 != null) {
                        interfaceC1508510pFW2.onOpen();
                    }
                }

                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    InterfaceC1508510pFW interfaceC1508510pFW2 = interfaceC1508510pFW;
                    if (interfaceC1508510pFW2 != null) {
                        interfaceC1508510pFW2.onLoadFailed(throwable);
                    }
                }
            }, null)) {
                interfaceC1508510pFW.onFailed("open schema failed");
                return;
            }
            return;
        }
        interfaceC1508510pFW.onFailed("schema is empty");
    }
}
