package com.bytedance.android.gamecp.host_api.cloudgame;

import X.C12CS;
import X.InterfaceC197469127s;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.gamecp.host_api.service.IBaseHostService;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool$jumpAlbumAndEdit$1;
import com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool$jumpToEditorPageWithRetry$2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* loaded from: classes35.dex */
public interface IHostCloudGameService extends IBaseHostService {
    IXPlayApiForLive LJJIII();

    void LJJIIJZLJL(TokenCert tokenCert, Function3 function3);

    void LJJJJJL();

    void LJJJLIIL(FragmentActivity fragmentActivity, String str, String str2, String str3, int i, Function4 function4);

    void LJLLILLLL(FragmentActivity fragmentActivity, TokenCert tokenCert, Function2 function2, Function3 function3);

    void LJZI(Context context, String str, String str2, Boolean bool, Function2<? super String, ? super String, Unit> function2, Function2<? super Integer, ? super String, Unit> function22, Function2<? super Integer, ? super String, Unit> function23);

    void LLFZ(Map map, CGMapJumpEditorTool$jumpAlbumAndEdit$1.AnonymousClass1 anonymousClass1);

    void LLIIL(FragmentActivity fragmentActivity, C12CS c12cs);

    InterfaceC197469127s LLIILII();

    void LLIL(Context context, Map map, CGMapJumpEditorTool$jumpToEditorPageWithRetry$2 cGMapJumpEditorTool$jumpToEditorPageWithRetry$2, Function1 function1);

    String generateGameCenterSchema(String str, Map<String, String> map, String str2, String str3, String str4, String str5, String str6);

    Class<?> getDeepLinkHandlerActivityClass();

    boolean isTeenMode();

    int openTxQQLogin(Context context, String str, String str2, String str3);

    int openTxWechatLogin(Context context, String str, String str2, int i);

    void queuePush(String str, Function0<Unit> function0, Function0<Unit> function02, Function1<? super Boolean, Unit> function1, boolean z);
}
