package X;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.statisticlogger.SessionChangeType;
import com.ss.android.common.applog.DBHelper;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import com.ss.android.ugc.aweme.legoImp.task.main_miniapp.ConfigLaunchRegister;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19mv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21684219mv {
    public static final AbstractC1633080sUR<C790930Utc> LIZ;
    public static volatile String LIZIZ;
    public static final C21684419mx LIZJ;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.19mx] */
    static {
        AbstractC1633080sUR serialized = PublishSubject.create().toSerialized();
        Intrinsics.checkNotNullExpressionValue(serialized, "toSerialized(...)");
        LIZ = serialized;
        LIZJ = new InterfaceC21655219iF() { // from class: X.19mx
            @Override // X.InterfaceC21655219iF
            public final void LIZIZ(long j) {
                ConfigLaunchRegister.ObserverProvider.LIZLLL().LIZJ();
                C21684219mv.LIZ.onNext(new C790930Utc(SessionChangeType.Start, j, "", null));
            }

            @Override // X.InterfaceC21655219iF
            public final void LIZ(long j, String str, JSONObject jSONObject) {
                C21684219mv.LIZ.onNext(new C790930Utc(SessionChangeType.End, j, str, jSONObject));
            }

            @Override // X.InterfaceC21655219iF
            public void onLogSessionBatchEvent(long j, String str, JSONObject jSONObject) {
                AbstractC1633080sUR<C790930Utc> abstractC1633080sUR = C21684219mv.LIZ;
                C21684219mv.LIZIZ = str;
                ConfigLaunchRegister.ObserverProvider.LIZLLL().LIZJ();
                C21684219mv.LIZ.onNext(new C790930Utc(SessionChangeType.LogSessionBatch, j, str, jSONObject));
            }
        };
    }

    public static void LIZIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!C02HD.LIZ && C235800or.LIZ) {
            C02HD.LIZIZ = new WeakReference<>(activity);
            return;
        }
        if (C1256280igh.LIZIZ()) {
            C1256280igh.LIZJ();
        }
        DBHelper.enableCacheOpt = true;
        C1105300elB.LIZ.LIZIZ(activity);
    }

    public static void LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean z = C02HD.LIZ;
        if (C1256280igh.LIZIZ()) {
            C1256280igh.LIZJ();
        }
        if (ProcessUtils.isMainProcess(ApplicationHolder.getApplication())) {
            C0H2B.LJI().LJ(new RunnableC21658019ih());
        }
        C21684019mt c21684019mt = C1105300elB.LIZ;
        if (c21684019mt.LIZLLL.get()) {
            Iterator it = ((ArrayList) c21684019mt.LIZJ.LIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC21684819n1) it.next()).LIZJ(activity);
            }
        }
    }
}
