package Y;

import X.AbstractC576280McB;
import X.C0LMC;
import X.C1720800ulv;
import X.C552100LeH;
import X.C575300Mab;
import X.C579300Mh3;
import X.C579310Mh4;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPictureCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoCoverCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.StoryVideoViewHolder;
import com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class ATListenerS620S0100000_13 implements View.OnTouchListener {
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

    public ATListenerS620S0100000_13(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$0(ATListenerS620S0100000_13 aTListenerS620S0100000_13, View view, MotionEvent motionEvent) {
        ((AbstractC576280McB) aTListenerS620S0100000_13.l0).h.onTouch(view, motionEvent);
        return true;
    }

    public static final boolean onTouch$7(ATListenerS620S0100000_13 aTListenerS620S0100000_13, View view, MotionEvent motionEvent) {
        GestureDetector gestureDetector = (GestureDetector) aTListenerS620S0100000_13.l0;
        Intrinsics.checkNotNull(motionEvent);
        return gestureDetector.onTouchEvent(motionEvent);
    }

    public static final boolean onTouch$8(ATListenerS620S0100000_13 aTListenerS620S0100000_13, View view, MotionEvent motionEvent) {
        ((C0LMC) aTListenerS620S0100000_13.l0).LLLLLLLLLL();
        return false;
    }

    public static final boolean onTouch$9(ATListenerS620S0100000_13 aTListenerS620S0100000_13, View view, MotionEvent motionEvent) {
        ((C0LMC) aTListenerS620S0100000_13.l0).LLLLLLJ();
        return false;
    }

    public static final boolean onTouch$1(ATListenerS620S0100000_13 aTListenerS620S0100000_13, View view, MotionEvent motionEvent) {
        ((C552100LeH) aTListenerS620S0100000_13.l0).LIZIZ();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener((C552100LeH) aTListenerS620S0100000_13.l0, null);
        return false;
    }

    public static final boolean onTouch$4(ATListenerS620S0100000_13 aTListenerS620S0100000_13, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        if (!((C575300Mab) aTListenerS620S0100000_13.l0).isWallpaperFinalSet() && motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                C1720800ulv.LIZ(((C575300Mab) aTListenerS620S0100000_13.l0).b5, true);
            } else if (numValueOf.intValue() == 1 || numValueOf.intValue() == 3) {
                C1720800ulv.LIZ(((C575300Mab) aTListenerS620S0100000_13.l0).b5, false);
                return false;
            }
        }
        return false;
    }

    public static final boolean onTouch$5(ATListenerS620S0100000_13 aTListenerS620S0100000_13, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        if (!((StoryVideoViewHolder) aTListenerS620S0100000_13.l0).isWallpaperFinalSet() && motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                C1720800ulv.LIZ(((StoryVideoViewHolder) aTListenerS620S0100000_13.l0).a5, true);
            } else if (numValueOf.intValue() == 1 || numValueOf.intValue() == 3) {
                C1720800ulv.LIZ(((StoryVideoViewHolder) aTListenerS620S0100000_13.l0).a5, false);
                return false;
            }
        }
        return false;
    }

    public static final boolean onTouch$2(ATListenerS620S0100000_13 aTListenerS620S0100000_13, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        CellInteract cellInteractLIZ = ((StoryPictureCellUI) aTListenerS620S0100000_13.l0).getMHolderContext().LIZ();
        if ((cellInteractLIZ == null || !cellInteractLIZ.isWallpaperFinalSet()) && motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                C1720800ulv.LIZ(((StoryPictureCellUI) aTListenerS620S0100000_13.l0).getContentLayout(), true);
                return false;
            }
            if (numValueOf.intValue() == 1 || numValueOf.intValue() == 3) {
                C1720800ulv.LIZ(((StoryPictureCellUI) aTListenerS620S0100000_13.l0).getContentLayout(), false);
                return false;
            }
        }
        return false;
    }

    public static final boolean onTouch$3(ATListenerS620S0100000_13 aTListenerS620S0100000_13, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        CellInteract cellInteractLIZ = ((StoryVideoCoverCellUI) aTListenerS620S0100000_13.l0).getMHolderContext().LIZ();
        if (cellInteractLIZ == null || !cellInteractLIZ.isWallpaperFinalSet()) {
            FrameLayout frameLayout = null;
            if (motionEvent != null) {
                numValueOf = Integer.valueOf(motionEvent.getAction());
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                if (numValueOf.intValue() == 0) {
                    FrameLayout frameLayout2 = ((StoryVideoCoverCellUI) aTListenerS620S0100000_13.l0).coverContainerView;
                    if (frameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("coverContainerView");
                    } else {
                        frameLayout = frameLayout2;
                    }
                    C1720800ulv.LIZ(frameLayout, true);
                    return false;
                }
                if (numValueOf.intValue() == 1 || numValueOf.intValue() == 3) {
                    FrameLayout frameLayout3 = ((StoryVideoCoverCellUI) aTListenerS620S0100000_13.l0).coverContainerView;
                    if (frameLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("coverContainerView");
                    } else {
                        frameLayout = frameLayout3;
                    }
                    C1720800ulv.LIZ(frameLayout, false);
                    return false;
                }
            }
        }
        return false;
    }

    public static final boolean onTouch$6(ATListenerS620S0100000_13 aTListenerS620S0100000_13, View view, MotionEvent event) {
        View viewVV = ((IMBaseFragment) aTListenerS620S0100000_13.l0).vV();
        IMBaseFragment iMBaseFragment = (IMBaseFragment) aTListenerS620S0100000_13.l0;
        Intrinsics.checkNotNull(event);
        iMBaseFragment.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        float rawX = event.getRawX();
        float rawY = event.getRawY();
        if (viewVV != null && (viewVV instanceof EditText) && event.getAction() == 1) {
            C579310Mh4.LIZJ.getClass();
            if (!C579300Mh3.LIZ((int) rawX, (int) rawY, viewVV)) {
                KeyboardUtils.dismissKeyboard(view);
                return true;
            }
        }
        if (event.getAction() != 0) {
            return false;
        }
        return true;
    }
}
