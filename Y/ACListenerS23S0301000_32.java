package Y;

import X.C1649330sue;
import android.content.DialogInterface;
import com.bytedance.android.livesdk.gift.guide.GiftGuideDialog;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVIGroupTopView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVIGroupView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickGiftGroupItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickGroupItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.FirstSendType;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import java.util.HashSet;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public class ACListenerS23S0301000_32 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final void onClick$2(ACListenerS23S0301000_32 aCListenerS23S0301000_32, DialogInterface dialogInterface, int i) {
        ((GiftGuideDialog) aCListenerS23S0301000_32.l0).lambda$onSendGiftViewClick$3((HashSet) aCListenerS23S0301000_32.l1, aCListenerS23S0301000_32.i3, (ILiteGiftProtocol) aCListenerS23S0301000_32.l2, dialogInterface, i);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS23S0301000_32 aCListenerS23S0301000_32, DialogInterface dialogInterface, int i) {
        GiftMVIGroupTopView giftMVIGroupTopView = (GiftMVIGroupTopView) aCListenerS23S0301000_32.l0;
        Long l = (Long) aCListenerS23S0301000_32.l1;
        FirstSendType firstSendType = (FirstSendType) aCListenerS23S0301000_32.l2;
        giftMVIGroupTopView.getClass();
        Preference preference = C1649330sue.LJIJJ;
        KProperty<?>[] kPropertyArr = C1649330sue.LIZ;
        KProperty<?> kProperty = kPropertyArr[19];
        Boolean bool = Boolean.TRUE;
        preference.setValue(null, kProperty, bool);
        if (firstSendType == FirstSendType.INCREASE_CARD_DIALOG) {
            Map mutableMap = MapsKt__MapsKt.toMutableMap(C1649330sue.LJIIL());
            if (l != null) {
                l.longValue();
                mutableMap.put(l.toString(), bool);
            }
            Intrinsics.checkNotNullParameter(mutableMap, "<set-?>");
            C1649330sue.LJIJJLI.setValue(null, kPropertyArr[20], mutableMap);
        }
        dialogInterface.dismiss();
        ((GiftMVIGroupTopView) aCListenerS23S0301000_32.l0).LJIILJJIL(new ClickGroupItem(aCListenerS23S0301000_32.i3));
    }

    public static final void onClick$1(ACListenerS23S0301000_32 aCListenerS23S0301000_32, DialogInterface dialogInterface, int i) {
        GiftMVIGroupView giftMVIGroupView = (GiftMVIGroupView) aCListenerS23S0301000_32.l0;
        Long l = (Long) aCListenerS23S0301000_32.l1;
        FirstSendType firstSendType = (FirstSendType) aCListenerS23S0301000_32.l2;
        giftMVIGroupView.getClass();
        Preference preference = C1649330sue.LJIJJ;
        KProperty<?>[] kPropertyArr = C1649330sue.LIZ;
        KProperty<?> kProperty = kPropertyArr[19];
        Boolean bool = Boolean.TRUE;
        preference.setValue(null, kProperty, bool);
        if (firstSendType == FirstSendType.INCREASE_CARD_DIALOG) {
            Map mutableMap = MapsKt__MapsKt.toMutableMap(C1649330sue.LJIIL());
            if (l != null) {
                l.longValue();
                mutableMap.put(l.toString(), bool);
            }
            Intrinsics.checkNotNullParameter(mutableMap, "<set-?>");
            C1649330sue.LJIJJLI.setValue(null, kPropertyArr[20], mutableMap);
        }
        dialogInterface.dismiss();
        ((GiftMVIGroupView) aCListenerS23S0301000_32.l0).LJIILJJIL(new ClickGiftGroupItem(aCListenerS23S0301000_32.i3));
    }

    public ACListenerS23S0301000_32(Object obj, Object obj2, int i, Object obj3, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.i3 = i;
        this.l2 = obj3;
    }
}
