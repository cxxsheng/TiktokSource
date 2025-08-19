package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M0v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565780M0v {
    public static final C565780M0v LIZ = new C565780M0v();

    public static DuxPopupNotice LIZ(FragmentActivity fragmentActivity, User user) {
        String uid;
        final C565760M0t c565760M0tLIZ;
        if (user == null || (uid = user.getUid()) == null || (c565760M0tLIZ = C2133908Hm.LIZ(uid)) == null) {
            return null;
        }
        C565750M0s.LIZ.getClass();
        if (fragmentActivity == null) {
            return null;
        }
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(fragmentActivity, new NoticeBiz() { // from class: X.18Of
        });
        builder.setLeftTextAttrs(new ALambdaS486S0200000_13(c565760M0tLIZ, builder, 30));
        builder.setRightIconAttrs(new ALambdaS486S0200000_13(builder, c565760M0tLIZ, 31));
        builder.setCallback(new InterfaceC2285111EPq() { // from class: X.0M0u
            @Override // X.InterfaceC2285111EPq
            public final void LIZJ(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
            }

            @Override // X.InterfaceC2285111EPq
            public final void LIZ(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
            }

            @Override // X.InterfaceC2285111EPq
            public final void LIZIZ(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
            }

            @Override // X.InterfaceC2285111EPq
            public final void LIZLLL(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                C565750M0s c565750M0s = C565750M0s.LIZ;
                C565760M0t c565760M0t = c565760M0tLIZ;
                c565750M0s.getClass();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("call_time", (System.currentTimeMillis() / 1000) - c565760M0t.LIZJ());
                eventMapBuilderNewBuilder.appendParam("to_uid", c565760M0t.LJ());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("clue_call_evaluation_bottom_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.clue.ClueCallEvaluationNotice", "com.ss.android.ugc.aweme.enterprise.clue.ClueCallEvaluationNotice", "mobNoticeShow", "(Lcom/ss/android/ugc/aweme/enterprise/clue/ClueCallEvaluationBean;)V", "0");
                String uid2 = String.valueOf(c565760M0tLIZ.LJ());
                Intrinsics.checkNotNullParameter(uid2, "uid");
                Keva.getRepo("clue_call_evaluation").erase(C2133908Hm.LIZIZ(uid2));
            }
        });
        DuxPopupNotice duxPopupNoticeBuild = builder.build();
        duxPopupNoticeBuild.show();
        return duxPopupNoticeBuild;
    }
}
