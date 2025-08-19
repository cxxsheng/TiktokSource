package com.bytedance.android.ec.sdk.helper;

import X.C0D1X;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.local.api.ErrorType;
import com.bytedance.android.ec.local.api.IECLocalLogApi;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.buynow.IDebugShoppingService;
import com.bytedance.android.ec.local.api.debug.IECDebugContextRegistry;
import com.bytedance.android.ec.local.api.live.ligo.ILiveLigoDebugService;
import com.bytedance.android.ec.local.api.slice.ISliceDebugService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECLocalService {
    public static final ECLocalService INSTANCE = new ECLocalService();
    public static IECLocalService LIZ;

    public final IECLocalService getInstance() {
        IECLocalService iECLocalService;
        if (ECAppInfoService.INSTANCE.isLocalTest() && ((iECLocalService = LIZ) == null || Intrinsics.areEqual(C0D1X.class, iECLocalService.getClass()))) {
            IECLocalService localService = IECLocalService.Companion.getLocalService();
            if (localService == null) {
                localService = new IECLocalService() { // from class: X.0D1X
                    @Override // com.bytedance.android.ec.local.api.IECLocalService
                    public final void LIZ() {
                    }

                    @Override // com.bytedance.android.ec.local.api.IECLocalService
                    public final void LIZJ(String tag, String msg, ErrorType type) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        Intrinsics.checkNotNullParameter(type, "type");
                    }

                    @Override // com.bytedance.android.ec.local.api.IECLocalService
                    public final void LJ() {
                    }

                    @Override // com.bytedance.android.ec.local.api.IECLocalService
                    public final IECDebugContextRegistry debugContextRegistry() {
                        return null;
                    }

                    @Override // com.bytedance.android.ec.local.api.IECLocalService
                    public final IDebugShoppingService debugShopping() {
                        return null;
                    }

                    @Override // com.bytedance.android.ec.local.api.IECLocalService
                    public final <T> T getLiveSettingsValue(String key, T defaultValue, Function0<? extends T> origin) {
                        Intrinsics.checkNotNullParameter(key, "key");
                        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
                        Intrinsics.checkNotNullParameter(origin, "origin");
                        return null;
                    }

                    @Override // com.bytedance.android.ec.local.api.IECLocalService
                    public final Object getVmSdkSetting() {
                        return null;
                    }

                    @Override // com.bytedance.android.ec.local.api.IECLocalService
                    public final void injectUIInfo(View view, Object obj) {
                        Intrinsics.checkNotNullParameter(view, "view");
                    }

                    @Override // com.bytedance.android.ec.local.api.IECLocalService
                    public final void insertAptInfo(int i, JSONObject params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // com.bytedance.android.ec.local.api.IECLocalService
                    public final boolean isExplainedPreloadPdp() {
                        return false;
                    }

                    @Override // com.bytedance.android.ec.local.api.IECLocalService
                    public final ILiveLigoDebugService liveLigoDebugService() {
                        return null;
                    }

                    @Override // com.bytedance.android.ec.local.api.IECLocalService
                    public final IECLocalLogApi localLog() {
                        return null;
                    }

                    @Override // com.bytedance.android.ec.local.api.IECLocalService
                    public final <T> void registerLiveABData(Class<T> clazz) {
                        Intrinsics.checkNotNullParameter(clazz, "clazz");
                    }

                    @Override // com.bytedance.android.ec.local.api.IECLocalService
                    public final void showABPanel(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // com.bytedance.android.ec.local.api.IECLocalService
                    public final void showDebugFloatWindow() {
                    }

                    @Override // com.bytedance.android.ec.local.api.IECLocalService
                    public final ISliceDebugService sliceDebugShopping() {
                        return null;
                    }

                    @Override // com.bytedance.android.ec.local.api.IECLocalService
                    public final void LIZIZ(String item) {
                        Intrinsics.checkNotNullParameter(item, "item");
                    }

                    @Override // com.bytedance.android.ec.local.api.IECLocalService
                    public final void LIZLLL(Map entry) {
                        Intrinsics.checkNotNullParameter(entry, "entry");
                        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LocalService");
                        StringBuilder sb = new StringBuilder("[reportPageInfo]\n ");
                        ArrayList arrayList = new ArrayList(entry.size());
                        for (Map.Entry entry2 : entry.entrySet()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append((String) entry2.getKey());
                            sb2.append(':');
                            sb2.append((String) entry2.getValue());
                            arrayList.add(StringBuilderCache.release(sb2));
                        }
                        sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
                        eCLoggerTag.i(sb.toString());
                    }
                };
            }
            LIZ = localService;
        }
        return LIZ;
    }
}
