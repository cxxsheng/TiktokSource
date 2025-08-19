package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.draft.database.DraftDatabaseService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GiQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427270GiQ {
    public static final C427270GiQ LIZ = new C427270GiQ();
    public static volatile C751210TSa LIZIZ;
    public static DraftDatabaseService LIZJ;

    public static InterfaceC427290GiS LIZIZ() {
        DraftDatabaseService draftDatabaseService = LIZJ;
        if (draftDatabaseService == null) {
            InterfaceC426800Ghf interfaceC426800GhfLIZ = LIZ();
            Intrinsics.checkNotNull(interfaceC426800GhfLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.draft.database.DraftDBHelper");
            DraftDatabaseService draftDatabaseService2 = ((C751210TSa) interfaceC426800GhfLIZ).LIZLLL;
            LIZJ = draftDatabaseService2;
            Intrinsics.checkNotNullExpressionValue(draftDatabaseService2, "also(...)");
            return draftDatabaseService2;
        }
        return draftDatabaseService;
    }

    public static InterfaceC426800Ghf LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getInstance]: mInstance = ");
        sb.append(LIZIZ);
        C426430Gh4.LIZIZ("NewDraftTableProxy", StringBuilderCache.release(sb));
        if (LIZIZ == null) {
            synchronized (C427270GiQ.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C751210TSa();
                }
            }
        }
        C751210TSa c751210TSa = LIZIZ;
        Intrinsics.checkNotNull(c751210TSa);
        return c751210TSa;
    }
}
