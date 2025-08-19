package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.mannor_data.model.ComponentRelation;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.List;
import java.util.Map;

/* renamed from: X.190Z, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C190Z {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Fragment fragment, String str, Aweme aweme, boolean z) {
        C1568730qoe c1568730qoe;
        C1673830tYA<C0CZJ> c1673830tYA;
        AwemeRawAd awemeRawAdLIZIZ;
        StyleTemplate styleTemplate;
        Map<String, ComponentRelation> componentRelationMap;
        ComponentRelation.ContainerInfo hide2showContainers;
        ComponentRelation.ContainerInfo show2hideContainers;
        List<String> nameList = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1568730qoe = (C1568730qoe) viewModelProviderLIZ.get(C1568730qoe.class);
        } else {
            c1568730qoe = null;
        }
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (styleTemplate = awemeRawAdLIZIZ.styleTemplate) != null && (componentRelationMap = styleTemplate.getComponentRelationMap()) != null) {
            if (z) {
                ComponentRelation componentRelation = componentRelationMap.get(str);
                if (componentRelation != null && (show2hideContainers = componentRelation.getShow2hideContainers()) != null) {
                    nameList = show2hideContainers.getNameList();
                }
            } else {
                ComponentRelation componentRelation2 = componentRelationMap.get(str);
                if (componentRelation2 != null && (hide2showContainers = componentRelation2.getHide2showContainers()) != null) {
                    nameList = hide2showContainers.getNameList();
                }
            }
        }
        if (c1568730qoe != null && (c1673830tYA = c1568730qoe.d) != null) {
            c1673830tYA.setValue(new C0CZJ(z, str, nameList));
        }
    }
}
