package X;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.performance.entity.AVPerfMonitorConfig;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerfMonitorUtils;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1FRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2311141FRt {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        Lazy lazy = AVPerfMonitorUtils.LIZ;
        long defaultPerfDuration = ((AVPerfMonitorConfig) lazy.getValue()).getDefaultPerfDuration();
        if (AVPerfMonitorUtils.LIZJ() && AVPerformanceMonitor.LJIIJ() && scene.length() != 0 && AVPerfMonitorUtils.LIZLLL(scene)) {
            Runnable runnable = (Runnable) ((HashMap) AVPerformanceMonitor.j.getValue()).get(AVPerfMonitorUtils.LIZ(scene, "perf-auto-stop-extendable"));
            if (runnable != null) {
                QmiHandler.removeCallbacks2(AVPerformanceMonitor.LJIIIIZZ(), runnable);
                AVPerformanceMonitor.LJIIIIZZ().postDelayed(runnable, defaultPerfDuration);
            }
        }
        long defaultFpsDuration = ((AVPerfMonitorConfig) lazy.getValue()).getDefaultFpsDuration();
        if (AVPerfMonitorUtils.LIZJ() && scene.length() != 0 && AVPerfMonitorUtils.LIZLLL(scene)) {
            Runnable runnable2 = (Runnable) AVPerformanceMonitor.LJII().get(AVPerfMonitorUtils.LIZ(scene, "fps-auto-stop-extendable"));
            if (runnable2 != null) {
                QmiHandler.removeCallbacks2(AVPerformanceMonitor.LJIIIIZZ(), runnable2);
                AVPerformanceMonitor.LJIIIIZZ().postDelayed(runnable2, defaultFpsDuration);
            }
        }
    }

    public static void LJII(VideoPublishEditModel videoPublishEditModel, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (videoPublishEditModel == null) {
            return;
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIILLIIL(scene, new ALambdaS934S0100000_50(videoPublishEditModel, 216));
    }

    public static void LJIIIIZZ(PublishData publishData, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (publishData == null) {
            return;
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIILLIIL(scene, new ALambdaS934S0100000_50(publishData, 217));
    }

    public static void LJ(VideoPublishEditModel videoPublishEditModel, String scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (videoPublishEditModel == null) {
            return;
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIIL(scene, str, new ALambdaS934S0100000_50(videoPublishEditModel, 211));
    }

    public static void LJFF(VideoPublishEditModel videoPublishEditModel, String scene, String action) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(action, "action");
        if (videoPublishEditModel == null) {
            return;
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LIZIZ(scene, action, new ALambdaS934S0100000_50(videoPublishEditModel, 214));
        AVPerformanceMonitor.LIZ(scene, action, new ALambdaS934S0100000_50(videoPublishEditModel, 215));
    }

    public static void LJI(PublishData publishData, String scene, String action) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(action, "action");
        if (publishData == null) {
            return;
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LIZIZ(scene, action, new ALambdaS934S0100000_50(publishData, 212));
        AVPerformanceMonitor.LIZ(scene, action, new ALambdaS934S0100000_50(publishData, 213));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0UCV] */
    public static C0UCV LIZIZ(final String scene, final String action, final String endAction, final Function0 function0, final Function0 function02) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(endAction, "endAction");
        if (function0 == null) {
            if (function02 == null) {
                throw new IllegalArgumentException("must have one of editModel/publishData is not null");
            }
        } else if (function02 != null) {
            throw new IllegalArgumentException("only one of editModel/publishData could be nonnull");
        }
        return new RecyclerView.OnScrollListener() { // from class: X.0UCV
            public int a;
            public boolean b;
            public long c;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                if (i != 0) {
                    if ((i == 1 || i == 2) && this.b) {
                        C2311141FRt.LIZ(scene);
                        this.c = SystemClock.uptimeMillis();
                    }
                } else if (this.a != 0 && this.b) {
                    this.b = false;
                    String scene2 = scene;
                    String str = endAction;
                    Intrinsics.checkNotNullParameter(scene2, "scene");
                    AVPerformanceMonitor.LJIJJ(scene2, str, "monitor-perf", AFLambdaS375S0000000_18.get$arr$(73));
                    AVPerformanceMonitor.LJIIZILJ(scene2, str, "monitor-fps", AFLambdaS371S0000000_16.get$arr$(215));
                }
                this.a = i;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, i, i2);
                if (i == 0 && i2 == 0) {
                    return;
                }
                if (!this.b) {
                    this.b = true;
                    Function0<VideoPublishEditModel> function03 = function0;
                    if (function03 != null) {
                        C2311141FRt.LJFF(function03.invoke(), scene, action);
                    }
                    Function0<PublishData> function04 = function02;
                    if (function04 != null) {
                        C2311141FRt.LJI(function04.invoke(), scene, action);
                        return;
                    }
                    return;
                }
                if (SystemClock.uptimeMillis() - this.c <= 400) {
                    return;
                }
                C2311141FRt.LIZ(scene);
                this.c = SystemClock.uptimeMillis();
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0UCe] */
    public static C772570UCe LIZLLL(final String scene, final String action, String endAction, final Function0 function0, final Function0 function02) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(endAction, "endAction");
        if (function0 == null) {
            if (function02 == null) {
                throw new IllegalArgumentException("must have one of editModel/publishData is not null");
            }
        } else if (function02 != null) {
            throw new IllegalArgumentException("only one of editModel/publishData could be nonnull");
        }
        return new TextWatcher() { // from class: X.0UCe
            public boolean a;

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                this.a = false;
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (this.a) {
                    C2311141FRt.LIZ(scene);
                }
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (charSequence != null && !StringsKt__StringsKt.isBlank(charSequence)) {
                    if (!this.a) {
                        this.a = true;
                        Function0<VideoPublishEditModel> function03 = function0;
                        if (function03 != null) {
                            C2311141FRt.LJFF(function03.invoke(), scene, action);
                        }
                        Function0<PublishData> function04 = function02;
                        if (function04 != null) {
                            C2311141FRt.LJI(function04.invoke(), scene, action);
                            return;
                        }
                        return;
                    }
                    C2311141FRt.LIZ(scene);
                }
            }
        };
    }
}
