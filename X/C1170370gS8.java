package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.SearchCloudTabConfigSettings;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.SearchResultActivityStack;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0gS8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170370gS8 {
    public static final /* synthetic */ int LJI = 0;
    public List<? extends TabFeedModel> LIZ;
    public Boolean LIZIZ;
    public List<? extends TabFeedModel> LIZJ;
    public boolean LIZLLL;
    public List<? extends TabFeedModel> LJ;
    public AbstractC1170380gS9 LJFF;

    public C1170370gS8() {
        this(null);
    }

    public final List<TabFeedModel> LIZ() {
        if (LIZLLL()) {
            return this.LJFF.LIZJ();
        }
        List<? extends TabFeedModel> list = this.LIZ;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (list.size() > 0) {
                List<? extends TabFeedModel> list2 = this.LIZ;
                Intrinsics.checkNotNull(list2);
                return C1170360gS7.LIZIZ(list2);
            }
        }
        return C1170360gS7.LIZIZ(this.LJFF.LIZ());
    }

    public final int LIZJ() {
        List<TabFeedModel> listLIZIZ = LIZIZ();
        for (TabFeedModel tabFeedModel : listLIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tabFeedModel.tabName);
            sb.append('_');
            StringBuilderCache.release(sb);
        }
        return listLIZIZ.size();
    }

    public final boolean LIZLLL() {
        Object objLIZ;
        Boolean bool = this.LIZIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        boolean z = true;
        if ((currentActivity == null || !(currentActivity instanceof SearchResultActivity) || !C1168140gOX.LJIJI((FragmentActivity) currentActivity).b) && ((objLIZ = SearchResultActivityStack.LIZ()) == null || !(objLIZ instanceof SearchResultActivity) || !C1168140gOX.LJIJI((FragmentActivity) objLIZ).b)) {
            z = false;
        }
        this.LIZIZ = Boolean.valueOf(z);
        return z;
    }

    public final void LJ() {
        List<? extends TabFeedModel> listLIZIZ;
        try {
            List<TabFeedModel> listLIZIZ2 = this.LJFF.LIZIZ();
            if (listLIZIZ2 != null) {
                SearchCloudTabConfigSettings.LJ(listLIZIZ2);
                listLIZIZ = C1170360gS7.LIZIZ(listLIZIZ2);
            } else {
                listLIZIZ = null;
            }
            this.LIZ = listLIZIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fra1.tab19.del.tab40", "otabsocha", "java/lang/Throwable", ProfileManager.VERSION);
            C1170600gSV.LIZ(10, null);
        }
        this.LIZJ = LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.framework.tab.TabFeedModel> LIZIZ() {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1170370gS8.LIZIZ():java.util.List");
    }

    public C1170370gS8(AbstractC1170380gS9 abstractC1170380gS9) {
        this.LJFF = abstractC1170380gS9 == null ? new AbstractC1170380gS9() { // from class: X.0gS2
            @Override // X.AbstractC1170380gS9
            public final List<TabFeedModel> LIZJ() {
                C1170340gS5.LIZ.getClass();
                return C1170340gS5.LIZJ;
            }

            @Override // X.AbstractC1170380gS9
            public final List<TabFeedModel> LIZ() {
                C1170340gS5.LIZ.getClass();
                return C1170360gS7.LIZ(ArraysKt___ArraysKt.toList(C1170340gS5.LIZIZ));
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v0 */
            /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
            @Override // X.AbstractC1170380gS9
            public final List<TabFeedModel> LIZIZ() {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                List<? extends TabFeedModel> list = C1170320gS3.LIZ;
                T tLIZIZ = list;
                if (list == null) {
                    C1170340gS5.LIZ.getClass();
                    tLIZIZ = C1170340gS5.LIZIZ();
                }
                objectRef.element = tLIZIZ;
                T arrayList = 0;
                C1170320gS3.LIZ = null;
                SearchEnterParam searchEnterParamLLIIIILZ = C1IUN.LIZJ.LLIIIILZ();
                if (searchEnterParamLLIIIILZ != null && searchEnterParamLLIIIILZ.getOnlyShowTargetTable() && searchEnterParamLLIIIILZ.getTargetTabName().length() > 0) {
                    List list2 = (List) objectRef.element;
                    if (list2 != null) {
                        arrayList = new ArrayList();
                        for (Object obj : list2) {
                            if (Intrinsics.areEqual(((TabFeedModel) obj).tabType, searchEnterParamLLIIIILZ.getTargetTabName())) {
                                arrayList.add(obj);
                            }
                        }
                    }
                    objectRef.element = arrayList;
                }
                List<TabFeedModel> list3 = (List) objectRef.element;
                if (list3 != null) {
                    return C1170360gS7.LIZ(list3);
                }
                return list3;
            }
        } : abstractC1170380gS9;
        LJ();
    }

    public final boolean LJFF(List<? extends TabFeedModel> list) {
        List<? extends TabFeedModel> list2 = this.LIZJ;
        if (list2 != null && list2.size() == list.size()) {
            int size = list2.size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(list2.get(i), list.get(i))) {
                }
            }
            return false;
        }
        SearchCloudTabConfigSettings.LJ(list);
        this.LIZJ = C1170360gS7.LIZIZ(list);
        this.LIZLLL = false;
        this.LJ = null;
        C1165780gKj.LJFF(null);
        return true;
    }

    public final boolean LJI(List<? extends TabFeedModel> updateTabFeedModels) {
        Intrinsics.checkNotNullParameter(updateTabFeedModels, "updateTabFeedModels");
        List<TabFeedModel> listLIZ = LIZ();
        C1170400gSB c1170400gSB = C1170390gSA.LIZ;
        if (c1170400gSB != null && (c1170400gSB.LIZIZ() > updateTabFeedModels.size() || c1170400gSB.LIZ() < updateTabFeedModels.size())) {
            C1170600gSV.LIZ(104, null);
            return LJFF(listLIZ);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        SearchCloudTabConfigSettings.LJ(updateTabFeedModels);
        for (TabFeedModel tabFeedModel : updateTabFeedModels) {
            Integer num = tabFeedModel.feedType;
            if (num != null) {
                int iIntValue = num.intValue();
                if (SearchCloudTabConfigSettings.LJFF(tabFeedModel)) {
                    String str = tabFeedModel.tabType;
                    Intrinsics.checkNotNull(str);
                    if (!linkedHashSet2.add(str)) {
                        C1170600gSV.LIZ(103, null);
                        return LJFF(listLIZ);
                    }
                } else {
                    InterfaceC1170300gS1 interfaceC1170300gS1LIZ = C900840ZFn.LIZ(iIntValue);
                    if (interfaceC1170300gS1LIZ != null) {
                        int feedType = interfaceC1170300gS1LIZ.getFeedType();
                        Integer feedType2 = tabFeedModel.getFeedType();
                        if (feedType2 != null && feedType == feedType2.intValue()) {
                            if (!linkedHashSet.add(Integer.valueOf(iIntValue))) {
                                C1170600gSV.LIZ(103, null);
                                return LJFF(listLIZ);
                            }
                        }
                    }
                    C1170600gSV.LIZ(101, null);
                    return LJFF(listLIZ);
                }
            } else {
                return LJFF(listLIZ);
            }
        }
        return LJFF(updateTabFeedModels);
    }
}
