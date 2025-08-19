package X;

import android.view.MotionEvent;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SZ3, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SZ3 extends C2312821FYf implements InterfaceC680210QfQ {
    public final ObjectContainer f;
    public final Lazy g;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f;
    }

    @Override // X.C2312821FYf, X.InterfaceC2312851FYi
    public final boolean onDown(MotionEvent event) {
        InterfaceC733950Sju interfaceC733950SjuXw0;
        List<BaseSticker> listLJLLI;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC732660Shp editStickerServiceApi = ((InterfaceC730710Seg) this.g.getValue()).hf0().getEditStickerServiceApi();
        if (editStickerServiceApi != null && (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) != null && (listLJLLI = interfaceC733950SjuXw0.LJLLI()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJLLI) {
                if (obj instanceof C733480Sj9) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C733480Sj9 c733480Sj9 = (C733480Sj9) it.next();
                if (c733480Sj9.f2231O.LJJIIZ().getInnerWidth() == 0.0f || c733480Sj9.f2231O.LJJIIZ().getInnerHeight() == 0.0f) {
                    c733480Sj9.f2231O.LJJIJ();
                }
            }
        }
        return super.onDown(event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0SZ3(AbstractC732600Shj abstractC732600Shj, ObjectContainer diContainer) {
        super(201, abstractC732600Shj);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f = diContainer;
        this.g = GamoraAlsExtKt.LIZ(this, EditStickerAdaptApi.class);
    }
}
