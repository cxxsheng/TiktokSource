package X;

import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import java.util.Map;

/* renamed from: X.126s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC197443126s {
    void onCommonBizEvent(int i, Map<String, String> map);

    void onCommonNotify(Map<String, ? extends Object> map);

    void onError(String str, String str2);

    void onInitFail(int i, String str);

    void onInitReqSuccess();

    void onInitSuccess();

    void onPlayEvent(IXPlayApiForLive.PlayerEvent playerEvent);

    void onPlayFail(int i, String str);

    void onPlaySuccess();
}
