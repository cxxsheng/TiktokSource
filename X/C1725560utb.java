package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0utb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725560utb {
    public static final C1725560utb LIZ = new C1725560utb();
    public static final MutableLiveData<C959900ayf> LIZIZ;

    static {
        PlatformAbility.LIZIZ.getAccount().LIZLLL(new InterfaceC19388710mY() { // from class: X.0uta
            @Override // X.InterfaceC19388710mY
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                platformAbility.getAccount().LJIILLIIL();
                if (i == 3) {
                    C1725560utb.LIZIZ.postValue(null);
                    return;
                }
                platformAbility.getAccount().LJIIJ();
                if (i != 2) {
                    return;
                }
                C1725560utb.LIZIZ.postValue(C1725560utb.LIZ.LIZ(false));
            }
        });
        LIZIZ = new MutableLiveData<>();
    }

    public final C959900ayf LIZ(boolean z) {
        IMKevaConfig.Companion.getClass();
        C959900ayf tickleSetting = C1750190vXK.LIZ().getTickleSetting();
        if (tickleSetting == null) {
            tickleSetting = new C959900ayf(0);
        }
        if (z) {
            LIZIZ.postValue(tickleSetting);
        }
        return tickleSetting;
    }

    public final void LIZIZ(Integer num, String str) {
        C959900ayf c959900ayfLIZ = LIZ(false);
        if (num == null) {
            num = c959900ayfLIZ.LIZ;
        }
        if (str == null) {
            str = c959900ayfLIZ.LIZIZ;
        }
        C959900ayf c959900ayf = new C959900ayf(num, str);
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().setTickleSetting(c959900ayf);
        LIZIZ.postValue(c959900ayf);
        IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateTickleSetting: ");
        sb.append(c959900ayf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }
}
