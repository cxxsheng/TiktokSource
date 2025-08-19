package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0une, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1721870une {
    void LIZ(boolean z, boolean z2, boolean z3, Function1<Object, Unit> function1);

    boolean LIZIZ(String str);

    void LIZJ(InterfaceC1721680unL interfaceC1721680unL, InterfaceC1721960unn interfaceC1721960unn, InterfaceC1721950unm interfaceC1721950unm);

    void LIZLLL(Context context, SessionInfo sessionInfo, Aweme aweme, Message message, boolean z);

    void LJ(Context context, InterfaceC1705040uMV interfaceC1705040uMV);

    boolean LJFF(Message message, Context context, InterfaceC1705040uMV interfaceC1705040uMV, String str);

    void LJI();

    C1732880v5P LJII(InputPanelParams inputPanelParams);

    void LJIIIIZZ();

    void LJIIIZ();

    void LJIIJ();

    C1718800uih LJIIJJI(InputPanelParams inputPanelParams, Function1 function1);

    void LJIIL(Context context, SessionInfo sessionInfo, Message message, ShareAwemeContent shareAwemeContent);

    boolean LJIILIIL(InterfaceC1718620uiP interfaceC1718620uiP);

    void LJIILJJIL(Context context, Function0 function0, String str, String str2, String str3, boolean z, boolean z2);

    void LJIILL();

    void LJIILLIIL(Context context, SessionInfo sessionInfo, String str, String str2, String str3, String str4, Message message, C1732900v5R c1732900v5R, String str5);

    String getMediaPropList(String str);

    void infiniCompile(Serializable serializable, Function1<? super String, Unit> function1);
}
