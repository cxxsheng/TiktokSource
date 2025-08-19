package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0POx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648480POx {
    public final IRoom LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final C0C8C LIZLLL;
    public final Paint LJ;
    public final Paint LJFF;
    public final HashMap<String, String> LJI;
    public final HashMap<String, Bitmap> LJII;
    public final HashMap<String, Bitmap> LJIIIIZZ;
    public final Bitmap LJIIIZ;
    public final double LJIIJ;
    public Bitmap LJIIJJI;
    public final Bitmap LJIIL;
    public final CompositeDisposable LJIILIIL;
    public Client LJIILJJIL;
    public final C648500POz LJIILL;
    public final boolean LJIILLIIL;

    public final Client LIZ() {
        Client client;
        C0CBI anchorRtcManager;
        if (this.LJIILJJIL == null) {
            InterfaceC304490Bps.O3.getClass();
            InterfaceC304490Bps interfaceC304490BpsLIZ = C0C8L.LIZ();
            if (interfaceC304490BpsLIZ != null && (anchorRtcManager = interfaceC304490BpsLIZ.getAnchorRtcManager()) != null) {
                client = anchorRtcManager.getClient();
            } else {
                client = null;
            }
            this.LJIILJJIL = client;
        }
        return this.LJIILJJIL;
    }

    public final String LIZIZ(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append('_');
        sb.append(this.LIZJ);
        sb.append('_');
        sb.append(iLinkPlayerInfoBridge.getUserPosition());
        return StringBuilderCache.release(sb);
    }

    public C648480POx(IRoom room, int i, C0C8C c0c8c) {
        C648500POz c648500POz;
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZ = room;
        boolean z = false;
        this.LIZIZ = 0;
        this.LIZJ = i;
        this.LIZLLL = c0c8c;
        this.LJ = new Paint(1);
        this.LJFF = new Paint();
        this.LJI = new HashMap<>();
        this.LJII = new HashMap<>();
        this.LJIIIIZZ = new HashMap<>();
        this.LJIIIZ = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f087283);
        this.LJIIJ = 0.4d;
        this.LJIIL = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086d17);
        this.LJIILIIL = new CompositeDisposable();
        synchronized (C648500POz.LIZ) {
            if (C648500POz.LIZIZ == null) {
                C648500POz.LIZIZ = new C648500POz();
            }
            c648500POz = C648500POz.LIZIZ;
            Intrinsics.checkNotNull(c648500POz);
        }
        this.LJIILL = c648500POz;
        this.LJIILLIIL = true;
        ReadOnlyProperty readOnlyProperty = C0Q6W.LLLI;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        if (((Boolean) readOnlyProperty.getValue(null, kPropertyArr[162])).booleanValue()) {
            c648500POz.getClass();
            if (i > 0) {
                try {
                    for (String str : C0Q6W.W2) {
                        Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                        if (String.valueOf(i).equals(str)) {
                            break;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.ut.vid78", "supaumix1builay", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("supportAudioMixer", e.toString());
                }
                z = true;
            } else {
                try {
                    for (Object obj : (List) C0Q6W.V2.getValue(null, kPropertyArr[435])) {
                        Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                        if (String.valueOf(0).equals((String) obj)) {
                            break;
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.vid5.ut.vid78", "supaumix1bseive", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("supportAudioMixer", e2.toString());
                }
                z = true;
            }
        }
        this.LJIILLIIL = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02a3  */
    /* JADX WARN: Type inference failed for: r1v13, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, X.0POy] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r24, X.C0CI3 r25, X.C641740OzZ r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C648480POx.LIZLLL(com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge, X.0CI3, X.0OzZ, boolean):void");
    }

    public final void LIZJ(ILinkPlayerInfoBridge iLinkPlayerInfoBridge, C641740OzZ c641740OzZ, String str, Bitmap bitmap, boolean z) {
        Client client;
        Client client2;
        int userPosition = iLinkPlayerInfoBridge.getUserPosition();
        Client.RTCWaterMarkRegion rTCWaterMarkRegion = new Client.RTCWaterMarkRegion();
        if (c641740OzZ != null) {
            rTCWaterMarkRegion.LIZ = (float) c641740OzZ.LIZLLL;
            rTCWaterMarkRegion.LIZJ = (float) c641740OzZ.LJFF;
            rTCWaterMarkRegion.LIZIZ = (float) c641740OzZ.LJ;
            rTCWaterMarkRegion.LIZLLL = (float) c641740OzZ.LJI;
            rTCWaterMarkRegion.LJ = 0;
            rTCWaterMarkRegion.LJII = bitmap;
        }
        String strValueOf = String.valueOf(userPosition);
        if (this.LJI.containsKey(strValueOf)) {
            String str2 = this.LJI.get(strValueOf);
            if (str2 == null) {
                str2 = "";
            }
            if (!str.equals(str2)) {
                Client clientLIZ = LIZ();
                this.LJIILJJIL = clientLIZ;
                if (clientLIZ != null) {
                    clientLIZ.LJJLIIIJL(LIZIZ(iLinkPlayerInfoBridge));
                }
                if (z && (client2 = this.LJIILJJIL) != null) {
                    client2.LJJLIIIJLLLLLLLZ();
                }
            }
        }
        this.LJI.put(String.valueOf(userPosition), str);
        Client clientLIZ2 = LIZ();
        this.LJIILJJIL = clientLIZ2;
        if (clientLIZ2 != null) {
            clientLIZ2.LLJJLIIIJLLLLLLLZ(LIZIZ(iLinkPlayerInfoBridge), rTCWaterMarkRegion, System.currentTimeMillis() * 1000);
        }
        if (z && (client = this.LJIILJJIL) != null) {
            client.LJJLIIIJLLLLLLLZ();
        }
    }
}
