package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishHelper;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TCM, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TCM<T> implements SingleOnSubscribe {
    public final /* synthetic */ PublishData LIZ;

    public C0TCM(PublishData publishData) {
        this.LIZ = publishData;
    }

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter<PublishData> emitter) throws UnsupportedBranchException {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        PublishData publishData = this.LIZ;
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                CreationDataPublishData creationDataPublishDataLIZIZ = C722060SDx.LIZIZ(CreationDataDraftExtKt.LIZ(((CreationDataPublishData) publishData).getCreationData()), null, null, 3);
                C0TF3 c0tf3 = PrePublishHelper.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createCopyPublishDataSingle: publishData=");
                sb.append(this.LIZ.hashCode());
                sb.append("->");
                sb.append(creationDataPublishDataLIZIZ.hashCode());
                c0tf3.LIZJ(StringBuilderCache.release(sb));
                C0GEE.LIZIZ(emitter, creationDataPublishDataLIZIZ);
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }
}
