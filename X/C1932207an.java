package X;

import com.bytedance.android.livesdk.chatroom.utils.SkinLoader;
import com.bytedance.android.livesdk.revenue.toolbar.RevResKeyEnum;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ResKeyEnum;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07an, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1932207an {
    public final /* synthetic */ SkinLoader LIZ;
    public final /* synthetic */ C1932107am LIZIZ;

    public final String LIZ(RevResKeyEnum resKey) {
        ResKeyEnum resKeyEnum;
        Intrinsics.checkNotNullParameter(resKey, "resKey");
        SkinLoader skinLoader = this.LIZ;
        this.LIZIZ.getClass();
        int i = C1932607ar.LIZ[resKey.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i == 4) {
                    resKeyEnum = ResKeyEnum.INTRO_CARD_SHOW_ANIM;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                resKeyEnum = ResKeyEnum.GUIDE_ANIM_ICON;
            }
        } else {
            resKeyEnum = ResKeyEnum.STATIC_ICON;
        }
        return skinLoader.LIZIZ(C07B7.LIZIZ(resKeyEnum));
    }

    public C1932207an(SkinLoader skinLoader, C1932107am c1932107am) {
        this.LIZ = skinLoader;
        this.LIZIZ = c1932107am;
    }
}
