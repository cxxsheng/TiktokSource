package com.bytedance.android.live.browser.debug.mock;

import X.C06SQ;
import X.C1676306ac;
import X.C1740806l1;
import X.C1740906l2;
import Y.ACListenerS17S0200000_3;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MappingConfigFragment extends BaseDialogFragment {
    public static final C1740806l1 Companion = new Object() { // from class: X.06l1
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public int columnCount = 1;

    @Override // com.bytedance.android.live.browser.debug.mock.BaseDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/browser/debug/mock/MappingConfigFragment";
    }

    @Override // com.bytedance.android.live.browser.debug.mock.BaseDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MappingConfigFragment";
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @JvmStatic
    public static final MappingConfigFragment newInstance(int i) {
        Companion.getClass();
        MappingConfigFragment mappingConfigFragment = new MappingConfigFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("column-count", i);
        mappingConfigFragment.setArguments(bundle);
        return mappingConfigFragment;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.columnCount = arguments.getInt("column-count");
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            obj = arguments.get("origin_uri");
        } else {
            obj = null;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.net.Uri");
        Uri uri = (Uri) obj;
        TextView textView = (TextView) _$_findCachedViewById(R.id.sqt);
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("原URI:");
            sb.append(Uri.parse(uri.getQueryParameter("url")));
            textView.setText(StringBuilderCache.release(sb));
        }
        if (_$_findCachedViewById(R.id.qhu) instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.qhu);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            C06SQ[] c06sqArr = new C06SQ[2];
            C06SQ c06sq = new C06SQ();
            Map<String, String> mapLIZ = LivePluginProperties.LIVE_GIFT_LYNX_MAPPING.LIZ();
            if (mapLIZ == null || (str = mapLIZ.get(C1740906l2.LIZ(uri))) == null) {
                str = "";
            }
            c06sq.LIZ = str;
            c06sqArr[0] = c06sq;
            c06sqArr[1] = new C06SQ();
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c06sqArr);
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            recyclerView.setAdapter(new C1676306ac(listMutableListOf, activity, uri));
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._5r_res_0x7f0a054a);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS17S0200000_3(this, uri, 12));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1297, viewGroup, false);
    }
}
