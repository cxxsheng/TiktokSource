package X;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.gamora.editor.toolbar.util.SchoolQuickPublishHelper$handleClickPublish$1$preCheckList$1;
import com.ss.android.ugc.gamora.editor.toolbar.util.SchoolQuickPublishHelper$handleClickPublish$1$preCheckList$2;
import com.ss.android.ugc.gamora.editor.toolbar.util.SchoolQuickPublishHelper$handleClickPublish$1$preCheckList$3;
import com.ss.android.ugc.gamora.editor.toolbar.util.SchoolQuickPublishHelper$handleClickPublish$1$preCheckList$4;
import com.ss.android.ugc.gamora.editor.toolbar.util.SchoolQuickPublishHelper$handleClickPublish$check$1;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GoC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C430850GoC {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Activity activity, EditModelPublishData publishData, Function0 realPublish) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(realPublish, "realPublish");
        if (activity == null) {
            return;
        }
        try {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Function1[]{new SchoolQuickPublishHelper$handleClickPublish$1$preCheckList$1(publishData), new SchoolQuickPublishHelper$handleClickPublish$1$preCheckList$2(publishData, activity), SchoolQuickPublishHelper$handleClickPublish$1$preCheckList$3.INSTANCE, new SchoolQuickPublishHelper$handleClickPublish$1$preCheckList$4(activity)});
            ALambdaS543S0200000_18 aLambdaS543S0200000_18 = new ALambdaS543S0200000_18((PublishData) publishData, (PublishData) realPublish, (Function0<Unit>) 115);
            if (listListOf.size() <= 0) {
                aLambdaS543S0200000_18.invoke();
            } else {
                ((Function1) listListOf.get(0)).invoke(new SchoolQuickPublishHelper$handleClickPublish$check$1(0, listListOf, aLambdaS543S0200000_18));
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.to.uti.sch31", "hclpub", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onQuickPublishSchoolAction error : ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            C1G59.LJI(c1776250wDM, StringBuilderCache.release(sb));
        }
    }
}
