package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bWJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980760bWJ extends ViewModel {
    public String a = Yk1();
    public String b = Zk1();
    public String c = al1();
    public final MutableLiveData<C995390btu> d;
    public final MutableLiveData e;
    public final MutableLiveData<Boolean> f;
    public final MutableLiveData g;
    public final MutableLiveData<Boolean> h;
    public final MutableLiveData i;
    public final MutableLiveData<String> j;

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

    public final String al1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UUID.randomUUID());
        sb.append(System.currentTimeMillis());
        String strHexDigest = Md5Utils.hexDigest(StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(strHexDigest);
        return strHexDigest;
    }

    public C980760bWJ() {
        MutableLiveData<C995390btu> mutableLiveData = new MutableLiveData<>();
        this.d = mutableLiveData;
        this.e = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.f = mutableLiveData2;
        this.g = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this.h = mutableLiveData3;
        this.i = mutableLiveData3;
        this.j = new MutableLiveData<>();
    }

    public final void bl1(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (id.length() == 0) {
            return;
        }
        this.c = id;
    }
}
