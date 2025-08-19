package X;

import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16w7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20976816w7 extends AbstractC20975316vs {
    public static final C20976816w7 LJ = new C20976816w7();

    public C20976816w7() {
        super(C212675184o.LJ, LiveAudienceAvatarConfig.DEFAULT, IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom, IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.UpdateAnchorLayoutTypeUnknown);
    }

    @Override // X.AbstractC20975316vs
    public final boolean LIZ(AbstractC20975316vs uiLayout) {
        Intrinsics.checkNotNullParameter(uiLayout, "uiLayout");
        return uiLayout instanceof C20976816w7;
    }
}
