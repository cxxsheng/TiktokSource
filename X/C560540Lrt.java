package X;

import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0Lrt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560540Lrt implements InterfaceC560570Lrw {
    public final List<MediaModel> LIZ;
    public final MediaModel LIZIZ;
    public final List<MediaModel> LIZJ;
    public final HashMap<Long, Object> LIZLLL;

    @Override // X.InterfaceC560570Lrw
    public final MediaModel LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC560570Lrw
    public final HashMap<Long, Object> LIZLLL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC560570Lrw
    public final List<MediaModel> LIZJ() {
        List<MediaModel> mutableList;
        List<MediaModel> list = this.LIZJ;
        if (list == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            return new ArrayList();
        }
        return mutableList;
    }

    @Override // X.InterfaceC560570Lrw
    public final Pair<List<MediaModel>, Boolean> LIZ() {
        Object arrayList;
        List<MediaModel> list = this.LIZ;
        if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList();
        }
        return TuplesKt.to(arrayList, Boolean.FALSE);
    }

    public C560540Lrt(List<MediaModel> list, MediaModel mediaModel, List<MediaModel> list2, HashMap<Long, Object> map) {
        this.LIZ = list;
        this.LIZIZ = mediaModel;
        this.LIZJ = list2;
        this.LIZLLL = map;
    }
}
