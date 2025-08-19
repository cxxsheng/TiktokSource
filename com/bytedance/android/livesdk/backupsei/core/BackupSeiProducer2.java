package com.bytedance.android.livesdk.backupsei.core;

import X.C0AZD;
import X.C0AZE;
import X.C0CJQ;
import X.C0E5W;
import X.C1637570sbg;
import X.C313670CBe;
import X.C936660aNB;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import Y.AComparatorS59S0000000_5;
import Y.AConsumerS93S0100000_5;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.backupsei.api.IBackupSeiApi;
import com.bytedance.android.livesdk.backupsei.core.BackupSeiProducer2;
import com.bytedance.android.livesdk.message.model.BackupSeiModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.ILiveStream;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public final class BackupSeiProducer2 {
    public static final long LJI = C0CJQ.LIZ.getValue().LJFF();
    public static final long LJII = 15000;
    public final C936660aNB LIZ;
    public final C0AZE LIZIZ;
    public final CopyOnWriteArrayList<BackupSeiModel> LIZJ;
    public final CompositeDisposable LIZLLL;
    public long LJ;
    public final C0AZD LJFF;

    public final void LIZ() {
        long roomId;
        IRoom value;
        IRoom value2;
        if (!this.LIZJ.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.LIZJ);
            this.LIZJ.clear();
            String json = GsonProtectorUtils.toJson(C0E5W.LIZJ, CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS59S0000000_5(4)));
            long jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC1162204Zt<IRoom> room = C313670CBe.LJ().getRoom();
            long streamId = 0;
            if (room != null && (value2 = room.getValue()) != null) {
                roomId = value2.getRoomId();
            } else {
                roomId = 0;
            }
            InterfaceC1162204Zt<IRoom> room2 = C313670CBe.LJ().getRoom();
            if (room2 != null && (value = room2.getValue()) != null) {
                streamId = value.getStreamId();
            }
            IBackupSeiApi iBackupSeiApi = (IBackupSeiApi) LiveClient.get().getService(IBackupSeiApi.class);
            Intrinsics.checkNotNull(json);
            Single<C941030aUE<Void>> singleUpload = iBackupSeiApi.upload(roomId, "android", json, String.valueOf(streamId));
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LIZLLL.add(singleUpload.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(this, jCurrentTimeMillis, 50), 15), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(this, jCurrentTimeMillis, 51), 15)));
        }
        long j = LJI;
        if (j <= 500) {
            j = 500;
        }
        Observable<Long> observableTimer = Observable.timer(j, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg2 = RxUtil.LIZ;
        this.LIZLLL.add(observableTimer.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 87), 15)));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0AZD] */
    public BackupSeiProducer2(C936660aNB seiMonitor, C0AZE testListener) {
        Intrinsics.checkNotNullParameter(seiMonitor, "seiMonitor");
        Intrinsics.checkNotNullParameter(testListener, "testListener");
        this.LIZ = seiMonitor;
        this.LIZIZ = testListener;
        this.LIZJ = new CopyOnWriteArrayList<>();
        this.LIZLLL = new CompositeDisposable();
        this.LJFF = new ILiveStream.ILiveStreamAddSeiListener() { // from class: X.0AZD
            @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamAddSeiListener
            public final /* synthetic */ void onAddSei(int i, int i2, long j, String str, Object obj, int i3, boolean z, boolean z2, int i4) {
                ILiveStream.ILiveStreamAddSeiListener.CC.$default$onAddSei(this, i, i2, j, str, obj, i3, z, z2, i4);
            }

            @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamAddSeiListener
            public final /* synthetic */ void onAddSei(long j, long j2, boolean z, ByteBuffer byteBuffer) {
                ILiveStream.ILiveStreamAddSeiListener.CC.$default$onAddSei(this, j, j2, z, byteBuffer);
            }

            @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamAddSeiListener
            public final void onAddSei(long j, long j2, boolean z, String str) {
                this.LIZ.LIZIZ.LIZ(j);
                if (j != 0 && str != null && !TextUtils.isEmpty(str)) {
                    ArrayList arrayList = new ArrayList();
                    try {
                        Iterator<String> itKeys = new JSONObject(str).keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Intrinsics.checkNotNull(next);
                            arrayList.add(next);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.bac18.co.BackupSeiProducer2$liveCoreSeiListener$1", "onAddSei", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (z) {
                        BackupSeiProducer2 backupSeiProducer2 = this.LIZ;
                        System.currentTimeMillis();
                        backupSeiProducer2.getClass();
                        BackupSeiProducer2 backupSeiProducer22 = this.LIZ;
                        BackupSeiModel backupSeiModel = new BackupSeiModel();
                        backupSeiModel.setPts(j);
                        backupSeiModel.setSeiKeyList(arrayList);
                        backupSeiModel.setBackupSei(str);
                        backupSeiModel.setSeiIndex(j2);
                        backupSeiModel.setKeyFrameOnly(z);
                        backupSeiProducer22.getClass();
                    }
                    CopyOnWriteArrayList<BackupSeiModel> copyOnWriteArrayList = this.LIZ.LIZJ;
                    BackupSeiModel backupSeiModel2 = new BackupSeiModel();
                    backupSeiModel2.setPts(j);
                    backupSeiModel2.setSeiKeyList(arrayList);
                    backupSeiModel2.setBackupSei(str);
                    backupSeiModel2.setSeiIndex(j2);
                    backupSeiModel2.setKeyFrameOnly(z);
                    copyOnWriteArrayList.add(backupSeiModel2);
                }
            }
        };
    }
}
