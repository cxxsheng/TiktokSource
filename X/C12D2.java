package X;

import com.bytedance.android.livehostapi.business.depend.xplay.IXplayInstanceCallback;
import com.bytedance.android.livehostapi.business.depend.xplay.PlayerEvent;

/* renamed from: X.12D2, reason: invalid class name */
/* loaded from: classes35.dex */
public interface C12D2 extends IXplayInstanceCallback {
    void LIZ(String str, C2405291Iz6 c2405291Iz6);

    void LIZIZ(int i, String str, String str2);

    void LIZJ(String str);

    void onError(String str, String str2, String str3);

    void onPlayEvent(String str, PlayerEvent playerEvent);
}
