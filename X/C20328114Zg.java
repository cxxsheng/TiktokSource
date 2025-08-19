package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.interfaze.ISyncClient;
import com.bytedance.sync.interfaze.OnDataUpdateListener;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest.IMPicInlineSdkPayload;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.14Zg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20328114Zg implements OnDataUpdateListener {
    public static final C20312814Tj e = new C14T7<C20328114Zg>() { // from class: X.14Tj
        @Override // X.C14T7
        public final C20328114Zg LIZ(Object[] objArr) {
            return new C20328114Zg((Context) objArr[0]);
        }
    };
    public final Context a;
    public final C20328214Zh b = new C14T7<InterfaceC20329814Zx>() { // from class: X.14Zh
        @Override // X.C14T7
        public final InterfaceC20329814Zx LIZ(Object[] objArr) {
            String string;
            InterfaceC20329814Zx interfaceC20329814Zx = new InterfaceC20329814Zx() { // from class: X.14a5

                @SerializedName("version")
                public int LIZ;

                @SerializedName("channel")
                public int LIZIZ;

                @SerializedName("switch_sync_poll")
                public boolean LJIILJJIL;

                @SerializedName("enable_reconnect_poll")
                public boolean LJIILL;

                @SerializedName(SyncSampleEntry.TYPE)
                public int LIZJ = 60;

                @SerializedName("poll")
                public int LIZLLL = 600;

                @SerializedName("background_sync")
                public int LJ = 300;

                @SerializedName("background_poll")
                public int LJFF = 1200;

                @SerializedName("report_size_limit")
                public int LJI = IMPicInlineSdkPayload.DEFAULT;

                @SerializedName("submit_size_limit")
                public int LJII = 51200;

                @SerializedName("db_store_size_limit")
                public int LJIIIIZZ = 51200;

                @SerializedName("event_change_interval")
                public int LJIIIZ = 5;

                @SerializedName("is_compress")
                public int LJIIJ = 1;

                @SerializedName("history_size_limit")
                public int LJIIJJI = 10;

                @SerializedName("poll_interval_limit")
                public int LJIIL = 5000;

                @SerializedName("poll_try")
                public int LJIILIIL = 1;

                @SerializedName("reconnect_poll_interval")
                public int LJIILLIIL = 3;

                @SerializedName("enable_batch_ack")
                public boolean LJIIZILJ = true;

                @SerializedName("batch_ack_interval")
                public int LJIJ = 5;

                @SerializedName("batch_ack_count")
                public int LJIJI = 10;

                @Override // X.InterfaceC20329814Zx
                public final long LIZLLL() {
                    return this.LJIIIZ;
                }

                @Override // X.InterfaceC20329814Zx
                public final int LIZ() {
                    return this.LJIIJJI;
                }

                @Override // X.InterfaceC20329814Zx
                public final int LIZIZ() {
                    return this.LJI;
                }

                @Override // X.InterfaceC20329814Zx
                public final boolean LJ() {
                    return this.LJIIZILJ;
                }

                @Override // X.InterfaceC20329814Zx
                public final boolean LJI() {
                    return this.LJIILL;
                }

                @Override // X.InterfaceC20329814Zx
                public final int LJII() {
                    return this.LJII;
                }

                @Override // X.InterfaceC20329814Zx
                public final int LJIIIZ() {
                    return this.LJFF;
                }

                @Override // X.InterfaceC20329814Zx
                public final int LJIIJ() {
                    return this.LJIIIIZZ;
                }

                @Override // X.InterfaceC20329814Zx
                public final int LJIIJJI() {
                    return this.LJ;
                }

                @Override // X.InterfaceC20329814Zx
                public final int LJIIL() {
                    return this.LJIILLIIL;
                }

                @Override // X.InterfaceC20329814Zx
                public final int poll() {
                    return this.LIZLLL;
                }

                @Override // X.InterfaceC20329814Zx
                public final int sync() {
                    return this.LIZJ;
                }

                @Override // X.InterfaceC20329814Zx
                public final boolean LIZJ() {
                    if (this.LIZIZ == 0) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC20329814Zx
                public final int LJFF() {
                    int i = this.LJIJI;
                    if (i <= 0) {
                        return 1;
                    }
                    return i;
                }

                @Override // X.InterfaceC20329814Zx
                public final int LJIIIIZZ() {
                    int i = this.LJIJ;
                    if (i <= 0) {
                        return 5;
                    }
                    return i;
                }

                @Override // X.InterfaceC20329814Zx
                public final boolean enableCompress() {
                    if (this.LJIIJ > 0) {
                        return true;
                    }
                    return false;
                }
            };
            try {
                SharedPreferences sharedPreferencesLIZIZ = LIZIZ(new Object[0]);
                if (sharedPreferencesLIZIZ != null && (string = sharedPreferencesLIZIZ.getString("server_settings", null)) != null) {
                    InterfaceC20329814Zx interfaceC20329814Zx2 = (InterfaceC20329814Zx) new Gson().fromJson(string, C20330614a5.class);
                    if (interfaceC20329814Zx2 != null) {
                        return interfaceC20329814Zx2;
                    }
                }
                return interfaceC20329814Zx;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sy.set1.SyncSettings$SettingSingleTon", "c", "java/lang/Throwable", ProfileManager.VERSION);
                C20332614aP.LIZIZ("create settings err: " + th);
                return interfaceC20329814Zx;
            }
        }
    };
    public final C20328014Zf c;
    public final List<OnDataUpdateListener> d;

    public final InterfaceC20329814Zx LIZIZ() {
        return LIZIZ(new Object[0]);
    }

    public final boolean LIZ() {
        SharedPreferences sharedPreferencesLIZIZ = LIZIZ(new Object[0]);
        if (sharedPreferencesLIZIZ == null) {
            return true;
        }
        return sharedPreferencesLIZIZ.getBoolean("sync_enable", true);
    }

    public static C20328114Zg LIZJ(Context context) {
        return e.LIZIZ(context);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.14Zh] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.14T7, X.14Zf] */
    public C20328114Zg(Context context) {
        ?? r1 = new C14T7<SharedPreferences>() { // from class: X.14Zf
            @Override // X.C14T7
            public final SharedPreferences LIZ(Object[] objArr) {
                try {
                    return KevaSpAopHook.getSharedPreferences(this.LIZIZ.a, "byte_sync_settings", 0);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sy.set1.SyncSettings$2", "c", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return null;
                }
            }
        };
        this.c = r1;
        this.d = new ArrayList();
        this.a = context;
        r1.LIZIZ(new Object[0]);
    }

    public final void LIZLLL(boolean z) {
        SharedPreferences sharedPreferencesLIZIZ = LIZIZ(new Object[0]);
        if (sharedPreferencesLIZIZ != null) {
            sharedPreferencesLIZIZ.edit().putBoolean("sync_enable", z).commit();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sp is null when set enable ");
        sb.append(z);
        C20332614aP.LIZIZ(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
    public final void onDataUpdate(ISyncClient.Data data) {
        String str = null;
        try {
            byte[] bArr = data.data;
            if (bArr == null) {
                C20329214Zr.LIZJ().LIZIZ(null, "data is null");
                return;
            }
            String str2 = new String(bArr);
            try {
                new JSONObject(str2);
                C20332614aP.LIZ("update local settings : ".concat(str2));
                SharedPreferences sharedPreferencesLIZIZ = LIZIZ(new Object[0]);
                if (sharedPreferencesLIZIZ != null) {
                    sharedPreferencesLIZIZ.edit().putString("server_settings", str2).apply();
                }
                synchronized (this.d) {
                    int size = ((ArrayList) this.d).size();
                    OnDataUpdateListener[] onDataUpdateListenerArr = new OnDataUpdateListener[size];
                    ((ArrayList) this.d).toArray(onDataUpdateListenerArr);
                    for (int i = 0; i < size; i++) {
                        onDataUpdateListenerArr[i].onDataUpdate(data);
                    }
                }
            } catch (Exception e2) {
                e = e2;
                str = str2;
                CatcherTrace.reportThrowable(e, "c.b.sy.set1.SyncSettings", "odu", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                C20329214Zr.LIZJ().LIZIZ(str, Log.getStackTraceString(e));
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
