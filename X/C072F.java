package X;

import Y.AConsumerS174S0000000_3;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.chatroom.vs_base.session.video.ReplayVideoRetrofitApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.072F, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C072F implements C071U {
    public final C072H LIZ;
    public final long LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final C071J LJ;
    public final String LJFF;
    public final DataCenter LJI;
    public final ArrayList<Disposable> LJII = new ArrayList<>();

    @Override // X.C071U
    public final void stop() {
        this.LIZLLL = false;
        this.LIZJ = true;
        Iterator<Disposable> it = this.LJII.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        this.LJII.clear();
    }

    @Override // X.C071U
    public final void start() {
        long j;
        C071J c071j;
        String str;
        if (this.LIZLLL) {
            return;
        }
        this.LIZJ = false;
        this.LIZLLL = true;
        if (C1696306dq.LIZ().isLogin()) {
            j = 1;
        } else {
            j = 0;
        }
        DataCenter dataCenter = this.LJI;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("replay_enter_api_start_time", Long.valueOf(System.currentTimeMillis()));
        }
        if (!NetworkUtils.LJ(C1621630sBy.LJI()) && (str = (c071j = this.LJ).LIZJ) != null && c071j.LJ != null && Intrinsics.areEqual(str, "personal_homepage") && Intrinsics.areEqual(c071j.LJ, "my_download_list") && this.LJ.LJIILJJIL != null) {
            C072G c072g = new C072G();
            c072g.LIZ = this.LJ.LJIILJJIL;
            this.LIZLLL = false;
            LIZ(c072g);
            this.LIZ.LIZIZ(c072g);
            return;
        }
        long j2 = this.LIZIZ;
        C071J c071j2 = this.LJ;
        Observable<ExtraResponse<C072G, C07J0>> observableEnterEpisode = ((ReplayVideoRetrofitApi) AnonymousClass0701.LJIILIIL().getService(ReplayVideoRetrofitApi.class)).enterEpisode(j2, j, c071j2.LIZIZ, c071j2.LIZ, "", "", 0L, this.LJFF, 0L);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJII.add(observableEnterEpisode.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3(this, 646), new AConsumerS91S0100000_3(this, 647)));
    }

    public final void LIZ(C072G c072g) {
        long j;
        if (c072g != null && c072g.LIZ != null && C1704906fE.LIZIZ() != null && C2308711FIk.LIZ) {
            C072I c072iLIZIZ = C1704906fE.LIZIZ();
            try {
                j = Long.parseLong(c072g.LIZ.seasonId);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vs_.ba.uti.num", "palon", "java/lang/Throwable", ProfileManager.VERSION);
                j = 0;
            }
            Observable<Object> observableSynPlayHistory = c072iLIZIZ.synPlayHistory(j, c072g.LIZ.getIdExt(), c072g.LIZ.period);
            if (observableSynPlayHistory != null) {
                this.LJII.add(observableSynPlayHistory.subscribe(new AConsumerS174S0000000_3(28), new AConsumerS174S0000000_3(29)));
            }
        }
    }

    public C072F(C18363071a c18363071a, long j, String str, C071J c071j, DataCenter dataCenter) {
        this.LIZ = c18363071a;
        this.LIZIZ = j;
        this.LJ = c071j;
        this.LJFF = str;
        this.LJI = dataCenter;
    }
}
