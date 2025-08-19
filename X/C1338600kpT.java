package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.BtnPropertyStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.GuideBtnStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kpT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338600kpT {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        String str;
        BtnPropertyStruct btnPropertyStruct;
        if (aweme != null) {
            List<InteractStickerStruct> interactStickerStructs = aweme.getInteractStickerStructs();
            if (interactStickerStructs != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : interactStickerStructs) {
                    if (((InteractStickerStruct) obj).getType() == 24) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((InteractStickerStruct) it.next()).flashMobInfo);
                }
                FlashMobInfoStruct flashMobInfoStruct = (FlashMobInfoStruct) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2);
                if (flashMobInfoStruct != null) {
                    eventMapBuilder.appendParam("flash_mob_title", flashMobInfoStruct.text);
                    eventMapBuilder.appendParam("flash_mob_id", flashMobInfoStruct.id);
                    eventMapBuilder.appendParam("flash_mob_type", flashMobInfoStruct.type);
                }
            }
            GuideBtnStruct guideBtnStruct = aweme.guideBtnDump;
            if (guideBtnStruct != null) {
                List<BtnPropertyStruct> list = guideBtnStruct.buttons;
                if (list != null && (btnPropertyStruct = (BtnPropertyStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                    str = btnPropertyStruct.btnText;
                } else {
                    str = null;
                }
                eventMapBuilder.appendParam("flash_mob_title", str);
                if (Intrinsics.areEqual(guideBtnStruct.config, "meme_flash_mob_red_packet")) {
                    eventMapBuilder.appendParam("params_for_activity", "ug_activity");
                } else {
                    eventMapBuilder.appendParam("flash_mob_type", 0);
                }
            }
        }
    }
}
