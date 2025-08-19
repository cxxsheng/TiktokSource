package X;

import android.app.Activity;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity;
import com.ss.android.ugc.aweme.im.business.chat.root.HalfChatRoomActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uxK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727870uxK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(Activity activity) {
        if (activity == null) {
            return;
        }
        IMLog.i("try close other half chat room activity");
        Activity[] activityStack = ActivityStack.getActivityStack();
        int length = activityStack.length - 1;
        while (length >= 0) {
            int i = length - 1;
            Activity activity2 = activityStack[length];
            if (activity2 != null && activity2 != activity) {
                if (activity2 instanceof HalfChatRoomActivity) {
                    IMLog.i("close other half chat room activity");
                    ((ChatRoomActivity) activity2).finish();
                } else {
                    return;
                }
            }
            length = i;
        }
    }

    public static void LIZIZ(Activity activity) {
        ActivityResultCaller activityResultCallerFindFragmentByTag;
        Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
        boolean z = false;
        while (it.hasNext()) {
            Activity activity2 = (Activity) it.next();
            if (!Intrinsics.areEqual(activity2, ZoomUtils.LJIIIIZZ(activity))) {
                if (activity2 instanceof FragmentActivity) {
                    FragmentActivity fragmentActivity = (FragmentActivity) activity2;
                    Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("half_chat_dialog_fragment");
                    if (fragmentFindFragmentByTag != null) {
                        activityResultCallerFindFragmentByTag = fragmentFindFragmentByTag.getChildFragmentManager().findFragmentByTag("chat_room_fragment");
                    } else {
                        activityResultCallerFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("chat_room_fragment");
                        if (activityResultCallerFindFragmentByTag == null) {
                            activityResultCallerFindFragmentByTag = C1754270vdu.LIZIZ().LJZI(fragmentActivity.getSupportFragmentManager());
                        }
                    }
                    if (activityResultCallerFindFragmentByTag instanceof InterfaceC1727880uxL) {
                        z = true;
                        ((InterfaceC1727880uxL) activityResultCallerFindFragmentByTag).jO(false, true);
                        IMLog.i("close other chat room fragment");
                    } else if (z) {
                        if (!C1865790yXm.LJIILIIL(activity2)) {
                            IMLog.i("close other chat activity");
                            fragmentActivity.finish();
                        } else {
                            IMLog.i("can not close other chat room");
                        }
                    }
                }
            } else {
                return;
            }
        }
    }

    public static void LIZ(Activity activity, boolean z) {
        Activity activity2;
        ActivityResultCaller activityResultCallerFindFragmentByTag;
        if (z) {
            Iterator it = ArrayIteratorKt.iterator(ActivityStack.getActivityStack());
            while (it.hasNext() && (activity2 = (Activity) it.next()) != activity) {
                if (activity2 instanceof FragmentActivity) {
                    FragmentActivity fragmentActivity = (FragmentActivity) activity2;
                    Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("half_chat_dialog_fragment");
                    if (fragmentFindFragmentByTag != null) {
                        activityResultCallerFindFragmentByTag = fragmentFindFragmentByTag.getChildFragmentManager().findFragmentByTag("chat_room_fragment");
                    } else {
                        activityResultCallerFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("chat_room_fragment");
                        if (activityResultCallerFindFragmentByTag == null) {
                            activityResultCallerFindFragmentByTag = C1754270vdu.LIZIZ().LJZI(fragmentActivity.getSupportFragmentManager());
                        }
                    }
                    if (activityResultCallerFindFragmentByTag instanceof InterfaceC1727880uxL) {
                        IMLog.i("close other chat room fragment");
                        ((InterfaceC1727880uxL) activityResultCallerFindFragmentByTag).jO(false, true);
                    }
                }
            }
            return;
        }
        LIZIZ(activity);
    }
}
