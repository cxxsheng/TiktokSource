package X;

import com.bytedance.android.ec.yata.common.jsonadapter.PatchInfoFieldsAdapter;
import com.bytedance.android.ec.yata.common.patch.PatchInfo;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E5k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363130E5k {
    public static Gson LIZ;

    public static Gson LIZ() {
        if (LIZ == null) {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.serializeNulls();
            gsonBuilder.registerTypeAdapter(PatchInfo.class, new PatchInfoFieldsAdapter());
            LIZ = gsonBuilder.create();
        }
        Gson gson = LIZ;
        if (gson == null) {
            Intrinsics.throwNpe();
        }
        return gson;
    }
}
