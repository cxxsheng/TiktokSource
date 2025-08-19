package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.feed.vh.provider.DefaultCoverOperator;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Mu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20295714Mu extends C1334770kjI implements InterfaceC2180701AGb, InterfaceC20295814Mv {
    public final MutableLiveData<C1AFW<Aweme, ?, ?>> b = new MutableLiveData<>();
    public final QArchLiveData<String> c = new QArchLiveData<>();
    public final MutableLiveData<Object> d = new MutableLiveData<>();
    public InterfaceC20295814Mv e = new DefaultCoverOperator();
    public long f = -1;
    public FeedScene g;

    @Override // X.InterfaceC2180701AGb
    public final void BE(C2180711AGc operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
    }

    @Override // X.InterfaceC20295814Mv
    public final void a8() {
    }

    @Override // X.InterfaceC2180701AGb
    public final InterfaceC20295814Mv om() {
        return this.e;
    }

    @Override // X.InterfaceC2180701AGb
    public final void Og0(C2180931AGy operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        this.e = operator;
    }

    @Override // X.InterfaceC20295814Mv
    public final void bl0(Aweme aweme, Integer num) {
        this.e.bl0(aweme, num);
    }

    @Override // X.InterfaceC20295814Mv
    public final void XF0(C14M8 c14m8, Aweme aweme, Integer num) {
        this.e.XF0(c14m8, aweme, num);
    }

    @Override // X.InterfaceC20295814Mv
    public final void a21(C14M8 c14m8, Aweme aweme, Integer num) {
        this.e.a21(c14m8, aweme, num);
    }

    @Override // X.InterfaceC20295814Mv
    public final void ln0(C14M8 c14m8, Aweme aweme, Integer num) {
        this.e.ln0(c14m8, aweme, num);
    }

    @Override // X.InterfaceC20295814Mv
    public final void Wc1(FeedScene scene, Aweme aweme, int i) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.e.Wc1(scene, aweme, i);
    }
}
