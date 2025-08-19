package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.DispatchPath;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TaX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753620TaX extends AbstractC753930Tb2 {
    public final C0TZZ a;
    public final boolean b;
    public volatile C753730Tai c;
    public final C751810TUi d;

    @Override // X.AbstractC753930Tb2
    public final boolean LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C753730Tai c753730Tai = this.c;
        if (c753730Tai != null) {
            c753730Tai.LIZIZ(cause, callback);
            return true;
        }
        return true;
    }

    public C753620TaX(C0TZZ packRange, boolean z) {
        Intrinsics.checkNotNullParameter(packRange, "packRange");
        this.a = packRange;
        this.b = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniLowVersionsUploadQueueTask(");
        sb.append(packRange);
        sb.append(')');
        this.d = new C751810TUi(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C0TZX) {
                if (next != null) {
                    C0TZX c0tzx = (C0TZX) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof C0TZU) {
                            if (next2 != null) {
                                final List<C0T85<InfiniPackData, InfiniPackSyntheticData>> listLIZJ = ((C0TZU) next2).LIZJ(this.a);
                                this.d.LIZIZ("start");
                                if (!(listLIZJ instanceof Collection) || !listLIZJ.isEmpty()) {
                                    Iterator<T> it3 = listLIZJ.iterator();
                                    while (it3.hasNext()) {
                                        if (!InfiniPackDataReviewerExtKt.LIZIZ((InfiniPackData) ((C0T85) it3.next()).LIZIZ)) {
                                            final C753730Tai c753730Tai = new C753730Tai();
                                            Iterator it4 = ((ArrayList) C0T84.LIZ(C753980Tb7.LIZ(c0tzx.LJIIIIZZ).LIZ(), listLIZJ)).iterator();
                                            while (it4.hasNext()) {
                                                c753730Tai.LIZ(new C753790Tao(args, (List) it4.next(), this.b));
                                            }
                                            final WaveNode.StartNodeCallback startNodeCallback = (WaveNode.StartNodeCallback) nodeCallback;
                                            c753730Tai.LIZLLL(new InterfaceC753770Tam() { // from class: X.0Taf
                                                @Override // X.InterfaceC753770Tam
                                                public final void LIZJ(AbstractC753760Tal task) {
                                                    Intrinsics.checkNotNullParameter(task, "task");
                                                }

                                                @Override // X.InterfaceC753770Tam
                                                public final void onSuccess() {
                                                    this.LIZ.d.LIZIZ("success");
                                                    startNodeCallback.LIZIZ(new C0T6L(listLIZJ), false);
                                                }

                                                @Override // X.InterfaceC753770Tam
                                                public final void LIZIZ(C753040TZb event) {
                                                    Intrinsics.checkNotNullParameter(event, "event");
                                                    C753750Tak c753750TakLIZJ = c753730Tai.LIZJ();
                                                    startNodeCallback.LIZ(new C753040TZb((c753750TakLIZJ.LIZIZ + event.LIZ) / c753750TakLIZJ.LIZ), DispatchPath.OUTER);
                                                }

                                                @Override // X.InterfaceC753770Tam
                                                public final void LIZ(int i, Throwable error) {
                                                    Intrinsics.checkNotNullParameter(error, "error");
                                                    this.LIZ.d.LIZIZ("failed");
                                                    startNodeCallback.LIZJ(i, error);
                                                }
                                            });
                                            this.c = c753730Tai;
                                            return;
                                        }
                                    }
                                }
                                this.d.LIZIZ("skipped");
                                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(new C0T6L(listLIZJ), true);
                                return;
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.infini.utils.PacksContainer");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.infini.InfiniMixedMaterialsPublisher.PublisherConfig");
    }
}
