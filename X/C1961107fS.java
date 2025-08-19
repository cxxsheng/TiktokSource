package X;

import Y.ARunnableS342S0100000_3;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.record.ILiveRecordController;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import org.json.JSONException;

/* renamed from: X.07fS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1961107fS implements ILiveRecordController.IRecorderListener {
    public final /* synthetic */ ViewOnClickListenerC1960807fP a;

    @Override // com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
    public final void onRecorderStarted() {
        ALogger.d("LiveRecordWidget", "record started");
        ILiveRecordController.IRecorderListener iRecorderListener = this.a.n;
        if (iRecorderListener != null) {
            iRecorderListener.onRecorderStarted();
        }
        this.a.f.post(new ARunnableS342S0100000_3(this, 35));
    }

    @Override // com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
    public final void onStartRecorder() throws JSONException {
        ALogger.d("LiveRecordWidget", "start record");
        ILiveRecordController.IRecorderListener iRecorderListener = this.a.n;
        if (iRecorderListener != null) {
            iRecorderListener.onStartRecorder();
        }
        this.a.getClass();
        ViewOnClickListenerC1960807fP.Kg(true);
    }

    public C1961107fS(ViewOnClickListenerC1960807fP viewOnClickListenerC1960807fP) {
        this.a = viewOnClickListenerC1960807fP;
    }

    @Override // com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
    public final void onRecorderStoped(String str) throws JSONException {
        ALogger.d("LiveRecordWidget", "record stoped");
        C1713006gX.LIZLLL().LJ().LJI(str);
        ILiveRecordController.IRecorderListener iRecorderListener = this.a.n;
        if (iRecorderListener != null) {
            iRecorderListener.onRecorderStoped(str);
        }
        this.a.getClass();
        ViewOnClickListenerC1960807fP.Kg(false);
    }

    @Override // com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
    public final void onRecorderError(final int i, Exception exc) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recorderError     errorCode：");
        sb.append(i);
        sb.append("，e：");
        sb.append(exc.toString());
        ALogger.e("LiveRecordWidget", StringBuilderCache.release(sb));
        this.a.f.post(new Runnable() { // from class: X.07fT
            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                C1961107fS c1961107fS = this.a;
                int i2 = i;
                c1961107fS.getClass();
                C1713006gX.LIZLLL().LJ().LIZIZ(ILiveRecordService.RecordStatus.FINISH);
                if (c1961107fS.a.isViewValid()) {
                    if (i2 == -4) {
                        ToastUtil.centerToast(R.string.__res_0x7f11a450);
                    } else {
                        ToastUtil.centerToast(R.string.__res_0x7f11a451);
                    }
                    ViewOnClickListenerC1960807fP viewOnClickListenerC1960807fP = c1961107fS.a;
                    if (viewOnClickListenerC1960807fP.h >= viewOnClickListenerC1960807fP.i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    viewOnClickListenerC1960807fP.xh(z);
                }
            }
        });
        ILiveRecordController.IRecorderListener iRecorderListener = this.a.n;
        if (iRecorderListener != null) {
            iRecorderListener.onRecorderError(i, exc);
        }
    }

    @Override // com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
    public final void onRecorderInfo(int i, int i2, int i3) {
        ILiveRecordController.IRecorderListener iRecorderListener = this.a.n;
        if (iRecorderListener != null) {
            iRecorderListener.onRecorderInfo(i, i2, i3);
        }
    }

    @Override // com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
    public final void onRecorderInfoError(int i, int i2, Exception exc) {
        ILiveRecordController.IRecorderListener iRecorderListener = this.a.n;
        if (iRecorderListener != null) {
            iRecorderListener.onRecorderInfoError(i, i2, exc);
        }
    }
}
