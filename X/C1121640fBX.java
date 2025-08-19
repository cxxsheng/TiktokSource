package X;

import android.app.Activity;
import com.bytedance.android.ug.expore.BackTaskServiceImpl;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.experiment.PushGuideReverseExperiment;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fBX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121640fBX {
    public static final List<InterfaceC1121660fBZ> LIZ;
    public static int LIZIZ;

    static {
        ArrayList arrayList = new ArrayList();
        LIZ = arrayList;
        arrayList.add(new InterfaceC1121660fBZ() { // from class: X.0fBb
            @Override // X.InterfaceC1121660fBZ
            public final String getKey() {
                return "PushPermissionBarTask";
            }

            @Override // X.InterfaceC1121660fBZ
            public final int getPriority() {
                return 2;
            }

            @Override // X.InterfaceC1121660fBZ
            public final boolean shouldShow() {
                C1121700fBd c1121700fBdLJFF;
                String strLJFF;
                String strLJ;
                C1121710fBe c1121710fBeLIZ = C1121650fBY.LIZ();
                if (c1121710fBeLIZ == null || (c1121700fBdLJFF = c1121710fBeLIZ.LJFF()) == null) {
                    return false;
                }
                Keva keva = C1121690fBc.LIZ;
                if (!c1121700fBdLJFF.LIZ() || PushGuideReverseExperiment.LIZ() || (strLJFF = c1121700fBdLJFF.LJFF()) == null || strLJFF.length() == 0 || (strLJ = c1121700fBdLJFF.LJ()) == null || strLJ.length() == 0 || !BackTaskServiceImpl.LIZJ().LIZIZ("PushPermissionBarTask")) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1121660fBZ
            public final void LIZ(Activity context, final C1121670fBa c1121670fBa) {
                Intrinsics.checkNotNullParameter(context, "context");
                C1121710fBe c1121710fBeLIZ = C1121650fBY.LIZ();
                if (c1121710fBeLIZ == null) {
                    c1121670fBa.LIZ(false);
                    return;
                }
                C1121700fBd c1121700fBdLJFF = c1121710fBeLIZ.LJFF();
                if (c1121700fBdLJFF == null) {
                    c1121670fBa.LIZ(false);
                    return;
                }
                IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
                String strLJFF = c1121700fBdLJFF.LJFF();
                Intrinsics.checkNotNull(strLJFF);
                String strLJ = c1121700fBdLJFF.LJ();
                Intrinsics.checkNotNull(strLJ);
                boolean zTryShowPushPermissionNoticeBar = iPushApiCreateIPushApibyMonsterPlugin.tryShowPushPermissionNoticeBar(context, strLJFF, strLJ, c1121700fBdLJFF.LIZIZ(), new Runnable() { // from class: X.0epi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1108100eph interfaceC1108100eph = c1121670fBa;
                        if (interfaceC1108100eph != null) {
                            interfaceC1108100eph.onClick();
                        }
                    }
                }, new ALambdaS909S0100000_25(this, 9));
                c1121670fBa.LIZ(zTryShowPushPermissionNoticeBar);
                if (zTryShowPushPermissionNoticeBar) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "lowmau_push_back");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("snack_bar_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.lowmau.PushPermissionBarTask", "com.bytedance.android.ug.expore.lowmau.PushPermissionBarTask", "mobShow", "()V", "0");
                }
            }
        });
    }

    public static void LIZ(Activity activity, C12H4 c12h4) {
        int i = LIZIZ;
        ArrayList arrayList = (ArrayList) LIZ;
        if (i < arrayList.size()) {
            InterfaceC1121660fBZ interfaceC1121660fBZ = (InterfaceC1121660fBZ) arrayList.get(LIZIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("task ");
            sb.append(interfaceC1121660fBZ.getKey());
            sb.append(" should show ");
            sb.append(interfaceC1121660fBZ.shouldShow());
            CrashlyticsWrapper.log("UGLowMauUserBackHandler", StringBuilderCache.release(sb));
            if (interfaceC1121660fBZ.shouldShow()) {
                interfaceC1121660fBZ.LIZ(activity, new C1121670fBa(interfaceC1121660fBZ, activity, c12h4));
            } else {
                LIZIZ++;
                LIZ(activity, c12h4);
            }
        }
    }
}
