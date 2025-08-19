package X;

import O.O;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.DetailMobScene;
import com.ss.android.ugc.aweme.utils.StepMobType;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kjA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334690kjA implements InterfaceC1335140kjt {
    public static final HashMap<Integer, InterfaceC1335140kjt> LJIIIZ = new HashMap<>();
    public final DetailMobScene LIZ;
    public boolean LIZIZ;
    public String LIZLLL;
    public String LJ;
    public C1334710kjC LJFF;
    public C1334710kjC LJI;
    public C1334710kjC LJII;
    public final long LIZJ = SystemClock.elapsedRealtime();
    public final List<String> LJIIIIZZ = new ArrayList();

    @Override // X.InterfaceC1335140kjt
    public final void setAwemeId(String str) {
        this.LIZLLL = str;
    }

    @Override // X.InterfaceC1335140kjt
    public final void setEnterFrom(String str) {
        this.LJ = str;
    }

    public static boolean LIZIZ(C1334710kjC c1334710kjC) {
        if (c1334710kjC != null && c1334710kjC.LJFF >= 0) {
            return false;
        }
        return true;
    }

    public C1334690kjA(DetailMobScene detailMobScene) {
        this.LIZ = detailMobScene;
    }

    @Override // X.InterfaceC1335140kjt
    public final void LIZ(StepMobType type, C1334710kjC stepParam) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(stepParam, "stepParam");
        int i = C1334700kjB.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (this.LJII == null) {
                        this.LJII = stepParam;
                    }
                    if (!LIZIZ(stepParam)) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParamIfNotEmpty("enter_from", this.LJ);
                        eventMapBuilderNewBuilder.appendParam("status", stepParam.LIZ);
                        eventMapBuilderNewBuilder.appendParam("duration", stepParam.LJFF);
                        eventMapBuilderNewBuilder.appendParam("error_code", stepParam.LIZIZ);
                        eventMapBuilderNewBuilder.appendParamIfNotEmpty(PushMessageHelper.ERROR_TYPE, stepParam.LIZLLL);
                        eventMapBuilderNewBuilder.appendParamIfNotEmpty("error_msg", stepParam.LIZJ);
                        C1332260kfF c1332260kfF = stepParam.LJII;
                        if (c1332260kfF != null) {
                            eventMapBuilderNewBuilder.appendParam("resolution_width", c1332260kfF.LIZIZ);
                            eventMapBuilderNewBuilder.appendParam("resolution_height", c1332260kfF.LIZJ);
                            eventMapBuilderNewBuilder.appendParamIfNotEmpty("uri", c1332260kfF.LIZLLL);
                            eventMapBuilderNewBuilder.appendParam("index", c1332260kfF.LIZ);
                            eventMapBuilderNewBuilder.appendParamIfNotEmpty("item_id", c1332260kfF.LJ);
                            boolean zContains = ((ArrayList) this.LJIIIIZZ).contains(c1332260kfF.LIZLLL);
                            eventMapBuilderNewBuilder.appendParam("is_first_load", !zContains ? 1 : 0);
                            List<String> list = this.LJIIIIZZ;
                            if (!zContains && StringExtKt.isNotNullOrEmpty(c1332260kfF.LIZLLL)) {
                                ((ArrayList) list).add(c1332260kfF.LIZLLL);
                            }
                        }
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        new StringBuilder();
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(O.C(this.LIZ.getPageName(), "_detail_cover_load"), mapBuilder, "com.ss.android.ugc.aweme.utils.DetailPerformanceReporter", "com.ss.android.ugc.aweme.utils.DetailPerformanceReporter", "reportCoverLoad", "(Lcom/ss/android/ugc/aweme/utils/StepMobParam;)V", "0");
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                this.LJI = stepParam;
                ((ArrayList) this.LJIIIIZZ).clear();
            }
        } else {
            this.LJFF = stepParam;
        }
        if (!this.LIZIZ && !LIZIZ(this.LJFF) && !LIZIZ(this.LJI)) {
            C1334710kjC c1334710kjC = this.LJI;
            if ((c1334710kjC != null && (c1334710kjC.LIZ == 1 || c1334710kjC.LJIIIIZZ == 0)) || (!LIZIZ(this.LJII))) {
                if (this.LIZJ > 0) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZJ;
                    if (jElapsedRealtime > 0) {
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("total_duration", jElapsedRealtime);
                        eventMapBuilderNewBuilder2.appendParamIfNotEmpty("item_id", this.LIZLLL);
                        eventMapBuilderNewBuilder2.appendParamIfNotEmpty("enter_from", this.LJ);
                        C1334710kjC c1334710kjC2 = this.LJFF;
                        if (c1334710kjC2 != null) {
                            eventMapBuilderNewBuilder2.appendParam("detail_status", c1334710kjC2.LIZ);
                            eventMapBuilderNewBuilder2.appendParam("detail_duration", c1334710kjC2.LJFF);
                            eventMapBuilderNewBuilder2.appendParamIfNotEmpty("detail_error_msg", c1334710kjC2.LIZJ);
                            eventMapBuilderNewBuilder2.appendParamIfNotEmpty("detail_error_type", c1334710kjC2.LIZLLL);
                            eventMapBuilderNewBuilder2.appendParam("detail_error_code", c1334710kjC2.LIZIZ);
                            eventMapBuilderNewBuilder2.appendParamIfNotEmpty("detail_request_id", c1334710kjC2.LJI);
                            eventMapBuilderNewBuilder2.appendParam("schema_is_empty", c1334710kjC2.LJ ? 1 : 0);
                            Intrinsics.checkNotNull(eventMapBuilderNewBuilder2);
                            int i2 = c1334710kjC2.LJIIIZ;
                            if (i2 >= 0) {
                                eventMapBuilderNewBuilder2.appendParam("material_total_count", i2);
                                Intrinsics.checkNotNull(eventMapBuilderNewBuilder2);
                            }
                            int i3 = c1334710kjC2.LJIIJ;
                            if (i3 >= 0) {
                                eventMapBuilderNewBuilder2.appendParam("material_empty_count", i3);
                                Intrinsics.checkNotNull(eventMapBuilderNewBuilder2);
                            }
                        }
                        C1334710kjC c1334710kjC3 = this.LJI;
                        if (c1334710kjC3 != null) {
                            eventMapBuilderNewBuilder2.appendParam("feed_status", c1334710kjC3.LIZ);
                            eventMapBuilderNewBuilder2.appendParam("feed_duration", c1334710kjC3.LJFF);
                            eventMapBuilderNewBuilder2.appendParamIfNotEmpty("feed_error_msg", c1334710kjC3.LIZJ);
                            eventMapBuilderNewBuilder2.appendParam("feed_error_code", c1334710kjC3.LIZIZ);
                            eventMapBuilderNewBuilder2.appendParamIfNotEmpty("feed_error_type", c1334710kjC3.LIZLLL);
                            eventMapBuilderNewBuilder2.appendParamIfNotEmpty("feed_request_id", c1334710kjC3.LJI);
                        }
                        C1334710kjC c1334710kjC4 = this.LJII;
                        if (c1334710kjC4 != null) {
                            eventMapBuilderNewBuilder2.appendParam("cover_status", c1334710kjC4.LIZ);
                            eventMapBuilderNewBuilder2.appendParam("cover_duration", c1334710kjC4.LJFF);
                            eventMapBuilderNewBuilder2.appendParam("cover_error_code", c1334710kjC4.LIZIZ);
                            eventMapBuilderNewBuilder2.appendParamIfNotEmpty("cover_error_type", c1334710kjC4.LIZLLL);
                            eventMapBuilderNewBuilder2.appendParamIfNotEmpty("cover_error_msg", c1334710kjC4.LIZJ);
                        }
                        Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
                        new StringBuilder();
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(O.C(this.LIZ.getPageName(), "_detail_launch_monitor"), mapBuilder2, "com.ss.android.ugc.aweme.utils.DetailPerformanceReporter", "com.ss.android.ugc.aweme.utils.DetailPerformanceReporter", "mobLaunchMonitor", "()V", "0");
                    }
                }
                this.LIZIZ = true;
            }
        }
    }
}
