package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.0qJ8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1549190qJ8 {
    JSONObject LIZ(Context context, Aweme aweme);

    boolean LIZIZ(Context context, Aweme aweme);

    String LIZJ();

    void LIZLLL(Activity activity, String str);

    void LJ();

    int LJFF(String str);

    void LJI(String str, String str2, int i, String str3, Long l, int i2, Long l2);

    boolean LJII(String str);

    boolean LJIIIIZZ();

    List<Pattern> LJIIIZ();

    boolean LJIIJ(Activity activity, String str, String str2);

    void LJIIJJI(Context context, Aweme aweme);

    void LJIIL(IBulletRootContainer iBulletRootContainer, SSWebView sSWebView);

    void LJIILIIL(BulletWebViewClient bulletWebViewClient, String str);

    void LJIILJJIL(AbstractC1549270qJG abstractC1549270qJG);

    void LJIILL(String str, boolean z);

    void LJIILLIIL(Activity activity, String str, String str2);

    void LJIIZILJ(String str);

    void LJIJ(IBulletRootContainer iBulletRootContainer, String str);

    List<IBridgeMethod> LJIJI(ContextProviderFactory contextProviderFactory);

    List<IBridgeMethod> LJIJJ(ContextProviderFactory contextProviderFactory);

    String LJIJJLI(String str, String str2);

    void LJIL();

    void LJJ(Context context, SSWebView sSWebView);

    boolean LJJI(Activity activity, String str, RunnableC1549400qJT runnableC1549400qJT);

    BaseCommonJavaMethod LJJIFFI(ContextProviderFactory contextProviderFactory, String str);

    void LJJII(IBulletContainer iBulletContainer);

    void LJJIII(Context context, String str, Bundle bundle);

    void LJJIIJ(AbstractC1549270qJG abstractC1549270qJG, SSWebView sSWebView);

    boolean LJJIIJZLJL(Context context, Aweme aweme, C1550150qKg c1550150qKg);

    boolean LJJIIZ(Context context, String str, String str2, String str3, boolean z);

    void LJJIIZI(SSWebView sSWebView);

    void LJJIJ(SSWebView sSWebView, String str, Function0 function0);

    List<IBridgeMethod> LJJIJIIJI(ContextProviderFactory contextProviderFactory);

    boolean LJJIJIIJIL(String str);

    void LJJIJIL(IBulletRootContainer iBulletRootContainer, SSWebView sSWebView);

    Map<String, Object> LJJIJL(IBulletRootContainer iBulletRootContainer);

    void LJJIJLIJ();

    String LJJIL();

    List<IBridgeMethod> LJJIZ(ContextProviderFactory contextProviderFactory, WeakReference<Context> weakReference);

    void LJJJ(Context context, Uri uri, String str, String str2, String str3, String str4, String str5, JSONObject jSONObject, String str6, String str7, String str8, String str9);

    boolean LJJJI(Context context, String str);

    void LJJJIL(String str);

    String LJJJJ(int i);

    String LJJJJI(int i, String str);

    void LJJJJIZL(IBulletRootContainer iBulletRootContainer, String str);

    void LJJJJJ(String str, boolean z);

    List<IBridgeMethod> LJJJJJL(ContextProviderFactory contextProviderFactory);

    void LJJJJL(Activity activity, Function1<? super Boolean, Boolean> function1);

    void LJJJJLI(AbstractC1549270qJG abstractC1549270qJG, boolean z);

    void LJJJJLL(IBulletRootContainer iBulletRootContainer);

    List<String> LJJJJZ();

    boolean LJJJJZI(String str, String str2, List<String> list);

    boolean LJJJLIIL();

    List<IBridgeMethod> createJSDownloadMethods(ContextProviderFactory contextProviderFactory);

    Aweme getCardAweme();

    CardStruct getCardCouponDialogInfo();

    Map<String, String> getCardDataMap();

    CardStruct getCardInfo();

    CardStruct getCardMaskInfo();

    String getChannelPath(String str);

    CardStruct getCloudGameCardInfo();

    String getSessionId();

    void onSsoUrlEvent(String str);

    void track(String str, List list, Long l, String str2);
}
