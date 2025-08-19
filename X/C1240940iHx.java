package X;

import com.ss.android.ugc.aweme.feed.util.FollowHunterLogKt;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0iHx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1240940iHx implements InterfaceC1240890iHs {
    public static final C1240940iHx LIZIZ = new C1240940iHx();
    public final /* synthetic */ InterfaceC1240890iHs LIZ = (InterfaceC1240890iHs) FollowHunterLogKt.LIZ.getValue();

    @Override // X.InterfaceC1240890iHs
    public final void LIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ.LIZ(message);
    }

    @Override // X.InterfaceC1240890iHs
    public final void LIZIZ(String message, Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ.LIZIZ(message, th);
    }

    @Override // X.InterfaceC1240890iHs
    public final void LIZJ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ.LIZJ(message);
    }

    @Override // X.InterfaceC1240890iHs
    public final void LIZLLL() {
        this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC1240890iHs
    public final void LJ(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.LJ(msg, th);
    }

    @Override // X.InterfaceC1240890iHs
    public final void LJFF(String str, String str2, JSONObject jSONObject) {
        this.LIZ.LJFF(str, str2, jSONObject);
    }

    @Override // X.InterfaceC1240890iHs
    public final void LJI(String str, String str2, String str3, String str4, String str5, int i, JSONObject jSONObject) {
        this.LIZ.LJI(str, str2, str3, str4, str5, i, jSONObject);
    }

    @Override // X.InterfaceC1240890iHs
    public final void LJII(String str, String str2, Map<String, String> map, Throwable th) {
        this.LIZ.LJII(str, str2, map, th);
    }

    @Override // X.InterfaceC1240890iHs
    public final void d(String str, String str2) {
        this.LIZ.d(str, str2);
    }

    @Override // X.InterfaceC1240890iHs
    public final void debug(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ.debug(tag, str);
    }

    @Override // X.InterfaceC1240890iHs
    public final void e(String str, String str2, Throwable th) {
        this.LIZ.e(str, str2, th);
    }

    @Override // X.InterfaceC1240890iHs
    public final void error(String tag, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ.error(tag, str, th);
    }

    @Override // X.InterfaceC1240890iHs
    public final void i(String str, String str2) {
        this.LIZ.i(str, str2);
    }

    @Override // X.InterfaceC1240890iHs
    public final void i(String str, String str2, String str3) {
        this.LIZ.i(str, str2, str3);
    }

    @Override // X.InterfaceC1240890iHs
    public final void i(String str, String str2, Map<String, String> map) {
        this.LIZ.i(str, str2, map);
    }

    @Override // X.InterfaceC1240890iHs
    public final void info(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ.info(tag, str);
    }

    @Override // X.InterfaceC1240890iHs
    public final void w(String str, String str2) {
        this.LIZ.w(str, str2);
    }

    @Override // X.InterfaceC1240890iHs
    public final void warn(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ.warn(tag, str);
    }

    static {
        Intrinsics.checkNotNullExpressionValue(UUID.randomUUID().toString(), "toString(...)");
    }
}
