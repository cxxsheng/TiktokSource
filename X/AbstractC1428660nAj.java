package X;

import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0nAj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1428660nAj<T> implements InterfaceC1428410nAK {
    public Gson a;
    public final char b;

    public abstract Object LIZIZ();

    public abstract InterfaceC1428390nAI<T> LJ();

    public char LIZLLL() {
        return this.b;
    }

    public final Gson LIZJ() {
        Gson gson = this.a;
        if (gson != null) {
            return gson;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gson");
        return null;
    }

    @Override // X.InterfaceC1428410nAK
    public final String getKey() {
        return LJ().getKeyString();
    }

    public AbstractC1428660nAj<T> LJII() {
        final JsonElement jsonTree;
        final Object objLIZIZ = LIZIZ();
        if (objLIZIZ instanceof JsonElement) {
            jsonTree = (JsonElement) objLIZIZ;
        } else {
            jsonTree = GsonProtectorUtils.toJsonTree(LIZJ(), objLIZIZ);
        }
        Intrinsics.checkNotNull(jsonTree);
        return new AbstractC1428660nAj<T>(this, objLIZIZ, jsonTree) { // from class: X.0nAk
            public final T c;
            public final JsonElement d;
            public final InterfaceC1428390nAI<T> e;

            @Override // X.AbstractC1428660nAj
            public final Object LIZIZ() {
                return this.c;
            }

            @Override // X.AbstractC1428660nAj
            public final InterfaceC1428390nAI<T> LJ() {
                return this.e;
            }

            @Override // X.AbstractC1428660nAj
            public final JsonElement LJFF(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (!this.d.isJsonObject()) {
                    return this.d;
                }
                return LJI(key, this.d);
            }

            {
                Intrinsics.checkNotNullParameter(this, "delegate");
                Intrinsics.checkNotNullParameter(jsonTree, "jsonElement");
                this.c = objLIZIZ;
                this.d = jsonTree;
                this.e = this.LJ();
            }
        };
    }

    public AbstractC1428660nAj() {
        BrowserServiceImpl.Companion.getClass();
        InterfaceC1455210nrY interfaceC1455210nrY = BrowserServiceImpl.diComponent;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.bytedance.android.live.browser.jsbridge.state.BaseState<kotlin.Any>");
        C1455140nrR c1455140nrR = (C1455140nrR) interfaceC1455210nrY;
        this.a = c1455140nrR.LJI.get();
        this.a = c1455140nrR.LIZ().LIZ.LJI.get();
        this.b = '.';
    }

    public JsonElement LJFF(String key) {
        JsonElement jsonTree;
        Intrinsics.checkNotNullParameter(key, "key");
        Object objLIZIZ = LIZIZ();
        if (objLIZIZ instanceof JsonElement) {
            jsonTree = (JsonElement) objLIZIZ;
        } else {
            jsonTree = GsonProtectorUtils.toJsonTree(LIZJ(), objLIZIZ);
        }
        if (!jsonTree.isJsonObject()) {
            Intrinsics.checkNotNull(jsonTree);
            return jsonTree;
        }
        Intrinsics.checkNotNull(jsonTree);
        return LJI(key, jsonTree);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.google.gson.JsonElement, com.google.gson.JsonObject] */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, com.google.gson.JsonElement, com.google.gson.JsonObject] */
    public final JsonElement LJI(String keyParam, JsonElement element) {
        Intrinsics.checkNotNullParameter(keyParam, "keyParam");
        Intrinsics.checkNotNullParameter(element, "element");
        int i = 0;
        List listDrop = CollectionsKt___CollectionsKt.drop(StringsKt__StringsKt.split$default((CharSequence) keyParam, new char[]{LIZLLL()}, false, 0, 6, (Object) null), 1);
        if (listDrop.isEmpty()) {
            return element;
        }
        ?? r6 = (T) new JsonObject();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = r6;
        for (T t2 : listDrop) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) t2;
            if (element.isJsonObject()) {
                element = element.getAsJsonObject().get(str);
            } else {
                element = JsonNull.INSTANCE;
            }
            Intrinsics.checkNotNull(element);
            if (i == listDrop.size() - 1) {
                ((JsonElement) objectRef.element).getAsJsonObject().add(str, element);
            } else {
                ?? r1 = (T) new JsonObject();
                ((JsonElement) objectRef.element).getAsJsonObject().add(str, r1);
                objectRef.element = r1;
            }
            i = i2;
        }
        return r6;
    }
}
