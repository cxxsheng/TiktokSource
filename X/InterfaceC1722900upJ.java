package X;

import android.content.Context;
import android.view.View;
import com.bd.im.model.IIMContact;
import com.bd.im.model.xr.XrMobParams;
import com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyEditManager;
import com.ss.android.ugc.aweme.im.business.awemereplypage.manager.ReplyInputManager;
import com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.IMFeedLiveChannel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;

/* renamed from: X.0upJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1722900upJ {
    boolean LIZIZ();

    boolean LIZJ();

    void LIZLLL(Context context, List<IIMContact> list, boolean z, String str);

    void LJ(Context context, IMContact iMContact, String str);

    void LJFF(Context context, InterfaceC375520Eh9 interfaceC375520Eh9, String str);

    void LJI();

    void LJII();

    boolean LJIIIIZZ(AbstractC1722200uoB abstractC1722200uoB);

    void LJIIIZ(View view);

    void LJIIJ(Context context, InterfaceC375520Eh9 interfaceC375520Eh9);

    IMFeedLiveChannel LJIIJJI(XrMobParams xrMobParams, InterfaceC1721960unn interfaceC1721960unn);

    Class<? extends RipsServiceLogic> LJIIL();

    C1732260v4P LJIILIIL(View view, ReplyInputManager replyInputManager, ReplyEditManager replyEditManager);

    boolean LJIILJJIL(String str);

    void LJIILL(Object obj);

    void LJIILLIIL(SharePackage sharePackage, List<? extends IIMContact> list);

    boolean canCreateFlsRoom();
}
