package X;

import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.bytedance.revenue.platform.api.core.MapKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16fd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20874616fd implements InterfaceC2359281HGx {
    public static final C20874616fd a = new C20874616fd();
    public static final Map<String, InterfaceC19514111Ge> b = MapKt.kmpMapOf(TuplesKt.to("InIntercomInjector", new InterfaceC19514111Ge() { // from class: X.170W
        /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
        @Override // X.InterfaceC19514111Ge
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void filter(java.util.Map<java.lang.String, java.lang.String> r3) {
            /*
                r2 = this;
                java.lang.String r0 = "params"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                X.170Z r0 = com.bytedance.android.live.revlink.impl.intercomment.InteractCommentDataContext.p
                r0.getClass()
                com.bytedance.android.live.revlink.impl.intercomment.InteractCommentDataContext r0 = X.C170Z.LIZ()
                if (r0 == 0) goto L2f
                X.06ep r0 = r0.Zk1()
                if (r0 == 0) goto L2f
                java.lang.Object r0 = r0.getValue()
                X.170l r0 = (X.InterfaceC210020170l) r0
                if (r0 == 0) goto L2f
                boolean r1 = r0.g0()
                r0 = 1
                if (r1 != r0) goto L2f
            L25:
                java.lang.String r1 = java.lang.String.valueOf(r0)
                java.lang.String r0 = "is_comment_interflow"
                r3.put(r0, r1)
                return
            L2f:
                r0 = 0
                goto L25
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C170W.filter(java.util.Map):void");
        }
    }));

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void f9(String eventName, Map<String, String> params) {
        List listKmpListOf;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(eventName, "livesdk_audience_live_message")) {
            listKmpListOf = List_jvmAndroidSharedKt.kmpListOf("InIntercomInjector");
        } else {
            listKmpListOf = List_jvmAndroidSharedKt.kmpListOf(new String[0]);
        }
        Iterator it = listKmpListOf.iterator();
        while (it.hasNext()) {
            InterfaceC19514111Ge interfaceC19514111Ge = b.get(it.next());
            if (interfaceC19514111Ge != null) {
                interfaceC19514111Ge.filter(params);
            }
        }
    }
}
