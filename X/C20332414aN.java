package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.Configuration;
import com.bytedance.sync.v4.protocal.Bucket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14aN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20332414aN {
    public final Context LIZ;
    public final C14ZJ LIZIZ;
    public final String LIZJ;
    public final AtomicBoolean LIZLLL;
    public final C20331314aC LJ;

    public C20332414aN(Context context, Configuration configuration, C14ZJ businessMgr) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(businessMgr, "businessMgr");
        this.LIZ = context;
        this.LIZIZ = businessMgr;
        this.LIZJ = "[BusinessMsgSenderV4] ";
        this.LIZLLL = new AtomicBoolean(true);
        this.LJ = new C20331314aC();
    }

    public final void LIZ(Bucket bucket, C20328414Zj c20328414Zj, C20334314ag c20334314ag) {
        List<? extends C20334714ak> listLJJIZ;
        boolean z;
        Object[] array;
        if (c20334314ag == null) {
            return;
        }
        InterfaceC20333014aT interfaceC20333014aT = (InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class);
        InterfaceC20333014aT interfaceC20333014aT2 = (InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class);
        try {
            if (bucket == Bucket.Device) {
                String str = c20328414Zj.LIZ;
                Intrinsics.checkNotNullExpressionValue(str, "deviceInfo.did");
                listLJJIZ = interfaceC20333014aT2.LJJJLIIL(bucket, str);
            } else {
                String uid = c20328414Zj.LIZIZ;
                String str2 = c20328414Zj.LIZ;
                Intrinsics.checkNotNullExpressionValue(str2, "deviceInfo.did");
                Intrinsics.checkNotNullExpressionValue(uid, "uid");
                listLJJIZ = interfaceC20333014aT2.LJJIZ(bucket, str2, uid);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.v4.upstream.BusinessMsgSenderV4", "bindCursor", "java/lang/Exception", ProfileManager.VERSION);
            C20329214Zr.LIZJ().ensureNotReachHere(e, "execute sql failed when queryUploadMsgByDeviceInfo");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (listLJJIZ != null && !listLJJIZ.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            boolean z2 = false;
            for (C20334714ak c20334714ak : listLJJIZ) {
                C14ZI c14zi = (C14ZI) ((ConcurrentHashMap) this.LIZIZ.b).get(Long.valueOf(c20334714ak.LIZJ));
                synchronized (c14zi.LIZLLL) {
                    if (((ArrayList) c14zi.LIZLLL).size() > 0) {
                        array = ((ArrayList) c14zi.LIZLLL).toArray();
                    } else {
                        array = null;
                    }
                }
                if (array != null) {
                    for (Object obj : array) {
                        if (obj != null) {
                            Intrinsics.checkNotNullExpressionValue(c20334714ak.LJII, "updateItem.data");
                            if (!((C14ZU) obj).LIZ() && !z2) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.sync.interfaze.ISendInterceptor");
                        }
                    }
                }
                if (z2) {
                    arrayList2.add(c20334714ak);
                } else {
                    arrayList.add(c20334714ak);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C20334714ak c20334714ak2 = (C20334714ak) it.next();
                c20334714ak2.LIZIZ = c20334314ag.LIZ;
                long j = c20334314ag.LJI + 1;
                c20334314ag.LJI = j;
                c20334714ak2.LJI = j;
                c20334714ak2.LJFF = c20334314ag.LJ;
            }
            if (interfaceC20333014aT2.LJJL(listLJJIZ, c20334314ag, arrayList2)) {
                C20332614aP.LIZJ(Intrinsics.stringPlus(this.LIZJ, "save distributed payload to db success"));
            }
            C20332614aP.LIZIZ(Intrinsics.stringPlus(this.LIZJ, "save distributed payload to db failed"));
            return;
        }
        try {
            String str3 = c20334314ag.LIZ;
            Intrinsics.checkNotNullExpressionValue(str3, "syncCursor.syncId");
            List listLJJIIJZLJL = interfaceC20333014aT.LJJIIJZLJL(str3);
            if (listLJJIIJZLJL != null && !listLJJIIJZLJL.isEmpty()) {
                String str4 = c20334314ag.LIZ;
                Intrinsics.checkNotNullExpressionValue(str4, "syncCursor.syncId");
                ArrayList arrayList3 = new ArrayList();
                InterfaceC20329814Zx interfaceC20329814ZxLIZIZ = C20328114Zg.LIZJ(this.LIZ).LIZIZ();
                int length = 0;
                while (true) {
                    if (!listLJJIIJZLJL.isEmpty()) {
                        z = false;
                        if (((C20334714ak) listLJJIIJZLJL.get(0)).LJII.length + length <= interfaceC20329814ZxLIZIZ.LIZIZ()) {
                            C20334714ak c20334714ak3 = (C20334714ak) listLJJIIJZLJL.remove(0);
                            arrayList3.add(c20334714ak3);
                            length += c20334714ak3.LJII.length;
                        } else if (arrayList3.isEmpty()) {
                            arrayList3.add(listLJJIIJZLJL.remove(0));
                            z = true;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!arrayList3.isEmpty()) {
                    ((InterfaceC20315814Un) C0HKM.LIZ(InterfaceC20315814Un.class)).LJIJJ(str4, arrayList3, z);
                    return;
                } else {
                    C20332614aP.LIZIZ(Intrinsics.stringPlus(this.LIZJ, "dataList is empty when send payload,maybe the first size too large or original data is empty"));
                    return;
                }
            }
            C20332614aP.LIZJ(this.LIZJ + "local db is empty, not upload " + bucket);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.sy.v4.upstream.BusinessMsgSenderV4", "uploadWithBucket", "java/lang/Exception", ProfileManager.VERSION);
            C20329214Zr.LIZJ().ensureNotReachHere(e2, "execute sql failed when queryDistributeMsgs");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }
}
