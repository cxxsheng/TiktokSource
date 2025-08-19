package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BZc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2211131BZc extends AbstractC2211121BZb {
    public final String LJ;
    public final Map<String, String> LJFF;

    public /* synthetic */ C2211131BZc(String str) {
        this("page_resp", str, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2211131BZc(String stage, String str, Map map) {
        super("list_refresh_msg", str, map);
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.LJ = stage;
        this.LJFF = map;
    }
}
