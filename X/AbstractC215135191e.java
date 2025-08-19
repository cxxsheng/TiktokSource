package X;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.191e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC215135191e {
    public final C191Z LIZ;
    public final C146D LIZIZ;

    public abstract void LIZ();

    public AbstractC215135191e(Pair<String, ? extends JSONObject> pair, C191Z c191z, C146D provider) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = c191z;
        this.LIZIZ = provider;
    }
}
