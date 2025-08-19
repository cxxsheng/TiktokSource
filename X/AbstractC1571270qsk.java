package X;

import android.text.TextUtils;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.seclink.SecLinkFacade;
import com.bytedance.webx.seclink.base.ISecLinkStrategy;
import com.bytedance.webx.seclink.util.ReportUtil;
import java.util.List;
import org.json.JSONException;

/* renamed from: X.0qsk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1571270qsk implements ISecLinkStrategy {
    public static boolean LIZJ(WebView webView, boolean z) {
        WebBackForwardList webBackForwardListCopyBackForwardList;
        WebHistoryItem currentItem;
        WebHistoryItem itemAtIndex;
        if (SecLinkFacade.isSafeLinkEnable() && (webBackForwardListCopyBackForwardList = webView.copyBackForwardList()) != null && (currentItem = webBackForwardListCopyBackForwardList.getCurrentItem()) != null && SecLinkFacade.LIZIZ != null) {
            if (currentItem.getUrl().startsWith(C1571500qt7.LIZJ().LJFF())) {
                return webView.canGoBackOrForward(-2);
            }
            if (webBackForwardListCopyBackForwardList.getSize() == 2 && (itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(webBackForwardListCopyBackForwardList.getCurrentIndex() - 1)) != null && C1571470qt4.LJI(itemAtIndex.getUrl())) {
                return webView.canGoBackOrForward(-2);
            }
        }
        return z;
    }

    public int LIZLLL(String str, String str2) throws JSONException {
        String str3;
        List<String> list;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needBuildSecLink : ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C1571430qt0.LIZ("AbsSecStrategy");
        if (!SecLinkFacade.isSafeLinkEnable()) {
            C1571430qt0.LIZ("AbsSecStrategy");
            return 1;
        }
        if (!C1571470qt4.LJFF(str, str2)) {
            C1571430qt0.LIZ("AbsSecStrategy");
            return 2;
        }
        C1557180qW1 c1557180qW1 = SecLinkFacade.LIZIZ;
        if (c1557180qW1 != null && (list = c1557180qW1.LJI) != null && list.size() > 0 && !TextUtils.isEmpty(str)) {
            try {
                if (C5772026t.LIZIZ(str, c1557180qW1.LJI)) {
                    C1571430qt0.LIZ("AbsSecStrategy");
                    return 3;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.webx.sec1.con1.AppSecConfig", "containInAllowList", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        C1557280qWB c1557280qWBLIZIZ = C1571550qtC.LIZ().LIZIZ(str2, str);
        if (c1557280qWBLIZIZ != null && !c1557280qWBLIZIZ.LIZLLL) {
            if (getClass() == C1571320qsp.class) {
                str3 = "sec_link_strategy_v2";
            } else {
                str3 = "sec_link_strategy";
            }
            ReportUtil.LIZLLL(str, str2, str3, "url_pre_check", false);
            C1571430qt0.LIZ("AbsSecStrategy");
            return 4;
        }
        C1571530qtA.LIZIZ().getClass();
        if (System.currentTimeMillis() - C1571530qtA.LJI >= C1571530qtA.LJIIIZ) {
            return 0;
        }
        C1571430qt0.LIZ("AbsSecStrategy");
        return 5;
    }
}
