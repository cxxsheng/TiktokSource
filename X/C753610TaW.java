package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.DispatchPath;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.wavepublish.infini.subtask.VideosUploadSubTask;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TaW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753610TaW extends AbstractC753930Tb2 {
    public final C0TZZ a;
    public final boolean b;
    public final boolean c;
    public volatile C753730Tai d;
    public final C751810TUi e;

    @Override // X.AbstractC753930Tb2
    public final boolean LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C753730Tai c753730Tai = this.d;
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
                    C0TZU c0tzu = (C0TZU) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof C0TZX) {
                            if (next2 != null) {
                                C0TZX c0tzx = (C0TZX) next2;
                                final List<C0T85<InfiniPackData, InfiniPackSyntheticData>> listLIZJ = c0tzu.LIZJ(this.a);
                                this.e.LIZIZ("start");
                                if (listLIZJ.isEmpty()) {
                                    this.e.LIZIZ("skipped");
                                    ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(new C0T6L(listLIZJ), true);
                                    return;
                                }
                                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZJ);
                                final C753730Tai c753730Tai = new C753730Tai();
                                if (c0tzx.LJIIIIZZ) {
                                    Iterator it3 = ((ArrayList) C0T84.LIZ(C753980Tb7.LIZ(true).LIZIZ(), mutableList)).iterator();
                                    while (it3.hasNext()) {
                                        List list = (List) it3.next();
                                        if (list.size() > 1) {
                                            c753730Tai.LIZ(new VideosUploadSubTask(args, list, this.b, this.c));
                                        } else if (!list.isEmpty()) {
                                            c753730Tai.LIZ(new C753470TaI(args, (C0T85) CollectionsKt___CollectionsKt.first(list), this.b, this.c));
                                        }
                                    }
                                } else {
                                    Iterator it4 = mutableList.iterator();
                                    while (it4.hasNext()) {
                                        c753730Tai.LIZ(new C753470TaI(args, (C0T85) it4.next(), this.b, this.c));
                                    }
                                }
                                final WaveNode.StartNodeCallback startNodeCallback = (WaveNode.StartNodeCallback) nodeCallback;
                                c753730Tai.LIZLLL(new InterfaceC753770Tam() { // from class: X.0Tah
                                    @Override // X.InterfaceC753770Tam
                                    public final void LIZJ(AbstractC753760Tal task) {
                                        Intrinsics.checkNotNullParameter(task, "task");
                                    }

                                    @Override // X.InterfaceC753770Tam
                                    public final void onSuccess() {
                                        this.LIZ.e.LIZIZ("success");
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
                                        this.LIZ.e.LIZIZ("failed");
                                        startNodeCallback.LIZJ(i, error);
                                    }
                                });
                                this.d = c753730Tai;
                                return;
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.infini.InfiniMixedMaterialsPublisher.PublisherConfig");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.infini.utils.PacksContainer");
    }

    public C753610TaW(C0TZZ packRange, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(packRange, "packRange");
        this.a = packRange;
        this.b = z;
        this.c = z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniVideosUploadQueueTask(");
        sb.append(packRange);
        sb.append(')');
        this.e = new C751810TUi(StringBuilderCache.release(sb));
    }
}
