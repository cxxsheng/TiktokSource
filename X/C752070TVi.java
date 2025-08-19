package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nlemediajava.utils.MediaUtil;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.ToolsVideoChapterExp;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.chapter.VideoPublishChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TVi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752070TVi {
    public static final Map<String, Integer> LIZ = new LinkedHashMap();
    public static Bitmap LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    public static boolean LJFF() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Boolean.TRUE;
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public static String LIZLLL(IChapterEditData iChapterEditData) {
        String creationId = iChapterEditData.getCreationId();
        if (creationId == null) {
            return String.valueOf(iChapterEditData.hashCode());
        }
        return creationId;
    }

    public static int LIZJ(IChapterEditData iChapterEditData) {
        Integer num = (Integer) ((LinkedHashMap) LIZ).get(LIZLLL(iChapterEditData));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static boolean LJ(String str) {
        Integer num = (Integer) ((LinkedHashMap) LIZ).get(str);
        if (num != null && (num.intValue() & 256) == 256) {
            return true;
        }
        return false;
    }

    public static boolean LJI(IChapterEditData editModel) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        if (ToolsVideoChapterExp.LIZ()) {
            return false;
        }
        if (LIZ.containsKey(LIZLLL(editModel))) {
            if (!LJ(LIZLLL(editModel)) && LIZJ(editModel) != 1) {
                return false;
            }
            return true;
        }
        return LJII(editModel, editModel.getVideoDurationMS());
    }

    public static void LJIIJ(NLEModel nleModel) {
        NLEResourceNode resource;
        boolean z;
        C0LX7 c0lx7LIZJ;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nleModel.LJJJLL().LJJLIIIJLLLLLLLZ();
        if (arrayListLJJLIIIJLLLLLLLZ != null) {
            Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it.hasNext()) {
                NLETrackSlot next = it.next();
                NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) next.LJJLIIIJILLIZJL());
                if (nLESegmentVideoDynamicCast != null && (resource = nLESegmentVideoDynamicCast.getResource()) != null) {
                    NLEResourceAV aVFile = nLESegmentVideoDynamicCast.getAVFile();
                    float fLJIIIZ = aVFile.LJIIIZ();
                    float fLIZJ = aVFile.LIZJ();
                    if (fLJIIIZ == 0.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z && fLIZJ != 0.0f) {
                        c0lx7LIZJ = null;
                    } else {
                        MediaUtil mediaUtil = MediaUtil.LIZ;
                        String strLJ = aVFile.LJ();
                        Intrinsics.checkNotNullExpressionValue(strLJ, "getResourceFile(...)");
                        c0lx7LIZJ = mediaUtil.LIZJ(strLJ, false);
                        String strLJ2 = aVFile.LJ();
                        Intrinsics.checkNotNullExpressionValue(strLJ2, "getResourceFile(...)");
                        C0LX7 c0lx7LIZJ2 = mediaUtil.LIZJ(strLJ2, false);
                        int i = c0lx7LIZJ2.LIZIZ;
                        int i2 = c0lx7LIZJ2.LIZJ;
                        int i3 = c0lx7LIZJ2.LIZLLL;
                        if (i3 == 90 || i3 == 270) {
                            i2 = i;
                            i = i2;
                        }
                        Pair pair = new Pair(Integer.valueOf(i), Integer.valueOf(i2));
                        float fIntValue = ((Number) pair.getFirst()).intValue();
                        float fIntValue2 = ((Number) pair.getSecond()).intValue();
                        aVFile.LJIJI((long) fIntValue);
                        aVFile.LJIILIIL((long) fIntValue2);
                    }
                    if (Math.abs(next.LJIIIZ()) == 270.0f || Math.abs(next.LJIIIZ()) == 90.0f) {
                        next.LJJIJL(aVFile.LJIIIZ() / aVFile.LIZJ());
                    }
                    if (resource.getDuration() == 0) {
                        if (c0lx7LIZJ == null) {
                            MediaUtil mediaUtil2 = MediaUtil.LIZ;
                            String strLJ3 = aVFile.LJ();
                            Intrinsics.checkNotNullExpressionValue(strLJ3, "getResourceFile(...)");
                            c0lx7LIZJ = mediaUtil2.LIZJ(strLJ3, false);
                        }
                        nLESegmentVideoDynamicCast.getResource().LJIIJJI(TimeUnit.MILLISECONDS.toMicros(c0lx7LIZJ.LJ));
                    }
                }
            }
        }
    }

    public static void LIZIZ(Activity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.finish();
        if (z) {
            activity.overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        } else {
            activity.overridePendingTransition(0, 0);
        }
    }

    public static boolean LJII(IChapterEditData editModel, long j) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        if (j >= 60000 && editModel.isSupportPublishType() && LJFF()) {
            return true;
        }
        return false;
    }

    public static void LJIIIZ(final IChapterEditData shortVideoContext, final String enterMethod, final int i) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        final String str = "video_post_page";
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("chapter_entrance_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.chapter.ToolsVideoChapterLauncher$mobChapterEntranceShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", shortVideoContext.getCreationId());
                creativeMobEvent.appendParam("shoot_way", shortVideoContext.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_source", shortVideoContext.getEditReportModel().getContentSource());
                creativeMobEvent.appendParam("content_type", shortVideoContext.getEditReportModel().getContentType());
                creativeMobEvent.appendParam("enter_from", str);
                creativeMobEvent.appendParam("enter_method", enterMethod);
                creativeMobEvent.appendParam("order", String.valueOf(i));
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIIIZZ(final IChapterEditData model, final String enterMethod, final int i, final String textType) {
        final String str = "video_post_page";
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(textType, "textType");
        CreativeMonitorExperiment.LJII("chapter_entrance_click", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.chapter.ToolsVideoChapterLauncher$mobChapterEntranceClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", model.getCreationId());
                creativeMobEvent.appendParam("shoot_way", model.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_source", model.getEditReportModel().getContentSource());
                creativeMobEvent.appendParam("content_type", model.getEditReportModel().getContentType());
                creativeMobEvent.appendParam("enter_from", str);
                creativeMobEvent.appendParam("enter_method", enterMethod);
                if (model.hasLegalChapter()) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                creativeMobEvent.appendParam("draft_status", str2);
                creativeMobEvent.appendParam("order", String.valueOf(i));
                creativeMobEvent.appendParam("text_type", textType);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIJJI(Context context, IChapterEditData videoPublishEditModel, int i, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        Intent intentLIZ = LIZ(context, videoPublishEditModel, "video_post_page", true, str);
        if (context instanceof Activity) {
            if (EnableLargeTransaction.LIZ()) {
                LargeTransaction.LIZ.getClass();
                LargeTransaction.LJIIJ(i, (Activity) context, intentLIZ, false);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) context, intentLIZ, i);
            }
            ((Activity) context).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        }
    }

    public static Intent LIZ(Context context, IChapterEditData videoPublishEditModel, String enterFrom, boolean z, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (z) {
            str2 = "//tools/video/slide_chapter";
        } else {
            str2 = "//tools/video/trans_chapter";
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str2);
        Serializable serializable = null;
        if (videoPublishEditModel instanceof VideoPublishChapterEditData) {
            VideoPublishEditModel model = ((VideoPublishChapterEditData) videoPublishEditModel).getModel();
            if (model instanceof Serializable) {
                serializable = model;
            }
            smartRouteBuildRoute.withParam("edit_model", serializable);
        } else {
            InfiniChapterEditData infiniChapterEditData = (InfiniChapterEditData) videoPublishEditModel;
            CreationData creationData = infiniChapterEditData.getCreationData();
            if (creationData instanceof Serializable) {
                serializable = creationData;
            }
            smartRouteBuildRoute.withParam("edit_creation_model", serializable);
            smartRouteBuildRoute.withParam("reedit_data", infiniChapterEditData.getChapterReeditData());
        }
        smartRouteBuildRoute.withParam("enter_from", enterFrom);
        smartRouteBuildRoute.withParam("entrance_text", str);
        Intent intentBuildIntent = smartRouteBuildRoute.buildIntent();
        Intrinsics.checkNotNullExpressionValue(intentBuildIntent, "buildIntent(...)");
        return intentBuildIntent;
    }
}
