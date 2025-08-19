package X;

import X.C0S82;
import X.C0T4T;
import X.C0TRD;
import X.C0TRG;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C526560KeB {
    @JvmStatic
    public final C526550KeA LIZ() {
        C526550KeA c526550KeA = C526550KeA.LIZJ;
        if (c526550KeA == null) {
            synchronized (this) {
                c526550KeA = C526550KeA.LIZJ;
                if (c526550KeA == null) {
                    c526550KeA = new C526550KeA();
                    C526550KeA.LIZJ = c526550KeA;
                }
            }
        }
        return c526550KeA;
    }

    @JvmStatic
    public static void LIZLLL(final int i, final int i2, final String contentType, final String savePath, final String enterFrom) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("begin_to_download", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.publish.SaveLocalServiceImpl$Companion$mobSaveTaskStart$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("content_type", contentType);
                creativeMobEvent.appendParam("aweme_type", i);
                creativeMobEvent.appendParam("pic_cnt", i2);
                creativeMobEvent.appendParam("enter_from", enterFrom);
                creativeMobEvent.appendParam("download_path", savePath);
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static void LIZIZ(final String failureReason, final boolean z, final String elapsedTime, final String enterFrom, final SaveLocalModel saveLocalModel, final Integer num, final String str, final C0T4T c0t4t) {
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        Intrinsics.checkNotNullParameter(elapsedTime, "elapsedTime");
        Intrinsics.checkNotNullParameter(saveLocalModel, "saveLocalModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("download_status", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.publish.SaveLocalServiceImpl$Companion$mobSaveTaskResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int iIntValue;
                Long lValueOf;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("enter_from", enterFrom);
                creativeMobEvent.appendParam("status", !z ? 1 : 0);
                creativeMobEvent.appendParam("fail_reason", failureReason);
                creativeMobEvent.appendParam("duration", elapsedTime);
                creativeMobEvent.appendParam("save_local_creation_type", saveLocalModel.getSaveLocalCreationType());
                creativeMobEvent.appendParam("save_local_type", saveLocalModel.getSaveLocalType());
                creativeMobEvent.appendParam("has_edit", saveLocalModel.getHasEdit());
                if (saveLocalModel.getCreationDuration() != null) {
                    creativeMobEvent.appendParam("creation_duration", saveLocalModel.getCreationDuration());
                }
                if (Intrinsics.areEqual(saveLocalModel.getHasEdit(), C0S82.LIZ)) {
                    creativeMobEvent.appendParam("edit_operations", saveLocalModel.getEditOperations());
                }
                Long lValueOf2 = null;
                if (saveLocalModel.getStartLoadingTime() != null && saveLocalModel.getEndCheckPermissionTime() != null) {
                    Long startLoadingTime = saveLocalModel.getStartLoadingTime();
                    if (startLoadingTime != null) {
                        long jLongValue = startLoadingTime.longValue();
                        Long endCheckPermissionTime = saveLocalModel.getEndCheckPermissionTime();
                        Intrinsics.checkNotNull(endCheckPermissionTime);
                        lValueOf = Long.valueOf(jLongValue - endCheckPermissionTime.longValue());
                    } else {
                        lValueOf = null;
                    }
                    creativeMobEvent.appendParam("check_permission_to_loading_duration", String.valueOf(lValueOf));
                }
                if (saveLocalModel.getStartDownloadTime() != null && saveLocalModel.getStartLoadingTime() != null) {
                    Long startDownloadTime = saveLocalModel.getStartDownloadTime();
                    if (startDownloadTime != null) {
                        long jLongValue2 = startDownloadTime.longValue();
                        Long startLoadingTime2 = saveLocalModel.getStartLoadingTime();
                        Intrinsics.checkNotNull(startLoadingTime2);
                        lValueOf2 = Long.valueOf(jLongValue2 - startLoadingTime2.longValue());
                    }
                    creativeMobEvent.appendParam("loading_to_mission_start_duration", String.valueOf(lValueOf2));
                }
                if (z) {
                    if (saveLocalModel.getCompileDuration() != null) {
                        creativeMobEvent.appendParam("compile_duration", saveLocalModel.getCompileDuration());
                    }
                    if (saveLocalModel.getCopyFileDuration() != null) {
                        creativeMobEvent.appendParam("copy_file_duration", saveLocalModel.getCopyFileDuration());
                    }
                }
                Integer num2 = num;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = -1;
                }
                creativeMobEvent.appendParam("music_duration", iIntValue);
                creativeMobEvent.appendParam("music_edited_from", str);
                C0T4T c0t4t2 = c0t4t;
                if (c0t4t2 != null) {
                    List<C0TRD> list = c0t4t2.LIZLLL;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((C0TRD) it.next()).LIZJ);
                    }
                    creativeMobEvent.appendParam("compose_resolution", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    List<C0TRD> list2 = c0t4t2.LIZLLL;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((C0TRD) it2.next()).LIZLLL);
                    }
                    creativeMobEvent.appendParam("compose_file_bitrate", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    List<C0TRG> list3 = c0t4t2.LIZIZ;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                    Iterator<T> it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(((C0TRG) it3.next()).LIZJ);
                    }
                    creativeMobEvent.appendParam("source_resolution", CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    List<C0TRG> list4 = c0t4t2.LIZIZ;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                    Iterator<T> it4 = list4.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(((C0TRG) it4.next()).LIZLLL);
                    }
                    creativeMobEvent.appendParam("source_file_bitrate", CollectionsKt___CollectionsKt.joinToString$default(arrayList4, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                }
                return Unit.INSTANCE;
            }
        });
    }
}
