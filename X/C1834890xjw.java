package X;

import android.app.Dialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAnnouncementFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupInfoEditFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xjw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1834890xjw extends GroupAnnouncementFragment {
    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAnnouncementFragment, com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/group/impl/business/setting/ui/HalfGroupAnnouncementFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAnnouncementFragment, com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "HalfGroupAnnouncementFragment";
    }

    public C1834890xjw() {
        super(null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAnnouncementFragment, com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initView() {
        this.y = true;
        if (getConversationId() == null || this.F == null) {
            return;
        }
        String conversationId = getConversationId();
        Intrinsics.checkNotNull(conversationId);
        String str = this.F;
        Intrinsics.checkNotNull(str);
        HV(Integer.valueOf(C397250Fb6.LIZIZ(conversationId, str)));
        getTitleBar().setTitle(R.string.__res_0x7f111206);
        getTitleBar().setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xjt
            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                C06SA c06sa = this.LIZ.c;
                if (c06sa != null) {
                    c06sa.x(-1, null);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [X.0xju] */
            /* JADX WARN: Type inference failed for: r4v0, types: [X.0xib, androidx.fragment.app.Fragment, com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment] */
            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
                String string;
                FragmentManager childFragmentManager;
                FragmentTransaction fragmentTransactionBeginTransaction;
                final C1834890xjw c1834890xjw = this.LIZ;
                final ?? r4 = new GroupInfoEditFragment(new C06SA() { // from class: X.0xju
                    @Override // X.C06SA
                    public final void x(int i, Object obj) {
                        FragmentManager childFragmentManager2;
                        Window window;
                        Fragment parentFragment = c1834890xjw.getParentFragment();
                        Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                        Dialog dialog = ((DialogFragment) parentFragment).getDialog();
                        if (dialog != null && (window = dialog.getWindow()) != null) {
                            C1834890xjw c1834890xjw2 = c1834890xjw;
                            WindowManager.LayoutParams attributes = window.getAttributes();
                            attributes.height = c1834890xjw2.G;
                            window.setAttributes(attributes);
                        }
                        KeyboardUtils.dismissKeyboard(c1834890xjw.getTitleBar());
                        Fragment parentFragment2 = c1834890xjw.getParentFragment();
                        if (parentFragment2 != null && (childFragmentManager2 = parentFragment2.getChildFragmentManager()) != null) {
                            childFragmentManager2.popBackStack("detailFragment", 0);
                        }
                    }
                }) { // from class: X.0xib
                    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupInfoEditFragment, com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/ss/android/ugc/aweme/im/group/impl/business/setting/ui/HalfGroupInfoEditFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupInfoEditFragment, com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "HalfGroupInfoEditFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupInfoEditFragment
                    public final void updateTitleBar() {
                        super.updateTitleBar();
                        getTitleBar().LIZ();
                    }

                    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupInfoEditFragment, com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
                    public final void initView() throws Resources.NotFoundException {
                        String str2 = this.q;
                        if (str2 != null && str2.length() > 0) {
                            AV().setText(str2);
                            AV().setSelection(str2.length());
                        }
                        int i = this.w;
                        if (i != 2 && i != 3 && i != 4) {
                            getTitleBar().setTitle(R.string.__res_0x7f111206);
                        } else {
                            getTitleBar().setTitle(R.string.__res_0x7f1140fe);
                        }
                        DmtStatusView statusView = getStatusView();
                        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
                        builderCreateDefaultBuilder.useDefaultLoadingView();
                        statusView.setBuilder(builderCreateDefaultBuilder);
                        updateTitleBar();
                        IV();
                        JV();
                    }
                };
                final C1834890xjw c1834890xjw2 = this.LIZ;
                r4.d = new InterfaceC1834850xjs() { // from class: X.0xjv
                    @Override // X.InterfaceC1834850xjs
                    public final void onClose() {
                        Window window;
                        Fragment parentFragment = getParentFragment();
                        Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                        Dialog dialog = ((DialogFragment) parentFragment).getDialog();
                        if (dialog != null && (window = dialog.getWindow()) != null) {
                            C1834890xjw c1834890xjw3 = c1834890xjw2;
                            WindowManager.LayoutParams attributes = window.getAttributes();
                            attributes.height = c1834890xjw3.G;
                            window.setAttributes(attributes);
                        }
                    }

                    @Override // X.InterfaceC1834850xjs
                    public final void LIZ(int i) {
                        Window window;
                        Fragment parentFragment = getParentFragment();
                        Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                        Dialog dialog = ((DialogFragment) parentFragment).getDialog();
                        if (dialog != null && (window = dialog.getWindow()) != null) {
                            C1834890xjw c1834890xjw3 = c1834890xjw2;
                            WindowManager.LayoutParams attributes = window.getAttributes();
                            attributes.height = c1834890xjw3.G + i;
                            window.setAttributes(attributes);
                        }
                    }
                };
                Bundle bundle = new Bundle();
                bundle.putString("conversation_id", c1834890xjw2.getConversationId());
                CharSequence text = c1834890xjw2.BV().getText();
                if (text != null) {
                    string = text.toString();
                } else {
                    string = null;
                }
                bundle.putString("editInfo", string);
                bundle.putString("source", "");
                bundle.putBoolean("is_half", true);
                bundle.putInt("type", 1);
                r4.setArguments(bundle);
                Fragment parentFragment = this.LIZ.getParentFragment();
                if (parentFragment != null && (childFragmentManager = parentFragment.getChildFragmentManager()) != null && (fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction()) != 0) {
                    fragmentTransactionBeginTransaction.hide(this.LIZ);
                    fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f0101b7, 0, 0, R.anim.__res_0x7f0101b8);
                    fragmentTransactionBeginTransaction.add(this.LIZ.C, (Fragment) r4, "HalfGroupInfoEditFragment");
                    fragmentTransactionBeginTransaction.addToBackStack("HalfGroupInfoEditFragment");
                    fragmentTransactionBeginTransaction.commit();
                }
            }
        });
        getTitleBar().LIZ();
    }
}
