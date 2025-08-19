package X;

import android.content.Context;
import com.ugc.android.clientai.lang.model.engine.ILangEngineReflect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13JT, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13JT {
    public final Context LIZ;
    public final String LIZIZ;
    public Class<? extends ILangEngineReflect> LIZJ;
    public final C13JG LIZLLL;
    public C13JY LJ;
    public C13JZ LJFF;

    public C13JT(Context context, String scene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = context;
        this.LIZIZ = scene;
        this.LIZLLL = new C13JG(null);
    }
}
