package X;

import android.content.Context;
import com.bytedance.ies.bullet.core.kit.service.BaseBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.ss.android.ugc.aweme.sdk.WalletService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qMC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1551090qMC extends BaseBridgeService {
    @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
    public List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
        Map<String, IJavaMethod> mapBuildJavaMethods;
        Set<Map.Entry<String, IJavaMethod>> setEntrySet;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayList = new ArrayList();
        IESJsBridge iESJsBridge = (IESJsBridge) providerFactory.provideInstance(IESJsBridge.class);
        Object objProvideInstance = providerFactory.provideInstance(Context.class);
        if (iESJsBridge != null && objProvideInstance != null && (mapBuildJavaMethods = WalletService.createIWalletServicebyMonsterPlugin(false).buildJavaMethods(new WeakReference<>(objProvideInstance), iESJsBridge)) != null && (setEntrySet = mapBuildJavaMethods.entrySet()) != null && (r3 = setEntrySet.iterator()) != null) {
            for (Map.Entry<String, IJavaMethod> entry : setEntrySet) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    String key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    IJavaMethod value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, value, key));
                }
            }
        }
        return arrayList;
    }
}
