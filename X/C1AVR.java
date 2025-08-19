package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.ugc.aweme.UserVirtualAnimAvatarStruct;
import com.ss.ugc.aweme.UserVirtualCharacterStruct;
import com.ss.ugc.aweme.UserVirtualEmotionStruct;

/* renamed from: X.1AVR, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AVR {
    public UserVirtualCharacterStruct LIZ;
    public UserVirtualEmotionStruct LIZIZ;
    public User LIZJ;
    public C1AVS LIZLLL;
    public boolean LJ;

    public C1AVR() {
        this(null, null);
    }

    public final String LIZJ() {
        String str;
        C1AVS c1avs = this.LIZLLL;
        if (c1avs == null || (str = c1avs.LIZ) == null) {
            return "";
        }
        return str;
    }

    public final UrlModel LIZIZ() {
        UserVirtualAnimAvatarStruct userVirtualAnimAvatarStruct;
        UrlModel urlModel;
        UserVirtualCharacterStruct userVirtualCharacterStruct = this.LIZ;
        if (userVirtualCharacterStruct == null || (userVirtualAnimAvatarStruct = userVirtualCharacterStruct.virtualAnimAvatar) == null || (urlModel = userVirtualAnimAvatarStruct.largeVirtualAvatar) == null) {
            if (userVirtualCharacterStruct == null) {
                return null;
            }
            UserVirtualAnimAvatarStruct userVirtualAnimAvatarStruct2 = userVirtualCharacterStruct.virtualAnimAvatar;
            if (userVirtualAnimAvatarStruct2 != null) {
                UrlModel urlModel2 = userVirtualAnimAvatarStruct2.smallVirtualAvatar;
                if (urlModel2 == null) {
                    if (userVirtualCharacterStruct == null) {
                        return null;
                    }
                } else {
                    return urlModel2;
                }
            }
            return userVirtualCharacterStruct.virtualAvatar;
        }
        return urlModel;
    }

    public final boolean LJ() {
        UserVirtualCharacterStruct userVirtualCharacterStruct = this.LIZ;
        if ((userVirtualCharacterStruct != null && (userVirtualCharacterStruct.virtualAnimAvatar != null || userVirtualCharacterStruct.virtualAvatar != null)) || LJFF()) {
            return true;
        }
        return false;
    }

    public final boolean LJFF() {
        int i;
        C1AVS c1avs = this.LIZLLL;
        if (c1avs == null) {
            return false;
        }
        int i2 = c1avs.LIZJ;
        UserVirtualCharacterStruct userVirtualCharacterStruct = this.LIZ;
        if (userVirtualCharacterStruct != null) {
            i = (int) userVirtualCharacterStruct.version;
        } else {
            i = -1;
        }
        if (i2 <= i || !FileUtils.LIZ(c1avs.LIZ)) {
            return false;
        }
        return true;
    }

    public final boolean LJI() {
        UserVirtualCharacterStruct userVirtualCharacterStruct;
        if (!LJ() || (userVirtualCharacterStruct = this.LIZ) == null || !userVirtualCharacterStruct.useVirtualAvatar) {
            return false;
        }
        return true;
    }

    public final C1AVR LIZ() {
        UserVirtualCharacterStruct userVirtualCharacterStruct;
        UserVirtualCharacterStruct userVirtualCharacterStruct2 = this.LIZ;
        UserVirtualEmotionStruct userVirtualEmotionStruct = null;
        if (userVirtualCharacterStruct2 != null) {
            userVirtualCharacterStruct = new UserVirtualCharacterStruct();
            userVirtualCharacterStruct.virtualAnimAvatar = userVirtualCharacterStruct2.virtualAnimAvatar;
            userVirtualCharacterStruct.virtualAvatar = userVirtualCharacterStruct2.virtualAvatar;
            userVirtualCharacterStruct.version = userVirtualCharacterStruct2.version;
            userVirtualCharacterStruct.useVirtualAvatar = userVirtualCharacterStruct2.useVirtualAvatar;
        } else {
            userVirtualCharacterStruct = null;
        }
        UserVirtualEmotionStruct userVirtualEmotionStruct2 = this.LIZIZ;
        if (userVirtualEmotionStruct2 != null) {
            userVirtualEmotionStruct = new UserVirtualEmotionStruct(userVirtualEmotionStruct2.text, userVirtualEmotionStruct2.icon);
        }
        C1AVR c1avr = new C1AVR(userVirtualCharacterStruct, userVirtualEmotionStruct);
        c1avr.LJII(this.LIZLLL);
        c1avr.LIZJ = this.LIZJ;
        c1avr.LJ = this.LJ;
        return c1avr;
    }

    public final boolean LIZLLL() {
        if (LJFF()) {
            C1AVS c1avs = this.LIZLLL;
            if (c1avs != null && c1avs.LIZLLL != null) {
                return true;
            }
            return false;
        }
        UserVirtualCharacterStruct userVirtualCharacterStruct = this.LIZ;
        if (userVirtualCharacterStruct != null) {
            if ((userVirtualCharacterStruct.virtualAnimAvatar != null || userVirtualCharacterStruct.virtualAvatar != null) && this.LIZIZ != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloneXProfileModel(userVirtualCharacterStruct=");
        sb.append(this.LIZ);
        sb.append(", userVirtualEmotionStruct=");
        sb.append(this.LIZIZ);
        sb.append(", cloneXVirtualLocalModel=");
        sb.append(this.LIZLLL);
        sb.append(", _isNeedShowAvatarChangeDialog=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJII(C1AVS c1avs) {
        boolean z;
        this.LIZLLL = c1avs;
        if (c1avs != null) {
            if (!c1avs.LJ && !this.LJ) {
                z = false;
            } else {
                z = true;
            }
            this.LJ = z;
        }
    }

    public C1AVR(UserVirtualCharacterStruct userVirtualCharacterStruct, UserVirtualEmotionStruct userVirtualEmotionStruct) {
        this.LIZ = userVirtualCharacterStruct;
        this.LIZIZ = userVirtualEmotionStruct;
    }
}
