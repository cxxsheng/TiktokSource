package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xzh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844660xzh {
    public final InterfaceC1844670xzi LIZ;
    public boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1844660xzh) {
            return CheckNpe.checkEqual(((C1844660xzh) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMShareProfileUserData:%s,%s", LIZJ());
    }

    public final UrlModel LIZ() {
        InterfaceC1844670xzi interfaceC1844670xzi = this.LIZ;
        if (interfaceC1844670xzi instanceof IMUser) {
            return ((IMUser) interfaceC1844670xzi).getAvatarThumb();
        }
        if (interfaceC1844670xzi instanceof User) {
            return ((User) interfaceC1844670xzi).getAvatarThumb();
        }
        IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("user is not expect ,user is ");
        sb.append(this.LIZ.getClass().getSimpleName());
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        return null;
    }

    public final String LIZIZ() {
        Object obj = this.LIZ;
        if (obj instanceof IMUser) {
            return ((IMContact) obj).getDisplayName();
        }
        if (obj instanceof User) {
            return PlatformAbility.LIZIZ.getAwemeUser().LJIILL(this.LIZ);
        }
        IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("user is not expect ,user is ");
        sb.append(this.LIZ.getClass().getSimpleName());
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        return null;
    }

    public final String LIZLLL() {
        InterfaceC1844670xzi interfaceC1844670xzi = this.LIZ;
        if (interfaceC1844670xzi instanceof IMUser) {
            return ((IMUser) interfaceC1844670xzi).getUniqueId();
        }
        if (interfaceC1844670xzi instanceof User) {
            return ((User) interfaceC1844670xzi).getUniqueId();
        }
        IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("user is not expect ,user is ");
        sb.append(this.LIZ.getClass().getSimpleName());
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        return null;
    }

    public C1844660xzh(InterfaceC1844670xzi user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = user;
        this.LIZIZ = false;
    }
}
