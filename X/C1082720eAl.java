package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.SimpleRecommendIMContact;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.ugc.aweme.IMShareRecordStruct;
import com.ss.ugc.aweme.IMShareStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082720eAl {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Aweme aweme, final Function1 function1) {
        String string;
        List<String> listMutableListOf;
        IMShareStruct iMShareStruct;
        List<IMShareRecordStruct> list;
        IMShareRecordStruct iMShareRecordStruct;
        if (aweme != null && (iMShareStruct = aweme.imShare) != null && (list = iMShareStruct.shareRecords) != null && (iMShareRecordStruct = (IMShareRecordStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            string = Long.valueOf(iMShareRecordStruct.fromUid).toString();
        } else {
            string = null;
        }
        RelationFilterParams relationFilterParams = new RelationFilterParams(1, false);
        relationFilterParams.LJFF = false;
        relationFilterParams.LJI = true;
        relationFilterParams.LJII = true;
        if (string == null) {
            listMutableListOf = new ArrayList<>();
        } else {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(string);
        }
        relationFilterParams.LJIILIIL = listMutableListOf;
        SimpleRecommendIMContact.LIZIZ("FeedImShareRelationModel-querySharePanel", relationFilterParams, new IImContactService.ILoadCallback() { // from class: X.0dpd
            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadError(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                C1082720eAl.LIZ(aweme, function1);
            }

            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadSuccess(List<IMContact> list2) {
                Intrinsics.checkNotNullParameter(list2, "list");
                Function1<Pair<String, ? extends List<? extends IMContact>>, Unit> function12 = function1;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (!PlatformAbility.LIZIZ.getShare().isFlowContact((IMContact) obj)) {
                        arrayList.add(obj);
                    }
                }
                function12.invoke(TuplesKt.to("share_panel", arrayList));
            }
        }, 1, false);
    }
}
