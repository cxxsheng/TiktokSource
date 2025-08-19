package X;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.CustomStickerWrapper;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function9;

/* renamed from: X.0luo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1380350luo implements InterfaceC1380590lvC {
    public final /* synthetic */ MyStickerListView LIZ;

    public C1380350luo(MyStickerListView myStickerListView) {
        this.LIZ = myStickerListView;
    }

    @Override // X.InterfaceC1380590lvC
    public final void LIZ(int i) {
        String id;
        ArrayList<CustomStickerWrapper> arrayList;
        CustomStickerWrapper customStickerWrapper;
        CustomSticker sticker;
        ArrayList<CustomStickerWrapper> arrayList2;
        CustomStickerWrapper customStickerWrapper2;
        CustomSticker sticker2;
        String id2;
        ArrayList<CustomStickerWrapper> arrayList3;
        CustomStickerWrapper customStickerWrapper3;
        CustomSticker sticker3;
        ArrayList<CustomStickerWrapper> arrayList4;
        CustomStickerWrapper customStickerWrapper4;
        CustomSticker sticker4;
        Boolean boolValueOf = null;
        if (this.LIZ.getRv().findViewHolderForAdapterPosition(i) instanceof C1380400lut) {
            Function9<String, String, String, Integer, Boolean, String, String, String, Boolean, Unit> function9 = this.LIZ.getUiAction().LIZLLL;
            Integer numValueOf = Integer.valueOf(i + 1);
            Boolean bool = Boolean.FALSE;
            MyStickerListView.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter = this.LIZ.k;
            if (myStickerRecyclerViewAdapter != null && (arrayList4 = myStickerRecyclerViewAdapter.a) != null && (customStickerWrapper4 = (CustomStickerWrapper) CollectionsKt___CollectionsKt.getOrNull(arrayList4, i)) != null && (sticker4 = customStickerWrapper4.getSticker()) != null) {
                id2 = sticker4.getId();
            } else {
                id2 = null;
            }
            MyStickerListView.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter2 = this.LIZ.k;
            if (myStickerRecyclerViewAdapter2 != null && (arrayList3 = myStickerRecyclerViewAdapter2.a) != null && (customStickerWrapper3 = (CustomStickerWrapper) CollectionsKt___CollectionsKt.getOrNull(arrayList3, i)) != null && (sticker3 = customStickerWrapper3.getSticker()) != null) {
                boolValueOf = Boolean.valueOf(sticker3.isIM());
            }
            function9.invoke("我的", LiveAudienceAvatarConfig.DEFAULT, "other", numValueOf, bool, id2, null, "recent_use", boolValueOf);
            return;
        }
        Function9<String, String, String, Integer, Boolean, String, String, String, Boolean, Unit> function92 = this.LIZ.getUiAction().LIZLLL;
        Integer numValueOf2 = Integer.valueOf(i + 1);
        Boolean bool2 = Boolean.FALSE;
        MyStickerListView.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter3 = this.LIZ.k;
        if (myStickerRecyclerViewAdapter3 != null && (arrayList2 = myStickerRecyclerViewAdapter3.a) != null && (customStickerWrapper2 = (CustomStickerWrapper) CollectionsKt___CollectionsKt.getOrNull(arrayList2, i)) != null && (sticker2 = customStickerWrapper2.getSticker()) != null) {
            id = sticker2.getId();
        } else {
            id = null;
        }
        MyStickerListView.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter4 = this.LIZ.k;
        if (myStickerRecyclerViewAdapter4 != null && (arrayList = myStickerRecyclerViewAdapter4.a) != null && (customStickerWrapper = (CustomStickerWrapper) CollectionsKt___CollectionsKt.getOrNull(arrayList, i)) != null && (sticker = customStickerWrapper.getSticker()) != null) {
            boolValueOf = Boolean.valueOf(sticker.isIM());
        }
        function92.invoke("我的", "custom", "custom", numValueOf2, bool2, id, null, "custom_add", boolValueOf);
    }
}
