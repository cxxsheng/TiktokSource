package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.creationsafe.CreationSafeManagerLocalSwitch;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T4K, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T4K implements C0T4J {
    public static final C0T4K LIZIZ = new C0T4K();
    public final /* synthetic */ C0T4J LIZ;

    @Override // X.C0T4J
    public final void LIZ(C0T4H event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ.LIZ(event);
    }

    public C0T4K() {
        C0T4J c0t4j;
        Lazy lazy = CreationSafeManagerLocalSwitch.LIZ;
        if (((Boolean) CreationSafeManagerLocalSwitch.LIZ.getValue()).booleanValue()) {
            c0t4j = new C0T4J() { // from class: X.0T4L
                public final List<C0T4O> LIZ = CollectionsKt__CollectionsJVMKt.listOf(new C0T4O() { // from class: X.0T4M
                    public final C409510Fus<String, String> LIZ = new C409510Fus<>(5);

                    @Override // X.C0T4O
                    public void onEvent(C0T4H event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        String str = "";
                        if (event instanceof C0T4I) {
                            C409510Fus<String, String> c409510Fus = this.LIZ;
                            C0T4I c0t4i = (C0T4I) event;
                            String creationId = c0t4i.LIZ.getEditContextModel().getCreationId();
                            if (creationId != null) {
                                str = creationId;
                            }
                            c409510Fus.LIZJ(str, CreationReviewerExtKt.LJJIL(c0t4i.LIZ));
                            return;
                        }
                        if (!(event instanceof C0T4F)) {
                            return;
                        }
                        C0T4F c0t4f = (C0T4F) event;
                        if (!Intrinsics.areEqual(CreationReviewerExtKt.LJJIL(c0t4f.LIZ), "multi_photo")) {
                            return;
                        }
                        C409510Fus<String, String> c409510Fus2 = this.LIZ;
                        String creationId2 = c0t4f.LIZ.getEditContextModel().getCreationId();
                        if (creationId2 != null) {
                            str = creationId2;
                        }
                        if (!Intrinsics.areEqual(c409510Fus2.LIZIZ(str), UGCMonitor.TYPE_VIDEO)) {
                            return;
                        }
                        C0TSC.LIZ();
                    }
                });

                @Override // X.C0T4J
                public final void LIZ(C0T4H event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    Iterator<T> it = this.LIZ.iterator();
                    while (it.hasNext()) {
                        ((C0T4O) it.next()).onEvent(event);
                    }
                }
            };
        } else {
            c0t4j = new C0T4J() { // from class: X.0T4N
                @Override // X.C0T4J
                public final void LIZ(C0T4H event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                }
            };
        }
        this.LIZ = c0t4j;
    }
}
