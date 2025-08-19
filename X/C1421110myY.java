package X;

import android.app.Activity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.bridge.method.CloseResModel;
import com.bytedance.android.annie.container.fragment.AnnieFragmentManager;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.container.util.AnnieXContainerManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0myY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421110myY extends BaseStatefulMethod<JSONObject, Object> {
    public final WeakReference<Activity> a;
    public final DialogFragment b;
    public final String c;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public C1421110myY(HybridDialog fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
    }

    public C1421110myY(WeakReference activityRef) {
        Intrinsics.checkNotNullParameter(activityRef, "activityRef");
        this.a = activityRef;
        this.c = null;
    }

    public C1421110myY(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        DialogFragment dialogFragment = (DialogFragment) providerFactory.provideInstance(DialogFragment.class);
        if (dialogFragment != null) {
            this.b = dialogFragment;
        }
        Object objProvideInstance = providerFactory.provideInstance(Activity.class);
        if (objProvideInstance != null) {
            this.a = new WeakReference<>(objProvideInstance);
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext context) {
        boolean z;
        HybridFragment hybridFragment;
        FragmentActivity activity;
        Activity activity2;
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strOptString = params.optString("containerID");
        if (strOptString == null || StringsKt__StringsKt.isBlank(strOptString)) {
            strOptString = this.c;
        }
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("containerIDs");
        if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
            z = false;
        } else {
            z = true;
        }
        if (z && (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0)) {
            DialogFragment dialogFragment = this.b;
            if (dialogFragment != null) {
                dialogFragment.dismissAllowingStateLoss();
                CloseResModel closeResModel = new CloseResModel();
                closeResModel.LIZ(CloseResModel.Code.Success);
                closeResModel.LIZIZ("Success");
                finishWithResult(closeResModel);
                return;
            }
            WeakReference<Activity> weakReference = this.a;
            if (weakReference != null && (activity2 = weakReference.get()) != null) {
                activity2.finish();
                CloseResModel closeResModel2 = new CloseResModel();
                closeResModel2.LIZ(CloseResModel.Code.Success);
                closeResModel2.LIZIZ("Success");
                finishWithResult(closeResModel2);
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String containerId = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                if (!AnnieFragmentManager.LIZ(containerId, 6, false)) {
                    Intrinsics.checkNotNullExpressionValue(containerId, "containerId");
                    arrayList.add(containerId);
                } else {
                    Intrinsics.checkNotNullExpressionValue(containerId, "containerId");
                    WeakReference<HybridFragment> weakReferenceLIZIZ = AnnieFragmentManager.LIZIZ(containerId);
                    if (weakReferenceLIZIZ != null && (hybridFragment = weakReferenceLIZIZ.get()) != null && (activity = hybridFragment.getActivity()) != null) {
                        activity.finish();
                    }
                    AnnieX.INSTANCE.getClass();
                    IContainer iContainerLIZJ = AnnieXContainerManager.LIZJ(containerId);
                    if (iContainerLIZJ != null) {
                        iContainerLIZJ.close();
                    }
                }
                if (!arrayList.isEmpty()) {
                    CloseResModel closeResModel3 = new CloseResModel();
                    closeResModel3.LIZ(CloseResModel.Code.Failed);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("multi ContainerId ");
                    sb.append(arrayList);
                    sb.append(" is not matched");
                    closeResModel3.LIZIZ(StringBuilderCache.release(sb));
                    finishWithResult(closeResModel3);
                    return;
                }
            }
        } else if (!AnnieFragmentManager.LIZ(strOptString, 6, false)) {
            CloseResModel closeResModel4 = new CloseResModel();
            closeResModel4.LIZ(CloseResModel.Code.Failed);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("single ContainerId ");
            sb2.append(strOptString);
            sb2.append(" is not matched");
            closeResModel4.LIZIZ(StringBuilderCache.release(sb2));
            finishWithResult(closeResModel4);
            return;
        }
        CloseResModel closeResModel5 = new CloseResModel();
        closeResModel5.LIZ(CloseResModel.Code.Success);
        closeResModel5.LIZIZ("Success");
        finishWithResult(closeResModel5);
    }
}
