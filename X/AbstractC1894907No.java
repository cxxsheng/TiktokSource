package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07No, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1894907No implements InterfaceC1910507To {
    @Override // X.InterfaceC1910507To
    public void CH0(long j, Map map) {
    }

    @Override // X.InterfaceC1910507To
    public String Ei0() {
        return "";
    }

    @Override // X.InterfaceC1910507To
    public void M81() {
    }

    @Override // X.InterfaceC1910507To
    public void Qn() {
    }

    @Override // X.InterfaceC1910507To
    public void SG() {
    }

    @Override // X.InterfaceC1910507To
    public String hz0() {
        return "";
    }

    @Override // X.InterfaceC1910507To
    public void nn(Map<String, String> map) {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1910507To
    public void pP0(Map<String, String> map) {
    }

    @Override // X.InterfaceC1910507To
    public void wH0() {
    }

    @Override // X.InterfaceC1910507To
    public void wq0(Map<String, String> map) {
    }

    @Override // X.InterfaceC1910507To
    public Map<String, String> aI() {
        return new LinkedHashMap();
    }

    @Override // X.InterfaceC1910507To
    public void LLIFFJFJJ(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // X.InterfaceC1910507To
    public final String Or0(ILiveLogFilter<Object> pageFilter) {
        boolean z;
        Intrinsics.checkNotNullParameter(pageFilter, "pageFilter");
        Map<String, String> map = pageFilter.getMap();
        String creativeId = LiveAdLog.inst().getCreativeId();
        if (creativeId != null && creativeId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && map.containsKey("enter_from_ad_type") && !TextUtils.isEmpty(map.get("enter_from_ad_type"))) {
            String str = map.get("enter_from_ad_type");
            if (str == null) {
                String str2 = map.get("enter_from_merge");
                if (str2 == null) {
                    return "";
                }
                return str2;
            }
            return str;
        }
        String str3 = map.get("enter_from_merge");
        if (str3 == null) {
            return "";
        }
        return str3;
    }
}
