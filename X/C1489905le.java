package X;

import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.playerkit.feedback.IFeedbackController;
import com.ss.android.ugc.playerkit.feedback.VideoItemAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05le, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1489905le extends Fragment implements SceneInterface {
    public static final Set<String> e = new LinkedHashSet();
    public Map<Integer, View> c = new LinkedHashMap();
    public VideoItemAdapter d;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/playerkit/feedback/SelectVideoFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SelectVideoFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tu__res_0x7f0a826f);
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 3));
        VideoItemAdapter videoItemAdapter = new VideoItemAdapter(getContext());
        videoItemAdapter.d = new InterfaceC1490205lh() { // from class: X.05lf
            @Override // X.InterfaceC1490205lh
            public final void LIZ(Set<String> selectedItemsIDs) {
                Intrinsics.checkNotNullParameter(selectedItemsIDs, "selectedItemsIDs");
                ((TextView) this.LIZ._$_findCachedViewById(R.id.cce)).setEnabled(!C1489905le.e.isEmpty());
            }
        };
        this.d = videoItemAdapter;
        recyclerView.setAdapter(videoItemAdapter);
        ((TextView) _$_findCachedViewById(R.id.cce)).setEnabled(!e.isEmpty());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cce), new ACListenerS40S0100000_2(this, 4471));
        IFeedbackController iFeedbackControllerLJ = C20059413Tx.LJ();
        if (iFeedbackControllerLJ != 0) {
            iFeedbackControllerLJ.loadPlayHistories(10, new InterfaceC373150EdK<List<? extends C659570PnE>>() { // from class: X.05lg
                @Override // X.InterfaceC373150EdK
                public final void LIZIZ(Throwable error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    this.LIZ._$_findCachedViewById(R.id.pf1).setVisibility(8);
                    C1490405lj.LIZIZ(R.string.__res_0x7f1183e1);
                }

                @Override // X.InterfaceC373150EdK
                public final void LIZ(List<? extends C659570PnE> list) {
                    List<? extends C659570PnE> result = list;
                    Intrinsics.checkNotNullParameter(result, "result");
                    VideoItemAdapter videoItemAdapter2 = this.LIZ.d;
                    if (videoItemAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        videoItemAdapter2 = null;
                    }
                    videoItemAdapter2.getClass();
                    ((ArrayList) videoItemAdapter2.a).addAll(result);
                    videoItemAdapter2.notifyItemRangeChanged(0, result.size());
                    this.LIZ._$_findCachedViewById(R.id.pf1).setVisibility(8);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3516, viewGroup, false);
    }
}
