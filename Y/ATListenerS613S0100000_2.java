package Y;

import X.C058C;
import X.C05CU;
import X.C1371305Ie;
import X.C1DXN;
import X.InterfaceC1477705jg;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.livesdk.interactivity.comment.input.OGCFixedCommentViewHolder;
import com.bytedance.android.xr.fusion.ShareFeedScrollGuideDialog;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.CallPhoneDialog;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.NewTeenGuideForNormalDialog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.view.FansGroupBannerRecyclerView;
import com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentActivity;
import com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditEnterpriseVerifyInfoActivity;
import com.ss.android.ugc.aweme.sticker.longvideo.LongVideoInteractStickerView;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.AwemeDraftPreviewHolder;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.BriefDraftPreviewHolder;
import com.ss.android.ugc.incentive_social.sendgold.ui.SendGoldFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class ATListenerS613S0100000_2 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            case 5:
                return onTouch$5(this, view, motionEvent);
            case 6:
                return onTouch$6(this, view, motionEvent);
            case 7:
                return onTouch$7(this, view, motionEvent);
            case 8:
                return onTouch$8(this, view, motionEvent);
            case 9:
                return onTouch$9(this, view, motionEvent);
            case 10:
                return onTouch$10(this, view, motionEvent);
            case 11:
                return onTouch$11(this, view, motionEvent);
            case 12:
                return onTouch$12(this, view, motionEvent);
            case 13:
                return onTouch$13(this, view, motionEvent);
            case 14:
                return onTouch$14(this, view, motionEvent);
            case 15:
                return onTouch$15(this, view, motionEvent);
            case 16:
                return onTouch$16(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS613S0100000_2(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$1(ATListenerS613S0100000_2 aTListenerS613S0100000_2, View view, MotionEvent motionEvent) {
        ((ShareFeedScrollGuideDialog) aTListenerS613S0100000_2.l0).dismiss();
        return false;
    }

    public static final boolean onTouch$16(ATListenerS613S0100000_2 aTListenerS613S0100000_2, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((C058C) aTListenerS613S0100000_2.l0).LIZ = motionEvent;
            return false;
        }
        return false;
    }

    public static final boolean onTouch$0(ATListenerS613S0100000_2 aTListenerS613S0100000_2, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            ((OGCFixedCommentViewHolder) aTListenerS613S0100000_2.l0).h2(false);
            return false;
        }
        ((OGCFixedCommentViewHolder) aTListenerS613S0100000_2.l0).h2(true);
        return false;
    }

    public static final boolean onTouch$12(ATListenerS613S0100000_2 aTListenerS613S0100000_2, View view, MotionEvent motionEvent) {
        if (view != null && motionEvent != null) {
            if (motionEvent.getActionMasked() == 1) {
                ((AwemeDraftPreviewHolder) aTListenerS613S0100000_2.l0).i2();
            }
            return true;
        }
        return false;
    }

    public static final boolean onTouch$13(ATListenerS613S0100000_2 aTListenerS613S0100000_2, View view, MotionEvent motionEvent) {
        if (view != null && motionEvent != null) {
            if (motionEvent.getActionMasked() == 1) {
                ((BriefDraftPreviewHolder) aTListenerS613S0100000_2.l0).i2();
            }
            return true;
        }
        return false;
    }

    public static final boolean onTouch$5(ATListenerS613S0100000_2 aTListenerS613S0100000_2, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            ((FansGroupBannerRecyclerView) aTListenerS613S0100000_2.l0).setAutoPlay(true);
            return false;
        }
        ((FansGroupBannerRecyclerView) aTListenerS613S0100000_2.l0).setAutoPlay(false);
        return false;
    }

    public static final boolean onTouch$10(ATListenerS613S0100000_2 aTListenerS613S0100000_2, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || NoDoubleClickUtils.isDoubleClick((LongVideoInteractStickerView) aTListenerS613S0100000_2.l0)) {
            return false;
        }
        Rect rect = new Rect();
        DmtTextView dmtTextView = ((LongVideoInteractStickerView) aTListenerS613S0100000_2.l0).f12785m;
        if (dmtTextView != null) {
            dmtTextView.getGlobalVisibleRect(rect);
        }
        if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            ((LongVideoInteractStickerView) aTListenerS613S0100000_2.l0).D1();
            return true;
        }
        return false;
    }

    public static final boolean onTouch$11(ATListenerS613S0100000_2 aTListenerS613S0100000_2, View view, MotionEvent motionEvent) {
        Function2<Float, Float, Unit> function2;
        if (motionEvent != null && motionEvent.getAction() == 0 && (function2 = ((C05CU) aTListenerS613S0100000_2.l0).LIZIZ) != null) {
            function2.invoke(Float.valueOf(motionEvent.getRawX()), Float.valueOf(motionEvent.getRawY()));
        }
        return false;
    }

    public static final boolean onTouch$15(ATListenerS613S0100000_2 aTListenerS613S0100000_2, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            ((C1371305Ie) aTListenerS613S0100000_2.l0).itemView.setAlpha(1.0f);
            return false;
        }
        ((C1371305Ie) aTListenerS613S0100000_2.l0).itemView.setAlpha(0.75f);
        return false;
    }

    public static final boolean onTouch$4(ATListenerS613S0100000_2 aTListenerS613S0100000_2, View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            ((DmtTextView) ((NewTeenGuideForNormalDialog) aTListenerS613S0100000_2.l0).findViewById(R.id.ccn)).setAlpha(0.75f);
            return false;
        }
        if (event.getAction() != 1 && event.getAction() != 3) {
            return false;
        }
        ((DmtTextView) ((NewTeenGuideForNormalDialog) aTListenerS613S0100000_2.l0).findViewById(R.id.ccn)).setAlpha(1.0f);
        return false;
    }

    public static final boolean onTouch$6(ATListenerS613S0100000_2 aTListenerS613S0100000_2, View view, MotionEvent motionEvent) {
        if (((PoiCommentDialogFragment) aTListenerS613S0100000_2.l0)._$_findCachedViewById(R.id.hx2).getHeight() == ((TextView) ((PoiCommentDialogFragment) aTListenerS613S0100000_2.l0)._$_findCachedViewById(R.id.hx2)).getMaxHeight()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            if (motionEvent.getAction() == 1) {
                view.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        if (motionEvent.getAction() == 1) {
            view.performClick();
        }
        return false;
    }

    public static final boolean onTouch$7(ATListenerS613S0100000_2 aTListenerS613S0100000_2, View view, MotionEvent motionEvent) {
        if (((PoiCommentActivity) aTListenerS613S0100000_2.l0)._$_findCachedViewById(R.id.hx2).getHeight() == ((TextView) ((PoiCommentActivity) aTListenerS613S0100000_2.l0)._$_findCachedViewById(R.id.hx2)).getMaxHeight()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            if (motionEvent.getAction() == 1) {
                view.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        if (motionEvent.getAction() == 1) {
            view.performClick();
        }
        return false;
    }

    public static final boolean onTouch$9(ATListenerS613S0100000_2 aTListenerS613S0100000_2, View view, MotionEvent motionEvent) {
        IBinder windowToken;
        if (view != null) {
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            view.requestFocus();
        }
        Object systemService = ((ProfileEditEnterpriseVerifyInfoActivity) aTListenerS613S0100000_2.l0).getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        if (view != null) {
            windowToken = view.getWindowToken();
        } else {
            windowToken = null;
        }
        inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        return false;
    }

    public static final boolean onTouch$14(ATListenerS613S0100000_2 aTListenerS613S0100000_2, View view, MotionEvent motionEvent) {
        float x;
        if (motionEvent.getAction() == 0) {
            SmartAvatarBorderView smartAvatarBorderView = ((SendGoldFragment) aTListenerS613S0100000_2.l0).mAvatar;
            float y = 0.0f;
            if (smartAvatarBorderView != null) {
                x = smartAvatarBorderView.getX();
            } else {
                x = 0.0f;
            }
            SmartAvatarBorderView smartAvatarBorderView2 = ((SendGoldFragment) aTListenerS613S0100000_2.l0).mAvatar;
            if (smartAvatarBorderView2 != null) {
                y = smartAvatarBorderView2.getY();
            }
            if (((SendGoldFragment) aTListenerS613S0100000_2.l0).mAvatar != null && motionEvent.getY() < y + UIUtils.dip2Px(((SendGoldFragment) aTListenerS613S0100000_2.l0).getContext(), 32.0f)) {
                if (motionEvent.getX() < x || motionEvent.getX() > x + UIUtils.dip2Px(((SendGoldFragment) aTListenerS613S0100000_2.l0).getContext(), 64.0f)) {
                    ((SendGoldFragment) aTListenerS613S0100000_2.l0).dismiss();
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public static final boolean onTouch$2(ATListenerS613S0100000_2 aTListenerS613S0100000_2, View view, MotionEvent event) {
        AppCompatTextView appCompatTextView;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) ((CallPhoneDialog) aTListenerS613S0100000_2.l0).findViewById(R.id.f8__res_0x7f0a2c3d);
            if (appCompatTextView2 != null) {
                appCompatTextView2.setBackgroundResource(R.color.__res_0x7f0600f2);
                return false;
            }
            return false;
        }
        if ((event.getAction() != 1 && event.getAction() != 3) || (appCompatTextView = (AppCompatTextView) ((CallPhoneDialog) aTListenerS613S0100000_2.l0).findViewById(R.id.f8__res_0x7f0a2c3d)) == null) {
            return false;
        }
        appCompatTextView.setBackgroundResource(R.color.white);
        return false;
    }

    public static final boolean onTouch$3(ATListenerS613S0100000_2 aTListenerS613S0100000_2, View view, MotionEvent event) {
        AppCompatTextView appCompatTextView;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) ((CallPhoneDialog) aTListenerS613S0100000_2.l0).findViewById(R.id.c0w);
            if (appCompatTextView2 != null) {
                appCompatTextView2.setBackgroundResource(R.color.__res_0x7f0600f2);
                return false;
            }
            return false;
        }
        if ((event.getAction() != 1 && event.getAction() != 3) || (appCompatTextView = (AppCompatTextView) ((CallPhoneDialog) aTListenerS613S0100000_2.l0).findViewById(R.id.c0w)) == null) {
            return false;
        }
        appCompatTextView.setBackgroundResource(R.color.white);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean onTouch$8(ATListenerS613S0100000_2 aTListenerS613S0100000_2, View view, MotionEvent motionEvent) {
        T t2;
        InterfaceC1477705jg interfaceC1477705jg;
        C1DXN c1dxn = (C1DXN) aTListenerS613S0100000_2.l0;
        c1dxn.getClass();
        if (view != null && motionEvent != null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    if (c1dxn.y > 0 && c1dxn.a != 0) {
                        if (System.currentTimeMillis() - c1dxn.y < 500 && (t2 = c1dxn.a) != 0 && (interfaceC1477705jg = c1dxn.f4707t) != null) {
                            interfaceC1477705jg.onClick(view, (Aweme) t2, c1dxn.i);
                        }
                    } else {
                        return false;
                    }
                }
                return true;
            }
            c1dxn.y = System.currentTimeMillis();
            return true;
        }
        return false;
    }
}
