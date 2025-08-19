package com.bytedance.android.ec.core.bullet.utils;

import android.net.Uri;
import com.bytedance.ies.bullet.service.schema.interceptor.LynxUrlInterceptor;
import com.bytedance.ies.bullet.service.schema.interceptor.PackagesInterceptor;
import com.bytedance.ies.bullet.service.sdk.SchemaConfig;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ECBulletUriBuilder {
    public static final ECBulletUriBuilder INSTANCE = new ECBulletUriBuilder();

    public final Uri oldToNew(String oldUri) {
        Intrinsics.checkNotNullParameter(oldUri, "oldUri");
        return oldToNew(oldUri, "e_commerce");
    }

    public final Uri oldToNew(String oldUri, String str) {
        List<String> listListOf;
        Intrinsics.checkNotNullParameter(oldUri, "oldUri");
        if (str != null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(str);
        } else {
            listListOf = null;
        }
        return oldToNew(oldUri, listListOf);
    }

    public final Uri buildLynxUrl(String surl, String str) {
        List listListOf;
        Intrinsics.checkNotNullParameter(surl, "surl");
        Uri uri = Uri.parse(surl);
        SchemaConfig schemaConfig = new SchemaConfig();
        schemaConfig.addInterceptor(new LynxUrlInterceptor(null, null, surl));
        if (str == null || (listListOf = CollectionsKt__CollectionsJVMKt.listOf(str)) == null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf("e_commerce");
        }
        schemaConfig.addInterceptor(new PackagesInterceptor(listListOf));
        SchemaService companion = SchemaService.Companion.getInstance();
        Intrinsics.checkNotNull(uri);
        companion.bindConfig(uri, schemaConfig);
        return uri;
    }

    public final Uri oldToNew(String oldUri, List<String> list) {
        Intrinsics.checkNotNullParameter(oldUri, "oldUri");
        Uri uri = Uri.parse(oldUri);
        SchemaConfig schemaConfig = new SchemaConfig();
        if (list != null) {
            schemaConfig.addInterceptor(new PackagesInterceptor(list));
        }
        SchemaService companion = SchemaService.Companion.getInstance();
        Intrinsics.checkNotNull(uri);
        companion.bindConfig(uri, schemaConfig);
        return uri;
    }
}
