package X;

import com.bytedance.android.blender.base.core.network.prefetch.BlenderResponseAdapter;
import com.bytedance.android.ec.model.BlenderResponse;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/* renamed from: X.02Ll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C615402Ll {
    public static final Gson LIZ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(BlenderResponse.class, new BlenderResponseAdapter());
        LIZ = gsonBuilder.create();
    }
}
