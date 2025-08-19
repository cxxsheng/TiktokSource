package X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.0BRq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292470BRq extends C1627510sLS {
    public final WeakReference<Context> b;
    public final MutableLiveData<List<C292520BRv>> c;
    public final MutableLiveData<List<C292520BRv>> d;
    public final MutableLiveData<Boolean> e;

    public final Pair<Integer, Integer> Zk1() {
        int i;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII2;
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        int i2 = 0;
        if (c0c62LJFF != null && (interfaceC1702406epLJJ2 = c0c62LJFF.LJJ()) != null && (value2 = interfaceC1702406epLJJ2.getValue()) != null && (c312290C5wLJJIII2 = value2.LJJIII()) != null) {
            i = c312290C5wLJJIII2.LIZ;
        } else {
            i = 0;
        }
        C0C62 c0c62LJFF2 = C309360Bxj.LJFF();
        if (c0c62LJFF2 != null && (interfaceC1702406epLJJ = c0c62LJFF2.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
            i2 = c312290C5wLJJIII.LIZIZ;
        }
        return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public C292470BRq(WeakReference<Context> weakReference) {
        this.b = weakReference;
        MutableLiveData<List<C292520BRv>> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(null);
        this.c = mutableLiveData;
        MutableLiveData<List<C292520BRv>> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(null);
        this.d = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(Boolean.FALSE);
        this.e = mutableLiveData3;
    }

    public final void al1(String str) {
        HashMap map = new HashMap();
        map.put("room_type", "radio");
        map.put("live_type", "voice_live");
        map.put("function_type", str);
        map.put("function_type2", str);
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZIZ = "live_detail";
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "click";
        middlewareLiveLoggerInst.sendLog("anchor_audience_connection_open", map, c274780Aj3, IRoom.class);
    }
}
