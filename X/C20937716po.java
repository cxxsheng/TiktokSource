package X;

import android.view.SurfaceView;
import android.view.TextureView;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20937716po {
    public final InterfaceC20901816k1 LIZ;
    public C20937516pm LIZIZ;
    public final HashMap<String, AbstractC20938816pz> LIZJ = new HashMap<>();

    public final InterfaceC1616790s4A<Pair<String, AbstractC20938816pz>> LIZ() {
        C20937516pm c20937516pm = this.LIZIZ;
        if (c20937516pm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcConnectModel");
            c20937516pm = null;
        }
        return (InterfaceC1616790s4A) c20937516pm.j.LIZ(c20937516pm, C20937516pm.p[4]);
    }

    public final String LIZIZ() {
        InterfaceC20938316pu interfaceC20938316puLLILIL;
        String linkMicId;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 == null || (interfaceC20938316puLLILIL = interfaceC20901816k1.LLILIL()) == null || (linkMicId = interfaceC20938316puLLILIL.getLinkMicId()) == null) {
            return "";
        }
        return linkMicId;
    }

    public final void LIZLLL() {
        C20937516pm c20937516pm = this.LIZIZ;
        if (c20937516pm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcConnectModel");
            c20937516pm = null;
        }
        InterfaceC1162704Zy<Map<String, Boolean>> interfaceC1162704ZyZk1 = c20937516pm.Zk1();
        HashMap<String, AbstractC20938816pz> map = this.LIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), Boolean.valueOf(((AbstractC20938816pz) entry.getValue()).LIZIZ));
        }
        interfaceC1162704ZyZk1.setValue(linkedHashMap);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("self=");
        sb2.append(LIZIZ());
        sb2.append(',');
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("remote=");
        sb3.append(this.LIZJ);
        sb.append(StringBuilderCache.release(sb3));
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C20937716po(InterfaceC20901816k1 interfaceC20901816k1) {
        this.LIZ = interfaceC20901816k1;
    }

    public final void LIZJ(String linkmicId) {
        Intrinsics.checkNotNullParameter(linkmicId, "linkmicId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyFrameCanRender ");
        sb.append(linkmicId);
        sb.append(' ');
        sb.append(true);
        C21223317um.LIZJ(4, "ttlive_anchor_connect_frame", StringBuilderCache.release(sb), null);
        AbstractC20938816pz abstractC20938816pz = this.LIZJ.get(linkmicId);
        if (abstractC20938816pz != null) {
            abstractC20938816pz.LIZIZ = true;
            LIZ().LIZ(TuplesKt.to(linkmicId, abstractC20938816pz));
        }
        LIZLLL();
    }

    public final void LJ(C20991416yT rtcUserList, IPreRtcInfo iPreRtcInfo) {
        AbstractC20938816pz c20938516pw;
        Intrinsics.checkNotNullParameter(rtcUserList, "rtcUserList");
        this.LIZJ.clear();
        for (C20991716yW c20991716yW : rtcUserList.LJIIIZ()) {
            Object obj = c20991716yW.LIZIZ;
            if (obj instanceof InterfaceC637280OsN) {
                c20938516pw = new C20938516pw((InterfaceC637280OsN) obj, true);
            } else if (obj instanceof SurfaceView) {
                c20938516pw = new C20938416pv((SurfaceView) obj);
            } else if (obj instanceof TextureView) {
                c20938516pw = new C20938616px((TextureView) obj, true);
            }
            this.LIZJ.put(c20991716yW.LIZ, c20938516pw);
            if (iPreRtcInfo == null || !C20940616qH.LJ(iPreRtcInfo, c20991716yW.LIZ)) {
                c20938516pw.LIZIZ = false;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pk frame ");
                sb.append(c20991716yW.LIZ);
                sb.append(" not online");
                C21223317um.LIZLLL("ttlive_anchor_connect_frame", StringBuilderCache.release(sb));
            }
        }
        LIZLLL();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onPkSwitchLink ");
        sb2.append(this);
        C21223317um.LJ("ttlive_anchor_connect_frame", StringBuilderCache.release(sb2), null);
    }
}
