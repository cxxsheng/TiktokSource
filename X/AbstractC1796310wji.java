package X;

import android.widget.FrameLayout;
import com.bytedance.bdp.app.interactgame.biz.ui.button.NativeViewManager;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import org.json.JSONObject;

/* renamed from: X.0wji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1796310wji {
    public abstract int LIZ();

    public abstract ExtendDataFetchResult<SandboxJsonObject, NativeViewManager.NativeViewError> LIZIZ(FrameLayout frameLayout);

    public abstract void LIZJ(ExtendDataFetchListener<SandboxJsonObject, NativeViewManager.NativeViewError> extendDataFetchListener);

    public abstract void LIZLLL(JSONObject jSONObject, String str, ExtendDataFetchListener extendDataFetchListener);
}
