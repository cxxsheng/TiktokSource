package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07KH, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07KH {
    public C0HGV LIZ;
    public C441670HDm LIZIZ;
    public final PublishSubject<C07KE> LIZJ;
    public final C07KG LIZLLL;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.07KG] */
    public C07KH() {
        PublishSubject<C07KE> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZJ = publishSubjectCreate;
        this.LIZLLL = new InterfaceC441700HDp() { // from class: X.07KG
            @Override // X.InterfaceC441700HDp
            public final void LIZIZ(String from) {
                Intrinsics.checkNotNullParameter(from, "from");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(from);
                sb.append(" onScreenRecordStarted");
                ALogger.e("ScreenRecordMonitorService", StringBuilderCache.release(sb));
                this.LIZ.LIZJ.onNext(C07KF.LIZ);
            }

            @Override // X.InterfaceC441700HDp
            public final void LIZ(String from, String str, boolean z) {
                Intrinsics.checkNotNullParameter(from, "from");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(from);
                sb.append(" onScreenRecordStopped - ");
                sb.append(str);
                sb.append(" - ");
                sb.append(z);
                ALogger.e("ScreenRecordMonitorService", StringBuilderCache.release(sb));
                PublishSubject<C07KE> publishSubject = this.LIZ.LIZJ;
                if (str == null) {
                    str = "";
                }
                publishSubject.onNext(new C07KD(str, z));
            }
        };
    }
}
