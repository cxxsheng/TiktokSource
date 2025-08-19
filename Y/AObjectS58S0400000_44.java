package Y;

import X.C19GS;
import X.C19GU;
import X.C21552319Gc;
import X.C936340aMf;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes40.dex */
public class AObjectS58S0400000_44 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS58S0400000_44 aObjectS58S0400000_44, Object obj) {
        LiveAdItem liveAdItem = (LiveAdItem) obj;
        C936340aMf.LIZ("AudienceEntry", "adItemObserver: receive callback");
        if (liveAdItem != null && liveAdItem.getBottomWebpIcon() != null) {
            C21552319Gc c21552319GcLJIJI = ((C19GS) aObjectS58S0400000_44.l0).LJIJI();
            if (c21552319GcLJIJI != null) {
                ToolbarMatchInterface toolbarMatchInterface = (ToolbarMatchInterface) aObjectS58S0400000_44.l2;
                Function0 function0 = (Function0) aObjectS58S0400000_44.l3;
                toolbarMatchInterface.setExtraDataAfterCheck(c21552319GcLJIJI);
                C936340aMf.LIZ("AudienceEntry", "load button: windmill");
                function0.invoke();
                return;
            }
            C936340aMf.LIZ("AudienceEntry", "adItemObserver: getWindmillEntryBtn is null");
            return;
        }
        C936340aMf.LIZ("AudienceEntry", "adItemObserver: bottomWebpIcon is NULL");
        ((Function1) aObjectS58S0400000_44.l1).invoke("bottomWebpIcon is null");
    }

    public static final void onChanged$1(AObjectS58S0400000_44 aObjectS58S0400000_44, Object obj) {
        LiveAdItem liveAdItem = (LiveAdItem) obj;
        C936340aMf.LIZ("AudienceEntry", "adItemObserver: receive callback");
        if (liveAdItem != null && liveAdItem.getBottomWebpIcon() != null) {
            C21552319Gc c21552319GcLJIJI = ((C19GS) aObjectS58S0400000_44.l0).LJIJI();
            if (c21552319GcLJIJI != null) {
                ToolbarMatchInterface toolbarMatchInterface = (ToolbarMatchInterface) aObjectS58S0400000_44.l2;
                Function0 function0 = (Function0) aObjectS58S0400000_44.l3;
                toolbarMatchInterface.setExtraDataAfterCheck(c21552319GcLJIJI);
                C936340aMf.LIZ("AudienceEntry", "load button: windmill");
                function0.invoke();
                return;
            }
            C936340aMf.LIZ("AudienceEntry", "adItemObserver: getWindmillEntryBtn is null");
            return;
        }
        C936340aMf.LIZ("AudienceEntry", "adItemObserver: bottomWebpIcon is NULL");
        ((Function1) aObjectS58S0400000_44.l1).invoke("bottomWebpIcon is null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS58S0400000_44(C19GS c19gs, C19GS c19gs2, C19GU c19gu, Function1<? super String, Unit> function1, ToolbarMatchInterface toolbarMatchInterface, Function0<Unit> function0) {
        this.$t = function0;
        this.l0 = c19gs;
        this.l1 = c19gu;
        this.l2 = function1;
        this.l3 = toolbarMatchInterface;
    }
}
