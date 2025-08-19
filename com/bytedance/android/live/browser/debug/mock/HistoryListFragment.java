package com.bytedance.android.live.browser.debug.mock;

import X.C1741206l5;
import X.C1741706lA;
import X.C1741906lC;
import X.C1742206lF;
import X.C937190aO2;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class HistoryListFragment extends BaseDialogFragment {
    public static final C1742206lF Companion = new Object() { // from class: X.06lF
    };
    public int columnCount = 1;

    @Override // com.bytedance.android.live.browser.debug.mock.BaseDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/browser/debug/mock/HistoryListFragment";
    }

    @Override // com.bytedance.android.live.browser.debug.mock.BaseDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "HistoryListFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.columnCount = 1;
        }
        C937190aO2.LIZIZ(new SSettingKey<Boolean>() { // from class: X.06lE
            {
                Boolean bool = Boolean.TRUE;
            }
        }, "true");
        Map<String, String> mapLIZ = LivePluginProperties.LIVE_GIFT_LYNX_MAPPING.LIZ();
        if (mapLIZ != null) {
            ((HashMap) C1741206l5.LIZ).putAll(mapLIZ);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        RecyclerView.LayoutManager gridLayoutManager;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1290, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.list);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (this.columnCount <= 1) {
                gridLayoutManager = new LinearLayoutManager(recyclerView.getContext());
            } else {
                gridLayoutManager = new GridLayoutManager(recyclerView.getContext(), 2);
            }
            recyclerView.setLayoutManager(gridLayoutManager);
            ArrayList arrayList = new ArrayList();
            List<String> listLIZ = LivePluginProperties.LIVE_LYNX_PAGE_HISTORY.LIZ();
            Intrinsics.checkNotNullExpressionValue(listLIZ, "getValue(...)");
            List<String> list = listLIZ;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (String str : list) {
                str.toString();
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNull(uri);
                arrayList2.add(new C1741906lC(uri, uri));
            }
            arrayList.addAll(arrayList2);
            CollectionsKt___CollectionsJvmKt.reverse(arrayList);
            ArrayList arrayList3 = new ArrayList();
            Collection<String> collectionValues = LivePluginProperties.LIVE_LYNX_PAGE_HISTORY_DEBUG.LIZ().values();
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
            for (String str2 : collectionValues) {
                Uri uri2 = Uri.parse(str2);
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                Uri uri3 = Uri.parse(str2);
                Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                C1741906lC c1741906lC = new C1741906lC(uri2, uri3);
                c1741906lC.LIZJ = true;
                arrayList4.add(c1741906lC);
            }
            arrayList3.addAll(0, arrayList4);
            recyclerView.setAdapter(new C1741706lA(arrayList, getActivity()));
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
