package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.message.model.UrgeUserStruct;
import com.ss.android.ugc.aweme.notification.model.MyUrgeModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cuZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034240cuZ extends AbstractC1331840keZ<C1034230cuY> {
    public static List LLLZI(MyUrgeModel.Data data) {
        boolean zIsLive;
        String uid;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<UrgeUserStruct> listLIZIZ = data.LIZIZ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
        for (UrgeUserStruct urgeUserStruct : listLIZIZ) {
            User userLJI = urgeUserStruct.LJI();
            boolean z = false;
            if (userLJI != null) {
                zIsLive = userLJI.isLive();
            } else {
                zIsLive = false;
            }
            User userLJI2 = urgeUserStruct.LJI();
            if (userLJI2 == null || (uid = userLJI2.getUid()) == null) {
                uid = "";
            }
            if (zIsLive && !linkedHashSet.contains(uid)) {
                z = true;
            }
            C1034230cuY c1034230cuY = new C1034230cuY(urgeUserStruct, z);
            if (zIsLive) {
                linkedHashSet.add(uid);
            }
            arrayList.add(c1034230cuY);
        }
        return arrayList;
    }

    @Override // X.AbstractC1331840keZ
    public final void LLLLZLL(int i, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1034230cuY c1034230cuY = (C1034230cuY) this.mItems.get(i);
        if (c1034230cuY != null && (holder instanceof C1034220cuX)) {
            ((C1034220cuX) holder).i2(c1034230cuY);
        }
    }

    @Override // X.AbstractC1331840keZ
    public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0526, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1034220cuX(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
