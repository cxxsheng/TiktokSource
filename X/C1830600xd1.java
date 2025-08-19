package X;

import com.bytedance.keva.Keva;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xd1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830600xd1 {
    public final Keva LIZ;
    public final Gson LIZIZ;

    public C1830600xd1() {
        Keva repo = Keva.getRepo("dou_lab_switch");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
        this.LIZIZ = new Gson();
    }
}
