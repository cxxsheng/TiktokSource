package X;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Objects;

/* renamed from: X.1DiJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2267481DiJ {
    public static C2267481DiJ LJFF;
    public InterfaceC2267351Di6 LIZIZ;
    public C0IU7 LIZJ;
    public boolean LIZ = false;
    public final ServiceConnectionC2267411DiC LIZLLL = new ServiceConnection() { // from class: X.1DiC
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onBindingDied(ComponentName componentName) {
            this.a.LIZIZ = null;
        }

        @Override // android.content.ServiceConnection
        public final void onNullBinding(ComponentName componentName) {
            this.a.LIZIZ = null;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            this.a.LIZIZ = null;
        }

        public final void LIZ(IBinder iBinder) {
            C0IU7 c0iu7;
            InterfaceC2267351Di6 interfaceC2267351Di6;
            C2267481DiJ c2267481DiJ = this.a;
            InterfaceC2267351Di6 interfaceC2267351Di62 = null;
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.xiaomi.mirror.ISynergyService");
                if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC2267351Di6)) {
                    interfaceC2267351Di62 = (InterfaceC2267351Di6) iInterfaceQueryLocalInterface;
                } else {
                    interfaceC2267351Di62 = new InterfaceC2267351Di6(iBinder) { // from class: X.1Di4
                        public final IBinder a;

                        {
                            this.a = iBinder;
                        }

                        @Override // X.InterfaceC2267351Di6
                        public final void LJIIIIZZ(Bundle bundle) {
                            Parcel parcelObtain = Parcel.obtain();
                            Parcel parcelObtain2 = Parcel.obtain();
                            try {
                                parcelObtain.writeInterfaceToken("com.xiaomi.mirror.ISynergyService");
                                parcelObtain.writeInt(1);
                                bundle.writeToParcel(parcelObtain, 0);
                                this.a.transact(4, parcelObtain, parcelObtain2, 0);
                                parcelObtain2.readException();
                            } finally {
                                parcelObtain2.recycle();
                                parcelObtain.recycle();
                            }
                        }

                        @Override // X.InterfaceC2267351Di6
                        public final void LJIIIZ(Bundle bundle) {
                            Parcel parcelObtain = Parcel.obtain();
                            Parcel parcelObtain2 = Parcel.obtain();
                            try {
                                parcelObtain.writeInterfaceToken("com.xiaomi.mirror.ISynergyService");
                                parcelObtain.writeInt(1);
                                bundle.writeToParcel(parcelObtain, 0);
                                this.a.transact(3, parcelObtain, parcelObtain2, 0);
                                parcelObtain2.readException();
                            } finally {
                                parcelObtain2.recycle();
                                parcelObtain.recycle();
                            }
                        }

                        @Override // X.InterfaceC2267351Di6
                        public final void LJJIII(String str, BinderC2267441DiF binderC2267441DiF) {
                            Parcel parcelObtain = Parcel.obtain();
                            Parcel parcelObtain2 = Parcel.obtain();
                            try {
                                parcelObtain.writeInterfaceToken("com.xiaomi.mirror.ISynergyService");
                                parcelObtain.writeString(str);
                                if (binderC2267441DiF == null) {
                                    binderC2267441DiF = null;
                                }
                                parcelObtain.writeStrongBinder(binderC2267441DiF);
                                this.a.transact(2, parcelObtain, parcelObtain2, 0);
                                parcelObtain2.readException();
                            } finally {
                                parcelObtain2.recycle();
                                parcelObtain.recycle();
                            }
                        }

                        @Override // X.InterfaceC2267351Di6
                        public final void LL(Bundle bundle) {
                            Parcel parcelObtain = Parcel.obtain();
                            Parcel parcelObtain2 = Parcel.obtain();
                            try {
                                parcelObtain.writeInterfaceToken("com.xiaomi.mirror.ISynergyService");
                                parcelObtain.writeInt(1);
                                bundle.writeToParcel(parcelObtain, 0);
                                this.a.transact(5, parcelObtain, parcelObtain2, 0);
                                parcelObtain2.readException();
                            } finally {
                                parcelObtain2.recycle();
                                parcelObtain.recycle();
                            }
                        }

                        @Override // android.os.IInterface
                        public final IBinder asBinder() {
                            return this.a;
                        }
                    };
                }
            }
            c2267481DiJ.LIZIZ = interfaceC2267351Di62;
            Objects.toString(this.a.LIZIZ);
            Objects.toString(this.a.LIZJ);
            C2267481DiJ c2267481DiJ2 = this.a;
            if (c2267481DiJ2.LIZIZ != null && (c0iu7 = c2267481DiJ2.LIZJ) != null) {
                C2267431DiE c2267431DiE = ((C2267421DiD) c0iu7).LIZ;
                c2267431DiE.getClass();
                C2267481DiJ c2267481DiJLIZ = C2267481DiJ.LIZ();
                if (c2267481DiJLIZ.LIZ && (interfaceC2267351Di6 = c2267481DiJLIZ.LIZIZ) != null) {
                    try {
                        interfaceC2267351Di6.LJJIII(c2267431DiE.LIZ, c2267431DiE.LIZJ);
                    } catch (RemoteException e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
    };
    public final C0IU6 LJ = new BroadcastReceiver() { // from class: X.0IU6
        public AsyncContext _async_context;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public final void LIZ(Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            if ("miui.intent.action.MIRROR_STATE_CHANGED".equals(intent.getAction()) && intent.getBooleanExtra("connect_state", false)) {
                C2267481DiJ c2267481DiJ = this.LIZ;
                if (c2267481DiJ.LIZ && c2267481DiJ.LIZIZ == null) {
                    c2267481DiJ.LIZIZ(context, c2267481DiJ.LIZJ);
                }
            }
        }
    };

    public static C2267481DiJ LIZ() {
        C2267481DiJ c2267481DiJ;
        C2267481DiJ c2267481DiJ2 = LJFF;
        if (c2267481DiJ2 != null) {
            return c2267481DiJ2;
        }
        synchronized (C2267481DiJ.class) {
            c2267481DiJ = new C2267481DiJ();
            LJFF = c2267481DiJ;
        }
        return c2267481DiJ;
    }

    public final void LIZIZ(Context context, C0IU7 c0iu7) {
        ServiceInfo serviceInfo;
        ApplicationInfo applicationInfo;
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.mirror.ACTION_SYNERGY_SERVICE");
        intent.setPackage("com.xiaomi.mirror");
        ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        if (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null || (applicationInfo = serviceInfo.applicationInfo) == null || applicationInfo.uid != 1000) {
            return;
        }
        this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context, intent, this.LIZLLL, 1);
        this.LIZJ = c0iu7;
    }
}
