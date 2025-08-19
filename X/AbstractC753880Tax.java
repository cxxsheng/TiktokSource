package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Tax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC753880Tax extends AbstractC753810Taq {
    public abstract String LIZLLL();

    public abstract String LJ(CoverPublishModel coverPublishModel, CreationData creationData);

    public abstract boolean LJFF(CoverPublishModel coverPublishModel, CreationData creationData);

    public abstract void LJI(C0R93 c0r93, BDImageInfo bDImageInfo);

    public abstract void LJIIIIZZ(BDImageUploader bDImageUploader, UploadImageConfig uploadImageConfig);

    public static final void LJII(Ref.BooleanRef booleanRef, String str) {
        if (!booleanRef.element) {
            return;
        }
        C0TIW c0tiw = C0TIW.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniCoverInfoUploader ");
        sb.append(str);
        c0tiw.LJIIJ(StringBuilderCache.release(sb));
    }
}
