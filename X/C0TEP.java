package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.EditModelDataProvider;
import com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TEP, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TEP {
    public final VideoPublishEditModel LIZ;
    public final CreationData LIZIZ;

    public final InterfaceC744940T3x LIZ() {
        InterfaceC744940T3x infiniCreationDataProvider;
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        if (videoPublishEditModel != null) {
            infiniCreationDataProvider = new EditModelDataProvider(videoPublishEditModel);
        } else {
            infiniCreationDataProvider = null;
        }
        CreationData creationData = this.LIZIZ;
        if (creationData != null) {
            infiniCreationDataProvider = new InfiniCreationDataProvider(creationData);
        }
        Intrinsics.checkNotNull(infiniCreationDataProvider);
        return infiniCreationDataProvider;
    }

    public final InterfaceC744940T3x LIZIZ(int i) {
        InterfaceC744940T3x infiniCreationDataProvider;
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        if (videoPublishEditModel != null) {
            infiniCreationDataProvider = new EditModelDataProvider(videoPublishEditModel);
        } else {
            infiniCreationDataProvider = null;
        }
        CreationData creationData = this.LIZIZ;
        if (creationData != null) {
            if (!creationData.getEditorData().getPackData().isEmpty()) {
                infiniCreationDataProvider = new C749120TJz(creationData, i);
            } else {
                infiniCreationDataProvider = new InfiniCreationDataProvider(creationData);
            }
        }
        Intrinsics.checkNotNull(infiniCreationDataProvider);
        return infiniCreationDataProvider;
    }

    public C0TEP(VideoPublishEditModel videoPublishEditModel, CreationData creationData) {
        this.LIZ = videoPublishEditModel;
        this.LIZIZ = creationData;
    }

    public /* synthetic */ C0TEP(VideoPublishEditModel videoPublishEditModel, CreationData creationData, int i) {
        this((i & 1) != 0 ? null : videoPublishEditModel, (i & 2) != 0 ? null : creationData);
    }
}
