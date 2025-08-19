package X;

import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SiA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732870SiA {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(IEditDataDelegate iEditDataDelegate, Function1 function1) {
        InterfaceC737360SpP interfaceC737360SpPLJZ;
        InfoStickerModel infoStickerModelLJIIIIZZ;
        List<StickerItemModel> list;
        if (iEditDataDelegate != null && (interfaceC737360SpPLJZ = iEditDataDelegate.LJZ()) != null && (infoStickerModelLJIIIIZZ = interfaceC737360SpPLJZ.LJIIIIZZ(null)) != null && (list = infoStickerModelLJIIIIZZ.stickers) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Intrinsics.checkNotNull(obj);
                if (((Boolean) function1.invoke(obj)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            list.removeAll(arrayList);
        }
    }
}
