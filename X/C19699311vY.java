package X;

import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11vY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19699311vY {
    public static final boolean LIZJ() {
        C19702811w7 c19702811w7 = C19702811w7.LIZ;
        if (c19702811w7.getValue().LIZIZ() == 0 && c19702811w7.getValue().LIZJ() == 0) {
            return true;
        }
        return false;
    }

    public static final Rect LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2);
    }

    public static final boolean LIZ(int i, boolean z) {
        if (i == 12 || !C1791270wba.LIZ() || C826900WPd.LIZLLL().getResources().getConfiguration().orientation != 1) {
            return false;
        }
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if ((iGameCPService != null && iGameCPService.LLZLI()) || z) {
            return false;
        }
        return true;
    }

    public static final void LIZLLL(String status, CardAnimationEvent cardAnimationEvent) {
        String strLIZ;
        String strLIZIZ;
        String string;
        GameIntroduceCardItem gameIntroduceCardItem;
        GameIntroduceCardItem gameIntroduceCardItem2;
        Intrinsics.checkNotNullParameter(status, "status");
        JSONObject jSONObject = new JSONObject();
        Boolean boolValueOf = null;
        if (cardAnimationEvent != null && (gameIntroduceCardItem2 = cardAnimationEvent.LJI) != null) {
            strLIZ = C19698711vS.LIZ(gameIntroduceCardItem2);
        } else {
            strLIZ = null;
        }
        jSONObject.put("game_id", String.valueOf(strLIZ));
        if (cardAnimationEvent != null && (gameIntroduceCardItem = cardAnimationEvent.LJI) != null) {
            strLIZIZ = C19698711vS.LIZIZ(gameIntroduceCardItem);
        } else {
            strLIZIZ = null;
        }
        jSONObject.put("game_name", String.valueOf(strLIZIZ));
        if (cardAnimationEvent != null) {
            boolValueOf = Boolean.valueOf(cardAnimationEvent.LJ);
        }
        jSONObject.put("event_is_show", String.valueOf(boolValueOf));
        if (cardAnimationEvent == null || (string = Integer.valueOf(cardAnimationEvent.LIZLLL).toString()) == null) {
            string = "0";
        }
        jSONObject.put("card_type", string);
        jSONObject.put("animation_status", status);
        C19610911hI.LIZIZ(132, jSONObject);
    }

    public static final void LJ(final View view, final CardAnimationControllerPreView controllerPreView, final Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(controllerPreView, "controllerPreView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        controllerPreView.LJIJI(false);
        Integer numValueOf = Integer.valueOf(view.getMeasuredHeight());
        if (numValueOf.intValue() > 0) {
            int iIntValue = numValueOf.intValue();
            controllerPreView.LJIJI(true);
            callback.invoke(Integer.valueOf(iIntValue));
        } else {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.11vu
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    int measuredHeight;
                    view.removeOnLayoutChangeListener(this);
                    controllerPreView.LJIJI(true);
                    Function1<Integer, Unit> function1 = callback;
                    if (view2 != null) {
                        measuredHeight = view2.getMeasuredHeight();
                    } else {
                        measuredHeight = 0;
                    }
                    function1.invoke(Integer.valueOf(measuredHeight));
                }
            });
            view.requestLayout();
        }
    }
}
