package X;

import android.view.View;
import com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1I2n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public interface InterfaceC2381021I2n {
    IMomentPageShareAnimService.TransitionScene LIZ();

    List<View> getAllSkylineView();

    View getPublishTransitionView();

    void playExitAnimViewAfterShareAnim(String str, String str2, long j, long j2, Function0<Unit> function0);

    void playPublishAnimAfterLandingIM();

    void playPublishAnimViewAfterShareAnim(long j, long j2, Function0<Unit> function0);

    void prepareExitAnim(String str, String str2);

    void preparePublishAnim();

    void rePositionAnimSkylineView();

    void resetAllSkylineViewTransitionName(String str);

    void scrollByUid(String str, String str2, Function0<Unit> function0);

    void setViewPublishTransitionByUid(String str, String str2);

    boolean setViewTransitionNameByUid(String str, String str2, String str3, String str4, String str5);
}
