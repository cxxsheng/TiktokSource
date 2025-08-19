package X;

import android.graphics.Bitmap;
import com.bytedance.ilasdk.jni.Face;
import com.ss.android.ugc.aweme.album.als.search.SearchPageStatus;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QU6, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QU6 {
    public final Function2<String, String, Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function6<MyMediaModel, String, Integer, String, Face, C0QUG, Unit> LIZJ;
    public final Function2<Face, Function1<? super Bitmap, Unit>, Unit> LIZLLL;
    public final Function1<Boolean, Unit> LJ;
    public final Function0<Unit> LJFF;
    public final Function1<Integer, Unit> LJI;
    public final Function1<SearchPageStatus, Unit> LJII;
    public final Function0<Unit> LJIIIIZZ;
    public final Function1<String, Boolean> LJIIIZ;
    public final Function1<String, String> LJIIJ;
    public final Function3<String, C0QUG, Integer, Unit> LJIIJJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C0QU6(Function2<? super String, ? super String, Unit> doSearch, Function0<Unit> backIconClick, Function6<? super MyMediaModel, ? super String, ? super Integer, ? super String, ? super Face, ? super C0QUG, Unit> recSearchTagClick, Function2<? super Face, ? super Function1<? super Bitmap, Unit>, Unit> bindFaceBitmap, Function1<? super Boolean, Unit> changeMultiEnable, Function0<Unit> doHide, Function1<? super Integer, Unit> changeEntranceVisibility, Function1<? super SearchPageStatus, Unit> changePageStatus, Function0<Unit> resetClearInputStatus, Function1<? super String, Boolean> changeCategoryTagRecommend, Function1<? super String, String> categoryTagNameProcessor, Function3<? super String, ? super C0QUG, ? super Integer, Unit> recSearchCategoryTagClick) {
        Intrinsics.checkNotNullParameter(doSearch, "doSearch");
        Intrinsics.checkNotNullParameter(backIconClick, "backIconClick");
        Intrinsics.checkNotNullParameter(recSearchTagClick, "recSearchTagClick");
        Intrinsics.checkNotNullParameter(bindFaceBitmap, "bindFaceBitmap");
        Intrinsics.checkNotNullParameter(changeMultiEnable, "changeMultiEnable");
        Intrinsics.checkNotNullParameter(doHide, "doHide");
        Intrinsics.checkNotNullParameter(changeEntranceVisibility, "changeEntranceVisibility");
        Intrinsics.checkNotNullParameter(changePageStatus, "changePageStatus");
        Intrinsics.checkNotNullParameter(resetClearInputStatus, "resetClearInputStatus");
        Intrinsics.checkNotNullParameter(changeCategoryTagRecommend, "changeCategoryTagRecommend");
        Intrinsics.checkNotNullParameter(categoryTagNameProcessor, "categoryTagNameProcessor");
        Intrinsics.checkNotNullParameter(recSearchCategoryTagClick, "recSearchCategoryTagClick");
        this.LIZ = doSearch;
        this.LIZIZ = backIconClick;
        this.LIZJ = recSearchTagClick;
        this.LIZLLL = bindFaceBitmap;
        this.LJ = changeMultiEnable;
        this.LJFF = doHide;
        this.LJI = changeEntranceVisibility;
        this.LJII = changePageStatus;
        this.LJIIIIZZ = resetClearInputStatus;
        this.LJIIIZ = changeCategoryTagRecommend;
        this.LJIIJ = categoryTagNameProcessor;
        this.LJIIJJI = recSearchCategoryTagClick;
    }
}
