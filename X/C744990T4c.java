package X;

import android.content.Context;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.EditModelDataProvider;
import com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T4c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C744990T4c {
    public static final void LIZIZ(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        long[] jArrLIZJ = C749200TKh.LIZJ();
        Context context = C765500Tth.LIZIZ();
        Intrinsics.checkNotNullParameter(context, "context");
        long j = 1024;
        long jLIZ = (int) ((C0SAL.LIZ(context) / j) / j);
        long j2 = jArrLIZJ[1];
        long j3 = jArrLIZJ[2];
        eventMapBuilder.appendParam("total_mem_use", jLIZ);
        eventMapBuilder.appendParam("app_mem_use", j2);
        eventMapBuilder.appendParam("availble_mem", j3);
    }

    public static final void LIZ(InterfaceC744940T3x dataProvider, EventJsonBuilder paramBuilder) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(paramBuilder, "paramBuilder");
        paramBuilder.addValuePair("content_type", dataProvider.getContentType());
    }

    public static final boolean LIZJ(C0T40 c0t40, Object obj) {
        if (c0t40 != null && c0t40.LIZ) {
            if (c0t40.LIZJ.LIZJ) {
                if (obj == PublishNodeTag.PARALLEL_UPLOAD_NEW_ARCH) {
                    return true;
                }
            } else if (obj == PublishNodeTag.SERIAL_UPLOAD_NEW_ARCH) {
                return true;
            }
        }
        return false;
    }

    public static final void LIZLLL(EventMapBuilder eventMapBuilder, SynthetiseResult compileResult) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(compileResult, "compileResult");
        eventMapBuilder.appendParam("synthetise_cpu_encode", compileResult.synthetiseCPUEncode);
        long j = compileResult.unableRemuxCode;
        if (j != 0) {
            eventMapBuilder.appendParam("notRemuxErrorcode", j);
        }
    }

    public static final void LJ(EventMapBuilder eventMapBuilder, InterfaceC744940T3x provider) {
        EditModelDataProvider editModelDataProvider;
        VideoPublishEditModel videoPublishEditModel;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (!(provider instanceof InfiniCreationDataProvider) && (provider instanceof EditModelDataProvider) && (editModelDataProvider = (EditModelDataProvider) provider) != null && (videoPublishEditModel = editModelDataProvider.LIZ) != null && videoPublishEditModel.isImageEditMode() && VideoPublishEditModelExt.LJJLIIIJJI(videoPublishEditModel) && videoPublishEditModel.getImageAlbumData() != null) {
            List<ImageEditBean> imageAlbumItems = videoPublishEditModel.getImageAlbumData().getImageAlbumItems();
            int i = 0;
            if (imageAlbumItems != null && !imageAlbumItems.isEmpty()) {
                Iterator<T> it = videoPublishEditModel.getImageAlbumData().getImageAlbumItems().iterator();
                int i2 = 0;
                int i3 = 0;
                while (it.hasNext()) {
                    ImageSyntheticData syntheticData = ((ImageEditBean) it.next()).getSyntheticData();
                    if (syntheticData != null && (numValueOf = Integer.valueOf(syntheticData.getSyntheticScene())) != null) {
                        if (numValueOf.intValue() == 0) {
                            i++;
                        } else if (numValueOf.intValue() == 1) {
                            i2++;
                        } else if (numValueOf.intValue() == 2) {
                            i3++;
                        }
                    }
                }
                eventMapBuilder.appendParam("compile_use_origin_cnt", i);
                eventMapBuilder.appendParam("compile_use_cache_cnt", i2);
                eventMapBuilder.appendParam("compile_use_ve_cnt", i3);
            }
        }
    }
}
