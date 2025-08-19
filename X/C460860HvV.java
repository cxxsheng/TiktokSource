package X;

import android.content.Context;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.snapboost.ClassList;
import com.bytedance.common.profilesdk.snapboost.ProfileEditor;
import com.bytedance.common.profilesdk.snapboost.SnapBoost;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponPreloadClassExp;
import com.ss.android.ugc.aweme.experiment.GrouponClassPreloadScatterExp;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HvV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460860HvV {
    public static final C460860HvV LIZ = new C460860HvV();
    public static volatile boolean LIZIZ;

    public final synchronized void LIZ(Context context) {
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        if (context == null) {
            try {
                context = AppContextManager.INSTANCE.getApplicationContext();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.f.op.boo3.lif46", "int1precla", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        LIZIZ(context);
    }

    public final void LIZJ(final Context context) {
        Lazy lazy = GrouponPreloadClassExp.LIZ;
        if (!((Boolean) GrouponPreloadClassExp.LIZ.getValue()).booleanValue() || LIZIZ) {
            return;
        }
        if (ThreadUtils.isMainThread()) {
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0HvW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C460860HvV.LIZ.LIZ(context);
                }
            });
        } else {
            LIZ(context);
        }
    }

    public static void LIZIZ(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!SnapBoost.hasInited()) {
            SnapBoost.init(context, false);
        }
        ClassList classListFindClassList = SnapBoost.findClassList("snapboost_groupon_tab.txt");
        Intrinsics.checkNotNullExpressionValue(classListFindClassList, "findClassList(...)");
        SnapBoost.ProfileEditorBuilder profileEditorBuilderCreateEditorBuidler = SnapBoost.createEditorBuidler();
        profileEditorBuilderCreateEditorBuidler.name("life_groupon_tab");
        profileEditorBuilderCreateEditorBuidler.version(ProfileManager.VERSION);
        ProfileEditor profileEditorBuild = profileEditorBuilderCreateEditorBuidler.build();
        profileEditorBuild.addClassList(classListFindClassList);
        int iCommit = profileEditorBuild.commit();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        if (iCommit != ProfileEditor.RESULT_FAILED_UNSUPPORTED && iCommit != ProfileEditor.RESULT_FAILED_CREATE_LIST && iCommit != ProfileEditor.RESULT_FAILED_CREATE_PROFILE && iCommit != ProfileEditor.RESULT_FAILED_MERGE_CUR && iCommit != ProfileEditor.RESULT_COMPILED_NOIMAGE && iCommit != ProfileEditor.RESULT_FAILED_COMPILED) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload classes ret=");
            sb.append(iCommit);
            sb.append(" duration1=");
            sb.append(jCurrentTimeMillis2);
            StringBuilderCache.release(sb);
            return;
        }
        if (((Boolean) GrouponClassPreloadScatterExp.LIZ.getValue()).booleanValue()) {
            C0I2R.LIZIZ(classListFindClassList);
        } else {
            classListFindClassList.tryPreloadClasses();
        }
        int size = classListFindClassList.getClassNames().size();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("preload classes ret=");
        sb2.append(iCommit);
        sb2.append(" duration1=");
        sb2.append(jCurrentTimeMillis2);
        sb2.append(" duration2=");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis3);
        sb2.append(" count=");
        sb2.append(size);
        StringBuilderCache.release(sb2);
    }
}
