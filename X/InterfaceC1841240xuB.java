package X;

import android.content.Context;
import com.bd.im.model.group.join.GetGroupNormalRecommendResponse;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveGroupRecommendDataSource;
import com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveRecGroupBottomRender;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0xuB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1841240xuB {
    InterfaceC1838040xp1 LIZ();

    Function2<AbstractC1838200xpH, BottomSheetDialog, Unit> LIZIZ();

    C1841150xu2 LIZJ();

    IncentiveGroupRecommendDataSource LIZLLL();

    void LJ();

    int LJFF();

    GetGroupNormalRecommendResponse.RecommendNormalGroupStruct LJI();

    IncentiveRecGroupBottomRender LJII();

    Context getContext();

    void onDismiss();

    void onInviteClick();
}
