package X;

import android.graphics.PointF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.sticker.data.BaseTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import java.math.BigDecimal;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0St0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739590St0 {
    public static final List<NormalTrackTimeStamp> LIZJ(InteractStickerStruct struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        try {
            return (List) GsonProtectorUtils.fromJson(C728670SbO.LIZ(), struct.getTrackList(), new TypeToken<List<? extends NormalTrackTimeStamp>>() { // from class: X.0St1
            }.getType());
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.uti.int51", "gnortratista14", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            return null;
        }
    }

    public static final void LIZLLL(InteractStickerStruct struct, List<? extends BaseTrackTimeStamp> listData) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(listData, "listData");
        if (C410370FwG.LIZ(listData)) {
            struct.setTrackList("");
            return;
        }
        try {
            struct.setTrackList(C09E0.LIZ().toJson(listData));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.edi1.uti.int51", "setratista14", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static final InteractStickerStruct LIZ(int i, float f, float f2, PointF centerPointF, PointF contentPointF, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        Intrinsics.checkNotNullParameter(centerPointF, "centerPointF");
        Intrinsics.checkNotNullParameter(contentPointF, "contentPointF");
        InteractStickerStruct interactStickerStruct = new InteractStickerStruct();
        interactStickerStruct.setType(i);
        NormalTrackTimeStamp normalTrackTimeStamp = new NormalTrackTimeStamp();
        normalTrackTimeStamp.setRotation(new BigDecimal(f).setScale(4, 1).floatValue());
        normalTrackTimeStamp.setScale(Float.valueOf(f2));
        normalTrackTimeStamp.setX(centerPointF.x);
        normalTrackTimeStamp.setY(centerPointF.y);
        normalTrackTimeStamp.setStartTime(f3);
        normalTrackTimeStamp.setEndTime(f4);
        normalTrackTimeStamp.setWidth(contentPointF.x);
        normalTrackTimeStamp.setHeight(contentPointF.y);
        normalTrackTimeStamp.setGlobalX(f7);
        normalTrackTimeStamp.setGlobalY(f8);
        normalTrackTimeStamp.setGlobalW(f9);
        normalTrackTimeStamp.setGlobalH(f10);
        normalTrackTimeStamp.setGlobalWidth(f5);
        normalTrackTimeStamp.setGlobalHeight(f6);
        LinkedList linkedList = new LinkedList();
        linkedList.add(normalTrackTimeStamp);
        LIZLLL(interactStickerStruct, linkedList);
        return interactStickerStruct;
    }
}
