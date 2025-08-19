package X;

import O.O;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileTagContent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0apV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C954220apV implements InterfaceC954200apT {
    @Override // X.InterfaceC954200apT
    public final ViewGroup.LayoutParams LIZ() {
        return null;
    }

    @Override // X.InterfaceC954200apT
    public long getType() {
        return ProfileTagContent.TAG_TYPE_UNKNOWN;
    }

    @Override // X.InterfaceC954200apT
    public final View LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C950680ajn(context);
    }

    @Override // X.InterfaceC954200apT
    public boolean LIZIZ(ProfileTagContent tagContent, InterfaceC954850aqW profileContext) {
        Intrinsics.checkNotNullParameter(tagContent, "tagContent");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        return tagContent.clickHideProfile;
    }

    @Override // X.InterfaceC954200apT
    public final void LJII(NewProfileUser user, InterfaceC954850aqW profileContext) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
    }

    @Override // X.InterfaceC954200apT
    public final void LIZLLL(ProfileTagContent profileTagContent, NewProfileUser newProfileUser, InterfaceC954850aqW interfaceC954850aqW) {
        C954270apa.LIZ(newProfileUser, profileTagContent, interfaceC954850aqW);
    }

    @Override // X.InterfaceC954200apT
    public final void LJ(ProfileTagContent profileTagContent, NewProfileUser newProfileUser, InterfaceC954850aqW interfaceC954850aqW) {
        C954270apa.LIZIZ(newProfileUser, profileTagContent, interfaceC954850aqW);
    }

    @Override // X.InterfaceC954200apT
    public boolean LJI(ProfileTagContent tagContent, NewProfileUser user, InterfaceC954850aqW profileContext) {
        Intrinsics.checkNotNullParameter(tagContent, "tagContent");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        return tagContent.canClick;
    }

    @Override // X.InterfaceC954200apT
    public void LJFF(Fragment fragment, View view, ProfileTagContent tagContent, InterfaceC954850aqW profileContext, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tagContent, "tagContent");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        Intrinsics.checkNotNullParameter(user, "user");
        if (view == null) {
            return;
        }
        try {
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
            if (iBaseLiveActionHandler != null) {
                iBaseLiveActionHandler.handle(view.getContext(), tagContent.schema);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.sta7.tag.v.sta96", "otagcl", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("StandardTagItem", O.C("onTagClick handle schema error: ", e.getMessage()));
        }
    }
}
