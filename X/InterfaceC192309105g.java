package X;

import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.recuser.config.RecommendType;
import com.ss.android.ugc.aweme.recuser.core.RecUserListModule;
import com.ss.android.ugc.aweme.recuser.decoupling.AbsRecUserBizModule;
import com.ss.android.ugc.aweme.recuser.service.RecUserHorizontalListModule;
import com.ss.android.ugc.aweme.recuserbiz.follow.SelfFollowingListRecUserDelegate;
import com.ss.android.ugc.aweme.recuserbiz.profile.OtherProfileRecUserTriangleBtnDelegate;
import java.util.List;
import kotlin.Deprecated;

/* renamed from: X.105g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public interface InterfaceC192309105g {
    void LIZ(String str);

    RecUserHorizontalListModule LIZIZ(C105I c105i);

    void LIZJ();

    C10DW LIZLLL(Context context, C192304105b c192304105b);

    void LJ(List<FamiliarFeed> list);

    @Deprecated(message = "这个方法预期只会在推人新架构内部调用，等所有推人场景都迁移至新架构这个方法就被下掉了，勿用")
    void LJFF(@RecommendType int i);

    void LJI(C192310105h c192310105h);

    OtherProfileRecUserTriangleBtnDelegate LJII(Context context, C10PX c10px, ViewGroup viewGroup);

    RecUserListModule LJIIIIZZ(Context context, C104P c104p);

    AbsRecUserBizModule LJIIIZ(Context context, InterfaceC19334510do interfaceC19334510do);

    C10Q6 LJIIJ(Context context, C10PX c10px, ViewGroup viewGroup);

    @Deprecated(message = "这个方法预期只会在推人新架构内部调用，等所有推人场景都迁移至新架构这个方法就被下掉了，勿用")
    boolean LJIIJJI(@RecommendType int i);

    SelfFollowingListRecUserDelegate LJIIL(C2121408Cr c2121408Cr);
}
