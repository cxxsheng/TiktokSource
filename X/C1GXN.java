package X;

import android.webkit.WebView;
import com.bytedance.android.monitor.webview.ITTLiveWebViewMonitor;
import java.util.ArrayList;

/* renamed from: X.1GXN, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1GXN {
    public String LIZ;
    public C1GXO LIZIZ;
    public InterfaceC2338391GYo LIZJ;
    public String[] LIZLLL;
    public String[] LJ;
    public String LJFF;
    public InterfaceC1482320oZH LJI;
    public ITTLiveWebViewMonitor LJII;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public InterfaceC2338461GYv LJIJJ;
    public String LJIIIIZZ = "";
    public boolean LJIIIZ = true;
    public boolean LJIIJ = true;
    public boolean LJIIJJI = true;
    public boolean LJIIL = true;
    public boolean LJIILIIL = true;
    public String LJIILLIIL = "loc_after_detach";
    public boolean LJIIZILJ = true;
    public String LJIJ = "";
    public String LJIJI = "";
    public String LJIJJLI = "";

    public final void LIZ(WebView... webViewArr) {
        if (webViewArr.length > 0) {
            ArrayList arrayList = new ArrayList();
            for (WebView webView : webViewArr) {
                if (webView != null) {
                    arrayList.add(C1GXE.LJII.LJIIIZ(webView));
                }
            }
            this.LJ = (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
    }
}
