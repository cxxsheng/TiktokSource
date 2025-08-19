package com.bytedance.android.live.revlink.link.biz.component;

import X.C1639270seQ;
import X.C21223317um;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiLastResultComponent$attach$2 extends FunctionReferenceImpl implements Function2<List<? extends IAnchorLinkUser>, Integer, Unit> {
    public MultiLastResultComponent$attach$2(Object obj) {
        super(2, obj, MultiLastResultComponent.class, "onOnlineListChange", "onOnlineListChange(Ljava/util/List;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends IAnchorLinkUser> list, Integer num) {
        invoke(list, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(List<? extends IAnchorLinkUser> p0, int i) {
        String strLIZ;
        String strLIZ2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        MultiLastResultComponent multiLastResultComponent = (MultiLastResultComponent) this.receiver;
        ArrayList arrayList = (ArrayList) multiLastResultComponent.f;
        if (arrayList.size() == p0.size()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                IPkLinkUserInfo iPkLinkUserInfo = (IPkLinkUserInfo) it.next();
                if (!(p0 instanceof Collection) || !p0.isEmpty()) {
                    Iterator<T> it2 = p0.iterator();
                    while (it2.hasNext()) {
                        IBaseUser user = ((IPkLinkUserInfo) it2.next()).getUser();
                        if (user != null) {
                            strLIZ = C1639270seQ.LIZ(user);
                        } else {
                            strLIZ = null;
                        }
                        IBaseUser user2 = iPkLinkUserInfo.getUser();
                        if (user2 != null) {
                            strLIZ2 = C1639270seQ.LIZ(user2);
                        } else {
                            strLIZ2 = null;
                        }
                        if (Intrinsics.areEqual(strLIZ, strLIZ2)) {
                            break;
                        }
                    }
                }
            }
            return;
        }
        if (Intrinsics.areEqual(multiLastResultComponent.LIZ().v.getValue(), Boolean.TRUE)) {
            C21223317um.LIZJ(4, "ttlive_anchor_link_multi_pk", "hide last result from onlineListChanged", null);
        }
        multiLastResultComponent.LIZ().v.setValue(Boolean.FALSE);
    }
}
