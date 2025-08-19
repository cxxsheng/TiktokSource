package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelMuteGroupSortExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xuO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841370xuO implements C0LUE<IMContact> {
    @Override // X.C0LUE
    public final void LIZIZ(C0LUC dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
    }

    @Override // X.C0LUE
    public final void LIZJ(C0LUC dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
    }

    @Override // X.C0LUE
    public final List LIZ(C0LUC dataContext, List dataList) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        boolean z = dataContext.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectPanelData MuteOpenGroupSorter dataList = ");
        sb.append(dataList.size());
        sb.append(' ');
        sb.append(z);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (z) {
            StringBuilder sb2 = new StringBuilder("selectPanelData MuteOpenGroupSorter = ");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dataList, 10));
            Iterator it = dataList.iterator();
            while (true) {
                Boolean boolValueOf2 = null;
                if (!it.hasNext()) {
                    break;
                }
                IMContact iMContact = (IMContact) it.next();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(iMContact.getDisplayName());
                sb3.append(' ');
                Conversation conversationLIZ = C1841960xvL.LIZ(iMContact);
                if (conversationLIZ != null) {
                    boolValueOf2 = Boolean.valueOf(conversationLIZ.isGroupChat());
                }
                sb3.append(boolValueOf2);
                arrayList.add(StringBuilderCache.release(sb3));
            }
            sb2.append(arrayList);
            sb2.append(' ');
            sb2.append(z);
            IMLog.LIZ(sb2.toString());
            List<IMContact> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) dataList);
            C02AA.LIZIZ(mutableList, IMSharePanelMuteGroupSortExp.LIZ(), AFLambdaS392S0000000_34.get$arr$(234));
            StringBuilder sb4 = new StringBuilder("selectPanelData MuteOpenGroupSorter sorted = ");
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
            for (IMContact iMContact2 : mutableList) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(iMContact2.getDisplayName());
                sb5.append(' ');
                Conversation conversationLIZ2 = C1841960xvL.LIZ(iMContact2);
                if (conversationLIZ2 != null) {
                    boolValueOf = Boolean.valueOf(conversationLIZ2.isGroupChat());
                } else {
                    boolValueOf = null;
                }
                sb5.append(boolValueOf);
                arrayList2.add(StringBuilderCache.release(sb5));
            }
            sb4.append(arrayList2);
            IMLog.LIZ(sb4.toString());
            return mutableList;
        }
        return dataList;
    }
}
