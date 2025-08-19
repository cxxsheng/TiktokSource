package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.SwitchFeedStyleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c0I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999350c0I extends ViewModel {
    public String a = Yk1();
    public String b = Zk1();
    public final MutableLiveData<C999590c0g> c;
    public final MutableLiveData d;
    public final MutableLiveData<C999360c0J> e;
    public final MutableLiveData f;
    public final MutableLiveData<SwitchFeedStyleEvent> g;
    public final MutableLiveData h;

    public final String Yk1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UUID.randomUUID());
        sb.append(System.currentTimeMillis());
        String strHexDigest = Md5Utils.hexDigest(StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(strHexDigest);
        return strHexDigest;
    }

    public final String Zk1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UUID.randomUUID());
        sb.append(System.currentTimeMillis());
        String strHexDigest = Md5Utils.hexDigest(StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(strHexDigest);
        return strHexDigest;
    }

    public C999350c0I() {
        MutableLiveData<C999590c0g> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.d = mutableLiveData;
        MutableLiveData<C999360c0J> mutableLiveData2 = new MutableLiveData<>();
        this.e = mutableLiveData2;
        this.f = mutableLiveData2;
        MutableLiveData<SwitchFeedStyleEvent> mutableLiveData3 = new MutableLiveData<>();
        this.g = mutableLiveData3;
        this.h = mutableLiveData3;
        new MutableLiveData();
    }
}
