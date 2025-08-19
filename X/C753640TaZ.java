package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.DispatchPath;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TaZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753640TaZ extends AbstractC753930Tb2 {
    public final C0TZZ a;
    public volatile C753730Tai b;
    public final C751810TUi c;

    public C753640TaZ(C0TZZ packRange) {
        Intrinsics.checkNotNullParameter(packRange, "packRange");
        this.a = packRange;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniImagesCompileQueueTask(");
        sb.append(packRange);
        sb.append(')');
        this.c = new C751810TUi(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC753930Tb2
    public final boolean LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C753730Tai c753730Tai = this.b;
        if (c753730Tai != null) {
            c753730Tai.LIZIZ(cause, callback);
            return true;
        }
        return true;
    }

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
            if (next instanceof C0TZU) {
                if (next != null) {
                    final List<C0T85<InfiniPackData, InfiniPackSyntheticData>> listLIZIZ = ((C0TZU) next).LIZIZ(this.a);
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof C744950T3y) {
                            if (next2 != null) {
                                this.c.LIZIZ("start");
                                if (listLIZIZ.isEmpty()) {
                                    this.c.LIZIZ("skipped");
                                    ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(new C0T6K(listLIZIZ), true);
                                    return;
                                }
                                final C753730Tai c753730Tai = new C753730Tai();
                                Iterator<T> it3 = listLIZIZ.iterator();
                                while (it3.hasNext()) {
                                    c753730Tai.LIZ(new C0TZC(args, (C0T85) it3.next()));
                                }
                                final WaveNode.StartNodeCallback startNodeCallback = (WaveNode.StartNodeCallback) nodeCallback;
                                c753730Tai.LIZLLL(new InterfaceC753770Tam() { // from class: X.0Tad
                                    @Override // X.InterfaceC753770Tam
                                    public final void LIZJ(AbstractC753760Tal task) {
                                        Intrinsics.checkNotNullParameter(task, "task");
                                    }

                                    @Override // X.InterfaceC753770Tam
                                    public final void onSuccess() {
                                        this.LIZ.c.LIZIZ("success");
                                        startNodeCallback.LIZIZ(new C0T6K(listLIZIZ), false);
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
                                        this.LIZ.c.LIZIZ("failed");
                                        startNodeCallback.LIZJ(i, error);
                                    }
                                });
                                this.b = c753730Tai;
                                return;
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.CreationDataContainer");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.infini.utils.PacksContainer");
    }
}
