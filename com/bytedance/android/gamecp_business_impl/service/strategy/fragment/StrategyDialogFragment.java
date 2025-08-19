package com.bytedance.android.gamecp_business_impl.service.strategy.fragment;

import X.C1068920doV;
import X.C1076400e0Z;
import X.C1093670eSQ;
import X.C1093680eSR;
import X.C21629419e5;
import X.InterfaceC1969707gq;
import X.InterfaceC2238708j8;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.watson.assist.utils.DebugLog;
import com.bytedance.watson.assist.utils.FileUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes18.dex */
public final class StrategyDialogFragment extends AppCompatDialogFragment implements InterfaceC2238708j8<C21629419e5>, InterfaceC1969707gq, SceneInterface {
    public static final C1076400e0Z Companion = new Object() { // from class: X.0e0Z
    };
    public C1093670eSQ mDialogController;
    public DialogInterface.OnDismissListener mOnClickListener;

    public String getEnterFrom(boolean z) {
        return "";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/gamecp_business_impl/service/strategy/fragment/StrategyDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "StrategyDialogFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        showShareDialog();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        C1093670eSQ c1093670eSQ = this.mDialogController;
        if (c1093670eSQ != null) {
            c1093670eSQ.onDetach();
        }
    }

    private final void initWindow() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = 0.0f;
            }
            if (window != null) {
                window.setAttributes(attributes);
            }
        }
    }

    private final void showShareDialog() {
        Serializable serializable;
        Bundle arguments = getArguments();
        Aweme aweme = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("strategy_item_aweme_model");
        } else {
            serializable = null;
        }
        if (serializable instanceof Aweme) {
            aweme = (Aweme) serializable;
        }
        C1093680eSR c1093680eSR = new C1068920doV().LIZ;
        C1093670eSQ c1093670eSQ = this.mDialogController;
        if (c1093670eSQ != null) {
            c1093670eSQ.LJIIJ(getActivity(), aweme, c1093680eSR);
        }
        EventBus.getDefault().register(this);
    }

    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.mOnClickListener = onDismissListener;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initWindow();
    }

    @JvmStatic
    public static final StrategyDialogFragment newInstance(Bundle bundle) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        StrategyDialogFragment strategyDialogFragment = new StrategyDialogFragment();
        strategyDialogFragment.setArguments(bundle);
        return strategyDialogFragment;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        EventBus.getDefault().unregister(this);
        DialogInterface.OnDismissListener onDismissListener = this.mOnClickListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }

    @Subscribe
    public final void onEvent(ShareCompleteEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        DmtToast.makeNeutralToast(getActivity(), "已发送").show();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        C1093670eSQ c1093670eSQ = new C1093670eSQ("", -1, this);
        this.mDialogController = c1093670eSQ;
        c1093670eSQ.LIZIZ(getActivity(), this);
        C1093670eSQ c1093670eSQ2 = this.mDialogController;
        if (c1093670eSQ2 != null) {
            c1093670eSQ2.LJFF();
        }
    }

    @Override // X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
        Integer numValueOf;
        if (c21629419e5 != null && (numValueOf = Integer.valueOf(c21629419e5.LIZ)) != null && numValueOf.intValue() == 28) {
            if (getFragmentManager() == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dismiss: ");
                sb.append(this);
                sb.append(" not associated with a fragment manager.");
                String strRelease = StringBuilderCache.release(sb);
                if (DebugLog.LIZIZ) {
                    FileUtils.alog(5, "StrategyDialogFragment", strRelease);
                    return;
                }
                return;
            }
            dismiss();
        }
    }
}
