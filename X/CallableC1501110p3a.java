package X;

import android.util.LruCache;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.streak.pet.cache.PetInviteCache;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS5S0201100_31;

/* renamed from: X.0p3a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class CallableC1501110p3a<V> implements Callable {
    public final /* synthetic */ C970260bFN a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Function0<Unit> c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public CallableC1501110p3a(int i, long j, long j2, C970260bFN c970260bFN, Function0 function0) {
        this.a = c970260bFN;
        this.b = i;
        this.c = function0;
        this.d = j;
        this.e = j2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C970260bFN c970260bFN = this.a;
        final Conversation conversation = c970260bFN.LIZ;
        final int i = this.b;
        final Function0<Unit> function0 = this.c;
        final long j = this.d;
        final long j2 = this.e;
        Function3<String, String, Boolean, Unit> function3 = new Function3<String, String, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.streak.pet.util.PetInviteUtil$clientToAcceptPetElfInvite$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x00c7  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00e6  */
            @Override // kotlin.jvm.functions.Function3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.String r39, java.lang.String r40, java.lang.Boolean r41) {
                /*
                    Method dump skipped, instructions count: 337
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.pet.util.PetInviteUtil$clientToAcceptPetElfInvite$1$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
        long conversationShortId = c970260bFN.LIZ.getConversationShortId();
        LruCache<Long, C1501120p3b> lruCache = PetInviteCache.LIZ;
        PetInviteCache.LIZLLL(conversationShortId, new ALambdaS5S0201100_31(i, (int) c970260bFN, (C970260bFN) function3, (Function3<? super String, ? super String, ? super Boolean, Unit>) conversationShortId, 1L));
        return Unit.INSTANCE;
    }
}
