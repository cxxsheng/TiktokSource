package X;

import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Trw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public class C764410Trw implements INLEPurePlayer.INLEPurePlayerInfoListener {
    public final InterfaceC741680SwN LIZ;
    public final Map<INLEPurePlayer.INLEPurePlayerInfoListener, Function0<Boolean>> LIZIZ;
    public volatile boolean LIZJ;

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
    public final void LIZIZ() {
        Intrinsics.checkNotNullParameter(this, "this");
        Map<INLEPurePlayer.INLEPurePlayerInfoListener, Function0<Boolean>> map = this.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((ConcurrentHashMap) map).entrySet()) {
            if (((Boolean) ((Function0) entry.getValue()).invoke()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((INLEPurePlayer.INLEPurePlayerInfoListener) ((Map.Entry) it.next()).getKey()).LIZIZ();
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
    public void LJI() {
        Intrinsics.checkNotNullParameter(this, "this");
        this.LIZJ = true;
        Map<INLEPurePlayer.INLEPurePlayerInfoListener, Function0<Boolean>> map = this.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((ConcurrentHashMap) map).entrySet()) {
            if (((Boolean) ((Function0) entry.getValue()).invoke()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((INLEPurePlayer.INLEPurePlayerInfoListener) ((Map.Entry) it.next()).getKey()).LJI();
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
    public final void onPlayEnd() {
        Intrinsics.checkNotNullParameter(this, "this");
        Map<INLEPurePlayer.INLEPurePlayerInfoListener, Function0<Boolean>> map = this.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((ConcurrentHashMap) map).entrySet()) {
            if (((Boolean) ((Function0) entry.getValue()).invoke()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((INLEPurePlayer.INLEPurePlayerInfoListener) ((Map.Entry) it.next()).getKey()).onPlayEnd();
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
    public void onPrepared() {
        Intrinsics.checkNotNullParameter(this, "this");
        Map<INLEPurePlayer.INLEPurePlayerInfoListener, Function0<Boolean>> map = this.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((ConcurrentHashMap) map).entrySet()) {
            if (((Boolean) ((Function0) entry.getValue()).invoke()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((INLEPurePlayer.INLEPurePlayerInfoListener) ((Map.Entry) it.next()).getKey()).onPrepared();
        }
    }

    public C764410Trw(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        this.LIZ = pack;
        this.LIZIZ = new ConcurrentHashMap();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
    public void LIZ(int i, long j) {
        Intrinsics.checkNotNullParameter(this, "this");
        Map<INLEPurePlayer.INLEPurePlayerInfoListener, Function0<Boolean>> map = this.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((ConcurrentHashMap) map).entrySet()) {
            if (((Boolean) ((Function0) entry.getValue()).invoke()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((INLEPurePlayer.INLEPurePlayerInfoListener) ((Map.Entry) it.next()).getKey()).LIZ(i, j);
        }
    }
}
