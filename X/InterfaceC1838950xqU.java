package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bd.im.model.group.join.GetGroupNormalRecommendResponse;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.create.entrance.CreateGroupShareEntrance;
import com.ss.android.ugc.aweme.im.group.impl.business.create.entrance.PswQQCreateOrInviteGroupEntrance;
import com.ss.android.ugc.aweme.im.group.impl.business.create.entrance.PswWeChatCreateOrInviteGroupEntrance;
import com.ss.android.ugc.aweme.im.group.impl.business.create.picker.chain.CreateGroupChainAction;
import com.ss.android.ugc.aweme.im.group.impl.business.create.topEntrance.TopEntrance;
import com.ss.android.ugc.aweme.im.picker.ActionChain;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0xqU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1838950xqU {
    void LIZ(C1838900xqP c1838900xqP);

    String LIZIZ();

    PswWeChatCreateOrInviteGroupEntrance LIZJ(Map map, String str, boolean z, boolean z2);

    C1838540xpp LIZLLL(String str, String str2, Function2 function2, ChatEnterParams chatEnterParams, String str3, boolean z, SharePackage sharePackage, IImShareCallback iImShareCallback, boolean z2, Integer num);

    void LJ(Activity activity, EnterRelationParams enterRelationParams);

    PswQQCreateOrInviteGroupEntrance LJFF(Map map);

    TopEntrance LJI(boolean z);

    String LJII();

    String LJIIIIZZ();

    String LJIIIZ();

    void LJIIJ(Context context, GetGroupNormalRecommendResponse.RecommendNormalGroupStruct recommendNormalGroupStruct, Function2<? super AbstractC1838200xpH, ? super BottomSheetDialog, Unit> function2);

    String LJIIJJI();

    CreateGroupShareEntrance LJIIL(CreateGroupParams createGroupParams, Function2 function2, ChatEnterParams chatEnterParams, boolean z, Map map);

    int LJIILIIL();

    CreateGroupChainAction LJIILJJIL(ActionChain actionChain, BottomSheetDialog bottomSheetDialog, CreateGroupParams createGroupParams, Long l, String str, Function2 function2);

    String LJIILL();

    void LJIILLIIL(AbstractC1838680xq3 abstractC1838680xq3, View view);
}
