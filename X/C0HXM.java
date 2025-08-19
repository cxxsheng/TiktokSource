package X;

import android.content.Context;
import android.content.pm.ServiceInfo;
import android.media.midi.MidiDeviceInfo;
import android.media.midi.MidiManager;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ServiceManager;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HXM, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HXM {
    public static volatile C0HXM LIZJ;
    public IBinder LIZ;
    public MidiManager LIZIZ;

    public final void LIZIZ(Context context) {
        if (this.LIZ != null && this.LIZIZ != null) {
            return;
        }
        this.LIZ = ServiceManager.getService("midi");
        this.LIZIZ = (MidiManager) context.getSystemService("midi");
    }

    public final MidiDeviceInfo LIZ(String str, String str2) {
        MidiDeviceInfo[] devices;
        MidiDeviceInfo midiDeviceInfo = null;
        try {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("android.media.midi.IMidiManager");
                parcelObtain.writeString(str);
                parcelObtain.writeString(str2);
                this.LIZ.transact(10, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                MidiDeviceInfo midiDeviceInfo2 = (MidiDeviceInfo) parcelObtain2.readTypedObject(MidiDeviceInfo.CREATOR);
                try {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    midiDeviceInfo = midiDeviceInfo2;
                } catch (Throwable th) {
                    th = th;
                    midiDeviceInfo = midiDeviceInfo2;
                    CatcherTrace.reportThrowable(th, "c.b.all.h.MdWakeupHelper", "getServiceDeviceInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[getServiceDeviceInfo]exception:");
                    sb.append(th.getLocalizedMessage());
                    C0HTH.LIZIZ("MdDepthsHelper", StringBuilderCache.release(sb));
                    return midiDeviceInfo;
                }
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.all.h.MdWakeupHelper", "getServiceDeviceInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[getServiceDeviceInfo]exception:");
                    sb2.append(th2.getLocalizedMessage());
                    C0HTH.LIZIZ("MdDepthsHelper", StringBuilderCache.release(sb2));
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th3) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th3;
                }
            }
            if (midiDeviceInfo == null && (devices = this.LIZIZ.getDevices()) != null) {
                for (MidiDeviceInfo midiDeviceInfo3 : devices) {
                    ServiceInfo serviceInfo = (ServiceInfo) midiDeviceInfo3.getProperties().get("service_info");
                    if (serviceInfo != null && TextUtils.equals(serviceInfo.name, str2) && TextUtils.equals(serviceInfo.packageName, str)) {
                        midiDeviceInfo = midiDeviceInfo3;
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            CatcherTrace.reportThrowable(th, "c.b.all.h.MdWakeupHelper", "getServiceDeviceInfo", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[getServiceDeviceInfo]exception:");
            sb3.append(th.getLocalizedMessage());
            C0HTH.LIZIZ("MdDepthsHelper", StringBuilderCache.release(sb3));
            return midiDeviceInfo;
        }
        return midiDeviceInfo;
    }
}
