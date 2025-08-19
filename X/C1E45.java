package X;

import android.content.Context;
import android.content.res.AssetManager;
import android.media.AudioManager;
import android.os.Build;
import android.view.SurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.common.BPEACertAuthEntry;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.bytedance.speech.speechengine.SpeechEngineLoader;
import com.bytedance.speech.speechengine.bridge.SpeechBridge;
import com.bytedance.speech.speechengine.bridge.SpeechBridgeCallback;

/* renamed from: X.1E45, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E45 implements SpeechEngine, SpeechBridgeCallback {
    public static C20350614dJ LJIIJJI;
    public SpeechEngine.SpeechListener LIZ = null;
    public String LIZIZ = "";
    public String LIZJ = "Recorder";
    public boolean LIZLLL = true;
    public long LJ = -1;
    public Context LJFF = null;
    public boolean LJI = false;
    public int LJII = 1024;
    public boolean LJIIIIZZ = true;
    public String LJIIIZ = "";
    public final SpeechBridge LJIIJ = SpeechEngineLoader.getInstance().createBridge();

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized void setRemoteView(SurfaceView surfaceView) {
    }

    static {
        SpeechEngineLoader.getInstance().load();
    }

    public static synchronized C20350614dJ LIZLLL() {
        return LJIIJJI;
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final String getVersion() {
        return this.LJIIJ.getVersionToNative();
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized long createEngine() {
        long jCreateEngineToNative;
        destroyEngine(this.LJ);
        jCreateEngineToNative = this.LJIIJ.createEngineToNative(this);
        this.LJ = jCreateEngineToNative;
        return jCreateEngineToNative;
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized int resetEngine() {
        long j = this.LJ;
        if (j == -1) {
            return -1;
        }
        return this.LJIIJ.resetEngineToNative(j);
    }

    public final synchronized boolean LIZIZ() {
        if (!this.LIZLLL) {
            return true;
        }
        Context context = this.LJFF;
        if (context != null) {
            if (context.checkCallingOrSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                return false;
            }
            if (((AudioManager) this.LJFF.getSystemService("audio")).getMode() != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized void destroyEngine() {
        long j = this.LJ;
        if (j == -1) {
            return;
        }
        this.LJIIJ.destroyEngineToNative(j);
        this.LJ = -1L;
        C20350614dJ c20350614dJ = LJIIJJI;
        if (c20350614dJ != null) {
            c20350614dJ.LIZ(-1, 0, this.LIZIZ, "");
        }
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized int initEngine() {
        AssetManager assets;
        int i;
        if (this.LJ == -1) {
            return -1;
        }
        if (this.LJI) {
            assets = this.LJFF.getResources().getAssets();
        } else {
            assets = null;
        }
        if (this.LJII == 8192 && this.LJIIIIZZ) {
            setOptionInt("tts_with_frontend", 1);
            setOptionString("tts_frontend_type", "tnSimple");
        }
        Context context = this.LJFF;
        if (context != null) {
            setOptionString("tracking_data_path", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getPath());
            setOptionString("settings_file_dir", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LJFF).getPath());
        }
        int i2 = this.LJII;
        if (i2 != 1024 && i2 != 16384 && this.LJIIIZ == "late_bind" && (i = Build.VERSION.SDK_INT) >= 26 && i < 29) {
            this.LJFF.checkCallingOrSelfPermission("android.permission.READ_PHONE_STATE");
        }
        int iInitEngineToNative = this.LJIIJ.initEngineToNative(this.LJ, assets);
        if (iInitEngineToNative == 0) {
            setOptionString("device_info", C440500H8z.LIZ);
        }
        C20350614dJ c20350614dJ = LJIIJJI;
        if (c20350614dJ != null) {
            c20350614dJ.LIZ(0, iInitEngineToNative, this.LIZIZ, "");
        }
        return iInitEngineToNative;
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final String getVersion(long j) {
        return getVersion();
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized void setContext(Context context) {
        this.LJFF = context;
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized void setListener(SpeechEngine.SpeechListener speechListener) {
        this.LIZ = speechListener;
    }

    public static synchronized void LIZ(C20350614dJ c20350614dJ) {
        LJIIJJI = c20350614dJ;
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized void destroyEngine(long j) {
        destroyEngine();
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized int initEngine(long j) {
        return initEngine();
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized int resetEngine(long j) {
        return resetEngine();
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized boolean isEngineSupported(String str) {
        return SpeechEngineLoader.getInstance().createBridge().isEngineSupportedToNative(str);
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized String fetchResult(int i) {
        long j = this.LJ;
        if (j == -1) {
            return "{\"err_code\":-1}";
        }
        return this.LJIIJ.fetchStringResultToNative(j, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean LIZJ(int i) {
        if (!this.LIZJ.equals("Recorder")) {
            return false;
        }
        String str = this.LIZIZ;
        str.getClass();
        switch (str.hashCode()) {
            case -1511396501:
                if (str.equals("voiceclone")) {
                    if (i == 2011 || i == 2012) {
                    }
                }
                break;
            case -1332085432:
                if (!str.equals("dialog")) {
                }
                if (i == 1000) {
                }
                break;
            case -1018583194:
                if (!str.equals("voiceconv")) {
                }
                if (i == 1000) {
                }
                break;
            case -799233858:
                if (!str.equals("recorder")) {
                }
                if (i == 1000) {
                }
                break;
            case 3124:
                if (!str.equals("au")) {
                }
                if (i == 1000) {
                }
                break;
            case 96896:
                if (!str.equals("asr")) {
                }
                if (i == 1000) {
                }
                break;
            case 3046114:
                if (!str.equals("capt")) {
                }
                if (i == 1000) {
                }
                break;
            case 1331753737:
                if (!str.equals("fulllink")) {
                }
                if (i == 1000) {
                }
                break;
        }
        return false;
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized int fetchResult(long j, byte[] bArr) {
        if (this.LIZIZ.equals("afp")) {
            return fetchResult(1200, bArr);
        }
        return -1800;
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized void setOptionDouble(String str, double d) {
        long j = this.LJ;
        if (j == -1) {
            return;
        }
        if (str == null) {
            return;
        }
        this.LJIIJ.setOptionDoubleToNative(j, str, d);
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized int feedAudio(byte[] bArr, int i) {
        if (this.LJ == -1) {
            return -1;
        }
        if (this.LIZIZ.equals("afp")) {
            return this.LJIIJ.processAudioToNative(this.LJ, bArr, i, true);
        }
        return this.LJIIJ.feedAudioToNative(this.LJ, bArr, i);
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized int sendDirective(int i, String str) {
        int iSendDirectiveToNative;
        if (this.LJ == -1) {
            return -1;
        }
        if (LIZJ(i) && !LIZIZ()) {
            iSendDirectiveToNative = -700;
        } else {
            iSendDirectiveToNative = this.LJIIJ.sendDirectiveToNative(this.LJ, i, str);
        }
        C20350614dJ c20350614dJ = LJIIJJI;
        if (c20350614dJ != null) {
            c20350614dJ.LIZ(i, iSendDirectiveToNative, this.LIZIZ, str);
        }
        return iSendDirectiveToNative;
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized void setOptionBoolean(String str, boolean z) {
        if (this.LJ == -1) {
            return;
        }
        if (str == null) {
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 941586385) {
            if (iHashCode == 1724100682 && str.equals("enable_check_record_permission")) {
                this.LIZLLL = z;
            }
        } else if (str.equals("tts_enable_player")) {
            this.LJIIIIZZ = z;
        }
        this.LJIIJ.setOptionBooleanToNative(this.LJ, str, z);
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized void setOptionInt(String str, int i) {
        if (this.LJ == -1) {
            return;
        }
        if (str == null) {
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1782938240) {
            if (iHashCode == 1524111045 && str.equals("tts_work_mode")) {
                this.LJII = i;
            }
        } else if (str.equals("recorder_preset")) {
        }
        this.LJIIJ.setOptionIntToNative(this.LJ, str, i);
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized int fetchResult(int i, byte[] bArr) {
        long j = this.LJ;
        if (j == -1) {
            return -1;
        }
        return this.LJIIJ.fetchResultToNative(j, i, bArr);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized void setOptionString(String str, String str2) {
        if (this.LJ == -1) {
            return;
        }
        if (str != null && str2 != null) {
            switch (str.hashCode()) {
                case -1875173788:
                    if (str.equals("authenticate_type")) {
                        this.LJIIIZ = str2;
                        break;
                    }
                    break;
                case -1288521830:
                    if (str.equals("tts_off_resource_path")) {
                        this.LJI = str2.startsWith("android_asset://");
                        break;
                    }
                    break;
                case -1269912457:
                    if (str.equals("aed_resource_path")) {
                        this.LJI = str2.startsWith("android_asset://");
                        break;
                    }
                    break;
                case -1174706902:
                    if (str.equals("recorder_data_source_type")) {
                        this.LIZJ = str2;
                        break;
                    }
                    break;
                case 1700942440:
                    if (str.equals("engine_name")) {
                        this.LIZIZ = str2;
                        break;
                    }
                    break;
            }
            this.LJIIJ.setOptionStringToNative(this.LJ, str, str2);
        }
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized int feedAudio(long j, byte[] bArr, int i) {
        return feedAudio(bArr, i);
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized int sendDirective(long j, int i, String str) {
        return sendDirective(i, str);
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized void setOptionBoolean(long j, String str, boolean z) {
        setOptionBoolean(str, z);
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized void setOptionInt(long j, String str, int i) {
        setOptionInt(str, i);
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized void setOptionString(long j, String str, String str2) {
        setOptionString(str, str2);
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized int processAudio(byte[] bArr, int i, boolean z) {
        long j = this.LJ;
        if (j == -1) {
            return -1;
        }
        return this.LJIIJ.processAudioToNative(j, bArr, i, z);
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized int sendDirective(int i, String str, Cert cert) {
        int iSendDirectiveToNative;
        if (this.LJ == -1) {
            return -1;
        }
        if (LIZJ(i) && !LIZIZ()) {
            iSendDirectiveToNative = -700;
        } else {
            String str2 = "sendDirective";
            try {
                if (LIZJ(i)) {
                    str2 = "sendDirectiveStartCapture";
                } else if (i == 2001 || i == 1001 || i == 1100) {
                    str2 = "sendDirectiveStopCapture";
                }
                BPEACertAuthEntry.checkSDKCert(cert, new String[]{"audio"}, "SpeechSDK", str2);
                if (str == null) {
                    str = "";
                }
                iSendDirectiveToNative = this.LJIIJ.sendDirectiveToNative(this.LJ, i, str);
            } catch (BPEAException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                iSendDirectiveToNative = -710;
            }
        }
        C20350614dJ c20350614dJ = LJIIJJI;
        if (c20350614dJ != null) {
            c20350614dJ.LIZ(i, iSendDirectiveToNative, this.LIZIZ, str);
        }
        return iSendDirectiveToNative;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0194 A[Catch: JSONException -> 0x013c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {JSONException -> 0x013c, blocks: (B:72:0x00e1, B:74:0x00eb, B:94:0x0136, B:131:0x0194, B:85:0x0109, B:93:0x012f, B:88:0x0117, B:91:0x0124, B:92:0x012c), top: B:140:0x00e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012c A[Catch: JSONException -> 0x013c, TryCatch #0 {JSONException -> 0x013c, blocks: (B:72:0x00e1, B:74:0x00eb, B:94:0x0136, B:131:0x0194, B:85:0x0109, B:93:0x012f, B:88:0x0117, B:91:0x0124, B:92:0x012c), top: B:140:0x00e1 }] */
    @Override // com.bytedance.speech.speechengine.bridge.SpeechBridgeCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSpeechMessage(int r19, byte[] r20, int r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1E45.onSpeechMessage(int, byte[], int):void");
    }

    @Override // com.bytedance.speech.speechengine.SpeechEngine
    public final synchronized int sendDirective(long j, int i, String str, Cert cert) {
        return sendDirective(i, str, cert);
    }
}
