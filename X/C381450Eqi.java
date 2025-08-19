package X;

import com.ss.android.ugc.aweme.usercenter.experiment.TableExpiredTimeConfig;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterTableExpiredTimeExp;
import com.ss.android.ugc.aweme.usercenter.internal.debug.EntityColumn;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0Eqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381450Eqi extends AbstractC380560EpH {

    @EntityColumn(index = 10, name = "uid")
    public String LIZLLL = "";

    @EntityColumn(name = MiPushCommandMessage.KEY_REASON)
    public String LJ;

    @EntityColumn(name = "templatereason")
    public String LJFF;

    @EntityColumn(name = "recommend_reason_data")
    public String LJI;

    @EntityColumn(name = "reason_code")
    public String LJII;

    @EntityColumn(name = "score")
    public float LJIIIIZZ;

    @EntityColumn(name = MiPushMessage.KEY_EXTRA)
    public String LJIIIZ;

    @Override // X.InterfaceC380590EpK
    public final String LIZ() {
        String str = this.LIZLLL;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC380590EpK
    public final String getPrimaryKey() {
        String str = this.LIZLLL;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.AbstractC380560EpH
    public final boolean LIZIZ() {
        long jLIZJ = UserCenterUtils.LIZJ();
        long j = this.LIZ;
        if (j <= 0) {
            j = this.LIZIZ;
        }
        if (jLIZJ >= j + (((TableExpiredTimeConfig) UserCenterTableExpiredTimeExp.LIZ.getValue()).getFamiliarExpiredTime() * 1000)) {
            return true;
        }
        return false;
    }
}
