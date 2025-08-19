package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import org.json.JSONException;

/* renamed from: X.0g2C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1154290g2C extends C1157030g6c implements InterfaceC1154250g28 {
    public InterfaceC1154280g2B p;
    public InterfaceC1154300g2D q;

    @Override // X.C1157030g6c, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ug/sdk/luckycat/impl/view/TaskTabFragment";
    }

    @Override // X.C1157030g6c, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TaskTabFragment";
    }

    @Override // X.C1157030g6c, X.InterfaceC1151850fyG
    public final boolean ja() {
        InterfaceC1144260fm1 interfaceC1144260fm1;
        InterfaceC1154280g2B interfaceC1154280g2B = this.p;
        if (interfaceC1154280g2B != null && (interfaceC1144260fm1 = ((C1154170g20) interfaceC1154280g2B).g) != null) {
            interfaceC1144260fm1.onClose();
            return true;
        }
        return true;
    }

    @Override // X.C1157030g6c, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC1154300g2D interfaceC1154300g2D = this.q;
        if (interfaceC1154300g2D != null) {
            ((C1154310g2E) interfaceC1154300g2D).LIZJ();
        }
    }

    @Override // X.InterfaceC1154250g28
    public final void iQ() {
        InterfaceC1154300g2D interfaceC1154300g2D = this.q;
        if (interfaceC1154300g2D != null) {
            C1154310g2E c1154310g2E = (C1154310g2E) interfaceC1154300g2D;
            c1154310g2E.LIZIZ = true;
            if (c1154310g2E.LIZ) {
                c1154310g2E.LIZJ.getClass();
                C1154350g2I.LIZIZ(true);
            }
        }
        onPageVisible();
        WebView webView = this.c;
        if (webView != null) {
            webView.onResume();
        }
    }

    public C1154290g2C() throws JSONException {
        Bundle bundle = new Bundle();
        String taskTabUrl = LuckyCatConfigManager.getInstance().getTaskTabUrl();
        if (!TextUtils.isEmpty(taskTabUrl)) {
            bundle.putString("bundle_url", taskTabUrl);
            C1554790qSA.LIZLLL(bundle, taskTabUrl);
        }
        setArguments(bundle);
        this.f = true;
    }

    @Override // X.InterfaceC1154250g28
    public final void mH() {
        C1157070g6g c1157070g6g;
        C1151490fxg c1151490fxg;
        C1151800fyB c1151800fyB;
        InterfaceC1154300g2D interfaceC1154300g2D = this.q;
        if (interfaceC1154300g2D != null) {
            ((C1154310g2E) interfaceC1154300g2D).LIZIZ = false;
        }
        onPageInvisible();
        WebView webView = this.c;
        if (webView != null && (c1157070g6g = this.f2965m) != null && (c1151490fxg = c1157070g6g.LIZLLL) != null && (c1151800fyB = c1151490fxg.LIZIZ) != null && c1151800fyB.LIZIZ) {
            webView.onPause();
        }
    }

    @Override // X.C1157030g6c, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        InterfaceC1154330g2G interfaceC1154330g2G = (InterfaceC1154330g2G) UgServiceMgr.get(InterfaceC1154330g2G.class);
        if (interfaceC1154330g2G != null) {
            C1154310g2E c1154310g2ELJJJIL = interfaceC1154330g2G.LJJJIL();
            this.q = c1154310g2ELJJJIL;
            c1154310g2ELJJJIL.LIZIZ();
        }
        super.onCreate(bundle);
    }

    public final void xV(boolean z) {
        C1151490fxg c1151490fxg;
        InterfaceC1154300g2D interfaceC1154300g2D = this.q;
        if (interfaceC1154300g2D != null) {
            ((C1154310g2E) interfaceC1154300g2D).LIZLLL(z);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tab selected : ");
        sb.append(z);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tab selected : ");
        sb2.append(z);
        C1160410gC4.LIZJ("TaskTabFragment", StringBuilderCache.release(sb2));
        C1157070g6g c1157070g6g = this.f2965m;
        if (c1157070g6g != null && this.f && (c1151490fxg = c1157070g6g.LIZLLL) != null) {
            c1151490fxg.LJFF(z);
        }
        C1157710g7i c1157710g7i = this.n;
        if (c1157710g7i != null) {
            c1157710g7i.f = z;
        }
    }

    @Override // X.C1157030g6c, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }
}
