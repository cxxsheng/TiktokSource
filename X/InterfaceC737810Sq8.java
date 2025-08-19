package X;

import android.content.Context;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Sq8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC737810Sq8 extends InterfaceC383470Ety, InterfaceC738860Srp {
    C734880SlP Az(C734880SlP c734880SlP, PoiStruct poiStruct, Effect effect);

    List<C734880SlP> I9(String str);

    void LLLJ(String str);

    void PW(C734880SlP c734880SlP);

    C734880SlP aE0(Context context, StickerItemModel stickerItemModel, PoiStruct poiStruct, Effect effect, String str);

    int getType();

    void qW0(C734880SlP c734880SlP);

    C734880SlP wk1(Context context, PoiStruct poiStruct, Effect effect, StickerMobParams stickerMobParams, String str, Function1<? super C733290Siq, C733290Siq> function1);
}
