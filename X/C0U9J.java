package X;

import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U9J, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U9J {
    public final Function1<String, Unit> LIZ;
    public final Function3<C0U9G, Integer, Integer, Unit> LIZIZ;
    public final Function2<Integer, Integer, C0U9G> LIZJ;
    public final Function0<C0U9G> LIZLLL;
    public final Function1<Integer, List<C0U9G>> LJ;
    public final Function3<C0U9H, SlideGenericTemplateModel, String, Unit> LJFF;
    public final Function0<Unit> LJI;
    public final Function0<Unit> LJII;
    public final Function2<Integer, Boolean, Unit> LJIIIIZZ;
    public final Function2<C0U9G, Integer, Unit> LJIIIZ;
    public final Function0<Boolean> LJIIJ;
    public final Function0<Boolean> LJIIJJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C0U9J(Function1<? super String, Unit> fetchTemplateCategoryList, Function3<? super C0U9G, ? super Integer, ? super Integer, Unit> templateItemClick, Function2<? super Integer, ? super Integer, C0U9G> getTemplateByCidAndPosition, Function0<C0U9G> getCurrentTemplate, Function1<? super Integer, ? extends List<C0U9G>> getTemplateListByCid, Function3<? super C0U9H, ? super SlideGenericTemplateModel, ? super String, Unit> requestTemplateListWithKey, Function0<Unit> cleanPixTemplate, Function0<Unit> autoSelect, Function2<? super Integer, ? super Boolean, Unit> mobClickTemplateTypeTab, Function2<? super C0U9G, ? super Integer, Unit> mobTemplateShow, Function0<Boolean> isVertical, Function0<Boolean> isMidVideo) {
        Intrinsics.checkNotNullParameter(fetchTemplateCategoryList, "fetchTemplateCategoryList");
        Intrinsics.checkNotNullParameter(templateItemClick, "templateItemClick");
        Intrinsics.checkNotNullParameter(getTemplateByCidAndPosition, "getTemplateByCidAndPosition");
        Intrinsics.checkNotNullParameter(getCurrentTemplate, "getCurrentTemplate");
        Intrinsics.checkNotNullParameter(getTemplateListByCid, "getTemplateListByCid");
        Intrinsics.checkNotNullParameter(requestTemplateListWithKey, "requestTemplateListWithKey");
        Intrinsics.checkNotNullParameter(cleanPixTemplate, "cleanPixTemplate");
        Intrinsics.checkNotNullParameter(autoSelect, "autoSelect");
        Intrinsics.checkNotNullParameter(mobClickTemplateTypeTab, "mobClickTemplateTypeTab");
        Intrinsics.checkNotNullParameter(mobTemplateShow, "mobTemplateShow");
        Intrinsics.checkNotNullParameter(isVertical, "isVertical");
        Intrinsics.checkNotNullParameter(isMidVideo, "isMidVideo");
        this.LIZ = fetchTemplateCategoryList;
        this.LIZIZ = templateItemClick;
        this.LIZJ = getTemplateByCidAndPosition;
        this.LIZLLL = getCurrentTemplate;
        this.LJ = getTemplateListByCid;
        this.LJFF = requestTemplateListWithKey;
        this.LJI = cleanPixTemplate;
        this.LJII = autoSelect;
        this.LJIIIIZZ = mobClickTemplateTypeTab;
        this.LJIIIZ = mobTemplateShow;
        this.LJIIJ = isVertical;
        this.LJIIJJI = isMidVideo;
    }
}
