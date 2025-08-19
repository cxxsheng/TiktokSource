package Y;

import X.AbstractC695140R8j;
import X.C0R50;
import X.C0R8W;
import X.C0R8X;
import X.C0R8Z;
import X.C0RXF;
import X.C1339120kqJ;
import X.C1883160yzn;
import X.C1DRD;
import X.C1G59;
import X.C530420KkP;
import X.C694390R5m;
import X.C695040R7z;
import X.C695070R8c;
import X.C705360Ret;
import X.InterfaceC679930Qey;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.common.base.Optional;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class AConsumerS275S0200000_16 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS275S0200000_16 aConsumerS275S0200000_16, Object obj) {
        MvImageChooseAdapter mvImageChooseAdapter = (MvImageChooseAdapter) aConsumerS275S0200000_16.l0;
        List<MyMediaModel> list = (List) aConsumerS275S0200000_16.l1;
        DiffUtil.DiffResult diffResult = (DiffUtil.DiffResult) obj;
        mvImageChooseAdapter.getClass();
        if (C530420KkP.LIZ()) {
            mvImageChooseAdapter.LLLLLLJ(diffResult, list);
        } else {
            C530420KkP.LIZIZ(new ARunnableS80S0300000_16(diffResult, mvImageChooseAdapter, list, 0));
        }
    }

    public static final void accept$1(AConsumerS275S0200000_16 aConsumerS275S0200000_16, Object obj) {
        boolean z;
        AVMusicWaveBean aVMusicWaveBean;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData;
        final boolean zExists;
        final boolean zExists2;
        C695070R8c c695070R8c = (C695070R8c) aConsumerS275S0200000_16.l0;
        C695040R7z c695040R7z = (C695040R7z) aConsumerS275S0200000_16.l1;
        C0R8W c0r8w = (C0R8W) obj;
        c695070R8c.getClass();
        Optional<AVMusicWaveBean> optional = c0r8w.LIZ;
        if (optional != null && optional.isPresent()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            aVMusicWaveBean = c0r8w.LIZ.get();
        } else {
            aVMusicWaveBean = null;
        }
        Optional<MultiEditVideoStatusRecordData> optional2 = c0r8w.LIZIZ;
        if (optional2 != null && optional2.isPresent()) {
            multiEditVideoStatusRecordData = c0r8w.LIZIZ.get();
        } else {
            multiEditVideoStatusRecordData = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        AVPerformance aVPerformance = AVPerformance.a;
        aVPerformance.step("av_video_edit_first_frame", "goEditActivityStart");
        final int i = c695040R7z.LIZLLL;
        if (multiEditVideoStatusRecordData == null) {
            c695070R8c.h.iE0(new C0R50("go edit activity"));
            c695070R8c.h.W0(false);
            c695070R8c.b.Zk1("GoNextFactoryFactory#goEditActivity#recordDataIsNull", false);
            c695070R8c.h.LLZLI(true);
            c695070R8c.h.getClass();
            FragmentActivity fragmentActivity = c695070R8c.d;
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZIZ = fragmentActivity.getString(R.string.__res_0x7f11b739);
            c1drd.LIZ.LIZ = fragmentActivity.getString(R.string.__res_0x7f11b737);
            c1drd.LIZ(fragmentActivity.getString(R.string.__res_0x7f110cca), null);
            c1drd.LIZIZ(fragmentActivity.getString(R.string.__res_0x7f11b738), new ACListenerS543S0100000_16(c695070R8c, 8));
            CreativeStyleDialogFactory.LIZ(fragmentActivity, 1405, c1drd).show();
            Throwable th = new Throwable();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "recordData is null");
            return;
        }
        final String str = multiEditVideoStatusRecordData.curMultiEditVideoRecordData.segmentDataList.get(0).videoPath;
        final String str2 = multiEditVideoStatusRecordData.curMultiEditVideoRecordData.segmentDataList.get(0).audioPath;
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConcatFinished:");
        sb.append(i);
        C1G59.LJIILJJIL(c1339120kqJ, "GoNextFactoryFactory", StringBuilderCache.release(sb));
        if (i >= 0) {
            CreativeMonitorExperiment.LJIIIIZZ(0, "aweme_concat_success_rate", new AObjectS110S0000000_16(0));
            c695070R8c.i.b.B = ((C705360Ret) c695070R8c.g.Ep()).LJIIZILJ;
            c695070R8c.i.E5 = new BigDecimal(c695070R8c.a.getCameraController().LLL()).setScale(1, 4).floatValue();
            c695070R8c.h.dr0();
            C0RXF c0rxf = new C0RXF(c695070R8c.d, c695070R8c.h.U, c695070R8c.c, c695070R8c.i, c695070R8c.e, c695070R8c.g.getCameraFacing(), aVMusicWaveBean, multiEditVideoStatusRecordData, str, str2, jCurrentTimeMillis);
            if (c695070R8c.i.LJJIIJ()) {
                CompositeDisposable compositeDisposable = new CompositeDisposable();
                FragmentActivity fragmentActivity2 = c695070R8c.d;
                CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE_AFTER_5S);
                C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
                c1883160yzn.LIZIZ = true;
                c1883160yzn.LJII = new ACListenerS29S0200000_16(compositeDisposable, c695070R8c, 59);
                InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(fragmentActivity2, 1517, creativeStyleProgressBuilder);
                compositeDisposable.add(Observable.interval(0L, 500L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS103S0100000_16(new C0R8Z(interfaceC679930QeyLIZ), 21), new Consumer<Throwable>() { // from class: X.0R8Y
                    @Override // io.reactivex.functions.Consumer
                    public final /* bridge */ /* synthetic */ void accept(Throwable th2) {
                    }
                }));
                AbstractC695140R8j<?> abstractC695140R8jLIZJ = c695070R8c.LIZJ(c0rxf);
                C0R8X c0r8x = new C0R8X(interfaceC679930QeyLIZ, compositeDisposable);
                if (c695070R8c.f.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                    c695070R8c.j.LIZ(abstractC695140R8jLIZJ, c0r8x);
                } else {
                    c695070R8c.n = abstractC695140R8jLIZJ;
                    c695070R8c.o = c0r8x;
                    c695070R8c.f.getLifecycle().addObserver(c695070R8c);
                }
            } else {
                AbstractC695140R8j<?> abstractC695140R8jLIZJ2 = c695070R8c.LIZJ(c0rxf);
                if (c695070R8c.f.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                    c695070R8c.j.LIZ(abstractC695140R8jLIZJ2, null);
                } else {
                    c695070R8c.n = abstractC695140R8jLIZJ2;
                    c695070R8c.o = null;
                    c695070R8c.f.getLifecycle().addObserver(c695070R8c);
                }
            }
            c695070R8c.b.Zk1("GoNextFactoryFactory#goEditActivityEnd", false);
            c695070R8c.g.D40();
            c695070R8c.h.getClass();
            aVPerformance.step("av_video_edit_first_frame", "goEditActivityEnd");
            return;
        }
        if (str != null) {
            zExists = new File(str).exists();
        } else {
            zExists = false;
        }
        if (str2 != null) {
            zExists2 = new File(str2).exists();
        } else {
            zExists2 = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(c695070R8c.i.b.j.cv());
        sb2.append("1_frag_v");
        File file = new File(StringBuilderCache.release(sb2));
        final boolean zExists3 = file.exists();
        final long length = file.length();
        final int i2 = c695070R8c.i.b.f;
        CreativeMonitorExperiment.LJIIIIZZ(1, "aweme_concat_success_rate", new Function1() { // from class: X.0R8Q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) throws JSONException {
                int i3 = i;
                String str3 = str;
                String str4 = str2;
                boolean z2 = zExists;
                boolean z3 = zExists2;
                boolean z4 = zExists3;
                long j = length;
                int i4 = i2;
                JSONObject jSONObject = (JSONObject) obj2;
                try {
                    jSONObject.put("errorCode", i3);
                    jSONObject.put("videoPath", str3);
                    jSONObject.put("audioPath", str4);
                    jSONObject.put("videoFileExists", String.valueOf(z2));
                    jSONObject.put("audioFileExists", String.valueOf(z3));
                    jSONObject.put("firstSegmentPath", String.valueOf(z4));
                    jSONObject.put("firstSegmentLength", String.valueOf(j));
                    jSONObject.put("hardEncode", String.valueOf(i4));
                    jSONObject.put("abParam", true);
                    return null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.gon1", "lam83edact12", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
        });
        String string = c695070R8c.d.getString(R.string.__res_0x7f111e5d, Integer.valueOf(i));
        if ((i == -10021 || i == -2000) && c695070R8c.d != null) {
            StorageManagerService.LIZ().showStorageFullDialog(c695070R8c.d);
            string = c695070R8c.d.getString(R.string.__res_0x7f11253f);
        }
        CreativeStyleToastFactory.LIZJ(c695070R8c.d, string);
        C694390R5m c694390R5m = c695070R8c.b;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("GoNextFactoryFactory#recordStatusError");
        sb3.append(i);
        c694390R5m.Zk1(StringBuilderCache.release(sb3), false);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("concat failed , ve result = ");
        sb4.append(c695040R7z.LIZLLL);
        RuntimeBehaviorManager.LIZLLL("record_error", "2", StringBuilderCache.release(sb4));
        c695070R8c.h.getClass();
    }

    public AConsumerS275S0200000_16(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
