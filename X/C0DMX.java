package X;

import android.app.Activity;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DMX, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DMX implements InterfaceC325100Ci1 {
    public static final /* synthetic */ int e = 0;
    public final /* synthetic */ C328270Cn8 a;
    public final Activity b;
    public final Fragment c;
    public SkuRestoreState d;

    @Override // X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    public final String LIZ(String str) {
        if (str != null) {
            Uri uri = Uri.parse(str);
            JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(uri.getQueryParameter("entrance_info"));
            if (jSONObjectLJIJI != null) {
                jSONObjectLJIJI.remove("ecom_scene_id");
            }
            Intrinsics.checkNotNull(uri);
            return C5804027z.LIZJ(uri, "entrance_info", String.valueOf(jSONObjectLJIJI)).toString();
        }
        return null;
    }

    public C0DMX(Activity activity, Fragment fragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = new C328270Cn8();
        this.b = activity;
        this.c = fragment;
    }
}
