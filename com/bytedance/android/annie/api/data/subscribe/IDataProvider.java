package com.bytedance.android.annie.api.data.subscribe;

import com.bytedance.android.annie.api.data.subscribe.IDataProvider;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public interface IDataProvider<T> {
    JsonElement LIZ(String str);

    JsonElement LIZIZ(String str, JsonElement jsonElement);

    T LIZJ();

    JsonElement LIZLLL(List<String> list, JsonElement jsonElement);

    IDataProvider<T> LJFF();

    char LJI();

    JsonElement getValueByKey(String str, String str2);

    String key();

    /* renamed from: com.bytedance.android.annie.api.data.subscribe.IDataProvider$-CC, reason: invalid class name */
    public final /* synthetic */ class CC<T> {
        public static char $default$split(IDataProvider iDataProvider) {
            return '.';
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static IDataProvider $default$toFrozenState(final IDataProvider iDataProvider) {
            final JsonElement jsonTree;
            final Object objLIZJ = iDataProvider.LIZJ();
            if (objLIZJ instanceof JsonElement) {
                jsonTree = (JsonElement) objLIZJ;
            } else {
                jsonTree = GsonUtil.LIZ.toJsonTree(objLIZJ);
            }
            return new IDataProvider<T>(iDataProvider, objLIZJ, jsonTree) { // from class: X.0nAl
                public final IDataProvider<T> a;
                public final T b;
                public final JsonElement c;

                @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final /* synthetic */ JsonElement LIZIZ(String str, JsonElement jsonElement) {
                    return IDataProvider.CC.$default$getValueByKeyParam(this, str, jsonElement);
                }

                @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final /* synthetic */ JsonElement LIZLLL(List list, JsonElement jsonElement) {
                    return IDataProvider.CC.$default$getValueByKeyParam(this, list, jsonElement);
                }

                @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final /* synthetic */ IDataProvider LJFF() {
                    return IDataProvider.CC.$default$toFrozenState(this);
                }

                @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final /* synthetic */ char LJI() {
                    return IDataProvider.CC.$default$split(this);
                }

                @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final T LIZJ() {
                    return this.b;
                }

                @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final String key() {
                    return this.a.key();
                }

                @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final JsonElement LIZ(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    if (!this.c.isJsonObject()) {
                        return this.c;
                    }
                    return IDataProvider.CC.$default$getValueByKeyParam(this, key, this.c);
                }

                @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final JsonElement getValueByKey(String key, String url) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(url, "url");
                    return LIZ(key);
                }

                {
                    Intrinsics.checkNotNullParameter(iDataProvider, "delegate");
                    Intrinsics.checkNotNullParameter(jsonTree, "jsonElement");
                    this.a = iDataProvider;
                    this.b = objLIZJ;
                    this.c = jsonTree;
                }
            };
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static JsonElement $default$getValueByKey(IDataProvider iDataProvider, String key) {
            JsonElement jsonTree;
            Intrinsics.checkNotNullParameter(key, "key");
            Object objLIZJ = iDataProvider.LIZJ();
            if (objLIZJ != null) {
                if (objLIZJ instanceof JsonElement) {
                    jsonTree = (JsonElement) objLIZJ;
                } else {
                    jsonTree = GsonUtil.LIZ.toJsonTree(objLIZJ);
                }
                if (jsonTree != null) {
                    if (!jsonTree.isJsonObject()) {
                        return jsonTree;
                    }
                    return iDataProvider.LIZIZ(key, jsonTree);
                }
            }
            return new JsonObject();
        }

        public static JsonElement $default$getValueByKey(IDataProvider iDataProvider, String key, String url) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(url, "url");
            return iDataProvider.LIZ(key);
        }

        public static JsonElement $default$getValueByKeyParam(IDataProvider iDataProvider, String keyParam, JsonElement element) {
            Intrinsics.checkNotNullParameter(keyParam, "keyParam");
            Intrinsics.checkNotNullParameter(element, "element");
            if (keyParam.length() == 0) {
                return element;
            }
            return iDataProvider.LIZLLL(StringsKt__StringsKt.split$default((CharSequence) keyParam, new char[]{iDataProvider.LJI()}, false, 0, 6, (Object) null), element);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v2, types: [T, com.google.gson.JsonElement, com.google.gson.JsonObject] */
        /* JADX WARN: Type inference failed for: r5v0, types: [T, com.google.gson.JsonElement, com.google.gson.JsonObject] */
        public static JsonElement $default$getValueByKeyParam(IDataProvider iDataProvider, List paths, JsonElement element) {
            Intrinsics.checkNotNullParameter(paths, "paths");
            Intrinsics.checkNotNullParameter(element, "element");
            ?? r5 = (T) new JsonObject();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = r5;
            int i = 0;
            for (T t2 : paths) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) t2;
                if (element instanceof JsonObject) {
                    element = element.getAsJsonObject().get(str);
                } else {
                    element = JsonNull.INSTANCE;
                }
                if (i == paths.size() - 1) {
                    ((JsonElement) objectRef.element).getAsJsonObject().add(str, element);
                } else {
                    ?? r1 = (T) new JsonObject();
                    ((JsonElement) objectRef.element).getAsJsonObject().add(str, r1);
                    objectRef.element = r1;
                }
                i = i2;
            }
            return r5;
        }
    }
}
