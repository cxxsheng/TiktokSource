package X;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.EditModelDataProvider;
import com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TEQ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TEQ {
    public final BaseShortVideoContext LIZ;

    public final InterfaceC744940T3x LIZ() {
        BaseShortVideoContext baseShortVideoContext = this.LIZ;
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
            return new EditModelDataProvider((VideoPublishEditModel) baseShortVideoContext);
        }
        if (baseShortVideoContext instanceof CreationData) {
            return new InfiniCreationDataProvider((CreationData) this.LIZ);
        }
        throw new IllegalArgumentException();
    }

    public C0TEQ(BaseShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.LIZ = shortVideoContext;
    }

    public final InterfaceC744940T3x LIZIZ(int i) {
        BaseShortVideoContext baseShortVideoContext = this.LIZ;
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
            return new EditModelDataProvider((VideoPublishEditModel) baseShortVideoContext);
        }
        if (baseShortVideoContext instanceof CreationData) {
            if (!((CreationData) baseShortVideoContext).getEditorData().getPackData().isEmpty()) {
                return new C749120TJz((CreationData) this.LIZ, i);
            }
            return new InfiniCreationDataProvider((CreationData) this.LIZ);
        }
        throw new IllegalArgumentException();
    }
}
