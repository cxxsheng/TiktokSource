package X;

import Y.AComparatorS56S0000000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dataplatform.ExperimentEntity;
import com.bytedance.dataplatform.ExperimentPanelDataManager;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.05ZP, reason: invalid class name */
/* loaded from: classes23.dex */
public class C05ZP extends Fragment implements SceneInterface {
    public Set<ExperimentEntity> c = new HashSet();
    public RecyclerView d;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/dataplatform/panel/ExperimentFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ExperimentFragment";
    }

    public final void uV(String str) {
        ArrayList arrayList = new ArrayList();
        for (ExperimentEntity experimentEntity : this.c) {
            if (ExperimentPanelDataManager.filter(experimentEntity, str)) {
                arrayList.add(experimentEntity);
            }
        }
        Collections.sort(arrayList, new AComparatorS56S0000000_2(15));
        this.d.setAdapter(new C05ZN(this, getContext(), arrayList));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        this.d.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        uV("");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView = new RecyclerView(getContext());
        this.d = recyclerView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new ViewGroup.LayoutParams(-1, -1));
        return this.d;
    }
}
