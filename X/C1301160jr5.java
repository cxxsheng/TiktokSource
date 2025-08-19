package X;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.sdk.bdlynx.template.LynxTemplateManager;
import com.bytedance.sdk.bdlynx.view.BDLynxView;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0jr5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1301160jr5 extends Fragment implements SceneInterface {
    public Uri c;
    public String d;
    public BDLynxView e;
    public final Map<Integer, View> f = new LinkedHashMap();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/sdk/bdlynx/container/BDLynxFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BDLynxFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((LinkedHashMap) this.f).clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Uri uri;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = null;
        if (arguments != null) {
            uri = (Uri) arguments.getParcelable("uri");
        } else {
            uri = null;
        }
        Intrinsics.checkNotNull(uri);
        this.c = uri;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string = arguments2.getString("scope", "default");
        }
        this.d = string;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Uri uri = this.c;
        if (uri != null) {
            C19835012cL.LIZ(uri, new InterfaceC19835312cO() { // from class: X.12cM
                @Override // X.InterfaceC19835312cO
                public final void LIZ(String query) throws JSONException {
                    Intrinsics.checkNotNullParameter(query, "query");
                    BDLynxView bDLynxView = this.LIZ.e;
                    if (bDLynxView != null) {
                        bDLynxView.LIZIZ(query, "");
                    }
                }

                @Override // X.InterfaceC19835312cO
                public final void LIZIZ(String url) throws JSONException {
                    Intrinsics.checkNotNullParameter(url, "url");
                    BDLynxView bDLynxView = this.LIZ.e;
                    if (bDLynxView != null) {
                        bDLynxView.LIZIZ(url, "");
                    }
                }

                @Override // X.InterfaceC19835312cO
                public final void LIZJ(C19835212cN bdLynxEntity) {
                    Intrinsics.checkNotNullParameter(bdLynxEntity, "bdLynxEntity");
                    final C1301160jr5 c1301160jr5 = this.LIZ;
                    c1301160jr5.getClass();
                    String str = c1301160jr5.d;
                    if (str != null) {
                        ConcurrentHashMap<String, InterfaceC19834712cI> concurrentHashMap = C19834212cD.LIZ;
                        ConcurrentHashMap<String, InterfaceC19834712cI> concurrentHashMap2 = C19834212cD.LIZ;
                        InterfaceC19834712cI lynxTemplateManager = concurrentHashMap2.get(str);
                        if (lynxTemplateManager == null) {
                            lynxTemplateManager = new LynxTemplateManager();
                            concurrentHashMap2.put(str, lynxTemplateManager);
                        }
                        lynxTemplateManager.LIZ(bdLynxEntity.LIZ, bdLynxEntity.LIZIZ, bdLynxEntity.LIZJ, new AbstractC19835712cS(c1301160jr5) { // from class: X.12cQ
                            @Override // X.InterfaceC19836012cV
                            public final void onFail(int i) {
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0564, viewGroup, false);
        this.e = (BDLynxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.brf);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
