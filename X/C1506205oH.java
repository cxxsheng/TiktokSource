package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ViewAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorAdapterServiceImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05oH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1506205oH extends C19262910Ho {
    public boolean f;
    public C849740XEz g;
    public Map<Integer, View> e = new LinkedHashMap();
    public final List<AnchorCell> h = new ArrayList();

    @Override // X.C19262910Ho, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/anchor/AnchorRecentlyAddFragment";
    }

    @Override // X.C19262910Ho, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AnchorRecentlyAddFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.e.clear();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.e.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.e.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void uV(boolean z) {
        this.f = z;
        ((ViewAnimator) _$_findCachedViewById(R.id._3p3_res_0x7f0ac0e4)).setDisplayedChild(z ? 1 : 0);
        ((ViewAnimator) _$_findCachedViewById(R.id.lne)).setDisplayedChild(z ? 1 : 0);
        Iterator<AnchorCell> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().h = z;
        }
        C849740XEz c849740XEz = this.g;
        if (c849740XEz != null) {
            c849740XEz.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        List listEmptyList;
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        C849740XEz c849740XEzLIZ = null;
        if (arguments != null) {
            listEmptyList = arguments.getParcelableArrayList("recently_add");
        } else {
            listEmptyList = null;
        }
        ((ArrayList) this.h).clear();
        List<AnchorCell> list = this.h;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ((ArrayList) list).addAll(listEmptyList);
        Iterator it = ((ArrayList) this.h).iterator();
        while (it.hasNext()) {
            ((AnchorCell) it.next()).h = false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.i6p), new ACListenerS40S0100000_2(this, 1431));
        TextView textView = (TextView) _$_findCachedViewById(R.id.txt_title);
        Context context = getContext();
        if (context != null) {
            string = context.getString(AnchorAdapterServiceImpl.LIZLLL().LIZJ(C19262910Ho.d).title());
        } else {
            string = null;
        }
        textView.setText(string);
        C106W c106w = (C106W) getActivity();
        if (getActivity() != null) {
            C106I c106iLIZIZ = AnchorAdapterServiceImpl.LIZLLL().LIZIZ(C19262910Ho.d, c106w);
            if (c106iLIZIZ != null) {
                c849740XEzLIZ = c106iLIZIZ.LIZ();
            }
            this.g = c849740XEzLIZ;
            if (c849740XEzLIZ != null) {
                List<?> arrayList = this.h;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                c849740XEzLIZ.setItems(arrayList);
            }
        }
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setAdapter(this.g);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((ViewAnimator) _$_findCachedViewById(R.id._3p3_res_0x7f0ac0e4)).setDisplayedChild(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3o3_res_0x7f0ac0ba), new ACListenerS40S0100000_2(this, 1432));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._3ow_res_0x7f0ac0b3), new ACListenerS16S0200000_2(this, c106w, 316));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.i6p), new ACListenerS40S0100000_2(this, 1433));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.lj1), new ACListenerS40S0100000_2(this, 1434));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d126f, viewGroup, false);
    }
}
