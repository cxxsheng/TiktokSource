package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditSettingsList;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0SDe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C721870SDe implements InterfaceC696430RDi {
    public static final Map<Integer, OptimizeEditToolbarLocalPosition> LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to(42, OptimizeEditToolbarLocalPosition.RED_PACKET), TuplesKt.to(46, OptimizeEditToolbarLocalPosition.IMAGE_TEMPLATE), TuplesKt.to(9, OptimizeEditToolbarLocalPosition.AUTO_ENHANCE), TuplesKt.to(23, OptimizeEditToolbarLocalPosition.BEAUTY), TuplesKt.to(27, OptimizeEditToolbarLocalPosition.CHANGE_MATERIALS), TuplesKt.to(24, OptimizeEditToolbarLocalPosition.CHANGE_TEMPLATES), TuplesKt.to(45, OptimizeEditToolbarLocalPosition.IMAGE_ADJUST), TuplesKt.to(8, OptimizeEditToolbarLocalPosition.CUT_MUSIC), TuplesKt.to(20, OptimizeEditToolbarLocalPosition.CUT_OPTIMIZED), TuplesKt.to(13, OptimizeEditToolbarLocalPosition.MULTI_EDIT), TuplesKt.to(2, OptimizeEditToolbarLocalPosition.EFFECT), TuplesKt.to(5, OptimizeEditToolbarLocalPosition.FILTER), TuplesKt.to(33, OptimizeEditToolbarLocalPosition.KTV_TUNING), TuplesKt.to(1, OptimizeEditToolbarLocalPosition.MUSIC), TuplesKt.to(28, OptimizeEditToolbarLocalPosition.SAVE_DRAFT), TuplesKt.to(29, OptimizeEditToolbarLocalPosition.SAVE_LOCAL), TuplesKt.to(30, OptimizeEditToolbarLocalPosition.PUBLISH_PRIVATE), TuplesKt.to(32, OptimizeEditToolbarLocalPosition.SETTING), TuplesKt.to(4, OptimizeEditToolbarLocalPosition.STICKER), TuplesKt.to(11, OptimizeEditToolbarLocalPosition.SUBTITLE), TuplesKt.to(3, OptimizeEditToolbarLocalPosition.TEXT), TuplesKt.to(6, OptimizeEditToolbarLocalPosition.VOICE), TuplesKt.to(7, OptimizeEditToolbarLocalPosition.VOLUME), TuplesKt.to(41, OptimizeEditToolbarLocalPosition.TAG_STICKER), TuplesKt.to(44, OptimizeEditToolbarLocalPosition.FansInteraction), TuplesKt.to(47, OptimizeEditToolbarLocalPosition.CHANGE_BASE_COLOR), TuplesKt.to(48, OptimizeEditToolbarLocalPosition.BRUSH), TuplesKt.to(49, OptimizeEditToolbarLocalPosition.CHAPTER), TuplesKt.to(51, OptimizeEditToolbarLocalPosition.LIVE_PHOTO));
    public final boolean LIZ;
    public final Function1<C0RDW, Integer> LIZIZ;

    @Override // X.InterfaceC696430RDi
    public final C0RDW B4(int i) {
        return LIZJ.get(Integer.valueOf(i));
    }

    public final int LIZ(C0RDW c0rdw) {
        Function1<C0RDW, Integer> function1 = this.LIZIZ;
        if (function1 == null) {
            return c0rdw.getOrdinal();
        }
        return function1.invoke(c0rdw).intValue();
    }

    @Override // X.InterfaceC696430RDi
    public int C4(C0RDW id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (!this.LIZ) {
            return LIZ(id);
        }
        List listLIZ = OptimizeEditSettingsList.LIZ();
        if (listLIZ != null && !listLIZ.isEmpty()) {
            String confName = id.getConfName();
            if (StringsKt__StringsKt.isBlank(confName)) {
                return LIZ(id);
            }
            int iIndexOf = listLIZ.indexOf(confName);
            if (iIndexOf == -1) {
                return LIZ(id);
            }
            return iIndexOf;
        }
        return LIZ(id);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C721870SDe(ObjectContainer objectContainer, boolean z, Function1<? super C0RDW, Integer> function1) {
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZ = z;
        this.LIZIZ = function1;
    }
}
