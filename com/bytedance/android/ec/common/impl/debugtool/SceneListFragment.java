package com.bytedance.android.ec.common.impl.debugtool;

import X.C0B54;
import X.C0B56;
import X.C286510B4s;
import X.C286530B4u;
import X.C286540B4v;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS44S0100000_7;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.debugtool.VisitActions;
import com.bytedance.android.ec.common.impl.debugtool.SceneListItemView;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.shopping.anchorv3.detail.utils.Device;
import com.bytedance.commerce.uikit.base.ImmersiveAppCompatDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SceneListFragment extends AppCompatDialogFragment implements SceneInterface {
    public static final C286540B4v Companion = new Object() { // from class: X.0B4v
    };
    public final C0B54 theAdapter;
    public final Lazy theLayoutManager$delegate;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/ec/common/impl/debugtool/SceneListFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SceneListFragment";
    }

    private final StaggeredGridLayoutManager getTheLayoutManager() {
        return (StaggeredGridLayoutManager) this.theLayoutManager$delegate.getValue();
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [X.0B54] */
    public SceneListFragment() {
        Set setKeySet = ((LinkedHashMap) C286530B4u.LIZ).keySet();
        final ArrayList arrayList = new ArrayList();
        for (VisitActions visitActions : VisitActions.values()) {
            if (setKeySet.contains(visitActions.getKey())) {
                arrayList.add(new C286510B4s(visitActions.getKey(), visitActions.getTitle()));
            }
        }
        this.theAdapter = new ListAdapter<C286510B4s, C0B56>(arrayList) { // from class: X.0B54
            public final List<C286510B4s> b;

            @Override // androidx.recyclerview.widget.ListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.b.size();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(new DiffUtil.ItemCallback<C286510B4s>() { // from class: X.0B55
                    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                    public final boolean areContentsTheSame(C286510B4s pre, C286510B4s post) {
                        Intrinsics.checkNotNullParameter(pre, "pre");
                        Intrinsics.checkNotNullParameter(post, "post");
                        return Intrinsics.areEqual(pre, post);
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                    public final boolean areItemsTheSame(C286510B4s c286510B4s, C286510B4s c286510B4s2) {
                        C286510B4s pre = c286510B4s;
                        C286510B4s post = c286510B4s2;
                        Intrinsics.checkNotNullParameter(pre, "pre");
                        Intrinsics.checkNotNullParameter(post, "post");
                        return Intrinsics.areEqual(pre.LIZ, post.LIZ);
                    }
                });
                Intrinsics.checkNotNullParameter(arrayList, "voList");
                this.b = arrayList;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new C0B56(new SceneListItemView(context, null, 0));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C0B56 holder = (C0B56) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C286510B4s jsonDisplayVO = this.b.get(i);
                holder.getClass();
                Intrinsics.checkNotNullParameter(jsonDisplayVO, "jsonDisplayVO");
                ViewGroup viewGroup = holder.a;
                Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type com.bytedance.android.ec.common.impl.debugtool.SceneListItemView");
                ((SceneListItemView) viewGroup).LIZ(jsonDisplayVO);
            }
        };
        this.theLayoutManager$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(2));
    }

    private final void setupRVView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        RecyclerView recyclerView;
        View view = getView();
        if (view != null && (recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wrh)) != null) {
            recyclerView.setLayoutManager(getTheLayoutManager());
            recyclerView.setAdapter(this.theAdapter);
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.v80)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        View view3 = getView();
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.v81)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    private final void configBffSnapshotSwitch() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        SwitchCompat switchCompat;
        SwitchCompat switchCompat2;
        SwitchCompat switchCompat3;
        SwitchCompat switchCompat4;
        SwitchCompat switchCompat5;
        View view = getView();
        if (view != null && (switchCompat5 = (SwitchCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v8w)) != null) {
            switchCompat5.setChecked(ECBaseHostService.INSTANCE.getIECSPService().getBoolean("bff_snapshot_switch", false));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(switchCompat5, new ACListenerS44S0100000_7(switchCompat5, 0));
        }
        View view2 = getView();
        if (view2 != null && (switchCompat4 = (SwitchCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.v8z)) != null) {
            switchCompat4.setChecked(ECBaseHostService.INSTANCE.getIECSPService().getBoolean("platform_switch", false));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(switchCompat4, new ACListenerS44S0100000_7(switchCompat4, 1));
        }
        View view3 = getView();
        if (view3 != null && (switchCompat3 = (SwitchCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.yi2)) != null) {
            switchCompat3.setChecked(SliceRender.INSTANCE.isShowSliceIcon());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(switchCompat3, new ACListenerS44S0100000_7(switchCompat3, 2));
        }
        View view4 = getView();
        if (view4 != null && (switchCompat2 = (SwitchCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.zpq)) != null) {
            String string = ECBaseHostService.INSTANCE.getIECSPService().getString("ec_pdp_large_screen_switch", "");
            if (string.length() == 0) {
                Device.LIZ.getClass();
                float f = 1.0f;
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics() != null) {
                    f = (r5.heightPixels * 1.0f) / r5.widthPixels;
                }
                if (f < Device.LIZIZ) {
                    string = "0";
                } else {
                    string = ProfileManager.VERSION;
                }
            }
            switchCompat2.setChecked(Intrinsics.areEqual(string, ProfileManager.VERSION));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(switchCompat2, new ACListenerS44S0100000_7(switchCompat2, 3));
        }
        View view5 = getView();
        if (view5 != null && (switchCompat = (SwitchCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.zom)) != null) {
            switchCompat.setChecked(Intrinsics.areEqual(ECBaseHostService.INSTANCE.getIECSPService().getString("ec_pdp_disable_cache", ""), ProfileManager.VERSION));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(switchCompat, new ACListenerS44S0100000_7(switchCompat, 4));
        }
        View view6 = getView();
        if (view6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._2tf_res_0x7f0abb1c)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS16S0200000_2(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 8));
        }
        View view7 = getView();
        if (view7 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._2th_res_0x7f0abb1e)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 53));
        }
        View view8 = getView();
        if (view8 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._1s1_res_0x7f0ab4be)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 54));
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        if (context != null) {
            return new ImmersiveAppCompatDialog(context, R.style.__res_0x7f120459);
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setupRVView();
        configBffSnapshotSwitch();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d346d, viewGroup);
    }
}
