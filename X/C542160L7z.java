package X;

import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.social.composer.slabs.ImageBizData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L7z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542160L7z {
    public final String LIZ;
    public final String LIZIZ;
    public final List<? extends StickerItemModel> LIZJ;
    public final FilterBean LIZLLL;
    public final Float LJ;
    public final ImageBizData LJFF;

    public /* synthetic */ C542160L7z(String str, String str2, List list, FilterBean filterBean, Float f) {
        this(str, str2, list, filterBean, f, null);
    }

    public C542160L7z(String path, String originFilePath, List<? extends StickerItemModel> list, FilterBean filterBean, Float f, ImageBizData imageBizData) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(originFilePath, "originFilePath");
        this.LIZ = path;
        this.LIZIZ = originFilePath;
        this.LIZJ = list;
        this.LIZLLL = filterBean;
        this.LJ = f;
        this.LJFF = imageBizData;
    }
}
