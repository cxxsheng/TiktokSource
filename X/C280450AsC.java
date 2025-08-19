package X;

import Y.AConsumerS94S0100000_6;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.feed.area.api.PreviewRoomApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;

/* renamed from: X.0AsC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280450AsC {
    public static final /* synthetic */ int LIZ = 0;

    public static MutableLiveData LIZ(long j, String str) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        PreviewRoomApi.LIZ.getClass();
        C925280a4p.LIZ().fetchRoomInfo(j, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(mutableLiveData, (MutableLiveData<AbstractC280440AsB<Room>>) 540), 298), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(mutableLiveData, (MutableLiveData<AbstractC280440AsB<Room>>) 541), 298));
        return mutableLiveData;
    }
}
