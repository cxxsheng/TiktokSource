package X;

import Y.AConsumerS193S0000000_42;
import android.content.Context;
import android.graphics.RectF;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15CF, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15CF implements C15B2 {
    public final /* synthetic */ ObservableEmitter LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ IHostBusiness LIZJ;
    public final /* synthetic */ Context LIZLLL;
    public final /* synthetic */ C1HO6 LJ;

    @Override // X.C15B2
    public final void LIZ() {
        Room room = (Room) this.LJ.b.get("data_room");
        C20521815Bt c20521815Bt = new C20521815Bt();
        String str = this.LIZIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c20521815Bt.LIZJ = str;
        c20521815Bt.LIZ = room.getOwner();
        c20521815Bt.LIZIZ = 2;
        c20521815Bt.LJ = new RectF();
        c20521815Bt.LJFF = room;
        c20521815Bt.LJI = true;
        C2525209oF c2525209oF = this.LJ.f;
        c20521815Bt.LJII = c2525209oF.e;
        c20521815Bt.LJIIIIZZ = c2525209oF.f;
        c20521815Bt.LJIIJ = 2;
        c20521815Bt.LIZLLL = 360000;
        this.LIZJ.publishVideo(this.LIZLLL, c20521815Bt, new C15B3() { // from class: X.15CJ
            @Override // X.C15B3
            public final void LIZ() {
                C15CF c15cf = this.LIZ;
                ObservableEmitter observableEmitter = c15cf.LIZ;
                c15cf.LJ.getClass();
                observableEmitter.onError(new RuntimeException("save draft failed."));
            }

            @Override // X.C15B3
            public final void onDraftSaveSuccess() {
                Observable<C941030aUE<Object>> observableReportRoomEvent;
                IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
                if (iBroadcastService != null && (observableReportRoomEvent = iBroadcastService.reportRoomEvent(3, 0L, 4, "")) != null) {
                    observableReportRoomEvent.subscribe(new AConsumerS193S0000000_42(4), new AConsumerS193S0000000_42(5));
                }
                this.LIZ.LIZ.onNext(100);
                this.LIZ.LIZ.onComplete();
            }
        });
    }

    @Override // X.C15B2
    public final void LIZIZ(int i, String str) {
        ObservableEmitter observableEmitter = this.LIZ;
        C1HO6 c1ho6 = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check file error, info is ");
        sb.append(i);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        c1ho6.getClass();
        observableEmitter.onError(new RuntimeException(strRelease));
    }

    public C15CF(C1HO6 c1ho6, ObservableEmitter observableEmitter, String str, IHostBusiness iHostBusiness, Context context) {
        this.LJ = c1ho6;
        this.LIZ = observableEmitter;
        this.LIZIZ = str;
        this.LIZJ = iHostBusiness;
        this.LIZLLL = context;
    }
}
