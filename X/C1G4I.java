package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tag.controller.TagStickerController;
import com.ss.android.ugc.aweme.tag.datasource.TagPanelDataCenter;
import com.ss.android.ugc.aweme.tag.widget.pagerview.CustomTagContainerView;
import com.ss.android.ugc.aweme.tag.widget.pagerview.SelectUserTagContainerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.1G4I, reason: invalid class name */
/* loaded from: classes47.dex */
public interface C1G4I {
    CustomTagContainerView LIZ(Context context, TagStickerController tagStickerController);

    void LIZIZ(View view, View view2);

    void LIZJ(Context context, InterfaceC1327640kXn interfaceC1327640kXn, View view, Function0<Unit> function0);

    C1396570mKy LIZLLL(Function0 function0, Function1 function1, Function1 function12);

    View LJ(Context context, Function1<? super View, Unit> function1, Function1<? super PoiStruct, Unit> function12, Function0<Unit> function0, Function2<? super Boolean, ? super String, Unit> function2, Function1<? super PoiStruct, Unit> function13);

    SelectUserTagContainerView LJFF(Context context, TagStickerController tagStickerController, C743150Syk c743150Syk);

    TagPanelDataCenter LJI();

    void LJII(View view, String str);

    C741830Swc LJIIIIZZ(Context context, InteractStickerStruct interactStickerStruct, int i);
}
