package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.dux.api.IDuxComponentService;
import com.bytedance.dux.token.FontModeToken;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.dux.DuxComponentServiceImpl;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XDw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849450XDw implements IDuxComponentService {
    public static final C849450XDw LIZIZ = new C849450XDw();
    public final /* synthetic */ IDuxComponentService LIZ = DuxComponentServiceImpl.LIZ();

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final int LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LIZIZ(context);
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final int LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LIZLLL(context);
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final Pair<Boolean, Boolean> LJ(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        return this.LIZ.LJ(componentId);
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final boolean LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final boolean LJI(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        return this.LIZ.LJI(componentId);
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final Pair<Boolean, JsonObject> LJII(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        return this.LIZ.LJII(componentId);
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final Activity getActivity() {
        return this.LIZ.getActivity();
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final FontModeToken getFontMode() {
        return this.LIZ.getFontMode();
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final String getHostGeckoAccessKey() {
        return this.LIZ.getHostGeckoAccessKey();
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final boolean isDebugMode() {
        return this.LIZ.isDebugMode();
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final boolean isPad() {
        return this.LIZ.isPad();
    }
}
