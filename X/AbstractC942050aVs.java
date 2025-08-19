package X;

import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aVs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC942050aVs implements InterfaceC943460aY9 {
    public InterfaceC942030aVq a;
    public Integer b;
    public Long c;
    public Long d;
    public boolean e;
    public boolean f;
    public Float g;
    public String h;
    public Map<String, Object> i;
    public Map<String, Object> j;
    public final TransmitHandler k;
    public Long l;

    /* renamed from: m, reason: collision with root package name */
    public Long f2739m;

    public AbstractC942050aVs() {
        this(0);
    }

    public AbstractC942050aVs(int i) {
        this.a = null;
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "EntBasePlayer_<init>_mainHandler");
        this.k = transmitHandler;
    }

    public void LJFF(Object playerData, FrameLayout container) {
        Intrinsics.checkNotNullParameter(playerData, "playerData");
        Intrinsics.checkNotNullParameter(container, "container");
        this.f2739m = Long.valueOf(System.currentTimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    @Override // X.InterfaceC943460aY9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZJ(java.lang.Object r5, android.widget.FrameLayout r6, java.util.Map<java.lang.String, java.lang.Object> r7) {
        /*
            r4 = this;
            java.lang.String r0 = "viewContainer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "propParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r1 = "ent_mix_player"
            java.lang.String r0 = "play"
            com.ss.android.agilelogger.ALog.d(r1, r0)
            java.lang.String r0 = "start-position"
            java.lang.Object r1 = r7.get(r0)
            boolean r0 = r1 instanceof java.lang.Integer
            r3 = 0
            if (r0 == 0) goto Lb6
            java.lang.Integer r1 = (java.lang.Integer) r1
        L1e:
            r4.b = r1
            java.lang.String r0 = "loop-start"
            java.lang.Object r1 = r7.get(r0)
            boolean r0 = r1 instanceof java.lang.Long
            if (r0 == 0) goto Lb3
            java.lang.Long r1 = (java.lang.Long) r1
        L2c:
            r4.c = r1
            java.lang.String r0 = "loop-end"
            java.lang.Object r1 = r7.get(r0)
            boolean r0 = r1 instanceof java.lang.Long
            if (r0 == 0) goto Lb1
            java.lang.Long r1 = (java.lang.Long) r1
        L3a:
            r4.d = r1
            java.lang.String r0 = "poster"
            java.lang.Object r0 = r7.get(r0)
            if (r0 == 0) goto L47
            r0.toString()
        L47:
            java.lang.String r0 = "repeat"
            java.lang.Object r1 = r7.get(r0)
            boolean r0 = r1 instanceof java.lang.Boolean
            if (r0 == 0) goto Laf
            java.lang.Boolean r1 = (java.lang.Boolean) r1
        L53:
            r2 = 0
            if (r1 == 0) goto Lad
            boolean r0 = r1.booleanValue()
        L5a:
            r4.e = r0
            java.lang.String r0 = "mute"
            java.lang.Object r1 = r7.get(r0)
            boolean r0 = r1 instanceof java.lang.Boolean
            if (r0 == 0) goto L6e
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L6e
            boolean r2 = r1.booleanValue()
        L6e:
            r4.f = r2
            java.lang.String r0 = "speed"
            java.lang.Object r1 = r7.get(r0)
            if (r1 == 0) goto Lab
            boolean r0 = r1 instanceof java.lang.Float
            if (r0 == 0) goto La0
            java.lang.Float r1 = (java.lang.Float) r1
        L7e:
            r4.g = r1
            java.lang.String r0 = "log-extra"
            java.lang.Object r1 = r7.get(r0)
            boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableMap(r1)
            if (r0 == 0) goto L8f
            r3 = r1
            java.util.Map r3 = (java.util.Map) r3
        L8f:
            r4.i = r3
            java.lang.String r0 = "object-fit"
            java.lang.Object r0 = r7.get(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r4.h = r0
            r4.j = r7
            return
        La0:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto Lab
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Float r1 = kotlin.text.StringsKt.toFloatOrNull(r1)
            goto L7e
        Lab:
            r1 = r3
            goto L7e
        Lad:
            r0 = 0
            goto L5a
        Laf:
            r1 = r3
            goto L53
        Lb1:
            r1 = r3
            goto L3a
        Lb3:
            r1 = r3
            goto L2c
        Lb6:
            r1 = r3
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC942050aVs.LIZJ(java.lang.Object, android.widget.FrameLayout, java.util.Map):void");
    }
}
