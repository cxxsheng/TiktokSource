package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.bean.card.DataTypeMapToCardData;
import com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.data.api.PadGameSLApiV2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G9K, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G9K extends AndroidViewModel {
    public static final /* synthetic */ int e = 0;
    public final PadGameSLApiV2 a;
    public final MutableLiveData<C0G9M> b;
    public final MutableLiveData<C407860FsD> c;
    public volatile boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0G9K(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Lazy lazy = DataTypeMapToCardData.LIZ;
        this.a = (PadGameSLApiV2) DataTypeMapToCardData.LIZ(PadGameSLApiV2.class);
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
    }
}
