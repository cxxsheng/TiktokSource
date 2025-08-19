package Y;

import X.C197320121z;
import X.InterfaceC1630620sQT;
import com.bytedance.android.livesdk.audiencerecord.api.LiveAudienceBackRecordApi;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.ttnet.utils.RetrofitUtils;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes35.dex */
public class AOSubscribeS90S1100000_39 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<String> observableEmitter) throws JSONException {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void subscribe$0(AOSubscribeS90S1100000_39 aOSubscribeS90S1100000_39, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final Call<String> callQueryM3U8 = ((LiveAudienceBackRecordApi) RetrofitUtils.createSsService((String) ((Ref.ObjectRef) aOSubscribeS90S1100000_39.l1).element, LiveAudienceBackRecordApi.class)).queryM3U8(aOSubscribeS90S1100000_39.s0);
        emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.12O0
            @Override // X.InterfaceC1630620sQT
            public final void cancel() {
                callQueryM3U8.cancel();
            }
        });
        callQueryM3U8.enqueue(new Callback<String>() { // from class: X.02SM
            @Override // com.bytedance.retrofit2.Callback
            public final void onFailure(Call<String> call, Throwable th) {
                emitter.onError(new Throwable());
            }

            @Override // com.bytedance.retrofit2.Callback
            public final void onResponse(Call<String> call, SsResponse<String> ssResponse) {
                String strBody;
                ObservableEmitter<String> observableEmitter = emitter;
                if (ssResponse == null || (strBody = ssResponse.body()) == null) {
                    strBody = "";
                }
                observableEmitter.onNext(strBody);
                emitter.onComplete();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011e  */
    /* JADX WARN: Type inference failed for: r1v31, types: [X.11ys] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$1(Y.AOSubscribeS90S1100000_39 r18, final io.reactivex.ObservableEmitter r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS90S1100000_39.subscribe$1(Y.AOSubscribeS90S1100000_39, io.reactivex.ObservableEmitter):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AOSubscribeS90S1100000_39(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, String str) {
        this.$t = str;
        this.l1 = objectRef;
        this.s0 = objectRef2;
    }

    public AOSubscribeS90S1100000_39(C197320121z c197320121z, String str, String str2, int i, int i2) {
        this.$t = i2;
        this.l1 = c197320121z;
        this.s0 = str;
    }
}
