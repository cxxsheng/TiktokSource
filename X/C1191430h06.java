package X;

import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.op.api.ISearchInitService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h06, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1191430h06 implements ISearchInitService {
    public static final C1191430h06 LIZIZ = new C1191430h06();
    public final /* synthetic */ ISearchInitService LIZ = ISearchService.Companion.LIZ(ISearchService.LIZ).initService();

    @Override // com.ss.android.ugc.aweme.search.op.api.ISearchInitService
    public final void initSettings(JsonObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ.initSettings(json);
    }
}
