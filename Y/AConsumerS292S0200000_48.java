package Y;

import X.C19348110g0;
import X.C19361010i5;
import X.C19361310i8;
import X.C2262461DaD;
import X.C787460Uo1;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.profile.adapter.LiveViewHolder;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.my.PostTabListActionMyComponent;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class AConsumerS292S0200000_48 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$1(AConsumerS292S0200000_48 aConsumerS292S0200000_48, Object obj) {
        ((PostTabListActionMyComponent) aConsumerS292S0200000_48.l0).tryRefreshList();
        C19361010i5 c19361010i5 = C19348110g0.LIZ;
        if (c19361010i5 != null) {
            c19361010i5.LIZJ((C19361310i8) aConsumerS292S0200000_48.l1);
        }
        C2262461DaD.LJFF(3);
    }

    public static final void accept$0(AConsumerS292S0200000_48 aConsumerS292S0200000_48, Object obj) {
        String idString;
        C787460Uo1 liveState = (C787460Uo1) obj;
        Intrinsics.checkNotNullParameter(liveState, "liveState");
        String strValueOf = String.valueOf(liveState.LIZ);
        User owner = ((Room) aConsumerS292S0200000_48.l0).getOwner();
        if (owner != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        if (TextUtils.equals(strValueOf, idString)) {
            ((Room) aConsumerS292S0200000_48.l0).setId(liveState.LIZIZ);
            ((LiveViewHolder) aConsumerS292S0200000_48.l1).l.stop();
            ((LiveViewHolder) aConsumerS292S0200000_48.l1).j2();
        }
    }

    public AConsumerS292S0200000_48(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
