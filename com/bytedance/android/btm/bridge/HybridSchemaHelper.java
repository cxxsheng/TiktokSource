package com.bytedance.android.btm.bridge;

import android.net.Uri;
import android.view.View;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.btm.api.SDKInnerApi;
import com.bytedance.android.btm.api.inner.ALogger;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class HybridSchemaHelper {
    public static final HybridSchemaHelper INSTANCE = new HybridSchemaHelper();
    public static final Map<View, String> viewPreBtmIdMap = Collections.synchronizedMap(new WeakHashMap());

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
    public final String tryGetSourceBtmToken(final View view) {
        if (view == null) {
            return null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = viewPreBtmIdMap.get(view);
        objectRef.element = str;
        if (str == 0 && SDKInnerApi.INSTANCE.fixSourceTokenError()) {
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                parent = null;
            }
            View view2 = (View) parent;
            while (view2 != null) {
                String str2 = viewPreBtmIdMap.get(view2);
                objectRef.element = str2;
                if (str2 != 0 || SDKInnerApi.INSTANCE.isHybridContainer(view2)) {
                    break;
                }
                Object parent2 = view2.getParent();
                if (!(parent2 instanceof View)) {
                    parent2 = null;
                }
                view2 = (View) parent2;
            }
        }
        ALogger.INSTANCE.btmLayer3("SourceBtmToken:HybridSchemaHelper.tryGetSourceBtmToken", false, new Function0<JSONObject>() { // from class: com.bytedance.android.btm.bridge.HybridSchemaHelper.tryGetSourceBtmToken.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JSONObject invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("view", view);
                jSONObject.putOpt("source_btm_token", objectRef.element);
                return jSONObject;
            }
        });
        return (String) objectRef.element;
    }

    public final void register(final View view, final Uri uri, boolean z) {
        String str;
        if (view != null && uri != null) {
            final String queryParameter = uri.getQueryParameter("source_btm_token");
            final String queryParameter2 = uri.getQueryParameter("btm_pre_id");
            Map<View, String> viewPreBtmIdMap2 = viewPreBtmIdMap;
            Intrinsics.checkExpressionValueIsNotNull(viewPreBtmIdMap2, "viewPreBtmIdMap");
            if (queryParameter != null) {
                str = queryParameter;
            } else {
                str = queryParameter2;
            }
            viewPreBtmIdMap2.put(view, str);
            ALogger.INSTANCE.btmLayer3("SourceBtmToken:HybridSchemaHelper.register", false, new Function0<JSONObject>() { // from class: com.bytedance.android.btm.bridge.HybridSchemaHelper.register.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ JSONObject invoke() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("view", view);
                    jSONObject.putOpt("source_btm_token", queryParameter);
                    jSONObject.putOpt("schema", uri);
                    jSONObject.putOpt("btm_pre_id", queryParameter2);
                    return jSONObject;
                }
            });
            if (z && (view instanceof HybridCard)) {
                View hybridView = ((HybridCard) view).getHybridView();
                if (viewPreBtmIdMap2.containsKey(hybridView) && viewPreBtmIdMap2.get(hybridView) == null) {
                    viewPreBtmIdMap2.put(hybridView, viewPreBtmIdMap2.get(view));
                }
            }
        }
    }
}
