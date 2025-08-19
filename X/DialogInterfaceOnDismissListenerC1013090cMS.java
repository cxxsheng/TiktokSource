package X;

import android.content.DialogInterface;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cMS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class DialogInterfaceOnDismissListenerC1013090cMS implements DialogInterface.OnDismissListener {
    public String a = "blank";

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("clickArea", this.a);
        EventCenter.enqueueEvent(new Event("dsp.onDuxDialogButtonClick", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }
}
