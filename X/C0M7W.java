package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.ss.android.ugc.aweme.im.abtest.ImMediaDataSetting;
import com.ss.android.ugc.aweme.im.abtest.QueryMediaType;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.ToolsQueryFactory$Companion$createQueryFactory$1$4;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS59S0010000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M7W, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M7W {
    public final C567170M6e LIZ = new C567170M6e();
    public final MediaAlbum2 LIZIZ;

    public C0M7W() {
        ImMediaDataSetting.LIZ();
        String str = MediaAlbum2.h;
        this.LIZIZ = C439630H5q.LIZIZ();
    }

    public static C567870M8w LIZ(LifecycleOwner lifecycleOwner, QueryMediaType mediaTypes, boolean z, AbstractC567390M7a abstractC567390M7a, C0M7Y c0m7y) {
        List<? extends C0GRD> sourceTypesInFolder;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(mediaTypes, "mediaTypes");
        C567870M8w c567870M8w = new C567870M8w(lifecycleOwner);
        c567870M8w.LJIIIZ = ImMediaDataSetting.LIZIZ().LJFF();
        BuiltInMaterialType builtInMaterialType = BuiltInMaterialType.IMAGE;
        BuiltInMaterialType builtInMaterialType2 = BuiltInMaterialType.VIDEO;
        c567870M8w.LJIIIIZZ = CollectionsKt__CollectionsKt.listOf((Object[]) new BuiltInMaterialType[]{builtInMaterialType, builtInMaterialType2});
        if (ImMediaDataSetting.LIZIZ().LJIIJ() && c0m7y != null) {
            c567870M8w.LJFF = c0m7y;
        }
        if (abstractC567390M7a != null && ImMediaDataSetting.LIZIZ().LJI()) {
            c567870M8w.LJIILJJIL = abstractC567390M7a;
        }
        int i = C567200M6h.LIZ[mediaTypes.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    sourceTypesInFolder = CollectionsKt__CollectionsKt.listOf((Object[]) new BuiltInMaterialType[]{builtInMaterialType, builtInMaterialType2});
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                sourceTypesInFolder = CollectionsKt__CollectionsJVMKt.listOf(builtInMaterialType2);
            }
        } else {
            sourceTypesInFolder = CollectionsKt__CollectionsJVMKt.listOf(builtInMaterialType);
        }
        Intrinsics.checkNotNullParameter(sourceTypesInFolder, "sourceTypesInFolder");
        c567870M8w.LJIIJJI = sourceTypesInFolder;
        c567870M8w.LJI = new ALambdaS59S0010000_13(z, 1);
        AFLambdaS367S0000000_13 maxCursorSizeProvider = AFLambdaS367S0000000_13.get$arr$(133);
        Intrinsics.checkNotNullParameter(maxCursorSizeProvider, "maxCursorSizeProvider");
        c567870M8w.LIZJ = maxCursorSizeProvider;
        ToolsQueryFactory$Companion$createQueryFactory$1$4 cursorParserGetDateBlock = (ToolsQueryFactory$Companion$createQueryFactory$1$4) new Function2<Long, Long, Long>() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.ToolsQueryFactory$Companion$createQueryFactory$1$4
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Long invoke(Long l, Long l2) {
                l.longValue();
                return Long.valueOf(l2.longValue());
            }
        };
        Intrinsics.checkNotNullParameter(cursorParserGetDateBlock, "cursorParserGetDateBlock");
        c567870M8w.LJ = cursorParserGetDateBlock;
        return c567870M8w;
    }
}
