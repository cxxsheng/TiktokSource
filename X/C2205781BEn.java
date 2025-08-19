package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import com.bytedance.nita.Nita;
import com.ss.android.ugc.aweme.c2page.api.IC2CardService;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2NitaPreloadContextOpt;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.nita.C2NitaPreloadClient;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2205781BEn {
    public static final ConcurrentHashMap<String, C2NitaPreloadClient> LIZ = new ConcurrentHashMap<>();

    public static void LIZ(final Context context, String eventType, Map extra) {
        C12ZZ c12zz;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C2NitaPreloadClient c2NitaPreloadClient = LIZ.get(eventType);
        if (c2NitaPreloadClient == null) {
            c2NitaPreloadClient = new C2NitaPreloadClient(eventType);
            if (!c2NitaPreloadClient.LIZIZ) {
                c2NitaPreloadClient.LIZIZ = true;
                System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                IC2CardService.LIZ.getClass();
                arrayList.addAll(IC2CardService.Companion.LIZ().LJ(c2NitaPreloadClient.LIZ));
                arrayList.addAll(CollectionsKt___CollectionsKt.toMutableList((Collection) IC2CardService.Companion.LIZ().LJFF()));
                if (true ^ ((List) c2NitaPreloadClient.LIZJ.getValue()).isEmpty()) {
                    CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) new ALambdaS930S0100000_46(c2NitaPreloadClient, 93));
                }
                if (context != null && C2NitaPreloadContextOpt.LIZ()) {
                    context = new ContextWrapper(context) { // from class: X.0les
                        public Resources LIZ;

                        @Override // android.content.ContextWrapper, android.content.Context
                        public final Resources getResources() {
                            if (this.LIZ == null) {
                                this.LIZ = super.getResources();
                            }
                            Resources resources = this.LIZ;
                            Intrinsics.checkNotNull(resources);
                            return resources;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context);
                            Intrinsics.checkNotNullParameter(context, "context");
                        }
                    };
                }
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Nita nita = Nita.INSTANCE;
                    nita.addNitaView(((C2205791BEo) arrayList.get(i)).LIZ);
                    String str = ((C2205791BEo) arrayList.get(i)).LIZIZ;
                    int i2 = ((C2205791BEo) arrayList.get(i)).LIZJ;
                    if (context != null) {
                        c12zz = new C12ZZ(context);
                    } else {
                        c12zz = null;
                    }
                    nita.preCreateView(str, i2, c12zz);
                }
            }
        }
        LIZ.put(eventType, c2NitaPreloadClient);
    }
}
