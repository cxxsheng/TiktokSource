package Y;

import X.C1758230vkI;
import X.C19435610u7;
import X.C194905117c;
import X.C1DXP;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;
import com.ss.android.ugc.aweme.closefriends.CfSearchView;
import com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter;
import com.ss.android.ugc.aweme.following.recent.unread.UnreadRecentUpdateActivity;
import com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment;
import com.ss.android.ugc.aweme.following.ui.SelfFollowingRelationFragment;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationSearchState;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationSearchState;
import com.ss.android.ugc.aweme.friends.ui.RawFindFriendsFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class ATListenerS644S0100000_38 implements View.OnTouchListener {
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
            default:
                return false;
        }
    }

    public ATListenerS644S0100000_38(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$0(ATListenerS644S0100000_38 aTListenerS644S0100000_38, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((C194905117c) aTListenerS644S0100000_38.l0).hideSoftInput();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$2(ATListenerS644S0100000_38 aTListenerS644S0100000_38, View view, MotionEvent motionEvent) {
        FamiliarFollowButtonPresenter familiarFollowButtonPresenter = (FamiliarFollowButtonPresenter) aTListenerS644S0100000_38.l0;
        Intrinsics.checkNotNull(view);
        Intrinsics.checkNotNull(motionEvent);
        familiarFollowButtonPresenter.LJJLJLI(view, motionEvent);
        return false;
    }

    public static final boolean onTouch$3(ATListenerS644S0100000_38 aTListenerS644S0100000_38, View view, MotionEvent motionEvent) {
        FamiliarFollowButtonPresenter familiarFollowButtonPresenter = (FamiliarFollowButtonPresenter) aTListenerS644S0100000_38.l0;
        Intrinsics.checkNotNull(view);
        Intrinsics.checkNotNull(motionEvent);
        familiarFollowButtonPresenter.LJJLJLI(view, motionEvent);
        return false;
    }

    public static final boolean onTouch$7(ATListenerS644S0100000_38 aTListenerS644S0100000_38, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            ((RawFindFriendsFragment) aTListenerS644S0100000_38.l0).BV();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$1(ATListenerS644S0100000_38 aTListenerS644S0100000_38, View view, MotionEvent motionEvent) {
        InputMethodManager inputMethodManager;
        if (motionEvent.getAction() == 0) {
            CfSearchView cfSearchView = (CfSearchView) aTListenerS644S0100000_38.l0;
            Object systemService = cfSearchView.getContext().getSystemService("input_method");
            if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                inputMethodManager.hideSoftInputFromWindow(cfSearchView.getWindowToken(), 0);
            }
            cfSearchView.getEditView().clearFocus();
        }
        return false;
    }

    public static final boolean onTouch$8(ATListenerS644S0100000_38 aTListenerS644S0100000_38, View view, MotionEvent motionEvent) {
        C1DXP c1dxp = (C1DXP) aTListenerS644S0100000_38.l0;
        c1dxp.getClass();
        if (view != null && motionEvent != null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    if (c1dxp.Z > 0 && c1dxp.a != 0) {
                        if (System.currentTimeMillis() - c1dxp.Z < 500) {
                            c1dxp.x2(view);
                        }
                    } else {
                        return false;
                    }
                }
                return true;
            }
            c1dxp.Z = System.currentTimeMillis();
            return true;
        }
        return false;
    }

    public static final boolean onTouch$9(ATListenerS644S0100000_38 aTListenerS644S0100000_38, View view, MotionEvent motionEvent) {
        if (motionEvent != null) {
            if (motionEvent.getAction() == 0) {
                ((C19435610u7) aTListenerS644S0100000_38.l0).LIZIZ.setAlpha(0.8f);
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                ((C19435610u7) aTListenerS644S0100000_38.l0).LIZIZ.setAlpha(1.0f);
                return false;
            }
        }
        return false;
    }

    public static final boolean onTouch$4(ATListenerS644S0100000_38 aTListenerS644S0100000_38, View view, MotionEvent motionEvent) {
        C1758230vkI value;
        Integer numValueOf;
        AppCompatEditText appCompatEditText;
        if (motionEvent.getAction() == 1 && (value = ((UnreadRecentUpdateActivity) aTListenerS644S0100000_38.l0).Y3().a.getValue()) != null && (numValueOf = Integer.valueOf(value.LIZ)) != null) {
            if (numValueOf.intValue() == 0) {
                ((UnreadRecentUpdateActivity) aTListenerS644S0100000_38.l0).Y3().Yk1(1);
                return false;
            }
            if ((numValueOf.intValue() != 2 && numValueOf.intValue() != 1) || (appCompatEditText = ((UnreadRecentUpdateActivity) aTListenerS644S0100000_38.l0).q) == null) {
                return false;
            }
            appCompatEditText.setCursorVisible(true);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$5(ATListenerS644S0100000_38 aTListenerS644S0100000_38, View view, MotionEvent motionEvent) {
        SelfFollowerRelationSearchState value;
        Integer numValueOf;
        AppCompatEditText appCompatEditText;
        if (motionEvent.getAction() == 1 && (value = ((SelfFollowerRelationFragment) aTListenerS644S0100000_38.l0).SV().p.getValue()) != null && (numValueOf = Integer.valueOf(value.getSearchState())) != null) {
            if (numValueOf.intValue() == 0) {
                ((SelfFollowerRelationFragment) aTListenerS644S0100000_38.l0).SV().Bl1(1);
                return false;
            }
            if ((numValueOf.intValue() != 2 && numValueOf.intValue() != 1) || (appCompatEditText = ((SelfFollowerRelationFragment) aTListenerS644S0100000_38.l0).Q) == null) {
                return false;
            }
            appCompatEditText.setCursorVisible(true);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$6(ATListenerS644S0100000_38 aTListenerS644S0100000_38, View view, MotionEvent motionEvent) {
        SelfFollowingRelationSearchState value;
        Integer numValueOf;
        AppCompatEditText appCompatEditText;
        if (motionEvent.getAction() == 1 && (value = ((SelfFollowingRelationFragment) aTListenerS644S0100000_38.l0).TV().f10248m.getValue()) != null && (numValueOf = Integer.valueOf(value.getSearchState())) != null) {
            if (numValueOf.intValue() == 0) {
                ((SelfFollowingRelationFragment) aTListenerS644S0100000_38.l0).TV().Bl1(1);
                return false;
            }
            if ((numValueOf.intValue() != 2 && numValueOf.intValue() != 1) || (appCompatEditText = ((SelfFollowingRelationFragment) aTListenerS644S0100000_38.l0).F) == null) {
                return false;
            }
            appCompatEditText.setCursorVisible(true);
            return false;
        }
        return false;
    }
}
