package X;

import Y.ARunnableS376S0100000_40;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ServiceManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.13oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20165713oa implements IInterface {
    public static C20165713oa h;
    public IBinder a;
    public String b;
    public BinderC20166013od c;
    public final Map<String, String> d = new HashMap();
    public final Map<String, String> e = new HashMap();
    public final C20165813ob f = new IBinder.DeathRecipient() { // from class: X.13ob
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            this.a.a.unlinkToDeath(this, 0);
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "ILibraSdk$Proxy$LibraDeathRecipient_binderDied");
            transmitHandler.postDelayed(this.a.g, 1000L);
        }
    };
    public final ARunnableS376S0100000_40 g = new ARunnableS376S0100000_40(this, 37);

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }

    public static C20165713oa LLJJ() {
        C20165713oa c20165713oa;
        IBinder iBinderCheckService;
        synchronized ("metric_sdk_server") {
            if (h == null && (iBinderCheckService = ServiceManager.checkService("metric_sdk_server")) != null) {
                h = new C20165713oa(iBinderCheckService);
            }
            c20165713oa = h;
        }
        return c20165713oa;
    }

    public final int LLJJIII() {
        int iLLJJIII;
        if (((HashMap) this.e).containsKey("getShellTemp")) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                try {
                    parcelObtain.writeString("getShellTemp");
                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    iLLJJIII = parcelObtain2.readInt();
                } catch (RemoteException unused) {
                    if (LLJJIJIIJIL()) {
                        iLLJJIII = LLJJIII();
                    }
                    return -2740;
                } catch (Exception unused2) {
                    return -2740;
                }
                return iLLJJIII;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
        return -2740;
    }

    public final boolean LLJJIJIIJIL() {
        String[] strArr;
        IBinder iBinderCheckService = ServiceManager.checkService("metric_sdk_server");
        if (iBinderCheckService != null) {
            this.a = iBinderCheckService;
            if (LLJJI(this.b) && (strArr = (String[]) ((HashMap) this.c.a).keySet().toArray(new String[0])) != null && strArr.length > 0) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeStrongBinder(this.c);
                    parcelObtain.writeStringArray(strArr);
                    this.a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.readString();
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                    return true;
                } catch (Exception unused) {
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    parcelObtain2.recycle();
                    throw th;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.13ob] */
    public C20165713oa(IBinder iBinder) {
        this.a = iBinder;
    }

    public final boolean LLJJI(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeString(str);
            this.a.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            boolean z = parcelObtain2.readBoolean();
            if (z) {
                this.b = str;
                this.a.linkToDeath(this.f, 0);
                String[] strArrCreateStringArray = parcelObtain2.createStringArray();
                if (strArrCreateStringArray != null && strArrCreateStringArray.length > 0) {
                    for (String str2 : strArrCreateStringArray) {
                        ((HashMap) this.e).put(str2, str2);
                    }
                }
                String[] strArrCreateStringArray2 = parcelObtain2.createStringArray();
                if (strArrCreateStringArray2 != null && strArrCreateStringArray2.length > 0) {
                    for (String str3 : strArrCreateStringArray2) {
                        ((HashMap) this.d).put(str3, str3);
                    }
                }
            }
            return z;
        } catch (RemoteException unused) {
            LLJJIJIIJIL();
            return false;
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> LLJJIJI(java.util.List<java.lang.String> r10, X.InterfaceC20165913oc r11) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20165713oa.LLJJIJI(java.util.List, X.13oc):java.util.List");
    }
}
