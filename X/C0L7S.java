package X;

import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.social.composer.slabs.ImageBizData;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L7S, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L7S {
    public String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public C0LA6 LIZLLL;
    public C0L7Y LJ;
    public List<? extends StickerItemModel> LJFF;
    public FilterBean LJI;
    public ImageBizData LJII;
    public Pair<Integer, Integer> LJIIIIZZ;

    public C0L7S(String path, String originPath, String url) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = path;
        this.LIZIZ = originPath;
        this.LIZJ = url;
    }
}
