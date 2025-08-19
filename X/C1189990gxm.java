package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.model.DeconstructEntity;
import com.ss.android.ugc.aweme.search.visualsearch.model.LaunchOption;
import com.ss.android.ugc.aweme.search.visualsearch.model.ResultPageConfig;
import com.ss.android.ugc.aweme.search.visualsearch.model.SuggestWord;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualTextPageState;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualTextSearchEnterParams;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0gxm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189990gxm extends ViewModel {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f3031m = 0;
    public VisualTextSearchEnterParams a;
    public InterfaceC1189960gxj g;
    public String i;
    public String j;
    public List<SuggestWord> k;
    public String l;
    public final MutableLiveData<C968230bC6> b = new MutableLiveData<>();
    public final MutableLiveData<C1189890gxc> c = new MutableLiveData<>();
    public final MutableLiveData<String> d = new MutableLiveData<>();
    public final MutableLiveData<VisualTextPageState> e = new MutableLiveData<>(VisualTextPageState.SUG);
    public final MutableLiveData<DeconstructEntity> f = new MutableLiveData<>();
    public long h = -1;

    public C1189990gxm() {
        String query;
        LaunchOption launchOption;
        VisualTextSearchEnterParams visualTextSearchEnterParams = this.a;
        if (visualTextSearchEnterParams != null && (launchOption = visualTextSearchEnterParams.getLaunchOption()) != null) {
            query = launchOption.getQuery();
        } else {
            query = null;
        }
        this.j = query;
    }

    public final List<DeconstructEntity> Zk1() {
        ResultPageConfig resultPageConfig;
        List<DeconstructEntity> guideSearchEntities;
        VisualTextSearchEnterParams visualTextSearchEnterParams = this.a;
        if (visualTextSearchEnterParams != null && (resultPageConfig = visualTextSearchEnterParams.getResultPageConfig()) != null && (guideSearchEntities = resultPageConfig.getGuideSearchEntities()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : guideSearchEntities) {
                if (StringExtKt.isNotNullOrEmpty(((DeconstructEntity) obj).getEntity())) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    public final String al1() {
        String str;
        C1189890gxc value = this.c.getValue();
        if (value != null && (str = value.LIZ) != null && !StringsKt__StringsKt.isBlank(str)) {
            return str;
        }
        DeconstructEntity deconstructEntityYk1 = Yk1();
        if (deconstructEntityYk1 == null) {
            return null;
        }
        return deconstructEntityYk1.getQuery();
    }

    public final DeconstructEntity Yk1() {
        ResultPageConfig resultPageConfig;
        Integer targetEntityIndex;
        DeconstructEntity next;
        DeconstructEntity value = this.f.getValue();
        if (value == null) {
            VisualTextSearchEnterParams visualTextSearchEnterParams = this.a;
            if (visualTextSearchEnterParams != null && (resultPageConfig = visualTextSearchEnterParams.getResultPageConfig()) != null && (targetEntityIndex = resultPageConfig.getTargetEntityIndex()) != null) {
                int iIntValue = targetEntityIndex.intValue();
                List<DeconstructEntity> listZk1 = Zk1();
                if (listZk1 != null) {
                    Iterator<DeconstructEntity> it = listZk1.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            Integer entityIndex = next.getEntityIndex();
                            if (entityIndex != null && entityIndex.intValue() == iIntValue) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    DeconstructEntity deconstructEntity = next;
                    if (deconstructEntity != null) {
                        return deconstructEntity;
                    }
                }
            }
            List<DeconstructEntity> listZk12 = Zk1();
            if (listZk12 == null) {
                return null;
            }
            return (DeconstructEntity) CollectionsKt___CollectionsKt.firstOrNull((List) listZk12);
        }
        return value;
    }

    public final void bl1(VisualTextPageState targetState) {
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        this.e.setValue(targetState);
    }
}
