package Y;

import X.C05C7;
import X.C1644290smW;
import X.C1649330sue;
import X.C1649350sug;
import android.content.DialogInterface;
import com.bytedance.android.livesdk.gift.fastgift.FastGiftViewV3;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftConfirmService;
import com.bytedance.common.profilesdk.ProfileManager;
import io.reactivex.ObservableEmitter;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public class ACListenerS62S1200000_32 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$1(ACListenerS62S1200000_32 aCListenerS62S1200000_32, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((ObservableEmitter) aCListenerS62S1200000_32.l1).onNext(GiftConfirmService.ConfirmResult.CONFIRM);
        ((HashSet) aCListenerS62S1200000_32.l2).add(aCListenerS62S1200000_32.s0);
        HashSet hashSet = (HashSet) aCListenerS62S1200000_32.l2;
        KProperty<Object>[] kPropertyArr = C1649330sue.LIZ;
        Intrinsics.checkNotNullParameter(hashSet, "<set-?>");
        C1649330sue.LJZI.setValue(null, C1649330sue.LIZ[96], hashSet);
    }

    public static final void onClick$0(ACListenerS62S1200000_32 aCListenerS62S1200000_32, DialogInterface dialogInterface, int i) {
        String str;
        if (((C05C7) aCListenerS62S1200000_32.l1).d.isChecked()) {
            ((FastGiftViewV3) aCListenerS62S1200000_32.l2).w.getClass();
            C1649350sug.LIZIZ.setValue(null, C1649350sug.LIZ[0], Boolean.TRUE);
        }
        dialogInterface.dismiss();
        ((FastGiftViewV3) aCListenerS62S1200000_32.l2).w.ll1(Boolean.TRUE);
        String str2 = aCListenerS62S1200000_32.s0;
        if (((C05C7) aCListenerS62S1200000_32.l1).d.isChecked()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C1644290smW.LIZLLL(str2, "confirm", str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS62S1200000_32(Object obj, ObservableEmitter<GiftConfirmService.ConfirmResult> observableEmitter, HashSet<String> hashSet, String str) {
        this.$t = str;
        this.l1 = obj;
        this.l2 = observableEmitter;
        this.s0 = hashSet;
    }
}
