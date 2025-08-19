package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.vesdk.VEUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "多素材场景使用 MixChosenResultImpl")
/* renamed from: X.0RJA, reason: invalid class name */
/* loaded from: classes9.dex */
public class C0RJA implements C0QLQ {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f2068m = 0;
    public final Activity a;
    public final long b;
    public final long c;
    public List<? extends MediaModel> d;
    public ShortVideoContext e;
    public String f;
    public List<? extends AVMusic> g;
    public EditGameModel h;
    public EditImportModel i;
    public boolean j;
    public boolean k;
    public final Map<String, VEUtils.VEVideoFileInfo> l;

    static {
        new C678300QcL();
    }

    public void LJFF(List<? extends AVMusic> list) {
        throw null;
    }

    @Override // X.C0QLQ
    public final void quit() {
    }

    public final ShortVideoContext LJ() {
        ShortVideoContext shortVideoContext = this.e;
        if (shortVideoContext != null) {
            return shortVideoContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
        return null;
    }

    public C0RJA(FragmentActivity activity, long j, long j2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = j;
        this.c = j2;
        this.l = new LinkedHashMap();
    }
}
