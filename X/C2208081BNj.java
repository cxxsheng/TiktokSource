package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.kiwi.redux.QReducerDelegate;
import com.ss.android.ugc.aweme.modules.hotspot.RelatedVideoHotspotViewModel;
import com.ss.android.ugc.aweme.modules.hotspot.card.RelatedVideoHotspotNormalCardModel;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.vm.PageControlViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BNj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208081BNj {
    public static final QReducerDelegate<List<C2Model>, C2208101BNl> LIZ = new QReducerDelegate<>(new InterfaceC934060aIz<List<? extends C2Model>, C2208101BNl>() { // from class: X.1BNg
        @Override // X.InterfaceC934060aIz
        public final Class<C2208101BNl> LIZ() {
            return C2208101BNl.class;
        }

        @Override // X.InterfaceC934060aIz
        public final List<? extends C2Model> LIZIZ(C0M4N dispatcher, List<? extends C2Model> list, C2208101BNl c2208101BNl) {
            RelatedVideoHotspotViewModel relatedVideoHotspotViewModel;
            PageControlViewModel pageControlViewModel;
            FragmentActivity fragmentActivityLIZ;
            FragmentActivity fragmentActivity;
            List<? extends C2Model> data = list;
            C2208101BNl action = c2208101BNl;
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(action, "action");
            int iLIZ = C2208071BNi.LIZ(data);
            if (iLIZ != data.size() - 1) {
                Context context = action.LIZ;
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                    relatedVideoHotspotViewModel = (RelatedVideoHotspotViewModel) ViewModelProviders.of(fragmentActivity).get(RelatedVideoHotspotViewModel.class);
                } else {
                    relatedVideoHotspotViewModel = new RelatedVideoHotspotViewModel();
                }
                int i = iLIZ + 1;
                relatedVideoHotspotViewModel.c.postValue(Integer.valueOf(i));
                Context context2 = action.LIZ;
                if ((!(context2 instanceof FragmentActivity) || (fragmentActivityLIZ = (FragmentActivity) context2) == null) && (context2 == null || (fragmentActivityLIZ = C300640Bjf.LIZ(context2)) == null)) {
                    pageControlViewModel = new PageControlViewModel();
                } else {
                    pageControlViewModel = (PageControlViewModel) ViewModelProviders.of(fragmentActivityLIZ).get(PageControlViewModel.class);
                }
                pageControlViewModel.c.postValue(Boolean.TRUE);
                ArrayList arrayList = new ArrayList();
                int i2 = 0;
                for (Object obj : data) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Object objLIZ = (C2Model) obj;
                    if (objLIZ instanceof RelatedVideoHotspotNormalCardModel) {
                        if (i2 == i) {
                            objLIZ = RelatedVideoHotspotNormalCardModel.LIZ((RelatedVideoHotspotNormalCardModel) objLIZ, true);
                        } else {
                            objLIZ = RelatedVideoHotspotNormalCardModel.LIZ((RelatedVideoHotspotNormalCardModel) objLIZ, false);
                        }
                    }
                    arrayList.add(objLIZ);
                    i2 = i3;
                }
                return arrayList;
            }
            return data;
        }
    });
}
