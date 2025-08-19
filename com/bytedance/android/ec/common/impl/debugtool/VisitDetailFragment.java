package com.bytedance.android.ec.common.impl.debugtool;

import X.C286470B4o;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.commerce.uikit.base.ImmersiveAppCompatDialog;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class VisitDetailFragment extends AppCompatDialogFragment implements SceneInterface {
    public static final C286470B4o Companion = new C286470B4o();
    public JSONObject json;
    public JsonDisplayScreen jsonView;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/ec/common/impl/debugtool/VisitDetailFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "VisitDetailFragment";
    }

    private final void setupJSONView() {
        JsonDisplayScreen jsonDisplayScreen;
        JSONObject jSONObject = this.json;
        if (jSONObject != null && (jsonDisplayScreen = this.jsonView) != null) {
            jsonDisplayScreen.LIZIZ(jSONObject);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        JSONObject jsonObject;
        String string;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("record_detail_json")) != null) {
            jsonObject = JsonUtilKt.toJsonObject(string);
        } else {
            jsonObject = null;
        }
        this.json = jsonObject;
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
        setupJSONView();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.__res_0x7f0d34cd, viewGroup);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.bytedance.android.ec.common.impl.debugtool.JsonDisplayScreen");
        JsonDisplayScreen jsonDisplayScreen = (JsonDisplayScreen) viewInflate;
        this.jsonView = jsonDisplayScreen;
        return jsonDisplayScreen;
    }
}
