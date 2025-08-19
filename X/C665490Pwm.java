package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pwm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C665490Pwm {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ() {
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            return value.getRoomId();
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.net.Uri LIZLLL(java.lang.String r9) {
        /*
            java.lang.String r0 = "dressId"
            r4 = r9
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = r4.length()
            if (r0 != 0) goto L37
            r0 = 1
        Ld:
            r2 = 0
            if (r0 != 0) goto L35
            X.0QBh r3 = X.C1635900sYz.LIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r5 = 33
            long r6 = LIZ()
            java.lang.String r8 = "CommonWidgetResouce asyncCrownBeautyEffectId"
            X.0Pwo r9 = new X.0Pwo
            r9.<init>()
            X.0PWU r0 = r3.getDressData(r4, r5, r6, r8, r9)
            X.0Pwn r0 = (X.C665500Pwn) r0
            if (r0 == 0) goto L35
            java.lang.String r1 = r0.LIZIZ
        L2e:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L39
            return r2
        L35:
            r1 = r2
            goto L2e
        L37:
            r0 = 0
            goto Ld
        L39:
            android.net.Uri r0 = android.net.Uri.parse(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C665490Pwm.LIZLLL(java.lang.String):android.net.Uri");
    }

    public static String LIZIZ(String dressId) {
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#DressResourceDebug# [getTextBgColorByDressId] dressId ");
        sb.append(dressId);
        ALogger.i("CommonWidgetResouce", StringBuilderCache.release(sb));
        if (dressId.length() != 0) {
            InterfaceC670420QBh interfaceC670420QBhLIZ = C1635900sYz.LIZ();
            Intrinsics.checkNotNull(dressId);
            C665500Pwn c665500Pwn = (C665500Pwn) interfaceC670420QBhLIZ.getDressData(dressId, 33, LIZ(), "CommonWidgetResouce asyncCrownBeautyEffectId", new InterfaceC21096517aK() { // from class: X.0Pwp
                @Override // X.InterfaceC21096517aK
                public final void LIZIZ(String str) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#DressResourceDebug# [getTextBgColorByDressId] onSyncSuccess id ");
                    sb2.append(str);
                    ALogger.i("CommonWidgetResouce", StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC21096517aK
                public final void LIZ(int i, String str, String version, String str2) {
                    Intrinsics.checkNotNullParameter(version, "version");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#DressResourceDebug# [getTextBgColorByDressId] onSyncFailed id ");
                    sb2.append(str);
                    ALogger.i("CommonWidgetResouce", StringBuilderCache.release(sb2));
                }
            });
            if (c665500Pwn != null) {
                return c665500Pwn.LJI;
            }
            return null;
        }
        return null;
    }

    public static String LIZJ(String dressId) {
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#DressResourceDebug# [getTextColorByDressId] dressId ");
        sb.append(dressId);
        ALogger.i("CommonWidgetResouce", StringBuilderCache.release(sb));
        if (dressId.length() != 0) {
            InterfaceC670420QBh interfaceC670420QBhLIZ = C1635900sYz.LIZ();
            Intrinsics.checkNotNull(dressId);
            C665500Pwn c665500Pwn = (C665500Pwn) interfaceC670420QBhLIZ.getDressData(dressId, 33, LIZ(), "CommonWidgetResouce asyncCrownBeautyEffectId", new InterfaceC21096517aK() { // from class: X.0Pwq
                @Override // X.InterfaceC21096517aK
                public final void LIZIZ(String str) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#DressResourceDebug# [getTextColorByDressId] onSyncSuccess id ");
                    sb2.append(str);
                    ALogger.i("CommonWidgetResouce", StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC21096517aK
                public final void LIZ(int i, String str, String version, String str2) {
                    Intrinsics.checkNotNullParameter(version, "version");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#DressResourceDebug# [getTextColorByDressId] onSyncFailed id ");
                    sb2.append(str);
                    ALogger.i("CommonWidgetResouce", StringBuilderCache.release(sb2));
                }
            });
            if (c665500Pwn != null) {
                return c665500Pwn.LJII;
            }
            return null;
        }
        return null;
    }
}
