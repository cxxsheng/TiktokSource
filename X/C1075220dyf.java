package X;

import android.os.SystemClock;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.SubPlayTimePresenter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dyf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1075220dyf {
    public final String LIZ;
    public long LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final /* synthetic */ SubPlayTimePresenter LJFF;

    public final void LIZIZ(boolean z) {
        boolean z2;
        this.LIZJ = z;
        if (z && this.LIZLLL) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZJ(z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(boolean r4) {
        /*
            r3 = this;
            boolean r0 = r3.LIZLLL
            if (r0 != r4) goto L5
            return
        L5:
            r3.LIZLLL = r4
            java.lang.String r1 = r3.LIZ
            java.lang.String r0 = "graphic_detail_playtime_pic"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r2 = 1
            if (r0 == 0) goto L28
            com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.SubPlayTimePresenter r0 = r3.LJFF
            X.0dsv r1 = r0.LJJJ()
            if (r4 == 0) goto L2b
            int r0 = r1.n
            int r0 = r0 + 1
            r1.n = r0
        L20:
            boolean r0 = r3.LIZJ
            if (r0 == 0) goto L2e
        L24:
            r3.LIZJ(r2)
            return
        L28:
            if (r4 == 0) goto L2e
            goto L20
        L2b:
            r1.getClass()
        L2e:
            r2 = 0
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1075220dyf.LIZ(boolean):void");
    }

    public final void LIZJ(boolean z) {
        int readCount;
        if (this.LJ == z) {
            return;
        }
        this.LJ = z;
        if (z) {
            this.LJFF.getClass();
            this.LIZIZ = SystemClock.elapsedRealtime();
            return;
        }
        if (this.LIZIZ <= 0) {
            return;
        }
        this.LJFF.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZIZ;
        this.LIZIZ = -1L;
        if (jElapsedRealtime <= 0) {
            return;
        }
        SubPlayTimePresenter subPlayTimePresenter = this.LJFF;
        String str = this.LIZ;
        subPlayTimePresenter.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
        if (Intrinsics.areEqual(str, "graphic_detail_playtime_pic")) {
            InterfaceC1079190e54 interfaceC1079190e54 = subPlayTimePresenter.f7786m;
            if (interfaceC1079190e54 != null) {
                readCount = interfaceC1079190e54.getReadCount();
            } else {
                readCount = 0;
            }
            eventMapBuilderNewBuilder.appendParam("read_cnt", readCount);
        }
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, subPlayTimePresenter.LJJIL(), CollectionsKt__CollectionsKt.emptyList());
        TrackerAttributionWrapper.LJFF(str, eventMapBuilderNewBuilder.builder(), C03BC.LIZIZ(subPlayTimePresenter.LJJIL()), "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.SubPlayTimePresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.track.SubPlayTimePresenter", "mobPlayTime", "(Ljava/lang/String;J)V");
    }

    public C1075220dyf(SubPlayTimePresenter subPlayTimePresenter, String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LJFF = subPlayTimePresenter;
        this.LIZ = event;
        this.LIZIZ = -1L;
    }
}
