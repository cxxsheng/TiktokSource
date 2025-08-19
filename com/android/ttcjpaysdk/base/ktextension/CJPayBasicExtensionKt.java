package com.android.ttcjpaysdk.base.ktextension;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CJPayBasicExtensionKt {
    public static final Context getContext() {
        return ((CJHostService) CJServiceManager.INSTANCE.getServiceNonNull(CJHostService.class)).getHostApplication();
    }

    public static final Activity toActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }

    public static final int dp(float f) {
        DisplayMetrics displayMetrics;
        Resources resources = getContext().getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            return (int) ((f * displayMetrics.density) + 0.5f);
        }
        return 0;
    }

    public static final float dpF(int i) {
        DisplayMetrics displayMetrics;
        Resources resources = getContext().getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            return (i * displayMetrics.density) + 0.5f;
        }
        return 0.0f;
    }

    public static final int px(float f) {
        DisplayMetrics displayMetrics;
        Resources resources = getContext().getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            return (int) ((f / displayMetrics.density) + 0.5f);
        }
        return 0;
    }

    public static final int dp(int i) {
        DisplayMetrics displayMetrics;
        Resources resources = getContext().getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            return (int) ((i * displayMetrics.density) + 0.5f);
        }
        return 0;
    }

    public static final float dpF(float f) {
        DisplayMetrics displayMetrics;
        Resources resources = getContext().getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            return (f * displayMetrics.density) + 0.5f;
        }
        return 0.0f;
    }

    public static final <K, V> V getLastValue(LinkedHashMap<K, V> linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (!linkedHashMap.isEmpty()) {
            Set<Map.Entry<K, V>> setEntrySet = linkedHashMap.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            return (V) ((Map.Entry) CollectionsKt___CollectionsKt.last(setEntrySet)).getValue();
        }
        return null;
    }

    public static final int px(int i) {
        DisplayMetrics displayMetrics;
        Resources resources = getContext().getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            return (int) ((i / displayMetrics.density) + 0.5f);
        }
        return 0;
    }

    public static final int dip2px(float f, Context context) {
        DisplayMetrics displayMetrics;
        Resources resources = getContext().getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            return (int) ((f * displayMetrics.density) + 0.5f);
        }
        return 0;
    }

    public static final float dip2pxF(float f, Context context) {
        DisplayMetrics displayMetrics;
        Resources resources = getContext().getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            return (f * displayMetrics.density) + 0.5f;
        }
        return 0.0f;
    }

    public static final int px2dip(float f, Context context) {
        DisplayMetrics displayMetrics;
        Resources resources = getContext().getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            return (int) ((f / displayMetrics.density) + 0.5f);
        }
        return 0;
    }
}
