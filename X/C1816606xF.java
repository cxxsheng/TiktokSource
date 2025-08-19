package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import java.util.Map;

/* renamed from: X.06xF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1816606xF extends AbstractC1816306xC<IBaseUser> {
    public String LIZIZ = "";

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map<String, String> map) {
        super.filter(map);
        filter(map, null);
    }

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    /* renamed from: LJFF, reason: merged with bridge method [inline-methods] */
    public final void filter(Map<String, String> map, IBaseUser iBaseUser) {
        super.filter(map, iBaseUser);
        if (iBaseUser != null && !TextUtils.isEmpty(iBaseUser.getIdString())) {
            this.LIZIZ = iBaseUser.getIdString();
        }
        map.put("user_id", this.LIZIZ);
    }
}
