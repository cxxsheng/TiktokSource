package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sf7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1639700sf7 {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final JsonObject LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayLynxAlphaVideoEvent: resource is ");
        sb.append(this.LIZ);
        sb.append(", enableAudio is ");
        sb.append(this.LIZIZ);
        sb.append(", enableVibrate is ");
        sb.append(this.LIZJ);
        sb.append(", displayImmediateLy is ");
        sb.append(this.LIZLLL);
        sb.append(", aboveLynxView is ");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public C1639700sf7(String resource, boolean z, boolean z2, boolean z3, boolean z4, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        this.LIZ = resource;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = jsonObject;
    }
}
