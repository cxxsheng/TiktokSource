package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.dux.titlebar.DuxButtonTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.localize.debug.LocalizeDebugTableFragment;
import com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EsB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382360EsB extends Fragment implements SceneInterface {
    public String c = "";
    public final C374480EfT d = new Object() { // from class: X.0EfT
    };

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/localize/debug/LocalizeDebugFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LocalizeDebugFragment";
    }

    public final void uV(String table) {
        this.c = table;
        Intrinsics.checkNotNullParameter(table, "table");
        Bundle bundle = new Bundle();
        bundle.putString("table", table);
        bundle.putBoolean("hideSearch", false);
        LocalizeDebugTableFragment localizeDebugTableFragment = new LocalizeDebugTableFragment();
        localizeDebugTableFragment.setArguments(bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.i76, localizeDebugTableFragment);
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DuxButtonTitleBar duxButtonTitleBar = (DuxButtonTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vv7);
        if (duxButtonTitleBar != null) {
            duxButtonTitleBar.setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: X.0Ena
                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onBackClick(View view2) {
                    this.a.requireActivity().onBackPressed();
                }

                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onEndBtnClick(View view2) {
                    C382360EsB c382360EsB = this.a;
                    c382360EsB.getClass();
                    DuxActionSheet.Companion companion = DuxActionSheet.Companion;
                    DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
                    duxActionSheetBuilder.LIZ = "选择操作";
                    duxActionSheetBuilder.LIZIZ = "";
                    duxActionSheetBuilder.addAction("查看修改记录", null, new ALambdaS945S0100000_8(c382360EsB, 59));
                    duxActionSheetBuilder.addAction("显示修改记录悬浮窗", null, AFLambdaS417S0000000_4.get$arr$(79));
                    duxActionSheetBuilder.addAction("重置-清空单链数据", null, new ALambdaS945S0100000_8(c382360EsB, 60));
                    duxActionSheetBuilder.addAction("重置-容灾删库", null, new ALambdaS945S0100000_8(c382360EsB, 61));
                    duxActionSheetBuilder.addAction("触发数据迁移", null, new ALambdaS945S0100000_8(c382360EsB, 62));
                    DuxActionSheet duxActionSheetBuild = duxActionSheetBuilder.build();
                    FragmentManager childFragmentManager = c382360EsB.getChildFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                    C290370BJo.LIZ(childFragmentManager, duxActionSheetBuild, null);
                }
            });
        }
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_localize_service_tabledefine_ILocalizeTableDefineService = MonsterSingleTon.com_ss_android_ugc_aweme_localize_service_tabledefine_ILocalizeTableDefineService(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_localize_service_tabledefine_ILocalizeTableDefineService, "getServices(...)");
        final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setCom_ss_android_ugc_aweme_localize_service_tabledefine_ILocalizeTableDefineService, 10));
        Iterator it = setCom_ss_android_ugc_aweme_localize_service_tabledefine_ILocalizeTableDefineService.iterator();
        while (it.hasNext()) {
            arrayList.add(((ILocalizeTableDefineService) it.next()).getConfig().LIZ);
        }
        Spinner spinner = (Spinner) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zwp);
        spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(requireContext(), R.layout.__res_0x7f0d22c2, arrayList));
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: X.0EoG
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public final void onNothingSelected(AdapterView<?> adapterView) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public final void onItemSelected(AdapterView<?> adapterView, View view2, int i, long j) {
                String str = (String) CollectionsKt___CollectionsKt.getOrNull(arrayList, i);
                if (str == null) {
                    str = "";
                }
                this.uV(str);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d22b9, viewGroup, false);
    }
}
