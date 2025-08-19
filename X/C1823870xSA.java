package X;

import android.content.Context;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrViewUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xSA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823870xSA {
    public final Context LIZ;
    public InterfaceC1824100xSX LIZIZ;
    public Map<String, C1823880xSB> LIZJ;
    public final C1824290xSq LIZLLL;

    public final synchronized void LJ() {
        LIZIZ();
        this.LIZIZ = null;
    }

    public final synchronized void LIZIZ() {
        Iterator<C1823880xSB> it = this.LIZJ.values().iterator();
        while (it.hasNext()) {
            it.next().LIZ(false);
        }
        this.LIZJ.clear();
    }

    public final synchronized void LIZJ() {
        for (C1823880xSB c1823880xSB : this.LIZJ.values()) {
            if (!Intrinsics.areEqual(c1823880xSB.LIZ, String.valueOf(XrUserManager.LIZJ()))) {
                c1823880xSB.LIZ(true);
            }
        }
        Map<String, C1823880xSB> mVideoSinkList = this.LIZJ;
        Intrinsics.checkNotNullExpressionValue(mVideoSinkList, "mVideoSinkList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, C1823880xSB> entry : mVideoSinkList.entrySet()) {
            if (Intrinsics.areEqual(entry.getKey(), String.valueOf(XrUserManager.LIZJ()))) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.LIZJ = linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0xSq] */
    public C1823870xSA(Context context, C1823890xSC c1823890xSC) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = c1823890xSC;
        this.LIZJ = Collections.synchronizedMap(new LinkedHashMap());
        this.LIZLLL = new Object() { // from class: X.0xSq
        };
    }

    public final synchronized C1823880xSB LIZ(String uid, C0P0C extraInfo) {
        C1823880xSB c1823880xSB;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrRTCRenderManager", "addVideoSinkList.", 1);
        if (this.LIZJ.containsKey(uid)) {
            c1823880xSB = this.LIZJ.get(uid);
        } else {
            Context applicationContext = this.LIZ.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            C1828450xZY c1828450xZYLJ = XrViewUtils.LJ(applicationContext);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remote uid:");
            sb.append(uid);
            String strRelease = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(c1828450xZYLJ, "<this>");
            c1828450xZYLJ.setTag(R.id._5ej_res_0x7f0acbb1, strRelease);
            TextureViewSurfaceTextureListenerC2362791HUk textureViewSurfaceTextureListenerC2362791HUk = new TextureViewSurfaceTextureListenerC2362791HUk(c1828450xZYLJ, this.LIZLLL);
            c1828450xZYLJ.e = textureViewSurfaceTextureListenerC2362791HUk;
            c1828450xZYLJ.f = uid;
            c1823880xSB = new C1823880xSB(this, uid, c1828450xZYLJ, textureViewSurfaceTextureListenerC2362791HUk);
            this.LIZJ.put(uid, c1823880xSB);
        }
        return c1823880xSB;
    }

    public final void LIZLLL(boolean z, boolean z2, boolean z3) {
        C1828450xZY c1828450xZY;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downGrade, enable=");
        sb.append(z3);
        sb.append(", showSelf=");
        sb.append(z);
        sb.append(", showOthers=");
        sb.append(z2);
        xrRtcLogger.LJI("XrRTCRenderManager", StringBuilderCache.release(sb));
        if (z3) {
            for (C1823880xSB c1823880xSB : this.LIZJ.values()) {
                if (Intrinsics.areEqual(c1823880xSB.LIZ, String.valueOf(XrUserManager.LIZJ()))) {
                    if (!z) {
                        c1823880xSB.LIZ(true);
                    }
                } else if (!z2) {
                    c1823880xSB.LIZ(true);
                }
            }
            return;
        }
        for (C1823880xSB c1823880xSB2 : this.LIZJ.values()) {
            InterfaceC1824100xSX interfaceC1824100xSX = c1823880xSB2.LIZLLL.LIZIZ;
            if (interfaceC1824100xSX != null && interfaceC1824100xSX.getExtraInfo() != null) {
                C1823870xSA c1823870xSA = c1823880xSB2.LIZLLL;
                if (!Intrinsics.areEqual(c1823880xSB2.LIZ, String.valueOf(XrUserManager.LIZJ())) && c1823880xSB2.LIZJ == null && (c1828450xZY = c1823880xSB2.LIZIZ) != null) {
                    TextureViewSurfaceTextureListenerC2362791HUk textureViewSurfaceTextureListenerC2362791HUk = new TextureViewSurfaceTextureListenerC2362791HUk(c1828450xZY, c1823870xSA.LIZLLL);
                    c1823880xSB2.LIZJ = textureViewSurfaceTextureListenerC2362791HUk;
                    textureViewSurfaceTextureListenerC2362791HUk.LIZ();
                    InterfaceC1824100xSX interfaceC1824100xSX2 = c1823870xSA.LIZIZ;
                    if (interfaceC1824100xSX2 != null) {
                        String str = c1823880xSB2.LIZ;
                        TextureViewSurfaceTextureListenerC2362791HUk textureViewSurfaceTextureListenerC2362791HUk2 = c1823880xSB2.LIZJ;
                        Intrinsics.checkNotNull(textureViewSurfaceTextureListenerC2362791HUk2);
                        interfaceC1824100xSX2.LIZIZ(textureViewSurfaceTextureListenerC2362791HUk2, str);
                    }
                }
            }
        }
    }
}
