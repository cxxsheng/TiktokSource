package com.bytedance.android.live.revlink.link.biz.audiencecomponent;

import X.C1639270seQ;
import X.C20900316jm;
import X.C20971516vG;
import X.C20977616wF;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiAudienceSeiComponent$attach$3 extends FunctionReferenceImpl implements Function2<List<? extends IAnchorLinkUser>, Integer, Unit> {
    public MultiAudienceSeiComponent$attach$3(Object obj) {
        super(2, obj, MultiAudienceSeiComponent.class, "onOnlineListChange", "onOnlineListChange(Ljava/util/List;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends IAnchorLinkUser> list, Integer num) {
        invoke(list, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(List<? extends IAnchorLinkUser> p0, int i) {
        String strLIZ;
        IBaseUser user;
        Intrinsics.checkNotNullParameter(p0, "p0");
        MultiAudienceSeiComponent multiAudienceSeiComponent = (MultiAudienceSeiComponent) this.receiver;
        C20977616wF value = multiAudienceSeiComponent.a.W1().getValue();
        if (value != null) {
            List<C20971516vG> list = value.LIZ;
            if (list != null) {
                for (C20971516vG c20971516vG : list) {
                    IAnchorLinkUser guestInfo = C20900316jm.LJJIIZ(multiAudienceSeiComponent).getGuestInfo(null, c20971516vG.LIZ);
                    if (guestInfo == null || (user = guestInfo.getUser()) == null || (strLIZ = C1639270seQ.LIZ(user)) == null) {
                        strLIZ = "";
                    }
                    c20971516vG.LIZIZ = strLIZ;
                }
            }
            multiAudienceSeiComponent.LIZJ(value);
            p0.size();
        }
    }
}
