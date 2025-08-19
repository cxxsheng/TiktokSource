package X;

import android.view.View;
import com.bytedance.platform.aio.context.AioCallContext;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17fp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21130617fp {
    public final JsonObject LIZ;
    public final View LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final AioCallContext LJ;

    public C21130617fp(JsonObject args, View view, String str, String channelId, AioCallContext aioCallContext) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(aioCallContext, "aioCallContext");
        this.LIZ = args;
        this.LIZIZ = view;
        this.LIZJ = str;
        this.LIZLLL = channelId;
        this.LJ = aioCallContext;
    }
}
