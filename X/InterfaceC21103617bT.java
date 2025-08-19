package X;

import com.bytedance.android.live.revenue.platform.interacteffect.api.MessageType;
import com.bytedance.android.live.revenue.platform.interacteffect.api.Scene;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import org.json.JSONObject;

/* renamed from: X.17bT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21103617bT extends InterfaceC926170a6G {
    void Pl(JSONObject jSONObject);

    PublishSubject c30();

    void ce0(int i, MessageType messageType, Scene scene, String str);

    Observable<JSONObject> observeGiftMsgContent();
}
