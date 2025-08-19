package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.emoji.clonex.fetcher.State;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiRawData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vIL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740900vIL implements InterfaceC1743320vMF<CloneXEmojiRawData> {
    public final InterfaceC1743320vMF<CloneXEmojiRawData> LIZ;
    public final MutableLiveData<CloneXEmojiRawData> LIZIZ;
    public final C1743260vM9 LIZJ;
    public final C1743240vM7 LIZLLL;

    @Override // X.InterfaceC1743320vMF
    public final void LIZLLL(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final void LJFF() {
        C1743240vM7 c1743240vM7 = this.LIZLLL;
        if (c1743240vM7.LIZJ == State.RUNNING) {
            return;
        }
        c1743240vM7.LIZIZ();
    }

    @Override // X.InterfaceC1743320vMF
    public final void LIZIZ(CloneXEmojiRawData data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC1743320vMF
    public final CloneXEmojiRawData LJ(String str) {
        return this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1743320vMF
    public final String LIZJ(String str) {
        String eTag;
        CloneXEmojiRawData value = this.LIZIZ.getValue();
        if (value == null || (eTag = value.getETag()) == null) {
            return "";
        }
        return eTag;
    }

    public C1740900vIL(C1740930vIO dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.LIZ = dataProvider;
        this.LIZIZ = new MutableLiveData<>();
        this.LIZJ = new C1743260vM9(this);
        this.LIZLLL = new C1743240vM7(this, this.LIZJ);
    }

    @Override // X.InterfaceC1743320vMF
    public final void LIZ(CloneXEmojiRawData data, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        IMLog.i("EmoticonSourceManager", "仔仔表情数据加载到内存");
        this.LIZIZ.postValue(data);
        this.LIZ.LIZ(data, str);
    }
}
