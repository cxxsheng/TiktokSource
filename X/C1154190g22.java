package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.common.util.ToolUtils;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0g22, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1154190g22 extends C1154290g2C {
    public String r;

    @Override // X.C1154290g2C, X.C1157030g6c, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/goldbooster/taskpage/RapidTaskTabFragment";
    }

    @Override // X.C1154290g2C, X.C1157030g6c, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RapidTaskTabFragment";
    }

    public C1154190g22() throws JSONException {
        String taskTabUrl = LuckyCatConfigManager.getInstance().getTaskTabUrl();
        Intrinsics.checkNotNullExpressionValue(taskTabUrl, "getTaskTabUrl(...)");
        this.r = taskTabUrl;
        C1139310fe2 c1139310fe2 = C1139320fe3.LIZ;
        C1139310fe2 c1139310fe22 = C1139320fe3.LIZ;
        if (c1139310fe22.LIZJ()) {
            Bundle arguments = getArguments();
            arguments = arguments == null ? new Bundle() : arguments;
            String strAddCommonParams = LuckyCatConfigManager.getInstance().addCommonParams(c1139310fe22.LIZIZ(), true);
            Intrinsics.checkNotNull(strAddCommonParams);
            this.r = strAddCommonParams;
            arguments.putString("bundle_url", strAddCommonParams);
            C1554790qSA.LIZLLL(arguments, strAddCommonParams);
            setArguments(arguments);
        }
    }

    @Override // X.C1154290g2C, X.C1157030g6c, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws IOException {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (getContext() != null) {
            C0HL1.LIZ(getContext(), ToolUtils.isMainProcess(getContext()));
        }
        return super.onCreateView(inflater, viewGroup, bundle);
    }
}
