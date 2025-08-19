package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniNativeTextData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SJ5, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SJ5 {
    public static final List<InteractStickerStruct> LIZ(CreationData creationData) {
        List<InteractStickerStruct> listEmptyList;
        List<InteractStickerStruct> listEmptyList2;
        InfiniNativeTextData nativeTextData;
        List<InteractStickerStruct> publishInteractStruct;
        List<InteractStickerStruct> pluginStickerStructs;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        int i = 0;
        for (Object obj : creationData.getEditorData().getPackData()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InfiniPackData infiniPackData = (InfiniPackData) obj;
            InteractStickerData interactStickerData = infiniPackData.getStickerData().getInteractStickerData();
            if (interactStickerData != null && (pluginStickerStructs = interactStickerData.getPluginStickerStructs()) != null) {
                Iterator<T> it = pluginStickerStructs.iterator();
                while (it.hasNext()) {
                    ((InteractStickerStruct) it.next()).imageIndex = Integer.valueOf(i);
                }
            }
            if (ABManager.getInstance().getBooleanValue(true, "enable_native_text_with_template_interaction", 31744, true) && (nativeTextData = infiniPackData.getNativeTextData()) != null && (publishInteractStruct = nativeTextData.getPublishInteractStruct()) != null) {
                Iterator<T> it2 = publishInteractStruct.iterator();
                while (it2.hasNext()) {
                    ((InteractStickerStruct) it2.next()).imageIndex = Integer.valueOf(i);
                }
            }
            i = i2;
        }
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it3 = packData.iterator();
        while (it3.hasNext()) {
            InteractStickerData interactStickerData2 = ((InfiniPackData) it3.next()).getStickerData().getInteractStickerData();
            if (interactStickerData2 == null || (listEmptyList2 = interactStickerData2.getPluginStickerStructs()) == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, listEmptyList2);
        }
        List<InteractStickerStruct> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        if (ABManager.getInstance().getBooleanValue(true, "enable_native_text_with_template_interaction", 31744, true)) {
            List<InfiniPackData> packData2 = creationData.getEditorData().getPackData();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it4 = packData2.iterator();
            while (it4.hasNext()) {
                InfiniNativeTextData nativeTextData2 = ((InfiniPackData) it4.next()).getNativeTextData();
                if (nativeTextData2 == null || (listEmptyList = nativeTextData2.getPublishInteractStruct()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, listEmptyList);
            }
            mutableList.addAll(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2));
        }
        mutableList.addAll(creationData.getEditorData().getProjectStickerData().getAllProjectStickerStruct());
        return mutableList;
    }

    public static final void LIZIZ(CreationData creationData, List<? extends InteractStickerStruct> structs) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(structs, "structs");
        creationData.setMainBusinessData(C0TMS.LJIJI(creationData.getMainBusinessContext(), structs, InteractTrackPage.TRACK_PAGE_EDIT));
    }
}
